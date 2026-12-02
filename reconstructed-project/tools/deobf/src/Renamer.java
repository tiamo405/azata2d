import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.*;

/**
 * Computes the minimum renames needed so that the bytecode can be expressed as legal Java source:
 *  - default-package classes move to {@link #targetPackage} (a named-package class cannot import them);
 *  - fields: unique per class, no hiding of inherited fields, no clash with class simple names;
 *  - methods: no two visible methods with the same Java signature but different return type or
 *    static/instance/private kind (ZKM "aggressive overloading").
 * Override families (union-find) are renamed as a unit; families containing a library method are fixed.
 * Original names are kept whenever they are already legal.
 */
final class Renamer extends Remapper implements Opcodes {
    final Hier h;
    final String targetPackage;
    final Map<String, String> classMap = new TreeMap<>();
    final Map<String, String> fieldMap = new TreeMap<>();   // owner.name:desc -> new
    final Map<String, String> methodMap = new TreeMap<>();  // owner.name desc -> new (declarations only)
    final List<String> log = new ArrayList<>();

    // union-find over method keys
    private final Map<String, String> parent = new HashMap<>();
    private final Set<String> fixedRoots = new HashSet<>();
    private final Map<String, String> familyName = new HashMap<>(); // root -> new name

    Renamer(Hier h, String targetPackage) { this.h = h; this.targetPackage = targetPackage; }

    static String key(String owner, String name, String desc) { return owner + "." + name + desc; }

    private String find(String k) {
        String p = parent.get(k);
        if (p == null) { parent.put(k, k); return k; }
        if (p.equals(k)) return k;
        String r = find(p);
        parent.put(k, r);
        return r;
    }

    private void union(String a, String b) {
        String ra = find(a), rb = find(b);
        if (ra.equals(rb)) return;
        boolean fixed = fixedRoots.remove(ra) | fixedRoots.remove(rb);
        parent.put(ra, rb);
        if (fixed) fixedRoots.add(rb);
    }

    private static boolean isVirtual(MethodNode m) {
        return (m.access & (ACC_STATIC | ACC_PRIVATE)) == 0 && !m.name.startsWith("<");
    }

    // ---------------------------------------------------------------- classes

    void planClasses() {
        for (String n : h.app.keySet()) {
            if (n.indexOf('/') < 0) classMap.put(n, targetPackage + "/" + n);
        }
    }

    @Override
    public String map(String internalName) {
        String m = classMap.get(internalName);
        return m != null ? m : internalName;
    }

    // ---------------------------------------------------------------- methods

    void planMethods() {
        // 1. override families
        for (ClassNode c : h.app.values()) {
            for (MethodNode m : c.methods) {
                if (!isVirtual(m)) continue;
                String k = key(c.name, m.name, m.desc);
                find(k);
                for (String a : h.ancestors(c.name)) {
                    ClassNode ac = h.get(a);
                    MethodNode am = Hier.method(ac, m.name, m.desc);
                    if (am == null || !isVirtual(am)) continue;
                    if (!h.isApp(a) && !Hier.libInheritable(am.access)) continue;
                    String ak = key(a, am.name, am.desc);
                    if (!h.isApp(a)) { find(ak); fixedRoots.add(find(ak)); }
                    union(k, ak);
                }
            }
            if (Hier.isInterface(c)) continue;
            // interface methods implemented by a superclass method
            for (String a : h.ancestors(c.name)) {
                ClassNode ic = h.get(a);
                if (ic == null || !Hier.isInterface(ic)) continue;
                for (MethodNode im : ic.methods) {
                    if (!isVirtual(im)) continue;
                    for (String s : prepend(c.name, h.superChain(c.name))) {
                        MethodNode sm = Hier.method(h.get(s), im.name, im.desc);
                        if (sm != null && isVirtual(sm)) {
                            String ik = key(a, im.name, im.desc), sk = key(s, sm.name, sm.desc);
                            if (!h.isApp(a)) { find(ik); fixedRoots.add(find(ik)); }
                            if (!h.isApp(s)) { find(sk); fixedRoots.add(find(sk)); }
                            union(sk, ik);
                            break;
                        }
                    }
                }
            }
        }
        // 2. resolve Java-signature conflicts until fixpoint
        for (int round = 0; round < 20; round++) {
            List<List<Entry>> conflicts = findMethodConflicts();
            if (conflicts.isEmpty()) return;
            Set<String> touched = new HashSet<>(), renamed = new HashSet<>();
            for (List<Entry> g : conflicts) {
                // keeper: a library entry if present, else the one declared highest in the hierarchy
                List<Entry> sorted = new ArrayList<>(g);
                sorted.sort(Comparator.comparing((Entry e) -> !e.fixed())
                        .thenComparingInt(e -> h.ancestors(e.owner).size())
                        .thenComparing(e -> e.owner).thenComparing(e -> e.m.desc));
                Entry keeper = sorted.get(0);
                if (renamed.contains(keeper.renameId())) continue; // keeper renamed in another group: re-check next round
                touched.add(keeper.renameId());
                for (Entry e : sorted.subList(1, sorted.size())) {
                    if (e.fixed() || e.renameId().equals(keeper.renameId())) continue;
                    if (!touched.add(e.renameId())) continue;
                    renamed.add(e.renameId());
                    boolean sameRet = Type.getReturnType(e.m.desc).equals(Type.getReturnType(keeper.m.desc));
                    String base = e.origName() + "_" + (sameRet ? (e.isStatic() ? "static" : e.isPrivate() ? "private" : "virtual")
                            : simple(Type.getReturnType(e.m.desc)));
                    String nn = round == 0 ? base : base + (round + 1);
                    e.setName(nn);
                    log.add("method " + e.owner + "." + e.m.name + e.m.desc + " -> " + nn + "  (conflict with " + keeper + ")");
                }
            }
        }
        throw new IllegalStateException("method conflicts did not converge: " + findMethodConflicts());
    }

