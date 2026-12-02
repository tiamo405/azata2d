package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class u7 extends li {
    private y B;

    u7(String var1, int var2, y var3) {
        super(var1, 7, var2);
        this.B = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        t1.q(this.B.B).r(var1, 7, var2, var3, 3);
    }
}
