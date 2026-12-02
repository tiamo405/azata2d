import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Bytecode normalisation pipeline (input is never modified):
 *   1. inventory of the original classes
 *   2. ZKM string decryption + inlining  ({@link ZkmStrings})
 *   3. unreachable-code removal
 *   4. minimal renaming for Java-source legality  ({@link Renamer})
 *   5. bytecode verification of every method, conflict re-check
 *   6. mapping + reports
 *
 * Usage: Deobf <extractedDir> <outClassesDir> <reportDir> <libJar>...
 */
public final class Deobf implements Opcodes {

    public static void main(String[] args) throws Exception {
        Path in = Paths.get(args[0]), out = Paths.get(args[1]), rep = Paths.get(args[2]);
        List<Path> libs = new ArrayList<>();
        for (int i = 3; i < args.length; i++) libs.add(Paths.get(args[i]));
        Files.createDirectories(out);
        Files.createDirectories(rep);

        // ---- load
        Map<String, ClassNode> classes = new TreeMap<>();
        Map<String, Integer> sizes = new HashMap<>();
        List<Path> files;
        try (var s = Files.walk(in)) { files = s.filter(p -> p.toString().endsWith(".class")).sorted().collect(Collectors.toList()); }
        for (Path p : files) {
            byte[] b = Files.readAllBytes(p);
            ClassNode cn = new ClassNode();
            new ClassReader(b).accept(cn, 0);
            classes.put(cn.name, cn);
            sizes.put(cn.name, b.length);
        }
        System.out.println("classes: " + classes.size());

        // ---- 1. inventory (original)
        Hier h0 = new Hier(classes, libs);
        try (PrintWriter w = writer(rep.resolve("inventory.tsv"))) {
            w.println("class\tkind\taccess\tsuper\tinterfaces\tfields\tmethods\tinsns\tbytes\tsubclasses");
            Map<String, Integer> subs = new HashMap<>();
            for (ClassNode c : classes.values()) {
                if (c.superName != null) subs.merge(c.superName, 1, Integer::sum);
                for (String i : c.interfaces) subs.merge(i, 1, Integer::sum);
            }
            for (ClassNode c : classes.values()) {
                int insns = 0;
                for (MethodNode m : c.methods) insns += m.instructions.size();
                String kind = (c.access & ACC_INTERFACE) != 0 ? "interface" : (c.access & ACC_ABSTRACT) != 0 ? "abstract" : "class";
                w.println(c.name + "\t" + kind + "\t" + Integer.toHexString(c.access) + "\t" + c.superName + "\t" + String.join(",", c.interfaces)
                        + "\t" + c.fields.size() + "\t" + c.methods.size() + "\t" + insns + "\t" + sizes.get(c.name) + "\t" + subs.getOrDefault(c.name, 0));
            }
        }
        Map<String, Integer> origMembers = new HashMap<>();
        for (ClassNode c : classes.values()) origMembers.put(c.name, c.fields.size() * 100000 + c.methods.size());

        // ---- 2. strings
        Path strDir = rep.resolve("strings");
        Files.createDirectories(strDir);
        int zkm = 0, applied = 0, inlined = 0;
        Map<String, String> zkmFieldOf = new TreeMap<>();
        try (PrintWriter w = writer(rep.resolve("zkm-strings.tsv"))) {
            w.println("class\tkind\tfield\tstrings\tapplied\tinlined\temulatorStop\tnote\treplayedEffects");
            for (ClassNode c : classes.values()) {
                ZkmStrings.Result r;
                try { r = new ZkmStrings(classes).process(c); } catch (RuntimeException ex) { System.out.println("ZKM FAIL " + c.name + ": " + ex); throw ex; }
                if (r.kind == ZkmStrings.Kind.NONE && r.haltReason == null) continue;
                zkm++;
                if (r.applied) { applied++; inlined += r.inlined; if (r.field != null) zkmFieldOf.put(c.name, r.field); }
                w.println(c.name + "\t" + r.kind + "\t" + (r.field == null ? "-" : r.field) + "\t" + (r.strings == null ? 0 : r.strings.length)
                        + "\t" + r.applied + "\t" + r.inlined + "\t" + r.haltReason + "\t" + (r.notApplied == null ? "" : r.notApplied) + "\t" + r.replayed);
                if (r.strings != null) {
                    try (PrintWriter sw = writer(strDir.resolve(c.name.replace('/', '.') + ".txt"))) {
                        for (int i = 0; i < r.strings.length; i++) sw.println(i + "\t" + escape(r.strings[i]));
                    }
                }
            }
        }
        System.out.printf("zkm classes: %d, rewritten: %d, inlined reads: %d%n", zkm, applied, inlined);

        // ---- 2b. numeric constants
        int numCls = 0, numSites = 0, numInl = 0, numRemoved = 0;
        try (PrintWriter w = writer(rep.resolve("zkm-numbers.tsv"))) {
            w.println("class\taccessors\tcallSites\tinlined\ttablesRemoved\temulatorStop\tnote");
            for (ClassNode c : classes.values()) {
                ZkmNumbers.Result r = new ZkmNumbers(classes).process(c);
                if (r.accessors == 0) continue;
                numCls++; numSites += r.sites; numInl += r.inlined; if (r.removed) numRemoved++;
                w.println(c.name + "\t" + r.accessors + "\t" + r.sites + "\t" + r.inlined + "\t" + r.removed + "\t" + r.halt + "\t" + r.note);
            }
        }
        System.out.printf("zkm number classes: %d, call sites: %d, inlined: %d, tables removed: %d%n", numCls, numSites, numInl, numRemoved);

        // ---- 3. unreachable code
        int dead = 0;
        for (ClassNode c : classes.values())
            for (MethodNode m : c.methods)
                if (m.instructions.size() > 0) dead += ZkmStrings.removeUnreachable(c.name, m);
        System.out.println("unreachable instructions removed: " + dead);

        // ---- 3b. cleanups for Java-source legality
        Hier h = new Hier(classes, libs);
        Cleanups cu = new Cleanups(h);
        System.out.println("identity-helper calls inlined: " + cu.inlineIdentityHelpers());
        System.out.println("rethrow-only handlers removed: " + cu.removeRethrowHandlers());
        System.out.println("early-return <clinit> moved: " + cu.extractEarlyReturnClinits());
        cu.relaxModifiers();
        System.out.println(cu.log.get(cu.log.size() - 1));
        FlowFold ff = new FlowFold(h);
        System.out.println("flow flags folded: " + ff.run() + " reads");
        cu.log.addAll(ff.log);
        ff.log.forEach(l -> System.out.println("  " + l));
        cu.inferThrows();
        try (PrintWriter w = writer(rep.resolve("cleanups.txt"))) {
            cu.log.forEach(w::println);
            w.println("-- problems");
            cu.problems.forEach(w::println);
        }
        System.out.println(cu.log.get(cu.log.size() - 1) + "; problems: " + cu.problems.size());

        // ---- 4. renaming
        Renamer rn = new Renamer(h, "vn/lapro");
        rn.planClasses();
        Set<String> reserved = new HashSet<>(Arrays.asList("vn", "java", "javax"));
        for (String n : classes.keySet()) reserved.add(n.substring(n.lastIndexOf('/') + 1));
        rn.planFields(reserved);
        rn.planMethods();
        Map<String, ClassNode> renamed = new TreeMap<>();
        for (ClassNode c : classes.values()) {
            ClassNode r = new ClassNode();
            c.accept(new ClassRemapper(r, rn));
            renamed.put(r.name, r);
        }

        // ---- 5. verification
        List<String> problems = new ArrayList<>();
        for (ClassNode c : renamed.values()) {
            Set<String> fn = new HashSet<>();
            for (FieldNode f : c.fields) if (!fn.add(f.name)) problems.add("duplicate field " + c.name + "." + f.name);
            Set<String> ms = new HashSet<>();
            for (MethodNode m : c.methods) {
                if (!ms.add(m.name + m.desc)) problems.add("duplicate method " + c.name + "." + m.name + m.desc);
                if (m.instructions.size() == 0) continue;
                try { new Analyzer<>(new BasicVerifier()).analyze(c.name, m); }
                catch (AnalyzerException e) { problems.add("verify " + c.name + "." + m.name + m.desc + ": " + e.getMessage()); }
            }
        }
        Renamer check = new Renamer(new Hier(renamed, libs), "vn/lapro");
        for (List<Renamer.Entry> g : check.findMethodConflicts()) problems.add("method conflict after rename: " + g);
        try (PrintWriter w = writer(rep.resolve("normalize-problems.txt"))) { problems.forEach(w::println); }
        System.out.println("post-checks problems: " + problems.size());

        // ---- 6. write classes + mapping
        for (ClassNode c : renamed.values()) {
            ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(cw);
            Path p = out.resolve(c.name + ".class");
            Files.createDirectories(p.getParent());
            Files.write(p, cw.toByteArray());
        }
        try (PrintWriter w = writer(rep.resolve("mapping.tsv"))) {
            w.println("# kind\toriginal owner\toriginal name\toriginal descriptor\tnew owner\tnew name\tnew descriptor");
            for (ClassNode c : classes.values()) {
                String no = rn.map(c.name);
                w.println("class\t" + c.name + "\t\t\t" + no + "\t\t");
                for (FieldNode f : c.fields)
                    w.println("field\t" + c.name + "\t" + f.name + "\t" + f.desc + "\t" + no + "\t" + rn.mapFieldName(c.name, f.name, f.desc) + "\t" + rn.mapDesc(f.desc));
                for (MethodNode m : c.methods)
                    w.println("method\t" + c.name + "\t" + m.name + "\t" + m.desc + "\t" + no + "\t" + rn.mapMethodName(c.name, m.name, m.desc) + "\t" + rn.mapMethodDesc(m.desc));
            }
            for (Map.Entry<String, String> e : zkmFieldOf.entrySet())
                w.println("removed-field\t" + e.getKey() + "\t" + e.getValue() + "\t(ZKM string table, inlined)\t\t\t");
        }
        try (PrintWriter w = writer(rep.resolve("rename-log.txt"))) { rn.log.forEach(w::println); }
        long fr = rn.log.stream().filter(s -> s.startsWith("field")).count(), mr = rn.log.size() - fr;
        System.out.printf("renamed fields: %d, renamed methods/families: %d, classes moved: %d%n", fr, mr, rn.classMap.size());
    }

    static PrintWriter writer(Path p) throws IOException {
        return new PrintWriter(Files.newBufferedWriter(p, StandardCharsets.UTF_8));
    }

    static String escape(String s) {
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '\n') b.append("\\n");
            else if (ch == '\r') b.append("\\r");
            else if (ch == '\t') b.append("\\t");
            else if (ch == '\\') b.append("\\\\");
            else if (ch < 0x20 || ch == 0x7f) b.append(String.format("\\u%04x", (int) ch));
            else b.append(ch);
        }
        return b.toString();
    }
}
