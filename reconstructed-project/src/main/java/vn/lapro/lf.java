package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lf extends li {
    private m6 V;
    private mi Q;
    private mh Z;

    lf(m6 var1, mi var2, mh var3) {
        super(null, null);
        this.V = var1;
        this.Q = var2;
        this.Z = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.V.B(var1, _z.q_int / 2, 37 * _9.j_int, true);
        if (this.Q != null) {
            this.Q.N(var1, _z.q_int / 2 + 15 * _9.j_int, 37 * _9.j_int, this.V.R);
        }

        label50: {
            int var8 = 40 * _9.j_int;
            var3 = 15 * _9.j_int;
            vo.GO.R(var1, cx.BU + this.V.S, 0, var8, 0);
            vo.GO.R(var1, "ID: " + this.V.Y, 0, var2 = var8 + var3, 0);
            mr var4;
            StringBuffer var5;
            String var10000;
            if (this.V.Y == GameMidlet.a_m6.Y) {
                if (GameMidlet.a_cv.z_short <= 0 && GameMidlet.a_cv.O <= 0) {
                    break label50;
                }

                var4 = vo.GO;
                var5 = new StringBuffer(String.valueOf(cx.Jf[0])).append(GameMidlet.a_cv.z_short).append(" + ").append(GameMidlet.a_cv.O);
                var10000 = "%";
            } else {
                if (this.V.kW <= 0 && this.V.Q <= 0) {
                    break label50;
                }

                var4 = vo.GO;
                var5 = new StringBuffer(String.valueOf(cx.Jf[0])).append(this.V.kW).append(" + ");
                var10000 = this.V.Q > 0 ? this.V.Q + "%" : "";
            }

            String var6 = var10000;
            var4.R(var1, var5.append(var6).toString(), 0, var2 += var3, 0);
        }

        if (this.V.k3_short > 0 || this.V.o_byte > 0) {
            vo.GO.R(var1, cx.Jf[1] + this.V.k3_short + " + " + (this.V.o_byte > 0 ? this.V.o_byte + "%" : ""), 0, var2 += var3, 0);
        }

        int var11 = 0;
        if (this.Z.N > 125 * _9.j_int) {
            this.Z.R(100 * _9.j_int);
            if (this.Z.t_int >= 0) {
                var11 = this.Z.t_int;
            }
        }

        int var12;
        vo.GO.R(var1, this.Z.i_String, 0 - var11, var12 = var2 + var3, 0);
        if (d9.x_boolean) {
            vo.GO.R(var1, cx.J2 + this.V.kQ[3] + cx.J(), 0, var12 + var3, 0);
        }
    }
}
