package vn.lapro;

public final class co implements hm {
    public static int r_int;

    private static int M(int var0) {
        return Math.abs(var0) > 100 ? 100 : Math.abs(var0);
    }

    public final void l() {
        vo.J.c(mp.X[1], new x(), 1);
        vo.J.v_q5.F(true);
        vo.J.v_q5.M(String.valueOf(r_int));
    }

    static int g(int var0) {
        return M(var0);
    }

    static {
        clinit_();
    }

    private static NumberFormatException a(NumberFormatException var0) {
        return var0;
    }

    private static void clinit_() {
        long var2 = 8318333060834396241L;
        long var10002 = -6602819659787138973L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        r_int = (int)var0;
        String var4;
        if ((var4 = tn.R(mp.d_StringArr[3])) != null) {
            try {
                r_int = M(Integer.parseInt(var4));
                return;
            } catch (NumberFormatException var5) {
                var5.printStackTrace();
            }
        }
    }
}
