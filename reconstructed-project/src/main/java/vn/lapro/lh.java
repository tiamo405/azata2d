package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lh extends li {
    private mh N;

    lh(String var1, int var2, mh var3) {
        super(var1, 16, var2);
        this.N = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.N.t_int, var2, var3, 3);
    }
}
