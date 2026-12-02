package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class _2 extends _j {
    public static _2 O;
    int[] I;
    private _j q__j;
    int w_int;
    int u_int = 7;

    public static _2 f() {
        if (O == null) {
            O = new _2();
        }

        return O;
    }

    public final void h(_j var1) {
        super.P();
        this.q__j = var1;
        super.K = 0;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                vo.G0.k_boolean = false;
                this.q__j.P();
                return;
            case 1:
                vo.G0.k_boolean = false;
                this.q__j.P();
                sr.S().B(d9.Td, super.K);
        }
    }

    public _2() {
        super.J = new li(cx.dp_String, 0);
        super.g_li = new li(cx.dZ, 1);
        this.w_int = 20;
        if (vo.O > 0) {
            this.w_int = vo.O * 30;
        }

        if (vo.N < 176) {
            this.w_int = 15;
        }

        if (this.u_int * this.w_int > vo.m_int - vo.y_int) {
            this.u_int = (vo.m_int - vo.y_int) / this.w_int;
        }
    }

    public final void Z(int var1, boolean var2) {
        if (var2 && super.K == var1 && super.g_li != null) {
            super.g_li.r();
        }

        super.Z(var1, var2);
    }

    public final void l() {
        super.l();
    }

    public final void i() {
        this.q__j.i();
    }

    public final void y(Graphics var1) {
        var1.translate(0, 0);
        var1.setClip(0, 0, vo.N, vo.m_int);
        this.q__j.v(var1);
        vo.GU.f(var1, vo.f_int - (this.w_int * 5 + 10) / 2, vo.V - this.w_int * this.u_int / 2, this.w_int * 5 + 10, this.w_int * this.u_int);
        vo.GU.j(var1, this.w_int, 5, this.u_int, super.B, super.K, this.I);
        super.y(var1);
    }
}
