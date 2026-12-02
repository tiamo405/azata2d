import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

import java.util.*;

/**
 * Semantics-preserving bytecode cleanups that make the code expressible as Java source:
 *  - inline ZKM "exception obfuscation" identity helpers  (static X a(X e) { return e; })
 *  - move a {@code <clinit>} that returns early into a private static method
 *  - re-infer {@code throws} clauses (ZKM strips the Exceptions attribute; the JVM never needs it,
 *    the Java compiler does)
 */
final class Cleanups implements Opcodes {
    final Hier h;
    final List<String> log = new ArrayList<>();
    final List<String> problems = new ArrayList<>();

    Cleanups(Hier h) { this.h = h; }

    // ------------------------------------------------------------ identity helpers

    static boolean isIdentityHelper(MethodNode m) {
        if ((m.access & ACC_STATIC) == 0) return false;
        Type[] a = Type.getArgumentTypes(m.desc);
        if (a.length != 1 || a[0].getSort() != Type.OBJECT || !a[0].equals(Type.getReturnType(m.desc))) return false;
        List<Integer> ops = new ArrayList<>();
        for (AbstractInsnNode i : m.instructions) if (i.getOpcode() >= 0) ops.add(i.getOpcode());
        return ops.equals(Arrays.asList(ALOAD, ARETURN)) && ((VarInsnNode) firstReal(m)).var == 0;
    }

    private static AbstractInsnNode firstReal(MethodNode m) {
        for (AbstractInsnNode i : m.instructions) if (i.getOpcode() >= 0) return i;
        return null;
    }

