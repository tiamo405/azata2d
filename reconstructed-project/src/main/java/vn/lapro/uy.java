package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class uy extends li {
    private int O = 0;
    private y g_y;

    public uy(String var1, hm var2, int var3, y var4) {
        super(var1, var2);
        this.O = var3;
        this.g_y = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        if (this.g_y.B < 50) {
            t1.q(this.g_y.B).r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
            vo.p_mr.R(var1, String.valueOf(this.g_y.c_int), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
        } else {
            var2 += _z.aJ / 2;
            var3 += _z.aJ / 2;
            k9.J(var1, t1.L(this.g_y.B).O, var2, var3, 3);
            vo.p_mr.R(var1, String.valueOf(this.g_y.c_int), var2, var3 + 6, 2);
        }
    }

    public final void Z() {
        if (this.O == _z.x_int) {
            _z.f();
            _z.k("ID: " + this.g_y.B);
            _z.k(this.g_y.C);
            _z.k(cx.J + this.g_y.c_int);
            _z.k(cx.q_String + vo.b(this.g_y.f_intArr[0] * this.g_y.c_int) + cx.Jd);
            _z.k(d9.J_String());
        }
    }
}
