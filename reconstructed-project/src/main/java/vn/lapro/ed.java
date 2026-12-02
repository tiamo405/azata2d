package vn.lapro;

public final class ed {
    public static boolean K;
    public static boolean C;
    public static boolean b_boolean;
    public static boolean P;
    public static boolean y_boolean = true;
    public static boolean n_boolean = true;
    public static boolean J = true;
    public static boolean X = true;

    private ed() {
    }

    public static void U() {
        String var0;
        if ((var0 = qm.P("auto_config")) != null) {
            try {
                t6 var3;
                if ((var3 = new t6(var0)).V_boolean("farm")) {
                    y_boolean = var3.G("farm");
                }

                if (var3.V_boolean("coin")) {
                    K = var3.G("coin");
                }

                if (var3.V_boolean("fishing")) {
                    C = var3.G("fishing");
                }

                if (var3.V_boolean("love")) {
                    J = var3.G("love");
                }

                if (var3.V_boolean("report")) {
                    n_boolean = var3.G("report");
                }

                if (var3.V_boolean("egg")) {
                    P = var3.G("egg");
                }

                if (var3.V_boolean("dragon")) {
                    b_boolean = var3.G("dragon");
                }

                if (var3.V_boolean("idleDim")) {
                    X = var3.G("idleDim");
                }

                int var4;
                if (var3.V_boolean("delay") && (var4 = var3.O("delay")) >= 30 && var4 <= 90) {
                    r.j_short = (short)var4;
                }
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }
    }

    public static void D() {
        try {
            t6 var0;
            (var0 = new t6()).g("farm", y_boolean);
            var0.g("coin", K);
            var0.g("fishing", C);
            var0.g("love", J);
            var0.g("report", n_boolean);
            var0.g("egg", P);
            var0.g("dragon", b_boolean);
            var0.g("idleDim", X);
            var0.k("delay", r.j_short);
            qm.N("auto_config", var0.toString());
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