    private static List<String> prepend(String a, List<String> l) { List<String> r = new ArrayList<>(); r.add(a); r.addAll(l); return r; }

    final class Entry {
        final String owner; final MethodNode m;
        Entry(String owner, MethodNode m) { this.owner = owner; this.m = m; }
        boolean isStatic() { return (m.access & ACC_STATIC) != 0; }
        boolean isPrivate() { return (m.access & ACC_PRIVATE) != 0; }
        boolean fixed() { return !h.isApp(owner) || (isVirtual(m) && fixedRoots.contains(find(key(owner, m.name, m.desc)))); }
        String renameId() { return isVirtual(m) ? "F:" + find(key(owner, m.name, m.desc)) : "M:" + key(owner, m.name, m.desc); }
        String origName() { return m.name; }
        String name() {
            if (!h.isApp(owner)) return m.name;
            if (isVirtual(m)) { String n = familyName.get(find(key(owner, m.name, m.desc))); return n != null ? n : m.name; }
            String n = methodMap.get(key(owner, m.name, m.desc));
            return n != null ? n : m.name;
        }
        void setName(String n) {
            if (isVirtual(m)) familyName.put(find(key(owner, m.name, m.desc)), n);
            else methodMap.put(key(owner, m.name, m.desc), n);
        }
        @Override public String toString() { return owner + "." + m.name + m.desc + "=" + name(); }
    }

    private static String describe(List<Entry> g) { return g.toString(); }

    /** Groups of visible methods in some class that would be illegal in Java source. */
    List<List<Entry>> findMethodConflicts() {
        List<List<Entry>> out = new ArrayList<>();
        Set<String> seenGroups = new HashSet<>();
        for (ClassNode c : h.app.values()) {
            List<Entry> visible = new ArrayList<>();
            for (MethodNode m : c.methods) if (!m.name.startsWith("<")) visible.add(new Entry(c.name, m));
            for (String a : h.ancestors(c.name)) {
                ClassNode ac = h.get(a);
                if (ac == null) continue;
                for (MethodNode m : ac.methods) {
                    if (m.name.startsWith("<") || (m.access & ACC_PRIVATE) != 0) continue;
                    if (!h.isApp(a) && !Hier.libInheritable(m.access)) continue;
                    if (Hier.isInterface(ac) && (m.access & ACC_STATIC) != 0) continue;
                    visible.add(new Entry(a, m));
                }
            }
            Map<String, List<Entry>> bySig = new HashMap<>();
            for (Entry e : visible) {
                String sig = e.name() + e.m.desc.substring(0, e.m.desc.indexOf(')') + 1);
                bySig.computeIfAbsent(sig, k -> new ArrayList<>()).add(e);
            }
            for (List<Entry> g : bySig.values()) {
                if (g.size() < 2) continue;
                boolean bad = false;
                for (int i = 0; i < g.size() && !bad; i++)
                    for (int j = i + 1; j < g.size() && !bad; j++)
                        bad = !compatible(g.get(i), g.get(j), c.name);
                if (!bad) continue;
                List<String> ids = new ArrayList<>();
                for (Entry e : g) ids.add(e.renameId());
                Collections.sort(ids);
                if (seenGroups.add(String.join("|", ids))) out.add(g);
            }
        }
        return out;
    }

