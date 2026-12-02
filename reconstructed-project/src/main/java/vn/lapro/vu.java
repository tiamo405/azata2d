package vn.lapro;

import java.io.UnsupportedEncodingException;
import java.util.Vector;

public class vu implements hm {
    e V;
    private int Z;
    int W;
    int g_int;
    private static long b_long;

    vu(e var1, int var2, int var3, int var4) {
        this.V = var1;
        this.Z = var2;
        this.W = var3;
        this.g_int = var4;
    }

    public final void l() {
        wn var1 = k9.J(this.V.X);
        if (this.Z == GameMidlet.a_m6.Y && (!k9.Y(var1.A) || this.W != 0)) {
            if (this.W == 1) {
                Vector var2;
                (var2 = new Vector()).addElement(new li("Dùng 1 lần", new vg(this)));
                var2.addElement(new li("Nhập số lần", new cb(this)));
                var2.addElement(vo.Gp);
                vo.b("Bạn muốn sử dụng vật phẩm này?\n Có thể lựa chọn dùng 1 lần hoặc nhiều lần.", var2);
                return;
            }

            vo.U(cx.O[this.W], new v7(this.W, this.g_int, this.V));
        }
    }

    private vu() {
    }

    public static t6 Q(long var0) {
        t6 var2 = new t6();

        try {
            Runtime var3 = Runtime.getRuntime();
            var2.t("time", var0);
            var2.g("userName", _t.o().HD.L().trim());
            var2.t("memory", var3.totalMemory() / b_long);
            var2.g("providerAndClientType", _z.Q + ":" + _w.c_String);
            String var5 = System.getProperty("microedition.platform");
            var2.g("platform", var5 == null ? "null" : var5);
        } catch (kd var4) {
            var4.printStackTrace();
        }

        return var2;
    }

    public static t6 d(String var0, String var1) throws UnsupportedEncodingException, kd, sf {
        return new t6(new dh(tv.j(var0)).H(var1));
    }

    public static boolean b(t6 var0, long var1) throws kd {
        try {
            return var0.f("time") == var1;
        } catch (kd var3) {
            // server may send "time" missing/null/non-number: treat as mismatch so callers show their error message
            return false;
        }
    }

    public static void k(String var0, String var1, t6 var2, q4 var3) throws UnsupportedEncodingException, sf {
        var0 = new dh(tv.j(var0)).G(var2.toString());
        new Thread(new ka(var0, "http://upxu.net", var1, var3)).start();
    }

    private static kd a(kd var0) {
        return var0;
    }

    static {
        long var0 = 5473284239318713004L;
        long var10002 = 5473284239318714028L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
