package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lv extends li {
    private mh w_mh;

    lv(String var1, hm var2, mh var3) {
        super(var1, var2);
        this.w_mh = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.w_mh.t_int, var2, var3, 3);
    }
}
