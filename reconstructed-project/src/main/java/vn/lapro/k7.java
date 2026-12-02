package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class k7 {
    public String H;
    public short V;
    public short[] y_shortArr;
    public byte[] P;
    public short i_short;
    public short v_short = -1;
    public short[] K = new short[2];
    public short L;
    public short E;
    public short N;
    public String z_String;
    public boolean A = false;
    public byte m_byte = 1;

    public final void r(Graphics var1, int var2, int var3, int var4, int var5) {
        if (this.A) {
            t1.o(var1, this.y_shortArr[var2], var3, var4, var5);
        } else {
            kt var6 = t1.m_ktArr[this.y_shortArr[var2]];
            var1.drawRegion(t1.N[var6.V], var6.w_short * _9.j_int, var6.Z * _9.j_int, var6.p_short * _9.j_int, var6.U * _9.j_int, 0, var3, var4, var5);
        }
    }
}
