package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ld extends li {
    private ul H;
    private int L;

    ld(String var1, int var2, ul var3, int var4) {
        super(var1, 8, var2);
        this.H = var3;
        this.L = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.H.h_short, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }

    public final void Z() {
        if (this.L == _z.x_int - t1.F.length && _z.aI) {
            _z.f();
            _z.k("ID: " + this.H.p_byte);
            _z.k(this.H.V + "(" + this.H.Y + cx.d4_String + ")");
            _z.k(cx.d_String + vo.x(this.H.D[0], this.H.D[1], false));
            _z.k(this.H.Z);
            _z.k(d9.J_String());
        }
    }
}
