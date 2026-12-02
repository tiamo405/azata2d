package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ly extends li {
    private y V;

    ly(String var1, int var2, y var3) {
        super(var1, 26, var2);
        this.V = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        t1.q(this.V.B).r(var1, 7, var2, var3, 3);
    }
}
