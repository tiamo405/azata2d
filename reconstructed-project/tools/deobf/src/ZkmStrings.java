import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

import java.util.*;

/**
 * Recovers Zelix KlassMaster (ZKM) encrypted string constants.
 *
 * ZKM puts every string literal of a class into a packed, XOR-encrypted blob that is
 * decrypted at the beginning of {@code <clinit>} into either
 *   - a private static final String[] field   (kind ARRAY_FIELD),
 *   - a local String[] used only by {@code <clinit>} (kind ARRAY_LOCAL), or
 *   - a private static final String field     (kind SINGLE_FIELD).
 *
 * The decryption prefix is executed by a small, self-contained bytecode emulator
 * (no class of the application is ever loaded into a JVM). The emulator stops at the
 * first instruction it does not support, which is always inside the "real" static
 * initializer. Afterwards every {@code d[CONST]} read is replaced by {@code ldc "..."},
 * the decryption prefix is skipped and becomes dead code.
 *
 * All-or-nothing per class: if any use of the decrypted table cannot be proven to be a
 * constant-index read, the class is left untouched (strings are still reported).
 */
final class ZkmStrings implements Opcodes {

    enum Kind { NONE, ARRAY_FIELD, ARRAY_LOCAL, SINGLE_FIELD, SINGLE_LOCAL }

    static final class Result {
        String owner;
        Kind kind = Kind.NONE;
        String field;            // ZKM field name (ARRAY_FIELD / SINGLE_FIELD)
        String[] strings;        // decrypted table (or single element)
        String haltReason;
        int steps;
        boolean applied;
        String notApplied;       // reason if decrypted but not inlined
        int inlined;
        int replayed;            // side-effect instructions re-emitted before the real static initializer
    }

    // ------------------------------------------------------------------ emulator

    private static final class Halt extends RuntimeException {
        Halt(String m) { super(m, null, false, false); }
    }

    private static final class Uninit { }

    private final Map<String, ClassNode> classes;
    private final Map<String, Object> statics = new HashMap<>();

    // top-level trace
    private final List<AbstractInsnNode> trace = new ArrayList<>();
    private final List<Boolean> firstVisit = new ArrayList<>();
    private final Set<AbstractInsnNode> visited = Collections.newSetFromMap(new IdentityHashMap<>());
    private int lastEvent = -1;
    private Object[] zkmArray;
    private AbstractInsnNode zkmArrayInsn;
    private String zkmField;
    private Kind kind = Kind.NONE;
    private String singleValue;
    private AbstractInsnNode singleStore;   // SINGLE_LOCAL: the astore of the decrypted string
    private final Set<Object> decrypted = Collections.newSetFromMap(new IdentityHashMap<>());
    private ClassNode top;
    private int steps;
    private final Map<Integer, Integer> stackDepthAtStep = new HashMap<>();
    int firstEvent = -1;
    final List<Integer> foreignWrites = new ArrayList<>();   // top-level steps with side effects that are not decryption events

    final Map<Integer, Object[]> effectValues = new HashMap<>();   // step -> call args / stored value

    private void event() { lastEvent = trace.size() - 1; if (firstEvent < 0) firstEvent = lastEvent; }

    /** Last side-effect step before decryption starts (-1: decryption starts the method); null if effects interleave. */
    Integer cutBeforeDecryption() {
        int cut = -1;
        for (int w : foreignWrites) {
            if (w > firstEvent && w < lastEvent) return null;
            if (w < firstEvent) cut = Math.max(cut, w);
        }
        return cut;
    }

    private static final int MAX_STEPS = 20_000_000;

    ZkmStrings(Map<String, ClassNode> classes) { this.classes = classes; }

    // ---- numbers mode (ZKM int/long constant encryption), driven by ZkmNumbers
    boolean numbersMode;
    boolean localLongTable;            // numbers mode without accessors: first long[] allocated is the table
    long[] longTable;
    AbstractInsnNode longTableInsn;
    Set<String> eventFields = new HashSet<>();     // putstatic to these (top class) counts as a decryption event
    Map<String, Object> statics() { return statics; }
    List<AbstractInsnNode> trace() { return trace; }
    List<Boolean> firstVisit() { return firstVisit; }
    int lastEvent() { return lastEvent; }
    int stackDepthAt(int step) { return stackDepthAtStep.getOrDefault(step, -1); }
    String runTop(ClassNode cn, MethodNode m) {
        top = cn;
        try { exec(cn, m, new Object[Math.max(m.maxLocals, 1)], 0); return "returned"; }
        catch (Halt h) { return h.getMessage(); }
    }
    /** Calls a static method of cn with the given args using the current statics; null if not emulatable. */
    Object call(ClassNode cn, MethodNode m, Object... args) {
        Object[] l = new Object[Math.max(m.maxLocals, 4)];
        Type[] at = Type.getArgumentTypes(m.desc);
        int s = 0;
        for (int i = 0; i < at.length; i++) { l[s] = args[i]; s += at[i].getSize(); }
        ClassNode saved = top;
        top = cn;
        try { return exec(cn, m, l, 1); } catch (Halt h) { return null; } finally { top = saved; }
    }

    static boolean looksLikeZkm(MethodNode clinit) {
        boolean tca = false, sw = false;
        for (AbstractInsnNode i : clinit.instructions) {
            if (i instanceof MethodInsnNode && ((MethodInsnNode) i).name.equals("toCharArray")
                    && ((MethodInsnNode) i).owner.equals("java/lang/String")) tca = true;
            if ((i instanceof TableSwitchInsnNode || i instanceof LookupSwitchInsnNode)
                    && i.getPrevious() != null && i.getPrevious().getOpcode() == IREM) sw = true;
        }
        return tca && sw;
    }

