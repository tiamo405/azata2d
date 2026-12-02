package vn.lapro;

import java.util.Vector;

public final class l_ implements hm {
    public static Vector g_Vector = new Vector();
    public static Vector l_Vector = new Vector();
    public static Vector n_Vector = new Vector();
    public static String L = "";

    public static void m() {
        g_Vector = l_Vector = n_Vector = new Vector();
        L = "";
    }

    public final void l() {
        Vector var1;
        (var1 = new Vector()).addElement(new li("Tạo ảnh", new vr(this)));
        var1.addElement(new li("Hướng dẫn", new k2(this)));
        __.G().b(var1, 1);
    }

    static void Q(l_ var0, Vector var1, qk var2) throws kd {
        qk var7 = var2;
        Vector var6 = var1;
        if (var1 != null) {
            for (int var8 = 0; var8 < var6.size(); var8++) {
                wn var4;
                if ((var4 = k9.J(((e)var6.elementAt(var8)).X)).n_short != 2135 && var4.n_short != 2136) {
                    if (var4.n_short >= 2000) {
                        var7.c(new t6().k("id", var4.n_short).g("name", var4.m_String).k("idImg", var4.S).k("type", var4.A));
                    } else {
                        kt var5 = k9.E[var4.S];
                        var7.c(
                            new t6()
                                .k("id", var4.n_short)
                                .g("name", var4.m_String)
                                .k("type", var4.A)
                                .g("sprite", new t6().k("image", var5.V).k("x", var5.w_short).k("y", var5.Z).k("width", var5.p_short).k("height", var5.U))
                        );
                    }
                }
            }
        }
    }
}
