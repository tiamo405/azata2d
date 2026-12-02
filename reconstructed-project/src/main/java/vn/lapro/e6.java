package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class e6 {
    public short J;
    public short a_short;
    public boolean B;
    public byte Y;
    public byte l_byte;
    public String w_String;
    public int j_int;
    public int o_int;

    public final void Q(Graphics var1, int var2, int var3) {
        qs var4;
        if ((var4 = t1.m(this.a_short)).T != -1) {
            var1.drawRegion(var4.g_Image, 0, 0, var4.p_short, var4.s_short, 0, var2, var3, 3);
        }
    }
}
