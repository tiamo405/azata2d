package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class l3 extends li {
    private mh g_mh;

    l3(String var1, int var2, mh var3) {
        super(var1, 18, var2);
        this.g_mh = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.g_mh.t_int, var2, var3, 3);
    }
}
