package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ub extends li {
    private int e_int = 0;
    private String Q;
    private String Y;
    private short d_short;
    private short o_short;
    private int x_int;

    public ub(String var1, hm var2, int var3, String var4, short var5, String var6, int var7, short var8) {
        super(var1, var2);
        this.e_int = var3;
        this.Q = var4;
        this.d_short = var5;
        this.Y = var6;
        this.x_int = var7;
        this.o_short = var8;
    }

    public final void Z() {
        if (_z.aI && this.e_int == _z.x_int) {
            _z.f();
            wn var2;
            if (GameMidlet.a_m6.n_byte == 1) {
                var2 = k9.J(this.d_short);
            } else {
                var2 = k9.J(this.o_short);
            }

            if (var2.n_short != -1) {
                if (GameMidlet.a_m6.n_byte == 1) {
                    d9.P_d9();
                    d9.G(var2);
                } else {
                    d9.P_d9();
                    d9.G(var2);
                }
            }

            _z.k(this.Q);
            if (this.Y != null) {
                _z.k(this.Y);
            }

            if (this.x_int >= 0) {
                _z.k(cx.d_String + vo.b(this.x_int) + " Tim");
            }
        }
    }

    public final void O(Graphics var1, int var2, int var3) {
        wn var5;
        if (GameMidlet.a_m6.n_byte == 1) {
            var5 = k9.J(this.d_short);
        } else {
            var5 = k9.J(this.o_short);
        }

        var5.A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }
}
