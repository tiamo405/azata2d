package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class t {
    public int G;
    public int R;
    public int b_int;
    public Image D;

    public t(Image var1, int var2, int var3) {
        this.D = var1;
        this.G = var2;
        this.R = var3;
        this.b_int = var1.getHeight() / var3;
    }

    public static t j(String var0, int var1, int var2) {
        return new t(cs.r(var0), var1, var2);
    }

    public final void H(int var1, int var2, int var3, int var4, int var5, Graphics var6) {
        if (var1 >= 0 && var1 < this.b_int) {
            var6.drawRegion(this.D, 0, var1 * this.R, this.G, this.R, var4, var2, var3, var5);
        }
    }

    public final void L(int var1, int var2, int var3, int var4, Graphics var5) {
        var5.drawRegion(this.D, 0, var1 * this.R, this.G, this.R, var4, var2, var3, 0);
    }

    public final void h(int var1, int var2, int var3, int var4, Graphics var5) {
        if (var1 >= 0 && var1 < this.b_int) {
            var5.drawRegion(this.D, var1 * this.G, var2 * this.R, this.G, this.R, 0, var3, var4, 0);
        }
    }

    public final void E(int var1, int var2, int var3, int var4, int var5, Graphics var6) {
        if (var1 >= 0 && var1 < this.b_int) {
            var6.drawRegion(this.D, var1 * this.G, var2 * this.R, this.G, this.R, 0, var3, var4, var5);
        }
    }
}