    static MethodNode clinit(ClassNode cn) {
        for (MethodNode m : cn.methods) if (m.name.equals("<clinit>")) return m;
        return null;
    }

    /** Emulates and (if provably safe) rewrites the class. */
    Result process(ClassNode cn) {
        Result r = new Result();
        r.owner = cn.name;
        MethodNode cl = clinit(cn);
        if (cl == null || !looksLikeZkm(cl)) return r;
        top = cn;
        try {
            exec(cn, cl, new Object[cl.maxLocals], 0);
            r.haltReason = "returned";
        } catch (Halt h) {
            r.haltReason = h.getMessage();
        }
        r.steps = steps;
        r.kind = kind;
        r.field = zkmField;
        if (kind == Kind.ARRAY_FIELD || kind == Kind.ARRAY_LOCAL) {
            r.strings = new String[zkmArray.length];
            for (int i = 0; i < zkmArray.length; i++) r.strings[i] = (String) zkmArray[i];
            for (String s : r.strings) if (s == null) { r.notApplied = "table has null entries"; return r; }
        } else if (kind == Kind.SINGLE_FIELD || kind == Kind.SINGLE_LOCAL) {
            r.strings = new String[]{singleValue};
        } else {
            r.notApplied = "no decryption output recognised";
            return r;
        }
        // real start: first never-visited, non-GOTO instruction after the last event
        AbstractInsnNode realStart = null;
        for (int s = lastEvent + 1; s < trace.size(); s++) {
            if (firstVisit.get(s) && trace.get(s).getOpcode() != GOTO) {
                if (stackDepthAtStep.getOrDefault(s, -1) != 0) { r.notApplied = "stack not empty at real start"; return r; }
                realStart = trace.get(s);
                break;
            }
        }
        if (realStart == null) { r.notApplied = "real start not found"; return r; }
        // real code may run before the decryption (e.g. a flow-obfuscation flag set-up): never skip it
        Integer cut = cutBeforeDecryption();
        if (cut == null) { r.notApplied = "side effects interleaved with decryption"; return r; }
        if (cut >= 0 && stackDepthAtStep.getOrDefault(cut + 1, -1) != 0) { r.notApplied = "stack not empty where decryption starts"; return r; }
        AbstractInsnNode decStart = cut >= 0 ? trace.get(cut + 1) : null;
        try {
            List<String> problems = new ArrayList<>();
            ClassNode backup = copy(cn);
            int n = rewrite(cn, cl, decStart, realStart, null, problems);
            if (!problems.isEmpty()) {
                // side effects inside the decryption code: skip all of it and replay the effects before the real code
                restore(cn, backup);
                InsnList replay = replayEffects();
                if (replay == null) { r.notApplied = String.join("; ", problems) + "; effects not replayable"; return r; }
                int replaySize = replay.size(); // insert() below empties the list
                cl = clinit(cn);
                realStart = sameInsn(backup, cl, realStart);
                List<String> p2 = new ArrayList<>();
                ClassNode backup2 = copy(cn);
                n = rewrite(cn, cl, null, realStart, replay, p2);
                if (!p2.isEmpty()) {
                    restore(cn, backup2);
                    r.notApplied = String.join("; ", problems) + " | replay: " + String.join("; ", p2);
                    return r;
                }
                r.replayed = replaySize;
            }
            r.applied = true;
            r.inlined = n;
        } catch (AnalyzerException e) {
            r.notApplied = "analyzer: " + e.getMessage();
        }
        return r;
    }


