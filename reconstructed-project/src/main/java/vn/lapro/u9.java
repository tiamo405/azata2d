package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class u9 extends li {
    private int y_int;

    u9(String var1, hm var2, int var3) {
        super(var1, var2);
        this.y_int = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        __.t_t.H(this.y_int, var2, var3, 0, 3, var1);
    }
}
