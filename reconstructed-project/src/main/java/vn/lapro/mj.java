package vn.lapro;

public class mj implements hm {
    private String V;

    mj(String var1) {
        this.V = var1;
    }

    public final void l() {
        GameMidlet.a_void(this.V);
    }

    private mj() {
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
    public static boolean O(String var0) {
        if (var0 != null && to.i_t6 != null) {
            qk var2;
            int var3;
            try {
                var2 = to.i_t6.V("BlackUsers");
                var3 = 0;
            } catch (kd var6) {
                boolean var10001 = false;
                return false;
            }

            while (true) {
                try {
                    if (var3 >= var2.Q.size()) {
                        return false;
                    }

                    if (var2.P(var3).equalsIgnoreCase(var0)) {
                        return true;
                    }
                } catch (kd var5) {
                    boolean var7 = false;
                    return false;
                }

                var3++;
            }
        } else {
            return false;
        }
    }

    private static kd a(kd var0) {
        return var0;
    }
}