    int inlineIdentityHelpers() {
        Set<String> helpers = new HashSet<>();
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods)
                if (isIdentityHelper(m)) helpers.add(c.name + "." + m.name + m.desc);
        int n = 0;
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods)
                for (AbstractInsnNode i : m.instructions.toArray())
                    if (i.getOpcode() == INVOKESTATIC) {
                        MethodInsnNode mi = (MethodInsnNode) i;
                        if (helpers.contains(mi.owner + "." + mi.name + mi.desc)) { m.instructions.remove(i); n++; }
                    }
        log.add("identity helpers: " + helpers.size() + " methods, " + n + " calls inlined: " + new TreeSet<>(helpers));
        return n;
    }

    // ------------------------------------------------------------ catch-and-rethrow handlers

    /**
     * Removes try/catch entries whose handler immediately rethrows the caught exception
     * ({@code catch (X e) { throw e; }}, inserted by ZKM). Removal is done only when the handlers that would
     * see the rethrow are exactly the handlers that would see the original exception without the entry.
     */
    int removeRethrowHandlers() throws AnalyzerException {
        List<String> throwables = new ArrayList<>(h.allThrowables());
        int removed = 0;
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods) {
                if (m.tryCatchBlocks.isEmpty()) continue;
                int before = m.tryCatchBlocks.size();
                Set<TryCatchBlockNode> rethrow = new LinkedHashSet<>();
                for (TryCatchBlockNode f : m.tryCatchBlocks) if (rethrowAt(f) != null) rethrow.add(f);
                if (rethrow.isEmpty()) continue;
                List<TryCatchBlockNode> full = new ArrayList<>(m.tryCatchBlocks);
                List<TryCatchBlockNode> reduced = new ArrayList<>(full);
                reduced.removeAll(rethrow);
                if (sameDestinations(m, full, reduced, throwables)) m.tryCatchBlocks = reduced;
                else {
                    // greedy, one entry at a time
                    for (TryCatchBlockNode f : rethrow) {
                        List<TryCatchBlockNode> without = new ArrayList<>(m.tryCatchBlocks);
                        without.remove(f);
                        if (sameDestinations(m, m.tryCatchBlocks, without, throwables)) m.tryCatchBlocks = without;
                    }
                }
                removed += before - m.tryCatchBlocks.size();
                if (before != m.tryCatchBlocks.size()) ZkmStrings.removeUnreachable(c.name, m);
            }
        log.add("rethrow-only handlers removed: " + removed);
        return removed;
    }

    private static AbstractInsnNode rethrowAt(TryCatchBlockNode t) {
        AbstractInsnNode hd = t.handler;
        while (hd != null && hd.getOpcode() < 0) hd = hd.getNext();
        return hd != null && hd.getOpcode() == ATHROW ? hd : null;
    }

    /** For every instruction and every exception type: same final handler (rethrow-only handlers are transparent)? */
    private boolean sameDestinations(MethodNode m, List<TryCatchBlockNode> a, List<TryCatchBlockNode> b, List<String> types) {
        Map<TryCatchBlockNode, int[]> range = new IdentityHashMap<>();
        for (TryCatchBlockNode t : a) range.put(t, new int[]{m.instructions.indexOf(t.start), m.instructions.indexOf(t.end)});
        for (int pc = 0; pc < m.instructions.size(); pc++) {
            if (m.instructions.get(pc).getOpcode() < 0) continue;
            boolean covered = false;
            for (TryCatchBlockNode t : a) { int[] r = range.get(t); if (r[0] <= pc && pc < r[1]) covered = true; }
            if (!covered) continue;
            for (String ty : types)
                if (dest(m, a, range, pc, ty, 0) != dest(m, b, range, pc, ty, 0)) return false;
        }
        return true;
    }

    /** Final handler label for an exception of type ty raised at pc, or null when it leaves the method. */
    private LabelNode dest(MethodNode m, List<TryCatchBlockNode> tbl, Map<TryCatchBlockNode, int[]> range, int pc, String ty, int depth) {
        if (depth > 50) return new LabelNode(); // cycle: never equal
        for (TryCatchBlockNode t : tbl) {
            int[] r = range.get(t);
            if (pc < r[0] || pc >= r[1]) continue;
            if (t.type != null && !isSub(ty, t.type)) continue;
            AbstractInsnNode re = rethrowAt(t);
            if (re == null) return t.handler;
            return dest(m, tbl, range, m.instructions.indexOf(re), ty, depth + 1);
        }
        return null;
    }

    // ------------------------------------------------------------ modifiers the JVM tolerates but javac rejects

    private static int level(int acc) {
        return (acc & ACC_PUBLIC) != 0 ? 3 : (acc & ACC_PROTECTED) != 0 ? 2 : (acc & ACC_PRIVATE) != 0 ? 0 : 1;
    }

    /**
     * - final is dropped from fields without a ConstantValue: definite-assignment rules of javac reject the
     *   (JVM-legal) obfuscated constructors; final has no other effect on CLDC (no reflection, no JMM freeze).
     * - an override with weaker access than the method it overrides is widened to the overridden access.
     */
    int relaxModifiers() {
        int fields = 0, methods = 0;
        for (ClassNode c : h.app.values()) {
            // flattened inner classes store the outer instance before super(): decompilers only rebuild that for finals
            // ...but only when every constructor calling super(...) does so (otherwise javac sees a blank final)
            Set<String> beforeSuper = null;
            for (MethodNode m : c.methods) {
                if (!m.name.equals("<init>")) continue;
                Set<String> mine = new HashSet<>();
                boolean callsThis = false;
                for (AbstractInsnNode i : m.instructions) {
                    if (i.getOpcode() == INVOKESPECIAL && ((MethodInsnNode) i).name.equals("<init>")
                            && (((MethodInsnNode) i).owner.equals(c.superName) || ((MethodInsnNode) i).owner.equals(c.name))) {
                        callsThis = ((MethodInsnNode) i).owner.equals(c.name);
                        break;
                    }
                    if (i.getOpcode() == PUTFIELD && ((FieldInsnNode) i).owner.equals(c.name)) mine.add(((FieldInsnNode) i).name + ((FieldInsnNode) i).desc);
                }
                if (callsThis) continue;
                if (beforeSuper == null) beforeSuper = mine; else beforeSuper.retainAll(mine);
            }
            if (beforeSuper == null) beforeSuper = Collections.emptySet();
            for (FieldNode f : c.fields)
                if ((f.access & ACC_FINAL) != 0 && f.value == null && (c.access & ACC_INTERFACE) == 0 && !beforeSuper.contains(f.name + f.desc)) {
                    f.access &= ~ACC_FINAL; fields++;
                }
            for (MethodNode m : c.methods) {
                if ((m.access & (ACC_PRIVATE | ACC_STATIC)) != 0 || m.name.startsWith("<")) continue;
                int want = level(m.access);
                for (String a : h.ancestors(c.name)) {
                    MethodNode am = Hier.method(h.get(a), m.name, m.desc);
                    if (am != null && (am.access & (ACC_PRIVATE | ACC_STATIC)) == 0) want = Math.max(want, level(am.access));
                }
                if (want > level(m.access)) {
                    m.access = (m.access & ~(ACC_PUBLIC | ACC_PROTECTED | ACC_PRIVATE)) | (want == 3 ? ACC_PUBLIC : ACC_PROTECTED);
                    log.add("  widened " + c.name + "." + m.name + m.desc);
                    methods++;
                }
            }
        }
        log.add("final dropped on " + fields + " fields; " + methods + " overriding methods widened");
        return fields + methods;
    }

    // ------------------------------------------------------------ <clinit> with early returns

    int extractEarlyReturnClinits() {
        int n = 0;
        for (ClassNode c : h.app.values()) {
            MethodNode cl = ZkmStrings.clinit(c);
            if (cl == null) continue;
            int returns = 0;
            AbstractInsnNode last = null;
            for (AbstractInsnNode i : cl.instructions) { if (i.getOpcode() == RETURN) returns++; if (i.getOpcode() >= 0) last = i; }
            if (returns <= 1 && last != null && last.getOpcode() == RETURN) continue;
            String name = "clinit_";
            while (Hier.method(c, name, "()V") != null) name += "_";
            MethodNode body = new MethodNode(ACC_PRIVATE | ACC_STATIC, name, "()V", null, null);
            body.instructions = cl.instructions;
            body.tryCatchBlocks = cl.tryCatchBlocks;
            body.maxLocals = cl.maxLocals;
            body.maxStack = cl.maxStack;
            cl.instructions = new InsnList();
            cl.tryCatchBlocks = new ArrayList<>();
            cl.instructions.add(new MethodInsnNode(INVOKESTATIC, c.name, name, "()V", false));
            cl.instructions.add(new InsnNode(RETURN));
            cl.maxLocals = 0; cl.maxStack = 0;
            c.methods.add(body);
            // static finals written outside <clinit> are not legal Java source
            Set<String> written = new HashSet<>();
            for (AbstractInsnNode i : body.instructions)
                if (i.getOpcode() == PUTSTATIC && ((FieldInsnNode) i).owner.equals(c.name)) written.add(((FieldInsnNode) i).name + ":" + ((FieldInsnNode) i).desc);
            for (FieldNode f : c.fields)
                if ((f.access & ACC_STATIC) != 0 && (f.access & ACC_FINAL) != 0 && written.contains(f.name + ":" + f.desc)) {
                    f.access &= ~ACC_FINAL;
                    log.add("  " + c.name + "." + f.name + " no longer final (assigned in " + name + ")");
                }
            log.add("<clinit> of " + c.name + " (" + returns + " returns) moved to " + name + "()");
            n++;
        }
        return n;
    }

    // ------------------------------------------------------------ throws inference

    final class HierVerifier extends SimpleVerifier {
        HierVerifier() { super(ASM9, null, null, null, false); }
        @Override protected boolean isInterface(Type t) {
            ClassNode c = h.get(t.getInternalName());
            return c != null && Hier.isInterface(c);
        }
        @Override protected Type getSuperClass(Type t) {
            ClassNode c = h.get(t.getInternalName());
            return c == null || c.superName == null ? null : Type.getObjectType(c.superName);
        }
        @Override protected boolean isAssignableFrom(Type t1, Type t2) {
            if (t1.equals(t2)) return true;
            if (t1.getSort() == Type.OBJECT && t1.getInternalName().equals("java/lang/Object")) return true;
            if (t1.getSort() == Type.ARRAY || t2.getSort() == Type.ARRAY) {
                if (t1.getSort() == Type.ARRAY && t2.getSort() == Type.ARRAY) {
                    Type e1 = Type.getType(t1.getDescriptor().substring(1)), e2 = Type.getType(t2.getDescriptor().substring(1));
                    if (e1.getSort() >= Type.ARRAY && e2.getSort() >= Type.ARRAY) return isAssignableFrom(e1, e2);
                    return e1.equals(e2);
                }
                return false;
            }
            if (t1.getSort() != Type.OBJECT || t2.getSort() != Type.OBJECT) return false;
            return isSub(t2.getInternalName(), t1.getInternalName());
        }
        @Override protected Class<?> getClass(Type t) { throw new UnsupportedOperationException(t.toString()); }
    }

    boolean isSub(String sub, String sup) {
        if (sub.equals(sup)) return true;
        return h.ancestors(sub).contains(sup);
    }

    boolean isChecked(String ex) {
        if (isSub(ex, "java/lang/RuntimeException") || isSub(ex, "java/lang/Error")) return false;
        return isSub(ex, "java/lang/Throwable");
    }

    private static final class Raise {
        final int insn;              // index
        final String exType;         // ATHROW type (null if call)
        final String callKey;        // owner.name+desc of callee (app)
        final List<String> lib;      // library-declared exceptions
        Raise(int insn, String exType, String callKey, List<String> lib) { this.insn = insn; this.exType = exType; this.callKey = callKey; this.lib = lib; }
    }

    /** Union-find root of a virtual method family, or the method key itself. */
    private final Map<String, String> famParent = new HashMap<>();
    private String fam(String k) {
        String p = famParent.get(k);
        if (p == null || p.equals(k)) return k;
        String r = fam(p); famParent.put(k, r); return r;
    }
    private void famUnion(String a, String b) { String ra = fam(a), rb = fam(b); if (!ra.equals(rb)) famParent.put(ra, rb); }
    private static boolean virtual(MethodNode m) { return (m.access & (ACC_STATIC | ACC_PRIVATE)) == 0 && !m.name.startsWith("<"); }

    void inferThrows() throws AnalyzerException {
        // families (same rule as Renamer)
        Map<String, List<String>> libAllowed = new HashMap<>(); // family root -> library-declared exceptions (fixed)
        Map<String, String> libFamKey = new HashMap<>();
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods) {
                if (!virtual(m)) continue;
                String k = c.name + "." + m.name + m.desc;
                famParent.putIfAbsent(k, k);
                for (String a : h.ancestors(c.name)) {
                    ClassNode ac = h.get(a);
                    MethodNode am = Hier.method(ac, m.name, m.desc);
                    if (am == null || !virtual(am)) continue;
                    if (!h.isApp(a) && !Hier.libInheritable(am.access)) continue;
                    String ak = a + "." + am.name + am.desc;
                    famParent.putIfAbsent(ak, ak);
                    if (!h.isApp(a)) libFamKey.put(ak, a);
                    famUnion(k, ak);
                }
            }
        for (String lk : libFamKey.keySet()) {
            String cls = libFamKey.get(lk);
            MethodNode lm = Hier.method(h.get(cls), lk.substring(cls.length() + 1, lk.indexOf('(')), lk.substring(lk.indexOf('(')));
            libAllowed.computeIfAbsent("F:" + fam(lk), x -> new ArrayList<>()).addAll(lm.exceptions);
        }

        // raise points per method
        Map<String, MethodNode> methods = new LinkedHashMap<>();
        Map<String, List<Raise>> raises = new HashMap<>();
        Map<String, Frame<BasicValue>[]> framesOf = new HashMap<>();
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods) {
                String k = c.name + "." + m.name + m.desc;
                methods.put(k, m);
                List<Raise> rs = new ArrayList<>();
                raises.put(k, rs);
                if (m.instructions.size() == 0) continue;
                Frame<BasicValue>[] frames;
                try { frames = new Analyzer<>(new HierVerifier()).analyze(c.name, m); }
                catch (AnalyzerException ex) {
                    problems.add("type analysis failed, using untyped frames: " + k + ": " + ex.getMessage());
                    frames = new Analyzer<>(new BasicInterpreter()).analyze(c.name, m);
                }
                Frame<SourceValue>[] src = new Analyzer<>(new SourceInterpreter()).analyze(c.name, m);
                framesOf.put(k, frames);
                AbstractInsnNode[] insns = m.instructions.toArray();
                Set<AbstractInsnNode> finallyValues = finallyHandlerStarts(m);
                for (int i = 0; i < insns.length; i++) {
                    if (frames[i] == null) continue;
                    AbstractInsnNode in = insns[i];
                    if (in.getOpcode() == ATHROW) {
                        Frame<BasicValue> f = frames[i];
                        BasicValue v = f.getStack(f.getStackSize() - 1);
                        Type t = v.getType();
                        if (t == null || t.getSort() != Type.OBJECT) continue;
                        // "finally": javac stores the catch-any exception (static type Throwable) and rethrows it
                        if (t.getInternalName().equals("java/lang/Throwable") && !finallyValues.isEmpty()
                                && fromHandlerValue(src, insns, i)) continue;
                        rs.add(new Raise(i, t.getInternalName(), null, null));
                        if (isChecked(t.getInternalName()) && !caught(m, i, t.getInternalName()))
                            log.add("  direct throw " + t.getInternalName() + " at " + k + " insn " + i);
                    } else if (in instanceof MethodInsnNode) {
                        MethodInsnNode mi = (MethodInsnNode) in;
                        String decl = h.resolveMethod(mi.owner, mi.name, mi.desc);
                        if (decl == null) continue;
                        if (h.isApp(decl)) rs.add(new Raise(i, null, decl + "." + mi.name + mi.desc, null));
                        else {
                            MethodNode lm = Hier.method(h.get(decl), mi.name, mi.desc);
                            if (lm != null && lm.exceptions != null && !lm.exceptions.isEmpty()) rs.add(new Raise(i, null, null, lm.exceptions));
                        }
                    }
                }
            }

        // fixpoint
        Map<String, Set<String>> famThrows = new HashMap<>();
        boolean changed = true;
        int rounds = 0;
        while (changed) {
            changed = false;
            rounds++;
            for (Map.Entry<String, MethodNode> e : methods.entrySet()) {
                String k = e.getKey();
                MethodNode m = e.getValue();
                String owner = k.substring(0, k.indexOf('.'));
                Set<String> out = new TreeSet<>();
                for (Raise r : raises.get(k)) {
                    Collection<String> types;
                    if (r.exType != null) types = Collections.singleton(r.exType);
                    else if (r.lib != null) types = r.lib;
                    else types = famThrows.getOrDefault(keyFor(r.callKey, methods), Collections.emptySet());
                    for (String t : types) {
                        if (!isChecked(t)) continue;
                        if (!caught(m, r.insn, t)) out.add(t);
                    }
                }
                String fk = keyFor(k, methods);
                Set<String> cur = famThrows.computeIfAbsent(fk, x -> new TreeSet<>());
                if (cur.addAll(out)) changed = true;
            }
            if (rounds > 100) throw new IllegalStateException("throws inference did not converge");
        }

        // apply
        int withThrows = 0;
        for (Map.Entry<String, MethodNode> e : methods.entrySet()) {
            String k = e.getKey();
            MethodNode m = e.getValue();
            String fk = keyFor(k, methods);
            Set<String> t = minimal(famThrows.getOrDefault(fk, Collections.emptySet()));
            List<String> allowed = libAllowed.get(fk);
            if (allowed != null) {
                Set<String> bad = new TreeSet<>();
                for (String x : t) {
                    boolean ok = false;
                    for (String a : allowed) if (isSub(x, a)) ok = true;
                    if (!ok) bad.add(x);
                }
                if (!bad.isEmpty()) problems.add("overrides a library method but would throw " + bad + ": " + k);
                t.removeAll(bad);
            }
            if (m.name.equals("<clinit>")) continue; // initializers cannot declare exceptions
            List<String> old = m.exceptions == null ? Collections.emptyList() : m.exceptions;
            Set<String> merged = minimal(new TreeSet<>(old) {{ addAll(t); }});
            m.exceptions = new ArrayList<>(merged);
            if (!merged.isEmpty()) withThrows++;
        }
        log.add("throws inference: " + rounds + " rounds, " + withThrows + " methods declare checked exceptions");
    }

    /** For virtual methods the family root key, otherwise the method key. */
    private String keyFor(String k, Map<String, MethodNode> methods) {
        MethodNode m = methods.get(k);
        if (m != null && virtual(m)) return "F:" + fam(k);
        if (m == null && famParent.containsKey(k)) return "F:" + fam(k);
        return "M:" + k;
    }

    private Set<String> minimal(Set<String> s) {
        Set<String> r = new TreeSet<>();
        for (String a : s) {
            boolean sub = false;
            for (String b : s) if (!a.equals(b) && isSub(a, b)) sub = true;
            if (!sub) r.add(a);
        }
        return r;
    }

    /** Is exception type t raised at instruction index i caught by an enclosing typed handler? */
    private boolean caught(MethodNode m, int i, String t) {
        for (TryCatchBlockNode tc : m.tryCatchBlocks) {
            int s = m.instructions.indexOf(tc.start), e = m.instructions.indexOf(tc.end);
            if (i < s || i >= e) continue;
            if (tc.type == null) continue;            // finally: exception is rethrown
            if (isSub(t, tc.type)) return true;
        }
        return false;
    }

    private static Set<AbstractInsnNode> finallyHandlerStarts(MethodNode m) {
        Set<AbstractInsnNode> r = Collections.newSetFromMap(new IdentityHashMap<>());
        for (TryCatchBlockNode tc : m.tryCatchBlocks) if (tc.type == null) r.add(tc.handler);
        return r;
    }

    /** Does the value thrown at insn i originate (through loads/stores only) from a handler's exception object? */
    private static boolean fromHandlerValue(Frame<SourceValue>[] src, AbstractInsnNode[] insns, int i) {
        if (src[i] == null) return false;
        Map<AbstractInsnNode, Integer> idx = new IdentityHashMap<>();
        for (int k = 0; k < insns.length; k++) idx.put(insns[k], k);
        Deque<SourceValue> work = new ArrayDeque<>();
        work.add(src[i].getStack(src[i].getStackSize() - 1));
        Set<AbstractInsnNode> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        while (!work.isEmpty()) {
            SourceValue v = work.poll();
            for (AbstractInsnNode p : v.insns) {
                if (!seen.add(p)) continue;
                Integer k = idx.get(p);
                if (k == null || src[k] == null) return false;
                int op = p.getOpcode();
                if (op == ALOAD) work.add(src[k].getLocal(((VarInsnNode) p).var));
                else if (op == ASTORE || op == DUP) work.add(src[k].getStack(src[k].getStackSize() - 1));
                else return false;
            }
        }
        return true; // every path ends at a JVM-pushed handler value (empty source set)
    }
}