    /** Executes one method; returns its return value (or null). Top-level when depth==0. */
    private Object exec(ClassNode owner, MethodNode m, Object[] locals, int depth) {
        if (depth > 4) throw new Halt("call depth");
        ArrayList<Object> st = new ArrayList<>();
        AbstractInsnNode pc = first(m.instructions.getFirst());
        while (true) {
            if (pc == null) throw new Halt("fell off method");
            if (++steps > MAX_STEPS) throw new Halt("step limit");
            int op = pc.getOpcode();
            if (depth == 0) {
                trace.add(pc);
                firstVisit.add(visited.add(pc));
                stackDepthAtStep.put(trace.size() - 1, st.size());
            }
            AbstractInsnNode next = pc.getNext();
            switch (op) {
                case NOP: break;
                case LALOAD: { int idx = ipop(st); Object arr = pop(st); if (!(arr instanceof long[])) throw new Halt("laload"); st.add(((long[]) arr)[idx]); break; }
                case LASTORE: {
                    long v = lpop(st); int idx = ipop(st); Object arr = pop(st);
                    if (!(arr instanceof long[])) throw new Halt("lastore");
                    ((long[]) arr)[idx] = v;
                    if (depth == 0 && arr == longTable) event();
                    break;
                }
                case LNEG: st.add(-lpop(st)); break;
                case ACONST_NULL: st.add(null); break;
                case ICONST_M1: case ICONST_0: case ICONST_1: case ICONST_2: case ICONST_3: case ICONST_4: case ICONST_5:
                    st.add(op - ICONST_0); break;
                case LCONST_0: case LCONST_1: st.add((long) (op - LCONST_0)); break;
                case BIPUSH: case SIPUSH: st.add(((IntInsnNode) pc).operand); break;
                case LDC: {
                    Object c = ((LdcInsnNode) pc).cst;
                    if (c instanceof Integer || c instanceof Long || c instanceof String) st.add(c);
                    else throw new Halt("ldc " + c.getClass().getSimpleName());
                    break;
                }
                case ILOAD: case LLOAD: case ALOAD: {
                    Object v = locals[((VarInsnNode) pc).var];
                    if (v == null && op != ALOAD) throw new Halt("uninit local");
                    st.add(v); break;
                }
                case ISTORE: case LSTORE: case ASTORE: {
                    Object v = pop(st);
                    locals[((VarInsnNode) pc).var] = v;
                    if (depth == 0 && op == ASTORE && zkmArray == null && decrypted.contains(v)) {
                        if (kind == Kind.SINGLE_FIELD) throw new Halt("decrypted string stored to field and local");
                        if (kind == Kind.SINGLE_LOCAL && singleStore != pc) throw new Halt("second decrypted local");
                        kind = Kind.SINGLE_LOCAL; singleValue = (String) v; singleStore = pc; event();
                    }
                    break;
                }
                case IINC: { IincInsnNode ii = (IincInsnNode) pc; locals[ii.var] = (Integer) locals[ii.var] + ii.incr; break; }
                case IALOAD: case BALOAD: case CALOAD: case SALOAD: case AALOAD: {
                    int idx = (Integer) pop(st); Object arr = pop(st);
                    if (arr == null) throw new Halt("npe");
                    if (arr instanceof char[]) st.add((int) ((char[]) arr)[idx]);
                    else if (arr instanceof int[]) st.add(((int[]) arr)[idx]);
                    else if (arr instanceof byte[]) st.add((int) ((byte[]) arr)[idx]);
                    else if (arr instanceof Object[]) st.add(((Object[]) arr)[idx]);
                    else throw new Halt("xaload");
                    break;
                }
                case IASTORE: case BASTORE: case CASTORE: case AASTORE: {
                    Object v = pop(st); int idx = (Integer) pop(st); Object arr = pop(st);
                    if (arr instanceof char[]) ((char[]) arr)[idx] = (char) (int) (Integer) v;
                    else if (arr instanceof int[]) ((int[]) arr)[idx] = (Integer) v;
                    else if (arr instanceof byte[]) ((byte[]) arr)[idx] = (byte) (int) (Integer) v;
                    else if (arr instanceof Object[]) {
                        ((Object[]) arr)[idx] = v;
                        if (depth == 0 && arr == zkmArray) event();
                    } else throw new Halt("xastore");
                    break;
                }
                case POP: pop(st); break;
                case POP2: { Object a = pop(st); if (!wide(a)) pop(st); break; }
                case DUP: { Object a = peek(st, 0); st.add(a); break; }
                case DUP_X1: { Object a = pop(st), b = pop(st); st.add(a); st.add(b); st.add(a); break; }
                case DUP_X2: {
                    Object a = pop(st), b = pop(st);
                    if (wide(b)) { st.add(a); st.add(b); st.add(a); }
                    else { Object c = pop(st); st.add(a); st.add(c); st.add(b); st.add(a); }
                    break;
                }
                case DUP2: {
                    Object a = peek(st, 0);
                    if (wide(a)) st.add(a);
                    else { Object b = peek(st, 1); st.add(b); st.add(a); }
                    break;
                }
                case DUP2_X1: {
                    Object a = pop(st);
                    if (wide(a)) { Object b = pop(st); st.add(a); st.add(b); st.add(a); }
                    else { Object b = pop(st), c = pop(st); st.add(b); st.add(a); st.add(c); st.add(b); st.add(a); }
                    break;
                }
                case DUP2_X2: throw new Halt("dup2_x2");
                case SWAP: { Object a = pop(st), b = pop(st); st.add(a); st.add(b); break; }
                case IADD: { int b = ipop(st), a = ipop(st); st.add(a + b); break; }
                case ISUB: { int b = ipop(st), a = ipop(st); st.add(a - b); break; }
                case IMUL: { int b = ipop(st), a = ipop(st); st.add(a * b); break; }
                case IDIV: { int b = ipop(st), a = ipop(st); if (b == 0) throw new Halt("div0"); st.add(a / b); break; }
                case IREM: { int b = ipop(st), a = ipop(st); if (b == 0) throw new Halt("div0"); st.add(a % b); break; }
                case INEG: st.add(-ipop(st)); break;
                case ISHL: { int b = ipop(st), a = ipop(st); st.add(a << b); break; }
                case ISHR: { int b = ipop(st), a = ipop(st); st.add(a >> b); break; }
                case IUSHR: { int b = ipop(st), a = ipop(st); st.add(a >>> b); break; }
                case IAND: { int b = ipop(st), a = ipop(st); st.add(a & b); break; }
                case IOR: { int b = ipop(st), a = ipop(st); st.add(a | b); break; }
                case IXOR: { int b = ipop(st), a = ipop(st); st.add(a ^ b); break; }
                case LXOR: { long b = lpop(st), a = lpop(st); st.add(a ^ b); break; }
                case LAND: { long b = lpop(st), a = lpop(st); st.add(a & b); break; }
                case LOR: { long b = lpop(st), a = lpop(st); st.add(a | b); break; }
                case LADD: { long b = lpop(st), a = lpop(st); st.add(a + b); break; }
                case LSUB: { long b = lpop(st), a = lpop(st); st.add(a - b); break; }
                case LMUL: { long b = lpop(st), a = lpop(st); st.add(a * b); break; }
                case LSHL: { int b = ipop(st); long a = lpop(st); st.add(a << b); break; }
                case LSHR: { int b = ipop(st); long a = lpop(st); st.add(a >> b); break; }
                case LUSHR: { int b = ipop(st); long a = lpop(st); st.add(a >>> b); break; }
                case LCMP: { long b = lpop(st), a = lpop(st); st.add(Long.compare(a, b)); break; }
                case I2L: st.add((long) ipop(st)); break;
                case L2I: st.add((int) lpop(st)); break;
                case I2B: st.add((int) (byte) ipop(st)); break;
                case I2C: st.add((int) (char) ipop(st)); break;
                case I2S: st.add((int) (short) ipop(st)); break;
                case IFEQ: case IFNE: case IFLT: case IFGE: case IFGT: case IFLE: {
                    int v = ipop(st);
                    boolean t = op == IFEQ ? v == 0 : op == IFNE ? v != 0 : op == IFLT ? v < 0 : op == IFGE ? v >= 0 : op == IFGT ? v > 0 : v <= 0;
                    if (t) next = ((JumpInsnNode) pc).label;
                    break;
                }
                case IF_ICMPEQ: case IF_ICMPNE: case IF_ICMPLT: case IF_ICMPGE: case IF_ICMPGT: case IF_ICMPLE: {
                    int b = ipop(st), a = ipop(st);
                    boolean t = op == IF_ICMPEQ ? a == b : op == IF_ICMPNE ? a != b : op == IF_ICMPLT ? a < b : op == IF_ICMPGE ? a >= b : op == IF_ICMPGT ? a > b : a <= b;
                    if (t) next = ((JumpInsnNode) pc).label;
                    break;
                }
                case IF_ACMPEQ: case IF_ACMPNE: {
                    Object b = pop(st), a = pop(st);
                    if ((a == b) == (op == IF_ACMPEQ)) next = ((JumpInsnNode) pc).label;
                    break;
                }
                case IFNULL: case IFNONNULL: {
                    Object a = pop(st);
                    if ((a == null) == (op == IFNULL)) next = ((JumpInsnNode) pc).label;
                    break;
                }
                case GOTO: next = ((JumpInsnNode) pc).label; break;
                case TABLESWITCH: {
                    TableSwitchInsnNode ts = (TableSwitchInsnNode) pc; int k = ipop(st);
                    next = (k < ts.min || k > ts.max) ? ts.dflt : ts.labels.get(k - ts.min);
                    break;
                }
                case LOOKUPSWITCH: {
                    LookupSwitchInsnNode ls = (LookupSwitchInsnNode) pc; int k = ipop(st);
                    int i = ls.keys.indexOf(k);
                    next = i < 0 ? ls.dflt : ls.labels.get(i);
                    break;
                }
                case ARRAYLENGTH: {
                    Object arr = pop(st);
                    if (arr instanceof char[]) st.add(((char[]) arr).length);
                    else if (arr instanceof Object[]) st.add(((Object[]) arr).length);
                    else if (arr instanceof int[]) st.add(((int[]) arr).length);
                    else if (arr instanceof byte[]) st.add(((byte[]) arr).length);
                    else if (arr instanceof long[]) st.add(((long[]) arr).length);
                    else throw new Halt("arraylength");
                    break;
                }
                case NEWARRAY: {
                    int n = ipop(st), t = ((IntInsnNode) pc).operand;
                    if (t == T_CHAR) st.add(new char[n]);
                    else if (t == T_INT) st.add(new int[n]);
                    else if (t == T_BYTE) st.add(new byte[n]);
                    else if (t == T_LONG) {
                        long[] a = new long[n];
                        st.add(a);
                        if (depth == 0 && localLongTable && longTable == null) { longTable = a; longTableInsn = pc; }
                    }
                    else throw new Halt("newarray " + t);
                    break;
                }
                case ANEWARRAY: {
                    TypeInsnNode t = (TypeInsnNode) pc;
                    int n = ipop(st);
                    if (!t.desc.equals("java/lang/String")) {
                        if (!numbersMode || !(t.desc.equals("java/lang/Integer") || t.desc.equals("java/lang/Long"))) throw new Halt("anewarray " + t.desc);
                        st.add(new Object[n]);
                        break;
                    }
                    String[] arr = new String[n];
                    st.add(arr);
                    if (depth == 0 && !numbersMode && zkmArray == null && trace.size() <= 3) { zkmArray = arr; zkmArrayInsn = pc; kind = Kind.ARRAY_LOCAL; }
                    break;
                }
                case NEW: {
                    String nd = ((TypeInsnNode) pc).desc;
                    if (!(nd.equals("java/lang/String") || (numbersMode && (nd.equals("java/lang/Integer") || nd.equals("java/lang/Long"))))) throw new Halt("new " + nd);
                    st.add(new Uninit());
                    break;
                }
                case INVOKESPECIAL: {
                    MethodInsnNode mi = (MethodInsnNode) pc;
                    if (mi.owner.equals("java/lang/String") && mi.name.equals("<init>") && mi.desc.equals("([C)V")) {
                        char[] chars = (char[]) pop(st); Object u = pop(st);
                        String s = new String(chars);
                        decrypted.add(s);
                        for (int i = 0; i < st.size(); i++) if (st.get(i) == u) st.set(i, s);
                        for (int i = 0; i < locals.length; i++) if (locals[i] == u) locals[i] = s;
                    } else if (numbersMode && mi.name.equals("<init>") && ((mi.owner.equals("java/lang/Integer") && mi.desc.equals("(I)V"))
                            || (mi.owner.equals("java/lang/Long") && mi.desc.equals("(J)V")))) {
                        Object v = pop(st); Object u = pop(st);
                        Object boxed = mi.owner.equals("java/lang/Integer") ? (Object) Integer.valueOf((Integer) v) : (Object) Long.valueOf((Long) v);
                        for (int i = 0; i < st.size(); i++) if (st.get(i) == u) st.set(i, boxed);
                        for (int i = 0; i < locals.length; i++) if (locals[i] == u) locals[i] = boxed;
                    } else throw new Halt("invokespecial " + mi.owner + "." + mi.name);
                    break;
                }
                case INVOKEVIRTUAL: {
                    MethodInsnNode mi = (MethodInsnNode) pc;
                    if (numbersMode && mi.owner.equals("java/lang/Integer") && mi.name.equals("intValue")) { Object o = pop(st); if (!(o instanceof Integer)) throw new Halt("intValue"); st.add(o); break; }
                    if (numbersMode && mi.owner.equals("java/lang/Long") && mi.name.equals("longValue")) { Object o = pop(st); if (!(o instanceof Long)) throw new Halt("longValue"); st.add(o); break; }
                    if (!mi.owner.equals("java/lang/String")) throw new Halt("invokevirtual " + mi.owner + "." + mi.name);
                    String key = mi.name + mi.desc;
                    switch (key) {
                        case "length()I": st.add(str(pop(st)).length()); break;
                        case "charAt(I)C": { int i = ipop(st); st.add((int) str(pop(st)).charAt(i)); break; }
                        case "substring(II)Ljava/lang/String;": { int e = ipop(st), b = ipop(st); st.add(str(pop(st)).substring(b, e)); break; }
                        case "substring(I)Ljava/lang/String;": { int b = ipop(st); st.add(str(pop(st)).substring(b)); break; }
                        case "toCharArray()[C": st.add(str(pop(st)).toCharArray()); break;
                        case "intern()Ljava/lang/String;": {
                            String s = str(pop(st)); boolean d = decrypted.contains(s);
                            String i = s.intern(); if (d) decrypted.add(i); st.add(i); break;
                        }
                        case "getBytes(Ljava/lang/String;)[B": {
                            String enc = str(pop(st)); String s0 = str(pop(st));
                            if (!enc.equals("ISO-8859-1")) throw new Halt("getBytes " + enc);
                            for (char ch : s0.toCharArray()) if (ch > 0xff) throw new Halt("non-latin1 char");
                            st.add(s0.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1));
                            break;
                        }
                        default: throw new Halt("String." + key);
                    }
                    break;
                }
                case INVOKESTATIC: {
                    MethodInsnNode mi = (MethodInsnNode) pc;
                    ClassNode oc = classes.get(mi.owner);
                    MethodNode target = null;
                    if (oc != null) for (MethodNode x : oc.methods) if (x.name.equals(mi.name) && x.desc.equals(mi.desc) && (x.access & ACC_STATIC) != 0) target = x;
                    if (target == null || target.instructions.size() == 0) throw new Halt("invokestatic " + mi.owner + "." + mi.name);
                    Type[] args = Type.getArgumentTypes(mi.desc);
                    Object[] l = new Object[Math.max(target.maxLocals, 8)];
                    int slots = 0; for (Type a : args) slots += a.getSize();
                    Object[] vals = new Object[args.length];
                    for (int i = args.length - 1; i >= 0; i--) vals[i] = pop(st);
                    int s = 0; for (int i = 0; i < args.length; i++) { l[s] = vals[i]; s += args[i].getSize(); }
                    if (depth == 0) { foreignWrites.add(trace.size() - 1); effectValues.put(trace.size() - 1, vals.clone()); } // a call may have side effects
                    Object rv = exec(oc, target, l, depth + 1);
                    if (Type.getReturnType(mi.desc).getSort() != Type.VOID) st.add(rv);
                    break;
                }
                case GETSTATIC: {
                    FieldInsnNode f = (FieldInsnNode) pc;
                    String k = f.owner + "." + f.name + ":" + f.desc;
                    if (!statics.containsKey(k)) {
                        // before/while C.<clinit> runs, C's own statics hold their default (or ConstantValue)
                        FieldNode fd = f.owner.equals(top.name) ? findField(top, f.name, f.desc) : null;
                        if (fd == null) throw new Halt("getstatic " + k);
                        statics.put(k, fd.value != null ? fd.value : defaultValue(f.desc));
                    }
                    st.add(statics.get(k));
                    break;
                }
                case PUTSTATIC: {
                    FieldInsnNode f = (FieldInsnNode) pc;
                    if (!classes.containsKey(f.owner)) throw new Halt("putstatic " + f.owner);
                    Object v = pop(st);
                    statics.put(f.owner + "." + f.name + ":" + f.desc, v);
                    if (numbersMode && depth == 0) {
                        if (f.owner.equals(top.name) && eventFields.contains(f.name + ":" + f.desc)) event();
                        else foreignWrites.add(trace.size() - 1);
                    } else if (depth == 0) {
                        if (f.owner.equals(top.name) && zkmArray != null && v == zkmArray && f.desc.equals("[Ljava/lang/String;")) {
                            zkmField = f.name; kind = Kind.ARRAY_FIELD; event();
                        } else if (f.owner.equals(top.name) && zkmArray == null && f.desc.equals("Ljava/lang/String;") && decrypted.contains(v)) {
                            if (kind == Kind.SINGLE_FIELD || kind == Kind.SINGLE_LOCAL) throw new Halt("second single string");
                            zkmField = f.name; kind = Kind.SINGLE_FIELD; singleValue = (String) v; event();
                        } else { foreignWrites.add(trace.size() - 1); effectValues.put(trace.size() - 1, new Object[]{v}); }
                    }
                    break;
                }
                case IRETURN: case LRETURN: case ARETURN: if (depth == 0) throw new Halt("return"); return pop(st);
                case RETURN: if (depth == 0) throw new Halt("return"); return null;
                default: throw new Halt("opcode " + op);
            }
            pc = first(next);
        }
    }

    private static FieldNode findField(ClassNode c, String name, String desc) {
        for (FieldNode f : c.fields) if (f.name.equals(name) && f.desc.equals(desc)) return f;
        return null;
    }

    private static Object defaultValue(String desc) {
        switch (desc.charAt(0)) {
            case 'J': return 0L;
            case 'F': case 'D': throw new Halt("float static");
            case 'L': case '[': return null;
            default: return 0;
        }
    }

    private static AbstractInsnNode first(AbstractInsnNode n) {
        while (n != null && n.getOpcode() < 0) n = n.getNext();
        return n;
    }

    private static boolean wide(Object o) { return o instanceof Long || o instanceof Double; }
    private static Object pop(ArrayList<Object> s) { if (s.isEmpty()) throw new Halt("stack underflow"); return s.remove(s.size() - 1); }
    private static Object peek(ArrayList<Object> s, int d) { return s.get(s.size() - 1 - d); }
    private static int ipop(ArrayList<Object> s) { Object o = pop(s); if (!(o instanceof Integer)) throw new Halt("expected int"); return (Integer) o; }
    private static long lpop(ArrayList<Object> s) { Object o = pop(s); if (!(o instanceof Long)) throw new Halt("expected long"); return (Long) o; }
    private static String str(Object o) { if (!(o instanceof String)) throw new Halt("expected String"); return (String) o; }

    // ------------------------------------------------------------------ rewriting

    /** Top-level side effects seen before the last decryption event, as constant-argument instructions. */
    private InsnList replayEffects() {
        InsnList out = new InsnList();
        for (int w : foreignWrites) {
            if (w > lastEvent) continue;
            AbstractInsnNode in = trace.get(w);
            Object[] vals = effectValues.get(w);
            if (vals == null) return null;
            for (Object v : vals) {
                if (v == null) out.add(new InsnNode(ACONST_NULL));
                else if (v instanceof Integer || v instanceof Long || v instanceof String) out.add(new LdcInsnNode(v));
                else return null;
            }
            out.add(in.clone(new HashMap<>()));
            if (in.getOpcode() == INVOKESTATIC) {
                int sz = Type.getReturnType(((MethodInsnNode) in).desc).getSize();
                if (sz == 1) out.add(new InsnNode(POP)); else if (sz == 2) out.add(new InsnNode(POP2));
            }
        }
        return out;
    }

    /** After restore(), instruction objects are new: map an instruction of the old <clinit> by position. */
    private AbstractInsnNode sameInsn(ClassNode backupBeforeRestore, MethodNode newCl, AbstractInsnNode old) {
        int idx = oldClinitIndex.getOrDefault(old, -1);
        return idx < 0 ? null : newCl.instructions.get(idx);
    }

    private final Map<AbstractInsnNode, Integer> oldClinitIndex = new IdentityHashMap<>();

    private int rewrite(ClassNode cn, MethodNode cl, AbstractInsnNode decStart, AbstractInsnNode realStart, InsnList replay, List<String> problems) throws AnalyzerException {
        if (oldClinitIndex.isEmpty()) for (int i = 0; i < cl.instructions.size(); i++) oldClinitIndex.put(cl.instructions.get(i), i);
        String[] table = zkmArray == null ? null : Arrays.copyOf(zkmArray, zkmArray.length, String[].class);
        int count = 0;
        // label first: the instruction at realStart itself may be removed by the inlining below
        LabelNode start = new LabelNode();
        cl.instructions.insertBefore(realStart, start);
        LabelNode dstart = null;
        if (decStart != null) { dstart = new LabelNode(); cl.instructions.insertBefore(decStart, dstart); }
        for (MethodNode m : cn.methods) {
            if (m.instructions.size() == 0) continue;
            boolean isCl = m == cl;
            if (!isCl && (kind == Kind.ARRAY_LOCAL || kind == Kind.SINGLE_LOCAL)) continue;
            count += inlineIn(cn, m, isCl, table, problems);
        }
        // skip the decryption code in <clinit> (every path into its first instruction jumps over it)
        if (dstart != null) cl.instructions.insert(dstart, new JumpInsnNode(GOTO, start));
        else cl.instructions.insert(new JumpInsnNode(GOTO, start));
        if (replay != null) cl.instructions.insert(start, replay);
        removeUnreachable(cn.name, cl);
        // nothing may reference the ZKM field / table any more
        if (zkmField != null) {
            for (MethodNode m : cn.methods)
                for (AbstractInsnNode i : m.instructions)
                    if (i instanceof FieldInsnNode && ((FieldInsnNode) i).owner.equals(cn.name) && ((FieldInsnNode) i).name.equals(zkmField)
                            && (((FieldInsnNode) i).desc.equals("[Ljava/lang/String;") || ((FieldInsnNode) i).desc.equals("Ljava/lang/String;")))
                        problems.add("field " + zkmField + " still referenced in " + m.name + m.desc);
            if (problems.isEmpty()) cn.fields.removeIf(f -> f.name.equals(zkmField) && (f.desc.equals("[Ljava/lang/String;") || f.desc.equals("Ljava/lang/String;")));
        }
        for (AbstractInsnNode i : cl.instructions) {
            if (zkmArrayInsn != null && i == zkmArrayInsn) problems.add("decryption table allocation still reachable");
            if (singleStore != null && i == singleStore) problems.add("decrypted-string store still reachable");
        }
        // the rewritten <clinit> must still be verifiable (no read of a local the prefix used to set)
        try {
            new Analyzer<>(new BasicVerifier()).analyze(cn.name, cl);
        } catch (AnalyzerException e) {
            problems.add("verify <clinit>: " + e.getMessage());
        }
        return count;
    }

    /** Replace table[CONST] (and single field reads) with LDC. */
    private int inlineIn(ClassNode cn, MethodNode m, boolean isCl, String[] table, List<String> problems) throws AnalyzerException {
        int n = 0;
        if (kind == Kind.SINGLE_LOCAL) {
            Frame<SourceValue>[] fr = new Analyzer<>(new SourceInterpreter()).analyze(cn.name, m);
            AbstractInsnNode[] all = m.instructions.toArray();
            List<AbstractInsnNode> loads = new ArrayList<>();
            for (int i = 0; i < all.length; i++) {
                if (all[i].getOpcode() != ALOAD || fr[i] == null) continue;
                Set<AbstractInsnNode> src = fr[i].getLocal(((VarInsnNode) all[i]).var).insns;
                if (src.contains(singleStore)) {
                    if (src.size() != 1) { problems.add("decrypted local merged with other values"); return 0; }
                    loads.add(all[i]);
                }
            }
            for (AbstractInsnNode l : loads) { m.instructions.set(l, new LdcInsnNode(singleValue)); n++; }
            return n;
        }
        if (kind == Kind.SINGLE_FIELD) {
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (i.getOpcode() == GETSTATIC && isZkmField((FieldInsnNode) i, cn)) {
                    m.instructions.set(i, new LdcInsnNode(singleValue)); n++;
                }
            }
            return n;
        }
        Analyzer<SourceValue> an = new Analyzer<>(new SourceInterpreter());
        Frame<SourceValue>[] frames = an.analyze(cn.name, m);
        AbstractInsnNode[] insns = m.instructions.toArray();
        Map<AbstractInsnNode, Integer> index = new IdentityHashMap<>();
        for (int i = 0; i < insns.length; i++) index.put(insns[i], i);
        Set<LabelNode> targets = jumpTargets(m);
        List<AbstractInsnNode[]> repl = new ArrayList<>();
        List<String> repStr = new ArrayList<>();
        for (int i = 0; i < insns.length; i++) {
            AbstractInsnNode in = insns[i];
            if (in.getOpcode() != AALOAD || frames[i] == null) continue;
            Frame<SourceValue> f = frames[i];
            SourceValue arr = f.getStack(f.getStackSize() - 2), idx = f.getStack(f.getStackSize() - 1);
            Boolean z = isTable(arr, frames, index, cn, new HashSet<>());
            if (z == Boolean.FALSE) continue;
            if (z == null) { problems.add("mixed table source in " + m.name + m.desc); continue; }
            Integer k = idx.insns.size() == 1 ? intConst(idx.insns.iterator().next()) : null;
            if (k == null) { problems.add("non-constant table index in " + m.name + m.desc); continue; }
            if (k < 0 || k >= table.length) { problems.add("index out of range in " + m.name); continue; }
            AbstractInsnNode pIdx = prevReal(in), pArr = pIdx == null ? null : prevReal(pIdx);
            if (pIdx == null || pArr == null || !idx.insns.contains(pIdx) || !arr.insns.contains(pArr)
                    || !(pArr.getOpcode() == GETSTATIC || pArr.getOpcode() == ALOAD)
                    || hasTargetBetween(pArr, in, targets)) {
                problems.add("non-adjacent table read in " + m.name + m.desc);
                continue;
            }
            repl.add(new AbstractInsnNode[]{pArr, pIdx, in});
            repStr.add(table[k]);
        }
        if (!problems.isEmpty()) return 0;
        for (int i = 0; i < repl.size(); i++) {
            AbstractInsnNode[] r = repl.get(i);
            m.instructions.set(r[2], new LdcInsnNode(repStr.get(i)));
            m.instructions.remove(r[0]);
            m.instructions.remove(r[1]);
            n++;
        }
        // drop now-dead "astore n" of the table (the table load is a GETSTATIC or ALOAD of a table local)
        removeDeadTableStores(cn, m);
        return n;
    }

    private void removeDeadTableStores(ClassNode cn, MethodNode m) throws AnalyzerException {
        boolean changed = true;
        while (changed) {
            changed = false;
            Analyzer<SourceValue> an = new Analyzer<>(new SourceInterpreter());
            Frame<SourceValue>[] frames = an.analyze(cn.name, m);
            AbstractInsnNode[] insns = m.instructions.toArray();
            Set<AbstractInsnNode> liveStores = Collections.newSetFromMap(new IdentityHashMap<>());
            for (int i = 0; i < insns.length; i++) {
                AbstractInsnNode in = insns[i];
                if (frames[i] == null) continue;
                if (in.getOpcode() >= ILOAD && in.getOpcode() <= ALOAD) {
                    liveStores.addAll(frames[i].getLocal(((VarInsnNode) in).var).insns);
                }
                if (in.getOpcode() == IINC || in.getOpcode() == RET) {
                    int v = in instanceof IincInsnNode ? ((IincInsnNode) in).var : ((VarInsnNode) in).var;
                    liveStores.addAll(frames[i].getLocal(v).insns);
                }
            }
            Set<LabelNode> targets = jumpTargets(m);
            for (int i = 0; i < insns.length; i++) {
                AbstractInsnNode in = insns[i];
                if (in.getOpcode() != ASTORE || liveStores.contains(in)) continue;
                AbstractInsnNode p = prevReal(in);
                if (p == null || hasTargetBetween(p, in, targets)) continue;
                if (!(p.getOpcode() == GETSTATIC && isZkmField((FieldInsnNode) p, cn))) continue;
                m.instructions.remove(p);
                m.instructions.remove(in);
                changed = true;
                break;
            }
        }
    }

    private boolean isZkmField(FieldInsnNode f, ClassNode cn) {
        return zkmField != null && f.owner.equals(cn.name) && f.name.equals(zkmField)
                && f.desc.equals(kind == Kind.SINGLE_FIELD ? "Ljava/lang/String;" : "[Ljava/lang/String;");
    }

    /** TRUE: always the table; FALSE: never; null: mixed. */
    private Boolean isTable(SourceValue v, Frame<SourceValue>[] frames, Map<AbstractInsnNode, Integer> index, ClassNode cn, Set<AbstractInsnNode> seen) {
        int r = tableState(v, frames, index, cn, seen);
        return r == -1 ? null : r == 1 ? Boolean.TRUE : Boolean.FALSE;
    }

    private int tableState(SourceValue v, Frame<SourceValue>[] frames, Map<AbstractInsnNode, Integer> index, ClassNode cn, Set<AbstractInsnNode> seen) {
        boolean table = false, other = false;
        for (AbstractInsnNode p : v.insns) {
            int b = producerState(p, frames, index, cn, seen);
            if (b == -1) return -1;
            if (b == 1) table = true;
            if (b == 0) other = true;
        }
        if (table && other) return -1;
        return table ? 1 : other ? 0 : 2;
    }

    private int producerState(AbstractInsnNode p, Frame<SourceValue>[] frames, Map<AbstractInsnNode, Integer> index, ClassNode cn, Set<AbstractInsnNode> seen) {
        if (!seen.add(p)) return 2; // already on the path: neutral
        try {
            if (p == zkmArrayInsn) return 1;
            if (p.getOpcode() == GETSTATIC) return isZkmField((FieldInsnNode) p, cn) ? 1 : 0;
            Integer ix = index.get(p);
            if (ix == null || frames[ix] == null) return 0;
            Frame<SourceValue> f = frames[ix];
            switch (p.getOpcode()) {
                case ALOAD: return tableState(f.getLocal(((VarInsnNode) p).var), frames, index, cn, seen);
                case ASTORE: case DUP: return tableState(f.getStack(f.getStackSize() - 1), frames, index, cn, seen);
                default: return 0;
            }
        } finally {
            seen.remove(p);
        }
    }

    static Integer intConst(AbstractInsnNode i) {
        int op = i.getOpcode();
        if (op >= ICONST_M1 && op <= ICONST_5) return op - ICONST_0;
        if (op == BIPUSH || op == SIPUSH) return ((IntInsnNode) i).operand;
        if (op == LDC && ((LdcInsnNode) i).cst instanceof Integer) return (Integer) ((LdcInsnNode) i).cst;
        return null;
    }

    static AbstractInsnNode prevReal(AbstractInsnNode i) {
        AbstractInsnNode p = i.getPrevious();
        while (p != null && p.getOpcode() < 0) p = p.getPrevious();
        return p;
    }

    static Set<LabelNode> jumpTargets(MethodNode m) {
        Set<LabelNode> t = new HashSet<>();
        for (AbstractInsnNode i : m.instructions) {
            if (i instanceof JumpInsnNode) t.add(((JumpInsnNode) i).label);
            if (i instanceof TableSwitchInsnNode) { t.add(((TableSwitchInsnNode) i).dflt); t.addAll(((TableSwitchInsnNode) i).labels); }
            if (i instanceof LookupSwitchInsnNode) { t.add(((LookupSwitchInsnNode) i).dflt); t.addAll(((LookupSwitchInsnNode) i).labels); }
        }
        for (TryCatchBlockNode tc : m.tryCatchBlocks) { t.add(tc.start); t.add(tc.end); t.add(tc.handler); }
        return t;
    }

    static boolean hasTargetBetween(AbstractInsnNode a, AbstractInsnNode b, Set<LabelNode> targets) {
        for (AbstractInsnNode i = a.getNext(); i != null && i != b; i = i.getNext())
            if (i instanceof LabelNode && targets.contains(i)) return true;
        return false;
    }

    /** Removes instructions that no control path reaches; drops empty try/catch ranges. */
    static int removeUnreachable(String owner, MethodNode m) throws AnalyzerException {
        Analyzer<BasicValue> an = new Analyzer<>(new BasicInterpreter());
        Frame<BasicValue>[] frames = an.analyze(owner, m);
        AbstractInsnNode[] insns = m.instructions.toArray();
        int removed = 0;
        for (int i = 0; i < insns.length; i++) {
            if (frames[i] == null && insns[i].getOpcode() >= 0) { m.instructions.remove(insns[i]); removed++; }
        }
        if (removed > 0) {
            m.tryCatchBlocks.removeIf(tc -> {
                for (AbstractInsnNode i = tc.start; i != null && i != tc.end; i = i.getNext()) if (i.getOpcode() >= 0) return false;
                return true;
            });
        }
        return removed;
    }

    // ------------------------------------------------------------------ backup

    private static ClassNode copy(ClassNode cn) {
        org.objectweb.asm.ClassWriter cw = new org.objectweb.asm.ClassWriter(0);
        cn.accept(cw);
        ClassNode c = new ClassNode();
        new org.objectweb.asm.ClassReader(cw.toByteArray()).accept(c, 0);
        return c;
    }

    private static void restore(ClassNode cn, ClassNode backup) {
        cn.methods.clear(); cn.methods.addAll(backup.methods);
        cn.fields.clear(); cn.fields.addAll(backup.fields);
    }
}
