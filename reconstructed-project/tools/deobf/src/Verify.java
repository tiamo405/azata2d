import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

import java.io.PrintWriter;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Structural comparison of two class trees (expected = normalized bytecode, actual = recompiled sources).
 * Checks class set, hierarchy, fields, methods, descriptors, throws, and per-method fingerprints:
 *   - SET of referenced methods / fields / types / string constants must be equal  -> otherwise "MISMATCH"
 *   - multiset counts may differ (decompilers duplicate irreducible code)            -> "count-only"
 * Usage: Verify <expectedDir> <actualDir> <reportTsv>
 */
public final class Verify implements Opcodes {
    static final int ACC_MASK = ~(ACC_SUPER | ACC_SYNTHETIC | ACC_BRIDGE | ACC_VARARGS);

    static Hier hExp, hAct;

    public static void main(String[] a) throws Exception {
        Map<String, ClassNode> exp = load(Paths.get(a[0])), act = load(Paths.get(a[1]));
        List<Path> libs = new ArrayList<>();
        for (int i = 3; i < a.length; i++) libs.add(Paths.get(a[i]));
        hExp = new Hier(exp, libs);
        hAct = new Hier(act, libs);
        List<String> out = new ArrayList<>();
        int classes = 0, methods = 0, methodOk = 0, countOnly = 0, mismatch = 0, structural = 0;
        Set<String> all = new TreeSet<>(exp.keySet());
        all.addAll(act.keySet());
        for (String n : all) {
            ClassNode e = exp.get(n), c = act.get(n);
            if (e == null || c == null) { out.add("CLASS\t" + n + "\t" + (e == null ? "extra in rebuilt" : "missing in rebuilt")); structural++; continue; }
            classes++;
            if ((e.access & ACC_MASK) != (c.access & ACC_MASK)) { out.add("ACCESS\t" + n + "\t" + Integer.toHexString(e.access) + " vs " + Integer.toHexString(c.access)); structural++; }
            if (!Objects.equals(e.superName, c.superName)) { out.add("SUPER\t" + n + "\t" + e.superName + " vs " + c.superName); structural++; }
            if (!new TreeSet<>(e.interfaces).equals(new TreeSet<>(c.interfaces))) { out.add("INTERFACES\t" + n); structural++; }
            Map<String, FieldNode> ef = fields(e), cf = fields(c);
            for (String k : union(ef.keySet(), cf.keySet())) {
                FieldNode x = ef.get(k), y = cf.get(k);
                if (x == null || y == null) { out.add("FIELD\t" + n + "." + k + "\t" + (x == null ? "extra" : "missing")); structural++; }
                else if ((x.access & ACC_MASK) != (y.access & ACC_MASK)) { out.add("FIELD-ACCESS\t" + n + "." + k + "\t" + Integer.toHexString(x.access) + " vs " + Integer.toHexString(y.access)); structural++; }
            }
            Map<String, MethodNode> em = methods(e), cm = methods(c);
            for (String k : union(em.keySet(), cm.keySet())) {
                MethodNode x = em.get(k), y = cm.get(k);
                if (x != null && y == null && k.equals("<clinit>()V")) {
                    String why = clinitOnlyConstants(x, e, c);
                    if (why == null) { out.add("CLINIT-AS-CONSTANTS\t" + n + "\tonly stores constants now held in ConstantValue attributes"); continue; }
                    out.add("METHOD\t" + n + "." + k + "\tmissing: " + why); structural++; continue;
                }
                if (x == null || y == null) { out.add("METHOD\t" + n + "." + k + "\t" + (x == null ? "extra" : "missing")); structural++; continue; }
                methods++;
                if ((x.access & ACC_MASK) != (y.access & ACC_MASK)) { out.add("METHOD-ACCESS\t" + n + "." + k + "\t" + Integer.toHexString(x.access) + " vs " + Integer.toHexString(y.access)); structural++; }
                if (!new TreeSet<>(nz(x.exceptions)).equals(new TreeSet<>(nz(y.exceptions)))) { out.add("THROWS\t" + n + "." + k + "\t" + x.exceptions + " vs " + y.exceptions); structural++; }
                Map<String, Integer> fx = fingerprint(x, hExp), fy = fingerprint(y, hAct);
                if (fx.equals(fy)) { methodOk++; continue; }
                Set<String> onlyX = new TreeSet<>(fx.keySet()); onlyX.removeAll(fy.keySet());
                Set<String> onlyY = new TreeSet<>(fy.keySet()); onlyY.removeAll(fx.keySet());
                if (onlyX.isEmpty() && onlyY.isEmpty()) { countOnly++; out.add("COUNT-ONLY\t" + n + "." + k + "\t" + countDiff(fx, fy)); }
                else { mismatch++; out.add("MISMATCH\t" + n + "." + k + "\tonly original: " + onlyX + "\tonly rebuilt: " + onlyY); }
            }
        }
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(Paths.get(a[2])))) {
            w.println("# classes compared: " + classes + ", methods compared: " + methods + ", identical fingerprints: " + methodOk
                    + ", count-only differences: " + countOnly + ", reference-set mismatches: " + mismatch + ", structural differences: " + structural);
            out.forEach(w::println);
        }
        System.out.printf("classes %d (only one side: %d), methods %d: identical %d, count-only %d, MISMATCH %d; structural differences %d%n",
                classes, all.size() - classes, methods, methodOk, countOnly, mismatch, structural);
    }

    /** null if the expected <clinit> only stores literal constants into own static fields that carry the same ConstantValue in the rebuilt class. */
    static String clinitOnlyConstants(MethodNode cl, ClassNode exp, ClassNode act) {
        Object pending = null;
        boolean has = false;
        for (AbstractInsnNode i : cl.instructions) {
            int op = i.getOpcode();
            if (op < 0 || op == GOTO || op == RETURN) continue;
            Integer k = ZkmStrings.intConst(i);
            if (k != null) { pending = k; has = true; continue; }
            if (op == LDC) { pending = ((LdcInsnNode) i).cst; has = true; continue; }
            if (op == LCONST_0 || op == LCONST_1) { pending = (long) (op - LCONST_0); has = true; continue; }
            if (op == PUTSTATIC && has && ((FieldInsnNode) i).owner.equals(exp.name)) {
                FieldInsnNode f = (FieldInsnNode) i;
                FieldNode af = null;
                for (FieldNode x : act.fields) if (x.name.equals(f.name) && x.desc.equals(f.desc)) af = x;
                Object v = pending;
                if (f.desc.equals("Z") || f.desc.equals("B") || f.desc.equals("S") || f.desc.equals("C")) v = (Integer) pending;
                if (af == null || af.value == null || !af.value.equals(v)) return "stores " + pending + " into " + f.name + " (rebuilt ConstantValue " + (af == null ? "no field" : af.value) + ")";
                has = false; continue;
            }
            return "non-constant instruction opcode " + op;
        }
        return null;
    }

    static List<String> nz(List<String> l) { return l == null ? Collections.emptyList() : l; }

    static Set<String> union(Set<String> a, Set<String> b) { Set<String> r = new TreeSet<>(a); r.addAll(b); return r; }

    static Map<String, ClassNode> load(Path dir) throws Exception {
        Map<String, ClassNode> m = new TreeMap<>();
        List<Path> files;
        try (var s = Files.walk(dir)) { files = s.filter(p -> p.toString().endsWith(".class")).collect(Collectors.toList()); }
        for (Path p : files) {
            ClassNode c = new ClassNode();
            new ClassReader(Files.readAllBytes(p)).accept(c, ClassReader.SKIP_FRAMES | ClassReader.SKIP_DEBUG);
            m.put(c.name, c);
        }
        return m;
    }

    static Map<String, FieldNode> fields(ClassNode c) {
        Map<String, FieldNode> m = new TreeMap<>();
        for (FieldNode f : c.fields) if ((f.access & ACC_SYNTHETIC) == 0) m.put(f.name + ":" + f.desc, f);
        return m;
    }

    static Map<String, MethodNode> methods(ClassNode c) {
        Map<String, MethodNode> m = new TreeMap<>();
        for (MethodNode x : c.methods) if ((x.access & ACC_SYNTHETIC) == 0) m.put(x.name + x.desc, x);
        return m;
    }

    /** Multiset of semantic references of a method body. */
    /** Owner normalised to the declaring class: compilers differ in which class they name in a symbolic reference. */
    static Map<String, Integer> fingerprint(MethodNode m, Hier h) {
        Map<String, Integer> f = new TreeMap<>();
        for (AbstractInsnNode i : m.instructions) {
            String k = null;
            if (i instanceof MethodInsnNode) {
                MethodInsnNode x = (MethodInsnNode) i;
                // string concatenation helpers differ between compilers
                if (x.owner.equals("java/lang/StringBuffer") && (x.name.equals("append") || x.name.equals("<init>") || x.name.equals("toString"))) continue;
                if (x.owner.equals("java/lang/String") && x.name.equals("valueOf")) continue;
                String d = x.name.equals("<init>") ? x.owner : h.resolveMethod(x.owner, x.name, x.desc);
                k = "call " + (d != null ? d : x.owner) + "." + x.name + x.desc;
            } else if (i instanceof FieldInsnNode) {
                FieldInsnNode x = (FieldInsnNode) i;
                String d = h.resolveField(x.owner, x.name, x.desc);
                k = (i.getOpcode() == GETFIELD || i.getOpcode() == GETSTATIC ? "get " : "put ") + (d != null ? d : x.owner) + "." + x.name;
            } else if (i instanceof TypeInsnNode) {
                if (i.getOpcode() == NEW && ((TypeInsnNode) i).desc.equals("java/lang/StringBuffer")) continue;
                if (i.getOpcode() == CHECKCAST) continue; // decompilers add/remove redundant casts
                k = "type " + i.getOpcode() + " " + ((TypeInsnNode) i).desc;
            } else if (i instanceof LdcInsnNode && ((LdcInsnNode) i).cst instanceof String && !((String) ((LdcInsnNode) i).cst).isEmpty()) {
                k = "str " + ((String) ((LdcInsnNode) i).cst).replace("\\", "\\\\").replace("\n", "\\n").replace("\t", "\\t");
            } else if (i.getOpcode() == ATHROW || i.getOpcode() == MONITORENTER) {
                k = "op " + i.getOpcode();
            }
            if (k != null) f.merge(k, 1, Integer::sum);
        }
        return f;
    }

    static String countDiff(Map<String, Integer> x, Map<String, Integer> y) {
        StringBuilder b = new StringBuilder();
        for (String k : x.keySet()) if (!x.get(k).equals(y.get(k))) b.append(k).append(' ').append(x.get(k)).append("->").append(y.get(k)).append("; ");
        return b.length() > 300 ? b.substring(0, 300) + "..." : b.toString();
    }
}
