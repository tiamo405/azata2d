package vn.lapro;

public final class o {
    public static boolean E;
    public static boolean k_boolean;
    public static boolean M;
    public static boolean j_boolean;
    public static boolean G;
    public static String g_String = "41:29,44:3,3:4,0:4,2:5,5:3";
    public static String Q = "50:10,56:10";
    public static String P = "54:10";
    public static String b_String = "23:5,14:5,10:5";
    public static int F;

    private o() {
    }

    public static void D() {
        String var0;
        if ((var0 = qm.P("farm_settings")) != null) {
            try {
                t6 var2;
                if ((var2 = new t6(var0)).V_boolean("plant")) {
                    E = var2.G("plant");
                }

                if (var2.V_boolean("buyAnimals")) {
                    k_boolean = var2.G("buyAnimals");
                }

                if (var2.V_boolean("buyFish")) {
                    M = var2.G("buyFish");
                }

                if (var2.V_boolean("cook")) {
                    j_boolean = var2.G("cook");
                }

                if (var2.V_boolean("stockpile")) {
                    G = var2.G("stockpile");
                }

                if (var2.V_boolean("plantList")) {
                    g_String = var2.Q("plantList");
                }

                if (var2.V_boolean("animalList")) {
                    Q = var2.Q("animalList");
                }

                if (var2.V_boolean("fishList")) {
                    P = var2.Q("fishList");
                }

                if (var2.V_boolean("cookList")) {
                    b_String = var2.Q("cookList");
                }

                if (var2.V_boolean("threshold")) {
                    F = var2.O("threshold");
                }
            } catch (Exception var1) {
                var1.printStackTrace();
            }
        }
    }

    public static void R() {
        try {
            t6 var0;
            (var0 = new t6()).g("plant", E);
            var0.g("buyAnimals", k_boolean);
            var0.g("buyFish", M);
            var0.g("cook", j_boolean);
            var0.g("stockpile", G);
            var0.g("plantList", g_String);
            var0.g("animalList", Q);
            var0.g("fishList", P);
            var0.g("cookList", b_String);
            var0.k("threshold", F);
            qm.N("farm_settings", var0.toString());
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    static {
        long var2 = 1201252457426863463L;
        long var10002 = 2063572222768724071L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        F = (int)var0;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
