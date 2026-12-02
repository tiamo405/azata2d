package vn.lapro;

public final class d5 {
    public static String[] W = new String[]{
        "Theo cửa đông", "Theo cửa ít", "Cố định Tài", "Cố định Xỉu", "Theo cầu bệt", "Bẻ cầu bệt", "Cầu 1-1", "Lặp cửa cuối", "Theo cầu ngắn", "Bẻ liên tục"
    };
    public static String[] z_StringArr = new String[]{
        "Cố định", "Gấp thếp (x2)", "Fibonacci", "D'Alembert", "Paroli", "1-3-2-6", "Labouchere", "Oscar's Grind"
    };
    public static int K;
    public static int p_int = 1;
    public static int E = (int)-4853679121722497264L;
    public static int G = (int)-8288152876769869821L;
    public static int Q = (int)-7070197308079472634L;
    public static int w_int;
    public static int o_int;
    public static int M = (int)-7278822260696153912L;
    public static boolean t_boolean;

    private d5() {
    }

    public static void H() {
        String var0;
        if ((var0 = qm.P("taixiu_config")) != null) {
            try {
                t6 var4;
                if ((var4 = new t6(var0)).V_boolean("side")) {
                    int var1;
                    K = (var1 = var4.O("side")) < 0 ? 0 : (var1 >= W.length ? 0 : var1);
                }

                if (var4.V_boolean("money")) {
                    int var5;
                    p_int = (var5 = var4.O("money")) < 0 ? 1 : (var5 >= z_StringArr.length ? 1 : var5);
                }

                if (var4.V_boolean("bet")) {
                    E = var4.O("bet");
                }

                if (var4.V_boolean("streak")) {
                    int var6;
                    G = (var6 = var4.O("streak")) < 2 ? 2 : var6;
                }

                if (var4.V_boolean("stop")) {
                    int var7;
                    Q = (var7 = var4.O("stop")) < 0 ? 0 : var7;
                }

                if (var4.V_boolean("take")) {
                    w_int = var4.O("take");
                }

                if (var4.V_boolean("rounds")) {
                    int var8;
                    o_int = (var8 = var4.O("rounds")) < 0 ? 0 : var8;
                }

                if (var4.V_boolean("mult")) {
                    int var9;
                    M = (var9 = var4.O("mult")) < 100 ? 100 : (var9 > 1000 ? 1000 : var9);
                }
            } catch (Exception var3) {
            }
        }
    }

    public static void w() {
        try {
            t6 var0;
            (var0 = new t6()).k("side", K);
            var0.k("money", p_int);
            var0.k("bet", E);
            var0.k("streak", G);
            var0.k("stop", Q);
            var0.k("take", w_int);
            var0.k("rounds", o_int);
            var0.k("mult", M);
            qm.N("taixiu_config", var0.toString());
        } catch (Exception var1) {
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
