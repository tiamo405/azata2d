package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class uq extends li {
    private wn C;
    private byte K;

    uq(d9 var1, String var2, hm var3, wn var4, byte var5) {
        super(var2, var3);
        this.C = var4;
        this.K = var5;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.C.A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
    }

    public final void Z() {
        if (this.K == _z.x_int) {
            _z.f();
            d9.G(this.C);
            String var2 = "";
            if (this.C.A == 20) {
                var2 = cx.Bs;
            } else if (this.C.A == 10) {
                var2 = cx.dd_String;
            } else if (this.C.A == 40) {
                var2 = cx.dw_String;
            } else if (this.C.A == 50) {
                var2 = cx.Ja;
            }

            _z.k("ID " + this.C.S);
            _z.k(var2 + k9.W(this.C));
            _z.k(vo.x(this.C.P[0], this.C.P[1], true));
            _z.k(cx.I + k9.h(this.C));
            _z.k(cx.Jf[0] + d9.e_m6.kW);
        }
    }
}
