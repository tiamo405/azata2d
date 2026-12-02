package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class wh {
    private static wh z_wh;
    private int I;
    private int H;
    private int X;
    private int t_int;
    private int r_int;
    private int S;
    private boolean q_boolean = false;
    private static long a_long;

    public static wh C() {
        return z_wh == null ? (z_wh = new wh()) : z_wh;
    }

    public final void N(int var1, int var2) {
        if (var1 < var2) {
            this.q_boolean = true;
        } else {
            this.q_boolean = false;
            this.H = var1;
            this.I = var2;
            this.X = var2 * var2 / var1;
            if (this.X <= 0) {
                this.X = 1;
            }
        }
    }

    public final void r(int var1, int var2) {
        this.r_int = var1;
        this.S = var2;
        if (!this.q_boolean && (tn.h(var2 - var1) > 5 || vo.G0.p_int != 0 || vo.G0.x_boolean)) {
            var2 = this.H * 100 / 100;
            var1 = var1 * 100 / var2;
            var2 = this.I * 100 / 100;
            this.t_int = var1 * var2;
        }
    }

    public final void o(Graphics var1, int var2) {
        if (!this.q_boolean && (tn.h(this.S - this.r_int) > 5 || vo.G0.p_int != 0 || vo.G0.x_boolean)) {
            var1.setColor((int)a_long);
            var1.setClip(var2 - 1, -1, 6, this.I + 2);
            var1.fillRect(var2, 0 + this.t_int / 100, 4, this.X);
        }
    }

    static {
        long var0 = 7329728639197901351L;
        long var10002 = -5147474934226005316L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
