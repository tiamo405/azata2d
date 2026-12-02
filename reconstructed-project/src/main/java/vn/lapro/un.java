package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class un extends li {
    private e6 k_e6;
    private int X;
    private y S;

    un(String var1, int var2, e6 var3, int var4, y var5) {
        super(var1, 11, var2);
        this.k_e6 = var3;
        this.X = var4;
        this.S = var5;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.k_e6.Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
        vo.p_mr.R(var1, String.valueOf(this.S.c_int), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
    }

    public final void Z() {
        if (_z.aI && this.X == _z.x_int - _6._z_Vector.size()) {
            _z.f();
            _z.k("ID: " + this.k_e6.J);
            _z.k(this.k_e6.w_String);
            _z.k(cx.J + this.S.c_int);
            if (this.k_e6.o_int > 0) {
                _z.k(cx.q_String + vo.b(this.S.c_int * this.k_e6.o_int) + cx.Jd);
            } else if (this.k_e6.j_int > 0) {
                _z.k(cx.q_String + vo.b(this.S.c_int * this.k_e6.j_int) + cx.Jd);
            }

            _z.k(d9.J_String());
        }
    }
}
