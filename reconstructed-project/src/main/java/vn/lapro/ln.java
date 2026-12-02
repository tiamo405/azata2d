package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ln extends li {
    private e6 p_e6;

    ln(String var1, hm var2, e6 var3) {
        super(var1, var2);
        this.p_e6 = var3;
    }

    public final void O(Graphics var1, int var2, int var3) {
        this.p_e6.Q(var1, var2, var3);
    }
}