    private boolean compatible(Entry x, Entry y, String inClass) {
        if (!x.m.desc.equals(y.m.desc)) return false;                  // differs only in return type
        if (x.isStatic() != y.isStatic()) return false;                // static vs instance
        if (x.isPrivate() || y.isPrivate()) return false;              // private vs inherited (or two privates)
        if (x.isStatic() && x.owner.equals(y.owner)) return false;
        return true;
    }

    @Override
    public String mapMethodName(String owner, String name, String desc) {
        if (name.startsWith("<")) return name;
        String decl = h.resolveMethod(owner, name, desc);
        if (decl == null || !h.isApp(decl)) return name;
        MethodNode m = Hier.method(h.get(decl), name, desc);
        if (isVirtual(m)) {
            String n = familyName.get(find(key(decl, name, desc)));
            return n != null ? n : name;
        }
        String n = methodMap.get(key(decl, name, desc));
        return n != null ? n : name;
    }

    // ---------------------------------------------------------------- fields

    void planFields(Set<String> reserved) {
        // supers first so inherited names are final when a subclass is processed
        List<ClassNode> order = new ArrayList<>(h.app.values());
        order.sort(Comparator.comparingInt((ClassNode c) -> h.ancestors(c.name).size()).thenComparing(c -> c.name));
        for (ClassNode c : order) {
            Set<String> inherited = new HashSet<>();
            for (String a : h.ancestors(c.name)) {
                ClassNode ac = h.get(a);
                if (ac == null) continue;
                for (FieldNode f : ac.fields) {
                    if ((f.access & ACC_PRIVATE) != 0) continue;
                    if (!h.isApp(a) && !Hier.libInheritable(f.access)) continue;
                    inherited.add(fieldName(a, f));
                }
            }
            Map<String, Integer> count = new HashMap<>();
            for (FieldNode f : c.fields) count.merge(f.name, 1, Integer::sum);
            Set<String> taken = new HashSet<>(inherited);
            taken.addAll(reserved);
            for (FieldNode f : c.fields) if (count.get(f.name) == 1 && !inherited.contains(f.name) && !reserved.contains(f.name)) taken.add(f.name);
            for (FieldNode f : c.fields) {
                String why = count.get(f.name) > 1 ? "duplicate name in class"
                        : inherited.contains(f.name) ? "hides inherited field"
                        : reserved.contains(f.name) ? "obscures class/package name" : null;
                if (why == null) continue;
                String base = f.name + "_" + simple(Type.getType(f.desc));
                String nn = base;
                for (int i = 2; taken.contains(nn); i++) nn = base + i;
                taken.add(nn);
                fieldMap.put(c.name + "." + f.name + ":" + f.desc, nn);
                log.add("field " + c.name + "." + f.name + ":" + f.desc + " -> " + nn + "  (" + why + ")");
            }
        }
    }

    private String fieldName(String owner, FieldNode f) {
        String n = fieldMap.get(owner + "." + f.name + ":" + f.desc);
        return n != null ? n : f.name;
    }

    @Override
    public String mapFieldName(String owner, String name, String desc) {
        String decl = h.resolveField(owner, name, desc);
        if (decl == null || !h.isApp(decl)) return name;
        String n = fieldMap.get(decl + "." + name + ":" + desc);
        return n != null ? n : name;
    }

    // ---------------------------------------------------------------- util

    static String simple(Type t) {
        switch (t.getSort()) {
            case Type.ARRAY: {
                String e = simple(t.getElementType());
                int d = t.getDimensions();
                return e + "Arr" + (d > 1 ? String.valueOf(d) : "");
            }
            case Type.OBJECT: {
                String n = t.getInternalName();
                return n.substring(n.lastIndexOf('/') + 1).replace('$', '_');
            }
            default: return t.getClassName();
        }
    }
}
