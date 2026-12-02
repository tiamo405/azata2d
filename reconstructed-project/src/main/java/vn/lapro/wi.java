package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class wi extends wg {
    public wi(String var1) {
        super(var1);
        this.q(false);
    }

    public final int j() {
        return _9.U + 6;
    }

    public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
        var1.setColor(741189);
        var1.fillRect(var2, var3 + 1, var4, _9.U + 6 - 2);
        var1.setColor(16777215);
        vo.GA.R(var1, this.d_String, var2 + var4 / 2, var3 + 3, 2);
    }
}
