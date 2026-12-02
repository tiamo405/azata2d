package vn.lapro;

import java.util.Vector;

final class vv implements Runnable {
    private final vr B;
    private static long b_long;

    vv(vr var1) {
        this.B = var1;
    }

    public final void run() {
        try {
            sa.r().T(0);
            sa.r().F(41, (byte)0, 0);
            Thread.sleep(b_long);
            vo.p();
            _1.Z().K(0, 0);
            vr var2 = this.B;
            t6 var3 = new t6();

            try {
                var3.g("name", GameMidlet.a_m6.S);
                var3.g("level", new qk().k(GameMidlet.a_cv.z_short).k(GameMidlet.a_cv.O));
                eu var4 = eu.v();
                var3.g("container", new qk().k(var4.D()).k(var4.A()));
                var3.g("farming", new qk().k(var4.X()).k(var4.u()).k(var4.n()).k(var4.j()));
                var3.g("balance", new t6().k("xu", GameMidlet.a_m6.kQ[0]).k("luong", GameMidlet.a_m6.kQ[2]).k("luongKhoa", GameMidlet.a_m6.k5_int));
                qk var13 = new qk();
                if (!l_.L.equals("")) {
                    String var6 = "\n";
                    String var5 = l_.L;
                    Vector var7 = new Vector();
                    String var8 = var6;
                    if (!var5.endsWith(var6)) {
                        var5 = var5 + var6;
                    }

                    int var9 = 0;

                    for (int var16 = var5.indexOf(var6); var16 != -1; var16 = var5.indexOf(var8, var9)) {
                        var7.addElement(var5.substring(var9, var16));
                        var9 = var16 + var8.length();
                    }

                    String[] var17 = new String[var7.size()];
                    var7.copyInto(var17);
                    String[] var14 = var17;

                    for (int var18 = 0; var18 < var14.length; var18++) {
                        if (var14[var18].startsWith(" - Đá ngũ sắc") || var14[var18].startsWith(" - Thẻ quay") || var14[var18].startsWith(" - Thẻ fan")) {
                            var13.c(var14[var18].substring(3));
                        }
                    }
                }

                var3.g("details", var13);
                qk var15 = new qk();
                l_.Q(var2.k_l_, l_.n_Vector, var15);
                l_.Q(var2.k_l_, GameMidlet.a_m6.kS, var15);
                l_.Q(var2.k_l_, l_.g_Vector, var15);
                l_.Q(var2.k_l_, l_.l_Vector, var15);
                var3.g("newItems", var15);
                var3.G(1);
                vo.D();
                new Thread(new ka(var3.toString(), AppConfig.get("ezway.generate.url", "https://img.ezway.mobi/api/generate"), "generateImage", new qw(var2))).start();
            } catch (kd var11) {
                var11.printStackTrace();
                return;
            }
        } catch (InterruptedException var12) {
        }
    }

    private static kd a(kd var0) {
        return var0;
    }

    static {
        long var0 = 8629994603067283104L;
        long var10002 = 8629994603067282760L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
