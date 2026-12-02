package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lu extends li {
    private y e_y;
    private int g_int;

    lu(String var1, int var2, y var3, int var4) {
        super(var1, 12, var2);
        this.e_y = var3;
        this.g_int = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        t1.q(this.e_y.B).r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }

    public final void Z() {
        if (this.g_int == _z.x_int) {
            _z.f();
            _z.k(this.e_y.C);
            _z.k(cx.J + this.e_y.c_int);
        }
    }
}
