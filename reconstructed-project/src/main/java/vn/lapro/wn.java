package vn.lapro;

import javax.microedition.lcdui.Graphics;

public abstract class wn {
    public short Y;
    public short n_short;
    public short S;
    public int[] P = new int[2];
    public byte A;
    public byte H;
    public String m_String;

    public String toString() {
        StringBuffer var2;
        (var2 = new StringBuffer("Tile{")).append("follow=").append(this.Y);
        var2.append(", IDPart=").append(this.n_short);
        var2.append(", idIcon=").append(this.S);
        var2.append(", price=");
        boolean var1 = true;
        if (this.P == null) {
            var2.append("null");
        } else {
            var2.append('[');

            for (int var3 = 0; var3 < this.P.length; var3++) {
                var2.append(var3 == 0 ? "" : ", ").append(this.P[var3]);
            }

            var2.append(']');
        }

        var2.append(", zOrder=").append(this.A);
        var2.append(", sell=").append(this.H);
        var2.append(", name='").append(this.m_String).append('\'');
        var2.append('}');
        return var2.toString();
    }

    public final void K(Graphics var1, int var2, int var3, int var4) {
        if (this.n_short != -1) {
            if (this.n_short >= 2000) {
                short var5 = this.S;
                qs var6;
                if ((var6 = k9.m(this.S)).T != -1 || this.n_short == -1) {
                    var1.drawRegion(var6.g_Image, 0, 0, var6.p_short, var6.s_short, 0, var2, var3, var4);
                }

                return;
            }

            k9.E[this.S].M(var1, var2, var3, var4);
        }
    }

    public void A(Graphics var1, int var2, int var3, int var4) {
        this.K(var1, var2, var3, var4);
    }

    public void s(Graphics var1, int var2, int var3, int var4, int var5) {
    }
}
