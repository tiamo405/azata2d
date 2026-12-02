package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class wo extends wg {
    private hm C;
    private String F;

    public wo(String var1, hm var2) {
        super(var1);
        this.C = var2;
        this.F = ">";
    }

    public final boolean L() {
        return this.U();
    }

    public final boolean U() {
        if (this.C != null) {
            this.C.l();
        }

        return false;
    }

    public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
        int var7 = var5 ? _9.C : _9.U;
        var3 += (this.j() - var7) / 2;
        var7 = wg.S();
        if (var5) {
            vo.GA.R(var1, this.d_String, var2 + var7, var3, 0);
        } else {
            vo.S.R(var1, this.d_String, var2 + var7, var3, 0);
        }

        if (this.F != null) {
            if (var5) {
                vo.GA.R(var1, this.F, var2 + var4 - var7, var3, 1);
                return;
            }

            vo.S.R(var1, this.F, var2 + var4 - var7, var3, 1);
        }
    }
}
