package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class l6 extends li {
    private short l_short;

    l6(String var1, hm var2, short var3) {
        super(var1, var2);
        this.l_short = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.l_short, var2, var3, 3);
    }
}
