package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ur extends li {
    private int M;

    ur(String var1, int var2, int var3) {
        super(var1, 17, var2);
        this.M = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        m9.C.H(this.M, var2 + 1, var3 + 1, 0, 3, var1);
    }
}
