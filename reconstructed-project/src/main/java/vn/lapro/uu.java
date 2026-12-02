package vn.lapro;

import java.util.Vector;

public final class uu {
    private static Vector Q = new Vector();

    private uu() {
    }

    public static int J() {
        return Q.size();
    }

    public static ki m(int var0) {
        return (ki)Q.elementAt(var0);
    }

    public static ki D(String var0) {
        if (var0 == null) {
            return null;
        } else {
            for (int var1 = 0; var1 < Q.size(); var1++) {
                ki var2;
                if ((var2 = (ki)Q.elementAt(var1)).C(var0)) {
                    return var2;
                }
            }

            return null;
        }
    }

    public static void q(ki var0) {
        Q.addElement(var0);
        t();
    }

    public static void s(ki var0) {
        Q.removeElement(var0);
        t();
    }

    public static void D() {
        b();
    }

    public static void t() {
        qk var0 = new qk();

        try {
            for (int var1 = 0; var1 < Q.size(); var1++) {
                ki var2 = (ki)Q.elementAt(var1);
                t6 var3;
                (var3 = new t6()).g("user", var2.b_String);
                var3.g("pass", var2.j_String);
                var3.t("lastUsed", var2.r_long);
                var0.c(var3);
            }
        } catch (kd var4) {
            var4.printStackTrace();
            return;
        }

        tn.b("listacc", var0.toString());
    }

    private static void b() {
        Q.removeAllElements();
        String var0;
        if ((var0 = tn.R("listacc")) != null) {
            try {
                qk var9 = new qk(var0);

                for (int var2 = 0; var2 < var9.Q.size(); var2++) {
                    t6 var3;
                    Object var12;
                    ki var10000;
                    if ((var3 = (var12 = var9.y(var2)) instanceof t6 ? (t6)var12 : null) == null) {
                        var10000 = null;
                    } else {
                        String var11;
                        if ((var11 = var3.b("user", "")).length() == 0) {
                            var10000 = null;
                        } else {
                            ((ki)(var12 = new ki(var11, var3.b("pass", "")))).r_long = var3.A("lastUsed", 0L);
                            var10000 = (ki)var12;
                        }
                    }

                    ki var10 = var10000;
                    if (var10000 != null) {
                        Q.addElement(var10);
                    }
                }
            } catch (kd var7) {
                String[] var4 = qu.E(var0, mp.t_StringArr[0]);

                for (int var5 = 0; var5 < var4.length; var5++) {
                    String[] var8;
                    if ((var8 = qu.E(var4[var5], mp.t_StringArr[1])).length != 0 && var8[0].trim().length() != 0) {
                        String var1 = var8.length > 1 ? var8[1] : "";
                        if (D(var8[0]) == null) {
                            Q.addElement(new ki(var8[0], var1));
                        }
                    }
                }

                t();
            }
        }
    }

    static {
        b();
    }

    private static kd a(kd var0) {
        return var0;
    }
}
