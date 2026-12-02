package vn.lapro;

public final class ss implements hm {
    private int S;
    private int C;
    private int G;
    public static boolean W = false;

    public ss(String var1, int var2, int var3, int var4) {
        this.S = var2;
        this.C = var3;
        this.G = var4;
    }

    public final void l() {
        m6 var1;
        if ((var1 = m9.E(this.S)) != null && var1.S.equalsIgnoreCase("tho.kim.hoan") && this.C == 0) {
            if (this.G == 11) {
                new kr(this.S).S();
                return;
            }

            if (this.G == 12) {
                kr var2;
                (var2 = new kr(this.S)).S();
                var2.S();
                var2.S();
                sr.S().n(var2.R, 0, 5);
                return;
            }

            if (this.G == 7 || this.G == 8) {
                new Thread(new t4(this.G, this.S)).start();
                return;
            }
        }

        if (W) {
            vo.J.c("Số lượng: ", new s5(this), 1);
            vo.J.v_q5.F(true);
            vo.J.v_q5.M(String.valueOf("1"));
        } else {
            new StringBuffer().append(this.S).append("-").append(this.C).append("-").append(this.G).toString();
            sr.S().n(this.S, this.C, this.G);
        }
    }

    static int z(ss var0) {
        return var0.S;
    }

    static int Y(ss var0) {
        return var0.C;
    }

    static int e(ss var0) {
        return var0.G;
    }
}
