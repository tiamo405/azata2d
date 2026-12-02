import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

import java.util.*;

/**
 * Recovers ZKM encrypted int/long constants.
 *
 * Pattern: {@code <clinit>} decodes long[] tables from ISO-8859-1 strings XOR a key; private static accessors
 * {@code int a(int idx, long key)} / {@code long b(int idx, long key)} return (boxed+cached) table[f(idx,key)] ^ key.
 * Call sites pass two literals. Each call with literal arguments is replaced by the value computed by emulating
 * the accessor. If every call site of a class is replaced, accessors, tables, caches and the decoding code in
 * {@code <clinit>} are removed (all-or-nothing for the removal; inlining itself is always exact).
 */
final class ZkmNumbers implements Opcodes {
    static final class Result {
        String owner; int accessors; int sites; int inlined; boolean removed; String note = ""; String halt;
    }

    private final Map<String, ClassNode> classes;
    ZkmNumbers(Map<String, ClassNode> classes) { this.classes = classes; }

    static boolean isAccessor(ClassNode c, MethodNode m) {
        if ((m.access & ACC_STATIC) == 0 || (m.access & ACC_PRIVATE) == 0) return false;
        if (!(m.desc.equals("(IJ)I") || m.desc.equals("(IJ)J"))) return false;
        boolean table = false, cache = false;
        for (AbstractInsnNode i : m.instructions)
            if (i.getOpcode() == GETSTATIC && ((FieldInsnNode) i).owner.equals(c.name)) {
                String d = ((FieldInsnNode) i).desc;
                if (d.equals("[J")) table = true;
                if (d.equals("[Ljava/lang/Integer;") || d.equals("[Ljava/lang/Long;")) cache = true;
            }
        return table && cache;
    }

    Result process(ClassNode cn) throws AnalyzerException {
        Result r = new Result();
        r.owner = cn.name;
        List<MethodNode> acc = new ArrayList<>();
        for (MethodNode m : cn.methods) if (isAccessor(cn, m)) acc.add(m);
        r.accessors = acc.size();
        if (acc.isEmpty()) return localTable(cn, r);
        Set<String> fields = new HashSet<>();
        for (MethodNode m : acc)
            for (AbstractInsnNode i : m.instructions)
                if ((i.getOpcode() == GETSTATIC || i.getOpcode() == PUTSTATIC) && ((FieldInsnNode) i).owner.equals(cn.name))
                    fields.add(((FieldInsnNode) i).name + ":" + ((FieldInsnNode) i).desc);
        MethodNode cl = ZkmStrings.clinit(cn);
        if (cl == null) { r.note = "no <clinit>"; return r; }

        ZkmStrings emu = new ZkmStrings(classes);
        emu.numbersMode = true;
        emu.eventFields = fields;
        r.halt = emu.runTop(cn, cl);
        for (String f : fields) {
            if (!emu.statics().containsKey(cn.name + "." + f) || emu.statics().get(cn.name + "." + f) == null) {
                r.note = "table/cache " + f + " not initialised by emulation (stop: " + r.halt + ")";
                return r;
            }
        }

        // locate the end of table decoding now: inlining below may delete the instruction found here
        List<AbstractInsnNode> trace = emu.trace();
        int last = emu.lastEvent();
        String startProblem = null;
        AbstractInsnNode realStart = null;
        // decoding may be preceded by real static writes (e.g. a key constant): cut right after the last of them
        Integer cut = emu.cutBeforeDecryption();
        if (cut == null) startProblem = "other side effects interleaved with table decoding; tables kept";
        int cutAfter = cut == null ? -1 : cut;
        if (cutAfter >= 0 && emu.stackDepthAt(cutAfter + 1) != 0) startProblem = "stack not empty before table decoding";
        for (int s = last + 1; s < trace.size() && startProblem == null; s++) {
            if (emu.firstVisit().get(s) && trace.get(s).getOpcode() != GOTO) {
                if (emu.stackDepthAt(s) != 0) startProblem = "stack not empty after table decoding";
                realStart = trace.get(s);
                break;
            }
        }
        if (realStart == null && startProblem == null) startProblem = "end of table decoding not found";
        LabelNode start = new LabelNode();
        LabelNode dstart = new LabelNode();
        if (startProblem == null) {
            cl.instructions.insertBefore(realStart, start);
            if (cutAfter >= 0) cl.instructions.insertBefore(trace.get(cutAfter + 1), dstart);
        }

        // inline call sites with literal arguments
        Set<String> accKeys = new HashSet<>();
        for (MethodNode m : acc) accKeys.add(m.name + m.desc);
        for (MethodNode m : cn.methods) {
            if (acc.contains(m)) continue;
            Set<LabelNode> targets = ZkmStrings.jumpTargets(m);
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (i.getOpcode() != INVOKESTATIC) continue;
                MethodInsnNode mi = (MethodInsnNode) i;
                if (!mi.owner.equals(cn.name) || !accKeys.contains(mi.name + mi.desc)) continue;
                r.sites++;
                AbstractInsnNode pKey = ZkmStrings.prevReal(i), pIdx = pKey == null ? null : ZkmStrings.prevReal(pKey);
                Long key = longConst(pKey);
                Integer idx = pIdx == null ? null : ZkmStrings.intConst(pIdx);
                if (key == null || idx == null || ZkmStrings.hasTargetBetween(pIdx, i, targets)) continue;
                MethodNode target = null;
                for (MethodNode a : acc) if (a.name.equals(mi.name) && a.desc.equals(mi.desc)) target = a;
                Object v = emu.call(cn, target, idx, key);
                if (v == null) continue;
                m.instructions.set(i, new LdcInsnNode(v));
                m.instructions.remove(pKey);
                m.instructions.remove(pIdx);
                r.inlined++;
            }
        }
        // second chance: literal arguments pushed earlier (other statements in between); found by data flow
        for (MethodNode m : cn.methods) {
            if (acc.contains(m)) continue;
            r.inlined += inlineByDataFlow(cn, m, acc, emu);
        }
        if (r.inlined != r.sites) { r.note = (r.sites - r.inlined) + " call sites not literal; accessors kept"; return r; }

