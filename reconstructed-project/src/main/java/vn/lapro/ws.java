package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class ws extends wg {
    int G;
    private int S;
    private int F;
    private int K;
    private String M;

    public ws(String var1, int var2, int var3, int var4, int var5, String var6) {
        super(var1);
        this.S = var2;
        this.F = var3;
        this.K = var4 > 0 ? var4 : 1;
        this.M = var6 == null ? "" : var6;
        this.Z(var5);
    }

    private void Z(int var1) {
        if (var1 < this.S) {
            var1 = this.S;
        }

        if (var1 > this.F) {
            var1 = this.F;
        }

        if (this.G != var1) {
            this.G = var1;
            this.F();
        }
    }

    private void Q(int var1) {
        if ((var1 = this.G + var1 * this.K) < this.S) {
            var1 = this.F;
        }

        if (var1 > this.F) {
            var1 = this.S;
        }

        this.Z(var1);
    }

    public final boolean k() {
        this.Q(-1);
        return true;
    }

    public final boolean L() {
        this.Q(1);
        return true;
    }

    public final boolean U() {
        this.Q(1);
        return true;
    }

    public final boolean o() {
        this.Q(1);
        return true;
    }

    public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
        byte var7 = var5 ? _9.C : _9.U;
        var3 += (this.j() - var7) / 2;
        int var8 = wg.S();
        if (var5) {
            vo.GA.R(var1, this.d_String, var2 + var8, var3, 0);
        } else {
            vo.S.R(var1, this.d_String, var2 + var8, var3, 0);
        }

        String var9 = this.G + this.M;
        var2 = var2 + var4 - var8;
        var4 = vo.S.Q(var9) + 10;
        var8 = 25 * _9.j_int;
        if (var4 < var8) {
            var4 = var8;
        }

        var2 -= var4 >> 1;
        if (var5) {
            vo.GA.R(var1, var9, var2, var3, 2);
        } else {
            vo.S.R(var1, var9, var2, var3, 2);
        }

        if (var5 && w1.j_t != null) {
            var3 = var3 + var7 / 2 - w1.j_t.R / 2;
            w1.j_t.L(1, var2 - (var4 >> 1), var3, 0, var1);
            w1.j_t.L(1, var2 + (var4 >> 1) - w1.j_t.G, var3, 2, var1);
        }
    }

    public final void w(t6 var1) throws kd {
        if (this.w_String != null) {
            var1.t(this.w_String, (long)this.G);
        }
    }

    public final void j(t6 var1) throws kd {
        if (this.w_String != null && var1.V_boolean(this.w_String)) {
            this.Z(var1.O(this.w_String));
        }
    }
}
