import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

import java.util.*;

/**
 * Removes ZKM flow obfuscation by proving its three static flags constant, stage by stage.
 *
 *  1. GameMidlet.V:I  - written only by E(I), called once, unconditionally, as E(40) at the start of
 *     GameMidlet.<clinit>. So r() == 40 and j() == 0 everywhere else.
 *  2. _9.V:[L_9;      - written only by S([L_9;). After stage 1 the call S(new _9[4]) in GameMidlet.<init>
 *     is unreachable, leaving only S(null) at the start of _9.<clinit>. So J() == null everywhere else.
 *  3. _j.h:Z          - written only by B(Z). After stage 2 the call in cx.<init> is unreachable, leaving
 *     "if (R()) B(true)" at the start of _j.<clinit>. So after _j is initialised h == true:
 *     R() (== !h) is false and c() (== h) is true.
 *
 * Every precondition is re-checked on the bytecode (writers, callers, helper bodies, and that the static
 * initialisers of the flag classes touch only their own members, so replacing a call - which also drops a
 * class-initialisation trigger - has no observable effect). A failed check stops the chain.
 * Constant reads are then folded: constant branches, unreachable code, dead pushes and dead constant stores.
 */
final class FlowFold implements Opcodes {
    final Hier h;
    final List<String> log = new ArrayList<>();

    FlowFold(Hier h) { this.h = h; }

    /** @return number of flag reads replaced */
    int run() throws AnalyzerException {
        int total = 0;
        String why;
        if ((why = checkIntFlag()) != null) { log.add("stage 1 (GameMidlet.V) NOT folded: " + why); return 0; }
        total += replace("vn/lapro/GameMidlet", new String[][]{{"r", "()I"}, {"j", "()I"}}, new AbstractInsnNode[]{new LdcInsnNode(40), new InsnNode(ICONST_0)},
                new String[]{"<clinit>", "E", "r", "j"}, "stage 1: GameMidlet.r() -> 40, j() -> 0");
        // stages 2+3 guard each other (sp.y writes _9.V only when c() is false, cx.<init> writes _j.h only when
        // _9.V != null), so they are proven together as the inductive invariant I = (_j.h && _9.V == null):
        // assume I, fold, then require that no writer call is reachable any more; otherwise undo everything.
        if ((why = checkNullFlagShape()) != null) { log.add("stages 2+3 NOT folded: " + why); return total; }
        if ((why = checkBoolFlagShape()) != null) { log.add("stages 2+3 NOT folded: " + why); return total; }
        Map<String, ClassNode> backup = snapshot();
        int n = replace("_9", new String[][]{{"J", "()[L_9;"}}, new AbstractInsnNode[]{new InsnNode(ACONST_NULL)},
                new String[]{"<clinit>", "S", "J"}, "stage 2 (assuming I): _9.J() -> null");
        n += replace("_j", new String[][]{{"R", "()Z"}, {"c", "()Z"}}, new AbstractInsnNode[]{new InsnNode(ICONST_0), new InsnNode(ICONST_1)},
                new String[]{"<clinit>", "R", "c", "B"}, "stage 3 (assuming I): _j.R() -> false, _j.c() -> true");
        String s9 = onlyCallerIsClinit("_9", "S", "([L_9;)V"), sj = onlyCallerIsClinit("_j", "B", "(Z)V");
        if (s9 != null || sj != null) {
            restore(backup);
            log.add("stages 2+3 UNDONE: invariant not inductive: " + (s9 != null ? s9 : sj));
            return total;
        }
        log.add("stages 2+3 proven: after folding under I, _9.S and _j.B are reachable only from their own <clinit>");
        return total + n;
    }

