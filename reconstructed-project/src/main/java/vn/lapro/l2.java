package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class l2 extends li {
    private int H;
    private int L;
    private uh Y;

    public l2(String var1, ds var2, int var3, uh var4, int var5) {
        super(var1, var2);
        this.H = var3;
        this.Y = var4;
        this.L = var5;
    }

    public final void Z() {
        if (_z.aI && _z.x_int - this.L == this.H) {
            _z.f();
            _z.k(cx.BU + this.Y.L);
            _z.k(cx.d_String + this.Y.D + (this.Y.f_byte == 0 ? cx.Gu : cx.Ji));
        }
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.Y.F, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }
}
