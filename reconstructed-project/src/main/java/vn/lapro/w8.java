package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class w8 extends wg {
    private String[] u_StringArr;
    int i_int;

    public w8(String var1, String[] var2, int var3) {
        super(var1);
        this.u_StringArr = var2;
        this.w(var3);
    }

    private void w(int var1) {
        int var2;
        if ((var2 = this.u_StringArr.length) > 0) {
            if (var1 < 0) {
                var1 = 0;
            }

            if (var1 >= var2) {
                var1 = var2 - 1;
            }

            if (this.i_int != var1) {
                this.i_int = var1;
                this.F();
            }
        }
    }

    private void h(int var1) {
        int var2;
        if ((var2 = this.u_StringArr.length) > 0) {
            this.w((this.i_int + var1 + var2) % var2);
        }
    }

    public final boolean k() {
        this.h(-1);
        return true;
    }

    public final boolean L() {
        this.h(1);
        return true;
    }

    public final boolean U() {
        this.h(1);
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

        if (this.u_StringArr.length > 0) {
            String var9 = this.u_StringArr[this.i_int];
            var2 = var2 + var4 - var8;
            var8 = w1.j_t != null ? w1.j_t.G : 0;
            int var10;
            if ((var10 = 6 * _9.j_int) < 4) {
                var10 = 4;
            }

            var4 = vo.S.Q(var9) + (var8 + var10 << 1);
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
                w1.j_t.L(1, var2 - (var4 >> 1), var3 + 3, 0, var1);
                w1.j_t.L(1, var2 + (var4 >> 1) - w1.j_t.G, var3 + 3, 2, var1);
            }
        }
    }

    public final void w(t6 var1) throws kd {
        if (this.w_String != null) {
            var1.t(this.w_String, (long)this.i_int);
        }
    }

    public final void j(t6 var1) throws kd {
        if (this.w_String != null && var1.V_boolean(this.w_String)) {
            this.w(var1.O(this.w_String));
        }
    }
}
