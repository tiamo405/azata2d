package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class mv extends mf {
    private Image N;

    public mv(int var1, int var2, int var3) {
        super(var1, var2, var3, 0);
        cs.F("/home.av");
        this.N = cs.r("" + var1);
        if (this.N != null) {
            this.N.getWidth();
        }

        cs.V();
    }

    public final void S() {
    }

    public final void V(Graphics var1) {
        if (this.N == null) {
            super.E = k9.I((short)super.u_int).p_short;
            k9.J(var1, super.u_int, super.H * mb.P, super.G * mb.P, 33);
        } else {
            var1.drawImage(this.N, super.H * mb.P, super.G * mb.P, 33);
        }

        if (super.u_int == 846) {
            vo.GO.R(var1, String.valueOf(d9.G), super.H * mb.P, super.G * mb.P - 30 * mb.P, 2);
        } else {
            if (super.u_int == 1029 && _6.q_short != 0) {
                e6 var3 = _6.i(t1.C(_6.q_short).T);
                String var4 = "";
                int var5;
                if ((var5 = _6._U / 3600) > 0) {
                    var4 = var5 + ":";
                }

                int var6;
                if ((var6 = (_6._U - var5 * 3600) / 60) > 0 || var5 > 0) {
                    var4 = var4 + var6 + ":";
                }

                var5 = _6._U - var5 * 3600 - var6 * 60;
                var4 = var4 + var5;
                if (_6._U == 0) {
                    var4 = "hoan thanh";
                }

                _6._I = super.H - vo.p_mr.Q(var4) / 2 / mb.P;
                _6._5_int = super.G - k9.I((short)super.u_int).s_short / mb.P - 10;
                t1.o(var1, var3.a_short, super.H * mb.P - vo.p_mr.Q(var4) / 2, super.G * mb.P - k9.I((short)super.u_int).s_short - 10 * mb.P, 3);
                vo.p_mr
                    .R(
                        var1,
                        var4,
                        super.H * mb.P - vo.p_mr.Q(var4) / 2 + 10 * mb.P,
                        super.G * mb.P - k9.I((short)super.u_int).s_short - 10 * mb.P - _9.N / 2 + 2,
                        0
                    );
            }
        }
    }
}