        // remove the decoding prefix of <clinit>
        if (startProblem != null) { r.note = startProblem; return r; }
        MethodNode backupCl = copyMethod(cl);
        List<FieldNode> backupFields = new ArrayList<>(cn.fields);
        List<MethodNode> backupMethods = new ArrayList<>(cn.methods);
        if (cutAfter >= 0) cl.instructions.insert(dstart, new JumpInsnNode(GOTO, start));
        else cl.instructions.insert(new JumpInsnNode(GOTO, start));
        ZkmStrings.removeUnreachable(cn.name, cl);
        cn.methods.removeAll(acc);
        cn.fields.removeIf(f -> fields.contains(f.name + ":" + f.desc));
        List<String> problems = new ArrayList<>();
        for (MethodNode m : cn.methods)
            for (AbstractInsnNode i : m.instructions) {
                if (i instanceof FieldInsnNode && ((FieldInsnNode) i).owner.equals(cn.name)
                        && fields.contains(((FieldInsnNode) i).name + ":" + ((FieldInsnNode) i).desc)) problems.add("field still used in " + m.name);
                if (i instanceof MethodInsnNode && ((MethodInsnNode) i).owner.equals(cn.name) && accKeys.contains(((MethodInsnNode) i).name + ((MethodInsnNode) i).desc))
                    problems.add("accessor still called in " + m.name);
            }
        try { new Analyzer<>(new BasicVerifier()).analyze(cn.name, cl); }
        catch (AnalyzerException e) { problems.add("verify <clinit>: " + e.getMessage()); }
        if (!problems.isEmpty()) {
            cn.methods.clear(); cn.methods.addAll(backupMethods);
            cn.methods.set(cn.methods.indexOf(cl), backupCl);
            cn.fields.clear(); cn.fields.addAll(backupFields);
            r.note = "removal reverted: " + problems;
            return r;
        }
        r.removed = true;
        return r;
    }

    private int inlineByDataFlow(ClassNode cn, MethodNode m, List<MethodNode> acc, ZkmStrings emu) throws AnalyzerException {
        List<MethodInsnNode> calls = new ArrayList<>();
        for (AbstractInsnNode i : m.instructions)
            if (i.getOpcode() == INVOKESTATIC && ((MethodInsnNode) i).owner.equals(cn.name) && accessor(acc, (MethodInsnNode) i) != null) calls.add((MethodInsnNode) i);
        if (calls.isEmpty()) return 0;
        Frame<SourceValue>[] f = new Analyzer<>(new SourceInterpreter()).analyze(cn.name, m);
        Map<AbstractInsnNode, List<MethodInsnNode>> consumers = new IdentityHashMap<>();
        Map<MethodInsnNode, AbstractInsnNode[]> producers = new IdentityHashMap<>();
        Map<MethodInsnNode, Object> values = new IdentityHashMap<>();
        // every consumer of every producer (also non-accessor consumers, which block removal)
        for (int k = 0; k < f.length; k++) {
            if (f[k] == null) continue;
            AbstractInsnNode in = m.instructions.get(k);
            int pops = in.getOpcode() == POP2 && f[k].getStackSize() > 0 && f[k].getStack(f[k].getStackSize() - 1).getSize() == 2 ? 1
                    : in.getOpcode() == POP2 ? 2 : popCount(in);
            for (int d = 0; d < pops && d < f[k].getStackSize(); d++)
                for (AbstractInsnNode p : f[k].getStack(f[k].getStackSize() - 1 - d).insns)
                    consumers.computeIfAbsent(p, x -> new ArrayList<>()).add(in instanceof MethodInsnNode ? (MethodInsnNode) in : null);
        }
        for (MethodInsnNode c : calls) {
            int k = m.instructions.indexOf(c);
            if (f[k] == null) continue;
            SourceValue key = f[k].getStack(f[k].getStackSize() - 1), idx = f[k].getStack(f[k].getStackSize() - 2);
            if (key.insns.size() != 1 || idx.insns.size() != 1) continue;
            AbstractInsnNode pk = key.insns.iterator().next(), pi = idx.insns.iterator().next();
            Long kv = longConst(pk); Integer iv = ZkmStrings.intConst(pi);
            if (kv == null || iv == null) continue;
            Object v = emu.call(cn, accessor(acc, c), iv, kv);
            if (v == null) continue;
            producers.put(c, new AbstractInsnNode[]{pi, pk});
            values.put(c, v);
        }
        int n = 0;
        for (MethodInsnNode c : new ArrayList<>(producers.keySet())) {
            boolean ok = true;
            for (AbstractInsnNode p : producers.get(c))
                for (MethodInsnNode u : consumers.getOrDefault(p, Collections.emptyList())) if (u == null || !producers.containsKey(u)) ok = false;
            if (!ok) continue;
            for (AbstractInsnNode p : producers.get(c)) if (m.instructions.contains(p)) m.instructions.remove(p);
            m.instructions.set(c, new LdcInsnNode(values.get(c)));
            n++;
        }
        if (n > 0) new Analyzer<>(new BasicVerifier()).analyze(cn.name, m); // throws if the stack got inconsistent
        return n;
    }

    private static MethodNode accessor(List<MethodNode> acc, MethodInsnNode mi) {
        for (MethodNode a : acc) if (a.name.equals(mi.name) && a.desc.equals(mi.desc)) return a;
        return null;
    }

    /** Stack values popped by an instruction, using the frame to size POP2. */
    static int stackPops(AbstractInsnNode in, Frame<SourceValue> f) {
        if (in.getOpcode() == POP2) return f.getStackSize() > 0 && f.getStack(f.getStackSize() - 1).getSize() == 2 ? 1 : 2;
        return popCount(in);
    }

    /** Number of stack values (not slots) an instruction pops; stack-shuffling opcodes are over-approximated. */
    private static int popCount(AbstractInsnNode in) {
        int op = in.getOpcode();
        if (in instanceof MethodInsnNode) {
            MethodInsnNode mi = (MethodInsnNode) in;
            return Type.getArgumentTypes(mi.desc).length + (op == INVOKESTATIC ? 0 : 1);
        }
        if (in instanceof MultiANewArrayInsnNode) return ((MultiANewArrayInsnNode) in).dims;
        if (op < 0) return 0;
        if ((op >= ACONST_NULL && op <= ALOAD) || op == GOTO || op == JSR || op == IINC || op == NEW || op == GETSTATIC || op == RETURN || op == NOP) return 0;
        if ((op >= ISTORE && op <= ASTORE) || (op >= IFEQ && op <= IFLE) || op == IFNULL || op == IFNONNULL || op == TABLESWITCH || op == LOOKUPSWITCH
                || op == PUTSTATIC || op == GETFIELD || op == NEWARRAY || op == ANEWARRAY || op == ARRAYLENGTH || op == ATHROW || op == CHECKCAST
                || op == INSTANCEOF || op == MONITORENTER || op == MONITOREXIT || (op >= IRETURN && op <= ARETURN)
                || (op >= INEG && op <= DNEG) || (op >= I2L && op <= I2S) || op == POP || op == RET) return 1;
        if ((op >= IALOAD && op <= SALOAD) || (op >= IADD && op <= DREM) || (op >= ISHL && op <= LXOR) || (op >= LCMP && op <= DCMPG)
                || (op >= IF_ICMPEQ && op <= IF_ACMPNE) || op == PUTFIELD) return 2;
        if (op >= IASTORE && op <= SASTORE) return 3;
        if (op == DUP) return 1;
        if (op == DUP_X1 || op == DUP2 || op == SWAP) return 2;
        if (op == DUP_X2 || op == DUP2_X1) return 3;
        return 4; // DUP2_X2 and anything unexpected: conservatively consumes everything near the top
    }

    /**
     * Variant without accessors: {@code <clinit>} decodes a local long[] and reads it with constant indexes
     * ({@code X = (int) table[k]}). Each read becomes a literal and the decoding code is skipped.
     */
    private Result localTable(ClassNode cn, Result r) throws AnalyzerException {
        MethodNode cl = ZkmStrings.clinit(cn);
        if (cl == null) return r;
        boolean decodes = false;
        for (AbstractInsnNode i : cl.instructions)
            if (i instanceof MethodInsnNode && ((MethodInsnNode) i).name.equals("getBytes") && ((MethodInsnNode) i).owner.equals("java/lang/String")) decodes = true;
        if (!decodes) return r;
        r.accessors = -1; // marks the local-table variant in the report
        ZkmStrings emu = new ZkmStrings(classes);
        emu.numbersMode = true;
        emu.localLongTable = true;
        r.halt = emu.runTop(cn, cl);
        if (emu.longTable == null || emu.lastEvent() < 0) { r.note = "no local long table decoded"; return r; }
        List<AbstractInsnNode> trace = emu.trace();
        AbstractInsnNode realStart = null;
        for (int s = emu.lastEvent() + 1; s < trace.size(); s++)
            if (emu.firstVisit().get(s) && trace.get(s).getOpcode() != GOTO) { realStart = trace.get(s); break; }
        Integer cut = emu.cutBeforeDecryption();
        if (realStart == null || cut == null || (cut >= 0 && emu.stackDepthAt(cut + 1) != 0)) { r.note = "decoding region not isolated"; return r; }
        MethodNode backup = new MethodNode(cl.access, cl.name, cl.desc, cl.signature, cl.exceptions == null ? null : cl.exceptions.toArray(new String[0]));
        cl.accept(backup);
        LabelNode start = new LabelNode(), dstart = new LabelNode();
        cl.instructions.insertBefore(realStart, start);
        if (cut >= 0) cl.instructions.insertBefore(trace.get(cut + 1), dstart);
        // table[CONST] reads (adjacent ALOAD tableLocal; CONST; LALOAD) whose array comes only from the table allocation
        Frame<SourceValue>[] f = new Analyzer<>(new SourceInterpreter()).analyze(cn.name, cl);
        AbstractInsnNode[] insns = cl.instructions.toArray();
        Set<LabelNode> targets = ZkmStrings.jumpTargets(cl);
        for (int i = 0; i < insns.length; i++) {
            if (insns[i].getOpcode() != LALOAD || f[i] == null) continue;
            r.sites++;
            AbstractInsnNode pIdx = ZkmStrings.prevReal(insns[i]), pArr = pIdx == null ? null : ZkmStrings.prevReal(pIdx);
            Integer k = pIdx == null ? null : ZkmStrings.intConst(pIdx);
            if (k == null || pArr == null || pArr.getOpcode() != ALOAD || ZkmStrings.hasTargetBetween(pArr, insns[i], targets)) continue;
            int ai = cl.instructions.indexOf(pArr);
            Set<AbstractInsnNode> stores = f[ai].getLocal(((VarInsnNode) pArr).var).insns;
            boolean fromTable = !stores.isEmpty();
            for (AbstractInsnNode st : stores) {
                int si = cl.instructions.indexOf(st);
                if (st.getOpcode() != ASTORE || f[si] == null || !f[si].getStack(f[si].getStackSize() - 1).insns.equals(Collections.singleton(emu.longTableInsn))) fromTable = false;
            }
            if (!fromTable || k < 0 || k >= emu.longTable.length) continue;
            cl.instructions.set(insns[i], new LdcInsnNode(emu.longTable[k]));
            cl.instructions.remove(pArr);
            cl.instructions.remove(pIdx);
            r.inlined++;
        }
        if (cut >= 0) cl.instructions.insert(dstart, new JumpInsnNode(GOTO, start));
        else cl.instructions.insert(new JumpInsnNode(GOTO, start));
        ZkmStrings.removeUnreachable(cn.name, cl);
        List<String> problems = new ArrayList<>();
        for (AbstractInsnNode i : cl.instructions) if (i == emu.longTableInsn) problems.add("table allocation still reachable");
        try { new Analyzer<>(new BasicVerifier()).analyze(cn.name, cl); } catch (AnalyzerException e) { problems.add("verify: " + e.getMessage()); }
        if (r.inlined != r.sites || !problems.isEmpty()) {
            cn.methods.set(cn.methods.indexOf(cl), backup);
            r.note = "local table: " + (r.sites - r.inlined) + " reads not constant " + problems;
            r.inlined = 0;
            return r;
        }
        r.removed = true;
        return r;
    }

    static Long longConst(AbstractInsnNode i) {
        if (i == null) return null;
        if (i.getOpcode() == LCONST_0) return 0L;
        if (i.getOpcode() == LCONST_1) return 1L;
        if (i.getOpcode() == LDC && ((LdcInsnNode) i).cst instanceof Long) return (Long) ((LdcInsnNode) i).cst;
        return null;
    }

    private static MethodNode copyMethod(MethodNode m) {
        MethodNode c = new MethodNode(m.access, m.name, m.desc, m.signature, m.exceptions == null ? null : m.exceptions.toArray(new String[0]));
        m.accept(c);
        return c;
    }
}
