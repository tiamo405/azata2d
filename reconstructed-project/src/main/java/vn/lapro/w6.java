package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class w6 extends wn {
    public short K;

    public final void A(Graphics var1, int var2, int var3, int var4) {
        wy var5 = (wy)k9.J(super.Y);
        if (super.S == var5.d_shortArr[0]) {
            kt var9;
            int var6 = (var9 = k9.E[var5.d_shortArr[0]]).w_short * _9.j_int;
            int var7 = var9.Z * _9.j_int;
            int var8 = var9.p_short * _9.j_int;
            int var10 = var9.U * _9.j_int;
            var1.drawRegion(k9.j(this.K).Z, var6, var7, var8, var10, 0, var2, var3, var4);
        } else {
            var5.K(var1, var2, var3, var4);
        }
    }

    public final void s(Graphics var1, int var2, int var3, int var4, int var5) {
        wy var6 = (wy)k9.J(super.Y);
        kt var7 = k9.E[var6.d_shortArr[var2]];
        k9.p(
            var1,
            this.K,
            var7.w_short,
            var7.Z,
            var7.p_short,
            var7.U,
            var3 + var6.t_byteArr[var2] * _9.j_int - (var5 == 2 ? (var6.t_byteArr[var2] * _9.j_int << 1) + var7.p_short * _9.j_int : 0),
            var4 + var6.y_byteArr[var2] * _9.j_int,
            var5
        );
    }
}
