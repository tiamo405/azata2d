import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** Class hierarchy over application classes plus library (API) jars. */
final class Hier implements Opcodes {
    final Map<String, ClassNode> app;
    private final Map<String, ClassNode> lib = new HashMap<>();
    private final List<ZipFile> libJars = new ArrayList<>();
    private final Map<String, List<String>> ancestorsCache = new HashMap<>();

    Hier(Map<String, ClassNode> app, List<Path> libs) throws IOException {
        this.app = app;
        for (Path p : libs) libJars.add(new ZipFile(p.toFile()));
    }

    boolean isApp(String name) { return app.containsKey(name); }

    ClassNode get(String name) {
        ClassNode c = app.get(name);
        if (c != null) return c;
        if (lib.containsKey(name)) return lib.get(name);
        ClassNode found = null;
        for (ZipFile z : libJars) {
            ZipEntry e = z.getEntry(name + ".class");
            if (e == null) continue;
            try (InputStream in = z.getInputStream(e)) {
                found = new ClassNode();
                new ClassReader(in).accept(found, ClassReader.SKIP_CODE);
            } catch (IOException ex) { throw new RuntimeException(ex); }
            break;
        }
        lib.put(name, found);
        return found;
    }

    List<String> directSupers(String name) {
        ClassNode c = get(name);
        List<String> r = new ArrayList<>();
        if (c == null) return r;
        if (c.superName != null) r.add(c.superName);
        r.addAll(c.interfaces);
        return r;
    }

    /** All proper ancestors (classes and interfaces), nearest first. */
    List<String> ancestors(String name) {
        List<String> cached = ancestorsCache.get(name);
        if (cached != null) return cached;
        LinkedHashSet<String> out = new LinkedHashSet<>();
        Deque<String> q = new ArrayDeque<>(directSupers(name));
        while (!q.isEmpty()) {
            String s = q.poll();
            if (out.add(s)) q.addAll(directSupers(s));
        }
        List<String> r = new ArrayList<>(out);
        ancestorsCache.put(name, r);
        return r;
    }

    List<String> superChain(String name) {
        List<String> r = new ArrayList<>();
        ClassNode c = get(name);
        while (c != null && c.superName != null) { r.add(c.superName); c = get(c.superName); }
        return r;
    }

    /** Every Throwable subclass known from the application and the library jars. */
    Set<String> allThrowables() {
        Set<String> r = new TreeSet<>();
        List<String> names = new ArrayList<>(app.keySet());
        for (ZipFile z : libJars)
            for (Enumeration<? extends ZipEntry> e = z.entries(); e.hasMoreElements(); ) {
                String n = e.nextElement().getName();
                if (n.endsWith(".class")) names.add(n.substring(0, n.length() - 6));
            }
        for (String n : names)
            if (n.equals("java/lang/Throwable") || ancestors(n).contains("java/lang/Throwable")) r.add(n);
        return r;
    }

    static boolean isInterface(ClassNode c) { return (c.access & ACC_INTERFACE) != 0; }

    static MethodNode method(ClassNode c, String name, String desc) {
        if (c == null) return null;
        for (MethodNode m : c.methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
        return null;
    }

    static FieldNode field(ClassNode c, String name, String desc) {
        if (c == null) return null;
        for (FieldNode f : c.fields) if (f.name.equals(name) && f.desc.equals(desc)) return f;
        return null;
    }

    /** JVMS 5.4.3.2 field resolution; returns declaring class or null. */
    String resolveField(String owner, String name, String desc) {
        ClassNode c = get(owner);
        if (c == null) return null;
        if (field(c, name, desc) != null) return owner;
        for (String i : c.interfaces) { String r = resolveField(i, name, desc); if (r != null) return r; }
        return c.superName == null ? null : resolveField(c.superName, name, desc);
    }

    /** Method resolution (class chain first, then interfaces); returns declaring class or null. */
    String resolveMethod(String owner, String name, String desc) {
        if (owner.startsWith("[")) return null;
        for (String c = owner; c != null; ) {
            ClassNode cn = get(c);
            if (cn == null) break;
            if (method(cn, name, desc) != null) return c;
            c = cn.superName;
        }
        for (String a : ancestors(owner)) {
            ClassNode cn = get(a);
            if (cn != null && isInterface(cn) && method(cn, name, desc) != null) return a;
        }
        return null;
    }

    /** Is a library member visible to subclasses in another package? */
    static boolean libInheritable(int access) { return (access & (ACC_PUBLIC | ACC_PROTECTED)) != 0; }
}