    private String onlyCallerIsClinit(String owner, String sname, String sdesc) {
        MethodNode cl = ZkmStrings.clinit(h.app.get(owner));
        int n = 0;
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i instanceof MethodInsnNode && ((MethodInsnNode) i).name.equals(sname) && ((MethodInsnNode) i).desc.equals(sdesc)
                            && owner.equals(h.resolveMethod(((MethodInsnNode) i).owner, sname, sdesc))) {
                        if (m != cl) return owner + "." + sname + " still reachable in " + x.name + "." + m.name;
                        n++;
                    }
        return n == 1 ? null : owner + "." + sname + " called " + n + " times in <clinit>";
    }

    private Map<String, ClassNode> snapshot() {
        Map<String, ClassNode> m = new HashMap<>();
        for (ClassNode c : h.app.values()) {
            for (MethodNode x : c.methods) x.instructions.resetLabels(); // labels keep state from earlier writes
            org.objectweb.asm.ClassWriter w = new org.objectweb.asm.ClassWriter(0);
            c.accept(w);
            ClassNode copy = new ClassNode();
            new org.objectweb.asm.ClassReader(w.toByteArray()).accept(copy, 0);
            m.put(c.name, copy);
        }
        return m;
    }

    private void restore(Map<String, ClassNode> backup) {
        for (ClassNode c : h.app.values()) {
            ClassNode b = backup.get(c.name);
            c.methods.clear(); c.methods.addAll(b.methods);
            c.fields.clear(); c.fields.addAll(b.fields);
        }
    }

    // ------------------------------------------------------------------ preconditions

    private String checkIntFlag() {
        String k = "vn/lapro/GameMidlet";
        ClassNode c = h.app.get(k);
        if (c == null || Hier.field(c, "V", "I") == null) return "GameMidlet.V missing";
        MethodNode e = Hier.method(c, "E", "(I)V"), r = Hier.method(c, "r", "()I"), j = Hier.method(c, "j", "()I");
        if (e == null || r == null || j == null) return "helpers missing";
        if (!ops(e).equals(Arrays.asList(ILOAD, PUTSTATIC, RETURN))) return "E is not a plain setter";
        if (!ops(r).equals(Arrays.asList(GETSTATIC, IRETURN))) return "r is not a plain getter";
        if (!ops(j).equals(Arrays.asList(INVOKESTATIC, ISTORE, ILOAD, IFNE, BIPUSH, IRETURN, ICONST_0, IRETURN))) return "j is not (r()==0 ? K : 0)";
        String w = onlyWriterAndCaller(k, "V", "I", e, "E", "(I)V", ZkmStrings.clinit(c));
        if (w != null) return w;
        // E(40) must be the first thing <clinit> does (after the decryption-skip GOTO)
        List<AbstractInsnNode> head = real(ZkmStrings.clinit(c), 3);
        if (!(head.get(0).getOpcode() == GOTO && intConst(head.get(1)) != null && intConst(head.get(1)) == 40 && isCall(head.get(2), "E")
                && target(((JumpInsnNode) head.get(0)).label) == head.get(1))) return "GameMidlet.<clinit> does not start with E(40)";
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i.getOpcode() == GETSTATIC && ((FieldInsnNode) i).name.equals("V") && ((FieldInsnNode) i).desc.equals("I")
                            && k.equals(h.resolveField(((FieldInsnNode) i).owner, "V", "I")) && m != r) return "V read outside r() in " + x.name + "." + m.name;
        return null;
    }

    private String checkNullFlagShape() {
        ClassNode c = h.app.get("_9");
        if (c == null || Hier.field(c, "V", "[L_9;") == null) return "_9.V missing";
        MethodNode s = Hier.method(c, "S", "([L_9;)V"), g = Hier.method(c, "J", "()[L_9;");
        if (s == null || g == null) return "helpers missing";
        if (!ops(s).equals(Arrays.asList(ALOAD, PUTSTATIC, RETURN)) || !ops(g).equals(Arrays.asList(GETSTATIC, ARETURN))) return "S/J shape";
        MethodNode cl = ZkmStrings.clinit(c);
        String w = onlyWriter("_9", "V", "[L_9;", s);
        if (w != null) return w;
        List<AbstractInsnNode> head = real(cl, 3);
        if (!(head.get(0).getOpcode() == GOTO && head.get(1).getOpcode() == ACONST_NULL && isCall(head.get(2), "S")
                && target(((JumpInsnNode) head.get(0)).label) == head.get(1))) return "_9.<clinit> does not start with S(null)";
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i.getOpcode() == GETSTATIC && ((FieldInsnNode) i).name.equals("V") && ((FieldInsnNode) i).desc.equals("[L_9;")
                            && "_9".equals(h.resolveField(((FieldInsnNode) i).owner, "V", "[L_9;")) && m != g) return "_9.V read outside J()";
        return clinitTouchesOthers("_9");
    }

    private String checkBoolFlagShape() {
        ClassNode j = h.app.get("_j");
        if (j == null || Hier.field(j, "h", "Z") == null) return "_j.h missing";
        MethodNode b = Hier.method(j, "B", "(Z)V"), r = Hier.method(j, "R", "()Z"), c = Hier.method(j, "c", "()Z");
        if (b == null || r == null || c == null) return "helpers missing";
        if (!ops(b).equals(Arrays.asList(ILOAD, PUTSTATIC, RETURN))) return "B is not a plain setter";
        if (!ops(c).equals(Arrays.asList(GETSTATIC, IRETURN))) return "c is not a plain getter";
        if (!ops(r).equals(Arrays.asList(INVOKESTATIC, ISTORE, ILOAD, IFNE, ICONST_1, IRETURN, ICONST_0, IRETURN))) return "R is not !c()";
        MethodNode cl = ZkmStrings.clinit(j);
        String w = onlyWriter("_j", "h", "Z", b);
        if (w != null) return w;
        List<AbstractInsnNode> head = real(cl, 5);
        if (!(isCall(head.get(0), "R") && head.get(1).getOpcode() == IFEQ && head.get(2).getOpcode() == ICONST_1 && isCall(head.get(3), "B")
                && target(((JumpInsnNode) head.get(1)).label) == head.get(4))) return "_j.<clinit> does not start with if (R()) B(true)";
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i.getOpcode() == GETSTATIC && ((FieldInsnNode) i).name.equals("h") && ((FieldInsnNode) i).desc.equals("Z")
                            && "_j".equals(h.resolveField(((FieldInsnNode) i).owner, "h", "Z")) && m != c) return "_j.h read outside c()";
        return clinitTouchesOthers("_j");
    }

    private String onlyWriter(String owner, String fname, String fdesc, MethodNode setter) {
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i.getOpcode() == PUTSTATIC && ((FieldInsnNode) i).name.equals(fname) && ((FieldInsnNode) i).desc.equals(fdesc)
                            && owner.equals(h.resolveField(((FieldInsnNode) i).owner, fname, fdesc)) && m != setter)
                        return fname + " written in " + x.name + "." + m.name;
        return null;
    }

    /** Field written only in setter; setter invoked only inside clinit, exactly once. */
    private String onlyWriterAndCaller(String owner, String fname, String fdesc, MethodNode setter, String sname, String sdesc, MethodNode clinit) {
        int callsInClinit = 0;
        for (ClassNode x : h.app.values())
            for (MethodNode m : x.methods)
                for (AbstractInsnNode i : m.instructions) {
                    if (i.getOpcode() == PUTSTATIC && ((FieldInsnNode) i).name.equals(fname) && ((FieldInsnNode) i).desc.equals(fdesc)
                            && owner.equals(h.resolveField(((FieldInsnNode) i).owner, fname, fdesc)) && m != setter)
                        return fname + " written in " + x.name + "." + m.name;
                    if (i instanceof MethodInsnNode && ((MethodInsnNode) i).name.equals(sname) && ((MethodInsnNode) i).desc.equals(sdesc)
                            && owner.equals(h.resolveMethod(((MethodInsnNode) i).owner, sname, sdesc))) {
                        if (m != clinit) return sname + " called from " + x.name + "." + m.name;
                        callsInClinit++;
                    }
                }
        return callsInClinit == 1 ? null : sname + " called " + callsInClinit + " times in <clinit>";
    }

    /** null if the static initialisers of k and its app superclasses touch only their own members. */
    private String clinitTouchesOthers(String start) {
        for (String k = start; k != null && h.isApp(k); k = h.get(k).superName) {
            MethodNode ci = ZkmStrings.clinit(h.get(k));
            if (ci == null) continue;
            for (AbstractInsnNode i : ci.instructions) {
                String owner = i instanceof FieldInsnNode ? ((FieldInsnNode) i).owner : i instanceof MethodInsnNode ? ((MethodInsnNode) i).owner
                        : i instanceof TypeInsnNode ? ((TypeInsnNode) i).desc : null;
                if (owner != null && !owner.equals(k) && !owner.startsWith("java/lang/String") && !owner.startsWith("[")) return k + ".<clinit> references " + owner;
            }
        }
        return null;
    }

    private boolean isCall(AbstractInsnNode i, String name) { return i.getOpcode() == INVOKESTATIC && ((MethodInsnNode) i).name.equals(name); }

    private static Integer intConst(AbstractInsnNode i) { return ZkmStrings.intConst(i); }

    private static List<Integer> ops(MethodNode m) {
        List<Integer> r = new ArrayList<>();
        for (AbstractInsnNode i : m.instructions) if (i.getOpcode() >= 0) r.add(i.getOpcode());
        return r;
    }

    private static List<AbstractInsnNode> real(MethodNode m, int n) {
        List<AbstractInsnNode> r = new ArrayList<>();
        for (AbstractInsnNode i : m.instructions) if (i.getOpcode() >= 0 && r.size() < n) r.add(i);
        while (r.size() < n) r.add(new InsnNode(NOP));
        return r;
    }

    /** First real instruction at or after a label. */
    private static AbstractInsnNode target(LabelNode l) {
        AbstractInsnNode i = l;
        while (i != null && i.getOpcode() < 0) i = i.getNext();
        return i;
    }

    // ------------------------------------------------------------------ replacement + folding

    private int replace(String owner, String[][] getters, AbstractInsnNode[] values, String[] skipInOwner, String what) throws AnalyzerException {
        int replaced = 0, folded = 0, methods = 0;
        Set<String> skip = new HashSet<>(Arrays.asList(skipInOwner));
        for (ClassNode c : h.app.values())
            for (MethodNode m : c.methods) {
                if (c.name.equals(owner) && skip.contains(m.name)) continue;
                int r = 0;
                for (AbstractInsnNode i : m.instructions.toArray()) {
                    if (i.getOpcode() != INVOKESTATIC) continue;
                    MethodInsnNode mi = (MethodInsnNode) i;
                    for (int g = 0; g < getters.length; g++)
                        if (mi.name.equals(getters[g][0]) && mi.desc.equals(getters[g][1]) && owner.equals(h.resolveMethod(mi.owner, mi.name, mi.desc))) {
                            m.instructions.set(i, values[g].clone(new HashMap<>()));
                            r++;
                        }
                }
                if (r == 0) continue;
                replaced += r;
                methods++;
                folded += fold(c.name, m);
            }
        log.add(what + ": " + replaced + " reads in " + methods + " methods, " + folded + " constant branches folded");
        return replaced;
    }

    static final class CV implements Value {
        final int size; final Integer k; final boolean isNull;
        CV(int size, Integer k, boolean isNull) { this.size = size; this.k = k; this.isNull = isNull; }
        @Override public int getSize() { return size; }
        @Override public boolean equals(Object o) { return o instanceof CV && ((CV) o).size == size && Objects.equals(((CV) o).k, k) && ((CV) o).isNull == isNull; }
        @Override public int hashCode() { return size * 31 + Objects.hashCode(k) + (isNull ? 7 : 0); }
    }

    /** Tracks int constants and the null constant; everything else is "unknown" sized like BasicInterpreter. */
    static final class ConstInterp extends Interpreter<CV> {
        final BasicInterpreter bi = new BasicInterpreter();
        ConstInterp() { super(ASM9); }
        private static CV unknown(BasicValue v) { return v == null ? null : new CV(v.getSize(), null, false); }
        private static BasicValue bv(CV v) { return v == null ? null : v.size == 2 ? BasicValue.LONG_VALUE : BasicValue.INT_VALUE; }
        @Override public CV newValue(Type t) { return t == Type.VOID_TYPE ? null : new CV(t == null ? 1 : t.getSize(), null, false); }
        @Override public CV newOperation(AbstractInsnNode i) throws AnalyzerException {
            if (i.getOpcode() == ACONST_NULL) return new CV(1, null, true);
            Integer k = ZkmStrings.intConst(i);
            return k != null ? new CV(1, k, false) : unknown(bi.newOperation(i));
        }
        @Override public CV copyOperation(AbstractInsnNode i, CV v) { return v; }
        @Override public CV unaryOperation(AbstractInsnNode i, CV v) throws AnalyzerException {
            if (v.k != null) {
                int x = v.k;
                switch (i.getOpcode()) {
                    case IINC: return new CV(1, x + ((IincInsnNode) i).incr, false);
                    case INEG: return new CV(1, -x, false);
                    case I2B: return new CV(1, (int) (byte) x, false);
                    case I2C: return new CV(1, (int) (char) x, false);
                    case I2S: return new CV(1, (int) (short) x, false);
                    default:
                }
            }
            if (i.getOpcode() == IINC) return new CV(1, null, false);
            return unknown(bi.unaryOperation(i, bv(v)));
        }
        @Override public CV binaryOperation(AbstractInsnNode i, CV a, CV b) throws AnalyzerException {
            if (a.k != null && b.k != null) {
                int x = a.k, y = b.k;
                switch (i.getOpcode()) {
                    case IADD: return new CV(1, x + y, false);
                    case ISUB: return new CV(1, x - y, false);
                    case IMUL: return new CV(1, x * y, false);
                    case IAND: return new CV(1, x & y, false);
                    case IOR: return new CV(1, x | y, false);
                    case IXOR: return new CV(1, x ^ y, false);
                    case ISHL: return new CV(1, x << y, false);
                    case ISHR: return new CV(1, x >> y, false);
                    case IUSHR: return new CV(1, x >>> y, false);
                    default:
                }
            }
            return unknown(bi.binaryOperation(i, bv(a), bv(b)));
        }
        @Override public CV ternaryOperation(AbstractInsnNode i, CV a, CV b, CV c) { return null; }
        @Override public CV naryOperation(AbstractInsnNode i, List<? extends CV> vs) throws AnalyzerException {
            List<BasicValue> l = new ArrayList<>();
            for (CV v : vs) l.add(bv(v));
            return unknown(bi.naryOperation(i, l));
        }
        @Override public void returnOperation(AbstractInsnNode i, CV v, CV e) { }
        @Override public CV merge(CV a, CV b) { return a.equals(b) ? a : new CV(Math.max(a.size, b.size), null, false); }
    }

    /** Folds branches on known constants, then removes unreachable code, dead pushes and dead constant stores. */
    static int fold(String owner, MethodNode m) throws AnalyzerException {
        int total = 0;
        for (int round = 0; round < 20; round++) {
            Frame<CV>[] f = new Analyzer<>(new ConstInterp()).analyze(owner, m);
            AbstractInsnNode[] insns = m.instructions.toArray();
            int n = 0;
            for (int i = 0; i < insns.length; i++) {
                if (f[i] == null) continue;
                AbstractInsnNode in = insns[i];
                int op = in.getOpcode(), sp = f[i].getStackSize();
                Boolean taken = null; int pops = 0; LabelNode target = null;
                if (op >= IFEQ && op <= IFLE) {
                    Integer x = f[i].getStack(sp - 1).k;
                    if (x != null) {
                        pops = 1; target = ((JumpInsnNode) in).label;
                        taken = op == IFEQ ? x == 0 : op == IFNE ? x != 0 : op == IFLT ? x < 0 : op == IFGE ? x >= 0 : op == IFGT ? x > 0 : x <= 0;
                    }
                } else if (op >= IF_ICMPEQ && op <= IF_ICMPLE) {
                    Integer x = f[i].getStack(sp - 2).k, y = f[i].getStack(sp - 1).k;
                    if (x != null && y != null) {
                        pops = 2; target = ((JumpInsnNode) in).label;
                        taken = op == IF_ICMPEQ ? x.equals(y) : op == IF_ICMPNE ? !x.equals(y) : op == IF_ICMPLT ? x < y : op == IF_ICMPGE ? x >= y : op == IF_ICMPGT ? x > y : x <= y;
                    }
                } else if ((op == IFNULL || op == IFNONNULL) && f[i].getStack(sp - 1).isNull) {
                    pops = 1; target = ((JumpInsnNode) in).label; taken = op == IFNULL;
                } else if (op == TABLESWITCH || op == LOOKUPSWITCH) {
                    Integer x = f[i].getStack(sp - 1).k;
                    if (x != null) {
                        pops = 1; taken = true;
                        if (op == TABLESWITCH) { TableSwitchInsnNode t = (TableSwitchInsnNode) in; target = x < t.min || x > t.max ? t.dflt : t.labels.get(x - t.min); }
                        else { LookupSwitchInsnNode t = (LookupSwitchInsnNode) in; int ix = t.keys.indexOf(x); target = ix < 0 ? t.dflt : t.labels.get(ix); }
                    }
                }
                if (taken == null) continue;
                InsnList r = new InsnList();
                r.add(new InsnNode(pops == 2 ? POP2 : POP));
                if (taken) r.add(new JumpInsnNode(GOTO, target));
                m.instructions.insert(in, r);
                m.instructions.remove(in);
                n++;
            }
            if (n == 0) break;
            total += n;
            ZkmStrings.removeUnreachable(owner, m);
            removePushPop(owner, m);
        }
        removePushPop(owner, m);
        removeDeadConstStores(owner, m);
        new Analyzer<>(new BasicVerifier()).analyze(owner, m); // throws if folding broke the method
        return total;
    }

    private static boolean purePush(AbstractInsnNode p) {
        int op = p.getOpcode();
        return (op >= ACONST_NULL && op <= SIPUSH) || op == LDC || (op >= ILOAD && op <= ALOAD);
    }

    /** Removes "pure push ... POP/POP2" when the pushed value's only consumer is that POP. */
    static void removePushPop(String owner, MethodNode m) throws AnalyzerException {
        boolean changed = true;
        while (changed) {
            changed = false;
            Frame<SourceValue>[] f = new Analyzer<>(new SourceInterpreter()).analyze(owner, m);
            AbstractInsnNode[] insns = m.instructions.toArray();
            Map<AbstractInsnNode, Integer> uses = new IdentityHashMap<>();
            for (int k = 0; k < insns.length; k++) {
                if (f[k] == null) continue;
                int pops = ZkmNumbers.stackPops(insns[k], f[k]);
                for (int d = 0; d < pops && d < f[k].getStackSize(); d++)
                    for (AbstractInsnNode p : f[k].getStack(f[k].getStackSize() - 1 - d).insns) uses.merge(p, 1, Integer::sum);
            }
            for (int k = 0; k < insns.length && !changed; k++) {
                AbstractInsnNode in = insns[k];
                if (f[k] == null || (in.getOpcode() != POP && in.getOpcode() != POP2)) continue;
                SourceValue top = f[k].getStack(f[k].getStackSize() - 1);
                List<SourceValue> vals = new ArrayList<>();
                vals.add(top);
                if (in.getOpcode() == POP2 && top.getSize() == 1) vals.add(f[k].getStack(f[k].getStackSize() - 2));
                List<AbstractInsnNode> prods = new ArrayList<>();
                boolean ok = true;
                for (SourceValue v : vals) {
                    if (v.insns.size() != 1) { ok = false; break; }
                    AbstractInsnNode p = v.insns.iterator().next();
                    if (!purePush(p) || uses.getOrDefault(p, 0) != 1) { ok = false; break; }
                    prods.add(p);
                }
                if (!ok) continue;
                for (AbstractInsnNode p : prods) m.instructions.remove(p);
                m.instructions.remove(in);
                changed = true;
            }
        }
    }

    /** Removes "int const; ISTORE n" when no load or iinc can observe the store. */
    static void removeDeadConstStores(String owner, MethodNode m) throws AnalyzerException {
        boolean changed = true;
        while (changed) {
            changed = false;
            Frame<SourceValue>[] f = new Analyzer<>(new SourceInterpreter()).analyze(owner, m);
            AbstractInsnNode[] insns = m.instructions.toArray();
            Set<AbstractInsnNode> live = Collections.newSetFromMap(new IdentityHashMap<>());
            for (int k = 0; k < insns.length; k++) {
                if (f[k] == null) continue;
                AbstractInsnNode in = insns[k];
                if (in.getOpcode() >= ILOAD && in.getOpcode() <= ALOAD) live.addAll(f[k].getLocal(((VarInsnNode) in).var).insns);
                if (in.getOpcode() == IINC) live.addAll(f[k].getLocal(((IincInsnNode) in).var).insns);
            }
            Set<LabelNode> targets = ZkmStrings.jumpTargets(m);
            for (AbstractInsnNode in : insns) {
                if (in.getOpcode() != ISTORE || live.contains(in)) continue;
                AbstractInsnNode p = ZkmStrings.prevReal(in);
                if (p == null || ZkmStrings.intConst(p) == null || ZkmStrings.hasTargetBetween(p, in, targets)) continue;
                m.instructions.remove(p);
                m.instructions.remove(in);
                changed = true;
            }
        }
    }
}
