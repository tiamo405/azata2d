package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ls extends li {
    private y e_y;

    ls(String var1, int var2, y var3) {
        super(var1, 5, var2);
        this.e_y = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        t1.q(this.e_y.B).r(var1, 7, var2, var3, 3);
    }
}
