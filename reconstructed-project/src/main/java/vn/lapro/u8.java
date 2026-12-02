package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class u8 extends li {
    private int k_int;

    u8(String var1, int var2, int var3) {
        super(var1, 7, var2);
        this.k_int = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        t1.F[this.k_int].r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }

    public final void Z() {
        if (this.k_int == _z.x_int && _z.aI) {
            _z.f();
            _z.k("ID: " + t1.F[this.k_int].V);
            _z.k(t1.F[this.k_int].z_String + "(" + t1.F[this.k_int].i_short + cx.d4_String + ")");
            _z.k(cx.d_String + vo.x(t1.F[this.k_int].K[0], t1.F[this.k_int].K[1], false));
            _z.k(cx.Jf[2] + ": " + t1.F[this.k_int].m_byte);
            if (t1.F[this.k_int].A) {
                e6 var1 = _6.i(t1.F[this.k_int].N);
                _z.k(cx.BQ + ": " + var1.w_String);
            }

            _z.k(cx.BL + ": " + vo.b(t1.F[this.k_int].E));
            _z.k(d9.J_String());
        }
    }
}
