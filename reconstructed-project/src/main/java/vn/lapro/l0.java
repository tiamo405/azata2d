package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class l0 extends li {
    private e6 M;

    public l0(String var1, hm var2, e6 var3) {
        super(var1, var2);
        this.M = var3;
    }

    public l0(String var1, int var2, e6 var3) {
        super(var1, 6, var2);
        this.M = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.M.Q(var1, var2, var3);
    }
}
