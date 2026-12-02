package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class wk extends wg {
    boolean v_boolean;

    public wk(String var1, boolean var2) {
        super(var1);
        this.v_boolean = var2;
    }

    public final void M(boolean var1) {
        if (this.v_boolean != var1) {
            this.v_boolean = var1;
            this.F();
        }
    }

    private boolean r() {
        this.M(!this.v_boolean);
        return true;
    }

    public final boolean k() {
        return this.r();
    }

    public final boolean L() {
        return this.r();
    }

    public final boolean U() {
        return this.r();
    }

    public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
        if ((var4 = 12 * _9.j_int) < 10) {
            var4 = 10;
        }

        int var6 = wg.S();
        var2 += var6;
        var6 = var3 + (this.j() - var4) / 2;
        var1.setColor(var5 ? 16776960 : 16777215);
        var1.drawRect(var2, var6, var4, var4);
        if (this.v_boolean) {
            var1.drawLine(var2 + 2, var6 + 2, var2 + var4 - 2, var6 + var4 - 2);
            var1.drawLine(var2 + var4 - 2, var6 + 2, var2 + 2, var6 + var4 - 2);
        }

        var3 += (this.j() - _9.U) / 2;
        if (var5) {
            vo.GA.R(var1, this.d_String, var2 + var4 + 4 * _9.j_int, var3, 0);
        } else {
            vo.S.R(var1, this.d_String, var2 + var4 + 4 * _9.j_int, var3, 0);
        }
    }

    public final void w(t6 var1) throws kd {
        if (this.w_String != null) {
            var1.g(this.w_String, this.v_boolean);
        }
    }

    public final void j(t6 var1) throws kd {
        if (this.w_String != null && var1.V_boolean(this.w_String)) {
            this.v_boolean = var1.G(this.w_String);
        }
    }
}
