package vn.lapro;

public class h_ implements hm {
    private wy R;

    h_(wy var1) {
        this.R = var1;
    }

    public final void l() {
        sr.S().v(d9.TM.Y, this.R.n_short, 1);
    }

    public h_() {
    }

    public static void I(String var0) {
        GameMidlet.a_m6.q(100, var0, (byte)1);
    }

    public static int[] v(int[] var0, int var1) {
        if (var0 == null) {
            return new int[0];
        } else {
            int var3 = 0;

            for (int var4 = 0; var4 < var0.length; var4++) {
                if (var4 >= var1 && (var0[var4] == 2 || var0[var4] == 1)) {
                    var3++;
                }
            }

            int[] var7 = new int[var3];
            var3 = 0;

            for (int var5 = 0; var5 < var0.length; var5++) {
                if (var5 >= var1 && var0[var5] == 2) {
                    var7[var3++] = var5;
                }
            }

            for (int var8 = 0; var8 < var0.length; var8++) {
                if (var8 >= var1 && var0[var8] == 1) {
                    var7[var3++] = var8;
                }
            }

            return var7;
        }
    }
}
