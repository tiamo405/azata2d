package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ua extends li {
    private wn i_wn;
    private short Y;
    private int k_int;
    private int w_int;

    public ua(d9 var1, String var2, n var3, wn var4, short var5, int var6, int var7) {
        super(var2, var3);
        this.i_wn = var4;
        this.Y = var5;
        this.k_int = var6;
        this.w_int = var7;
    }

    public final void Z() {
        if (_z.aI && this.k_int == _z.x_int) {
            wn var1 = this.i_wn;
            if (this.i_wn.n_short == -1) {
                var1 = k9.J(this.Y);
            }

            if (var1.n_short != -1) {
                d9.G(var1);
                _z.f();
                _z.k(var1.m_String);
                if (this.w_int == -1) {
                    _z.k(vo.x(var1.P[0], var1.P[1], false));
                }

                if (var1.Y == -1) {
                    _z.k(cx.Jf[0] + ((wy)var1).l_byte);
                }

                _z.k(cx.JK + GameMidlet.a_m6.F);
                if (d9.x_boolean) {
                    _z.k(cx.J2 + GameMidlet.a_m6.kQ[3] + " " + cx.C());
                }
            }
        }
    }

    public final void O(Graphics var1, int var2, int var3) {
        wn var4 = this.i_wn;
        if (this.i_wn.n_short == -1) {
            var4 = k9.J(this.Y);
        }

        if (var4.n_short != -1) {
            var4.K(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
        }
    }
}
