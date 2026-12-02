package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class dj extends _9 {
    public static dj Q;
    public q5 y_q5;
    public static boolean k_boolean = false;
    public wz r_wz;
    private long L;
    public static int W;

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.y_q5.M("");
                k_boolean = false;
                this.y_q5.F(true);
                return;
            case 1:
                long var3;
                if ((var3 = System.currentTimeMillis()) - this.L < (long)W) {
                    return;
                } else if (this.r_wz != null) {
                    this.r_wz.T(this.y_q5.L());
                    this.y_q5.M("");
                    k_boolean = false;
                    this.y_q5.F(true);
                    this.L = var3;
                }
        }
    }

    public final void V() {
        this.y_q5.M("");
        k_boolean = false;
        this.y_q5.F(true);
        if (_l.l_boolean && _v.P) {
            _v.P = false;
            _v.i__v().O[4] = 0;
            vo.n_vo.f();
        }
    }

    protected dj() {
        super.X = new li(cx.dp_String, 0);
        super.g_li = new li(cx.J_, 1);
        this.y_q5 = new q5();
        this.y_q5.E = false;
        this.y_q5.F(true);
        this.Z();
        this.y_q5.R = (vo.N - this.y_q5.D) / 2;
        this.y_q5.z();
        super.J = this.y_q5.c();
    }

    public final void Z() {
        this.y_q5.t_int = vo.T - vo.y_int - this.y_q5.A - 5;
        if (_l.l_boolean) {
            this.y_q5.t_int = this.y_q5.t_int - 2 * _9.j_int;
        }

        this.y_q5.D = vo.N - 10;
    }

    public final void G(int var1) {
        if (k_boolean) {
            if (e1.X == 1 && var1 == 432) {
                var1 = 119;
            }

            this.y_q5.f(var1);
            if (e1.X > 0) {
                this.y_q5.M(e1.i(this.y_q5.L()));
            }
        }
    }

    public static dj n() {
        return Q == null ? (Q = new dj()) : Q;
    }

    public final void p(int var1, wz var2) {
        if (vo.E == null) {
            if (e1.X == 1 && var1 == 432) {
                var1 = 119;
            }

            this.y_q5.f(var1);
            if (!this.y_q5.L().equals("")) {
                this.r_wz = var2;
                k_boolean = true;
            }

            this.Z();
        }
    }

    public final void l() {
        this.y_q5.j();
        if (_l.l_boolean && vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public final void y(Graphics var1) {
        if (_l.l_boolean) {
            _l.R(var1, super.X, super.g_li, super.J);
        } else {
            super.y(var1);
        }

        this.y_q5.f(var1);
    }

    static {
        long var2 = 5895117877562914652L;
        long var10002 = 4581715353732722828L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        W = (int)var0;
    }
}
