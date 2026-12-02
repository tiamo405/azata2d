package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class wy extends wn {
    public byte l_byte;
    public byte L;
    public short[] d_shortArr;
    public byte[] t_byteArr;
    public byte[] y_byteArr;

    public final void s(Graphics var1, int var2, int var3, int var4, int var5) {
        if (super.n_short != -1) {
            if (super.n_short >= 2000) {
                qs var7;
                if ((var7 = k9.m(this.d_shortArr[var2])).T != -1) {
                    var1.drawRegion(
                        var7.g_Image,
                        0,
                        0,
                        var7.p_short,
                        var7.s_short,
                        var5,
                        var3 + this.t_byteArr[var2] * _9.j_int - (var5 == 2 ? (this.t_byteArr[var2] * _9.j_int << 1) + var7.p_short : 0),
                        var4 + this.y_byteArr[var2] * _9.j_int,
                        0
                    );
                    return;
                }

                return;
            }

            kt var6 = k9.E[this.d_shortArr[var2]];
            k9.p(
                var1,
                var6.V,
                var6.w_short,
                var6.Z,
                var6.p_short,
                var6.U,
                var3 + this.t_byteArr[var2] * _9.j_int - (var5 == 2 ? (this.t_byteArr[var2] * _9.j_int << 1) + var6.p_short * _9.j_int : 0),
                var4 + this.y_byteArr[var2] * _9.j_int,
                var5
            );
        }
    }
}
