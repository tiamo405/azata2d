package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ui extends li {
    private y o_y;
    private int d_int;

    ui(String var1, int var2, int var3) {
        super(var1, 13, var2);
        this.d_int = var3;
        this.o_y = (y)_6._2_Vector.elementAt(var3);
    }

    public final void O(Graphics var1, int var2, int var3) {
        _6.i(this.o_y.B).Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
    }

    public final void Z() {
        if (_z.aI && this.d_int == _z.x_int - _6.c_Vector().size()) {
            _z.f();
            _z.k(_6.i(this.o_y.B).w_String);
            e6 var2 = _6.i(this.o_y.B);
            int var3 = this.o_y.c_int;
            if (var2.Y == 4) {
                var3 -= _6._E[1].size();
            } else if (var2.Y == 1) {
                var3 -= _6._E[0].size();
            }

            _z.k(cx.J + var3);
        }
    }
}
