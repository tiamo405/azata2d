package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ux extends li {
    private e6 e_e6;
    private int E;

    ux(String var1, int var2, e6 var3, int var4) {
        super(var1, 9, var2);
        this.e_e6 = var3;
        this.E = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.e_e6.Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
    }

    public final void Z() {
        if (this.E == _z.x_int) {
            _z.f();
            _z.k(this.e_e6.w_String);
            _z.k(cx.d_String + vo.x(this.e_e6.j_int, this.e_e6.o_int, false));
        }
    }
}
