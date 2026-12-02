package vn.lapro;

import javax.microedition.lcdui.Image;

public final class v1 {
    public String S = "";
    public int c_int;
    public int v_int;
    public int j_int;
    public int m_int;
    public boolean J = false;
    public Image O;
    public byte X;
    public byte Q = -1;
    public short e_short = -1;
    public short l_short = -1;

    public v1(int var1, int var2, int var3, int var4, Image var5, int var6, int var7, int var8) {
        this.m_int = var6;
        this.X = -1;
        this.c_int = var1;
        this.v_int = var2;
        if (var3 > 0) {
            this.S = "+";
        }

        this.S = this.S + var3;
        if (var3 == 0) {
            this.S = "";
        }

        this.O = var5;
        this.J = false;
        this.Q = -1;
        this.e_short = (short)var7;
        this.l_short = -1;
    }

    public v1(int var1, int var2, String var3, int var4, int var5, int var6) {
        this.m_int = var6;
        this.X = -1;
        this.c_int = var1;
        this.v_int = var2;
        this.S = var3;
        this.j_int = 0;
        this.J = true;
        this.Q = (byte)var5;
        this.e_short = -1;
        this.l_short = -1;
    }
}
