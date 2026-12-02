package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class uw extends li {
    private m6 b_m6;
    private byte t_byte;
    private byte N;
    private int u_int;
    private short F;

    uw(m6 var1, byte var2, byte var3, int var4, short var5) {
        super(null, 0);
        this.b_m6 = var1;
        this.t_byte = var2;
        this.N = var3;
        this.u_int = var4;
        this.F = var5;
    }

    public final void O(Graphics var1, int var2, int var3) {
        vo.U(var1);
        var2 = w1.o_byte + (_9.M << 1) + 10 * _9.j_int + 30 * (_9.j_int - 1) + _z.aH;
        byte var5 = _9.U;
        this.b_m6.B(var1, vo.N / 2, var2, false);
        vo.S.R(var1, cx.BU + this.b_m6.S, vo.N / 2, var2 + var5, 2);
        vo.S.R(var1, cx.Jf[3] + this.t_byte + " (" + this.N + "%)", vo.N / 2, var2 + (var5 << 1), 2);
        vo.S.R(var1, cx.dT + this.u_int, vo.N / 2, var2 + var5 * 3, 2);
        vo.S.R(var1, cx.N + ": ", vo.N / 2, var2 + (var5 << 2), 2);
        if (this.F != -1) {
            ((w0)k9.J(this.F)).K(var1, vo.N / 2, var2 + var5 * 6, 3);
        }
    }
}
