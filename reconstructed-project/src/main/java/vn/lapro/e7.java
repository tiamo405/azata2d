package vn.lapro;

public final class e7 {
    public static int e_int;
    public static long X;
    public static boolean Q;
    public static boolean w_boolean = true;
    public static boolean i_boolean;
    public static boolean W = true;
    public static boolean a_boolean = true;
    public static boolean G;
    public static long t_long;
    public static long N;
    public static int[] R;
    public static boolean m_boolean;

    private e7() {
    }

    public static void m() {
        t_long = System.currentTimeMillis();
    }

    public static void O() {
        N = System.currentTimeMillis();
    }

    public static void N() {
        String var0;
        if ((var0 = qm.P("diamond_config")) != null) {
            try {
                t6 var3;
                if ((var3 = new t6(var0)).V_boolean("autoSell")) {
                    w_boolean = var3.G("autoSell");
                }

                if (var3.V_boolean("removeKCX")) {
                    _d.s8_boolean = var3.G("removeKCX");
                }

                if (var3.V_boolean("removeNHB")) {
                    _d.sn_boolean = var3.G("removeNHB");
                }

                if (var3.V_boolean("resetTimer")) {
                    W = var3.G("resetTimer");
                }

                if (var3.V_boolean("deleteKCX")) {
                    a_boolean = var3.G("deleteKCX");
                }

                if (var3.V_boolean("deleteNHB")) {
                    G = var3.G("deleteNHB");
                }

                int var4;
                if (var3.V_boolean("sellInterval") && (var4 = var3.O("sellInterval")) > 0) {
                    e_int = var4;
                }
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }
    }

    public static void W() {
        try {
            t6 var0;
            (var0 = new t6()).g("autoSell", w_boolean);
            var0.g("removeKCX", _d.s8_boolean);
            var0.g("removeNHB", _d.sn_boolean);
            var0.g("resetTimer", W);
            var0.g("deleteKCX", a_boolean);
            var0.g("deleteNHB", G);
            var0.k("sellInterval", e_int);
            qm.N("diamond_config", var0.toString());
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    static {
        long var2 = 4058625703493573132L;
        long var10002 = 7299967956199479814L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        e_int = (int)var0;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
