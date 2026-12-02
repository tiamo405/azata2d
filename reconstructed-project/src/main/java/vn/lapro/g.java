package vn.lapro;

import java.util.Vector;

public class g implements q4 {
    private long R;

    g(uf var1, long var2) {
        super();
        this.R = var2; // bytecode stores this field before Object.<init>; equivalent (Object() calls nothing)
    }

    public final void T(String var1) {
        try {
            t6 var7;
            (var7 = vu.d("_getFishing", var1)).toString();
            if (!vu.b(var7, this.R)) {
                vo.I("Có lỗi xảy ra!");
            } else {
                t6 var3 = var7;
                if (var7.O("status") == 1) {
                    GameMidlet.a_m6.kK = true;
                    GameMidlet.a_m6.B = new int[3];

                    for (int var4 = 0; var4 < 3; var4++) {
                        GameMidlet.a_m6.B[var4] = ((Integer)var3.V("color2").h(var4)).intValue();
                    }
                } else {
                    GameMidlet.a_m6.kK = false;
                }

                vo.I(var7.Q("message"));
            }
        } catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public final void J() {
        vo.I("Kết nối thất bại hãy kiểm tra lại internet");
    }

    private g() {
    }

    public static boolean d(tq var0, int var1, Vector var2) {
        for (int var3 = 0; var3 < var2.size(); var3++) {
            mb var4;
            if (((m8)(var4 = (mb)var2.elementAt(var3))).Y != var1 && Math.abs(var4.H - var0.f_int) <= 2 && Math.abs(var4.G - var0.H) <= 2) {
                return true;
            }
        }

        return false;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
