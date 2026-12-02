package vn.lapro;

import java.util.Vector;

public final class kn implements hm {
    public static boolean P;
    public static String D = "Avatar/nTeamobi";
    public static long k_long;
    public static int t_int;
    public static int v_int;
    private int z_int;
    private static long b_long;

    public kn(int var1) {
        this.z_int = var1;
    }

    public final void l() {
        switch (this.z_int) {
            case 1:
                _b var2;
                (var2 = _b.v(mp.Z[0])).y(mp.Z[2], "delay", 5, 60, 2, v_int, mp.Z[3], null);
                var2.e(mp.Z[1], "text", qu.Z(D, "/n", "\n"), false, null);
                var2.i(mp.Z[4], new v_(this));
                tc var3 = new tc(this, var2);
                var2.l_hm = var3;
                var2.y();
            case 3:
            default:
                return;
            case 2:
                Vector var1;
                (var1 = new Vector()).addElement(new li(qu.v(!P), new kn(4)));
                var1.addElement(new li("Cài đặt", new kn(1)));
                __.G().b(var1, 2);
                return;
            case 4:
                if (P = !P) {
                    k_long = System.currentTimeMillis() - (long)(v_int * 1000) + b_long;
                    t_int = 0;
                }

                d9.P_d9().y("Đã " + qu.v(P) + " auto chat!");
        }
    }

    static {
        long var4 = 3128227876426117899L;
        long var10002 = -689069825680837874L ^ var4;
        byte var10001 = -1;
        long var2 = var10002;
        long var0 = 8606099290457328304L;
        var10002 = 8606099290457327960L ^ var0;
        var10001 = -1;
        b_long = var10002;
        v_int = (int)var2;
        String var13;
        if ((var13 = tn.R("autochat")) != null) {
            D = var13;
        }
    }
}
