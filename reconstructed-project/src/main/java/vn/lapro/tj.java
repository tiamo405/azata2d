package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class tj extends t_ {
    private mg p_mg;
    private static long a_long;

    tj(mg var1) {
        this.p_mg = var1;
    }

    public final void u(Graphics var1) {
        w1.f(this.p_mg.H * _9.j_int, this.p_mg.G * _9.j_int, this.p_mg.n_int, this.p_mg.v_int, (int)a_long, var1);
    }

    public final void Q() {
        if (this.p_mg.G < this.p_mg.J) {
            this.p_mg.H = this.p_mg.H + this.p_mg.I;
            this.p_mg.G = this.p_mg.G + this.p_mg.Y;
            this.p_mg.Y++;
        } else {
            this.p_mg.I = 0;
            this.p_mg.Y = 0;
        }
    }

    static {
        long var0 = 2278294832587788709L;
        long var10002 = -3229164743501903197L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
