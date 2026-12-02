package vn.lapro;

import java.util.Vector;

public final class wx implements hm {
    public static boolean i_boolean;
    private int O;
    public static boolean D;
    public static String[] L;
    public static String Z;
    public static boolean A;
    public static int K;
    public static String T;
    public static boolean I;
    public static Vector h_Vector = new Vector();
    public static boolean n_boolean = false;
    public static boolean X = false;
    public static String x_String = "";
    public static int d_int = 0;

    public wx(int var1) {
        this.O = var1;
    }

    public final void l() {
        switch (this.O) {
            case 1:
                Vector var2;
                (var2 = new Vector()).addElement(new li("Auto tìm npc", new s3(this)));
                var2.addElement(new li("NPC Shortcut", new sd(this)));
                var2.addElement(new li("Vào khu trống", new wx(3)));
                var2.addElement(new li("Báo danh sự kiện", new wx(4)));
                __.G().b(var2, 2);
                return;
            case 2:
                vo.B("Bạn nên tắt auto tìm npc trước khi thực hiện các thao tác khác nhé");
                if (D = !D) {
                    (ti.w_hx = new hx()).setPriority(4);
                    ti.w_hx.start();
                    return;
                } else {
                    try {
                        ti.w_hx.interrupt();
                        return;
                    } catch (Exception var3) {
                        return;
                    }
                }
            case 3:
                m9.T = 300;
                m9.m_int = 100;
                sr.S().B(12, -1);
                return;
            case 4:
                if (m9.r_int == 0) {
                    sr.S().d(T);
                    return;
                }

                if (GameMidlet.a_int == 9) {
                    m9.T = 300;
                    m9.m_int = 100;
                    sr.S().B(0, -1);
                } else {
                    _w.S().o_int = 0;
                    m9.T = 300;
                    m9.m_int = 100;
                    sa.r().D(9);
                }

                A = !kn.P;
                return;
            case 5:
                this.K();
                return;
            case 6:
                if (n_boolean = !n_boolean) {
                    D("auto đánh boss");
                }

                return;
            case 7:
                if (X = !X) {
                    D("auto use rotate code");
                }

                return;
        }
    }

    private void K() {
        _b var2 = _b.v("Cài đặt event");
        String[] var10000;
        if (Z == null) {
            var10000 = new String[0];
        } else {
            c2.X();
            String var4 = ";";
            String var3 = Z;
            Vector var5 = new Vector();
            if (!var3.endsWith(var4)) {
                var3 = var3 + var4;
            }

            int var6 = 0;

            for (int var7 = var3.indexOf(var4); var7 != -1; var7 = var3.indexOf(var4, var6)) {
                var5.addElement(var3.substring(var6, var7));
                var6 = var7 + var4.length();
            }

            String[] var14 = new String[var5.size()];
            var5.copyInto(var14);
            var10000 = var14;
        }

        String[] var9 = var10000;
        boolean var10 = false;

        for (int var12 = 0; var12 < var9.length; var12++) {
            if (var9[var12].length() > 0) {
                var10 = true;
                break;
            }
        }

        if (var10) {
            var2.A("Tìm NPC nào?");

            for (int var13 = 0; var13 < var9.length; var13++) {
                if (var9[var13].length() > 0) {
                    var2.v(var9[var13], "npc" + var13, h_Vector.contains(var9[var13]));
                }
            }
        }

        var2.A("Auto");
        var2.v("Auto đánh boss", "boss", n_boolean);
        var2.v(x_String, "rotate", X);
        var2.v("Tự kết nối lại", "autoLogin", I);
        var2.A("Thông số");
        var2.f("Delay chuyển khu", "roam", 2500, 6000, 500, K, "ms");
        q1 var11 = new q1(this, var2, var9);
        var2.l_hm = var11;
        var2.y();
    }

    private static void D(String var0) {
        String var1;
        vo.B(
            var1 = "Bạn đã khởi động chức năng "
                + var0
                + ". Auto này sẽ chặn hết tất cả thông báo cho đến khi bạn tắt auto tìm npc!. Bạn nên tắt auto tìm npc trước khi thực hiện các thao tác khác nhé"
        );
        vo.I(var1);
    }

    static void y(wx var0, _b var1, String[] var2) {
        String[] var5 = var2;
        _b var4 = var1;
        n_boolean = var1.c("boss", n_boolean);
        X = var1.c("rotate", X);
        I = var1.c("autoLogin", I);

        for (int var6 = 0; var6 < var5.length; var6++) {
            if (var5[var6].length() != 0) {
                if (var4.c("npc" + var6, true)) {
                    if (!h_Vector.contains(var5[var6])) {
                        h_Vector.addElement(var5[var6]);
                    }
                } else {
                    h_Vector.removeElement(var5[var6]);
                }
            }
        }

        K = var4.p("roam", K);
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
