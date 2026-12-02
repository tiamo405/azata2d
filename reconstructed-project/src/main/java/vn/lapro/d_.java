package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class d_ extends d1 {
    private String[] t_StringArr;
    public q5 v_q5 = new q5();
    private hm L;
    private Image I;
    private int x_int;
    private int y_int;

    public d_() {
        this.v_q5.E = false;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 120:
                vo.Gs = null;
                return;
            default:
                vo.GB.K(var1, var2);
        }
    }

    public final void U(Image var1) {
        this.I = var1;
        this.y_int = this.y_int + var1.getHeight();
        this.N();
    }

    public final void N() {
        this.v_q5.R = vo.f_int - this.v_q5.D / 2;
        this.v_q5.t_int = vo.m_int - (vo.m_int - vo.l_taArr[0].X + 5) - this.v_q5.A - 8;
    }

    public final void x(String var1, int var2, int var3) {
        this.g(var1, var3);
        super.g_li = new li(cx.Jr, var2);
        vo.Gs = this;
        this.v_q5.F(true);
    }

    private void g(String var1, int var2) {
        this.I = null;
        this.x_int = vo.N - 40;
        this.y_int = 70 * _9.j_int;
        if (vo.S.Q(var1) + 20 < this.x_int) {
            this.x_int = vo.S.Q(var1) + 20;
        }

        if (this.x_int < vo.N / 2) {
            this.x_int = vo.N / 2;
        }

        this.t_StringArr = vo.S.K(var1, this.x_int - 20);
        this.v_q5 = new q5();
        this.v_q5.E = false;
        this.v_q5.D = this.x_int - 10;
        this.N();
        this.v_q5.M("");
        this.v_q5.c(var2);
        super.X = new li(cx.dp_String, 120);
        vo.Gs = this;
    }

    public final void c(String var1, hm var2, int var3) {
        this.g(var1, var3);
        this.L = var2;
        super.g_li = new li(cx.Jr, this.L);
        vo.Gs = this;
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        vo.GU.b(var1, vo.f_int - this.x_int / 2, vo.m_int - this.y_int - (vo.m_int - vo.l_taArr[0].X + 5), this.x_int, this.y_int, 0);
        int var3 = vo.m_int
            - this.y_int
            - (vo.m_int - vo.l_taArr[0].X + 5)
            + (this.y_int - this.v_q5.A - 8) / 2
            - (this.t_StringArr.length >> 1) * _9.U
            - _9.U / 2;
        boolean var2 = true;
        if (this.I != null) {
            var1.drawImage(this.I, vo.f_int, this.v_q5.t_int - this.I.getHeight() / 2 - 5 * _9.j_int, 3);
            var3 -= this.I.getHeight() / 2;
        }

        int var4 = 0;

        for (int var5 = var3; var4 < this.t_StringArr.length; var5 += _9.U) {
            vo.S.R(var1, this.t_StringArr[var4], vo.f_int, var5, 2);
            var4++;
        }

        this.v_q5.f(var1);
        if (_l.l_boolean) {
            vo.U(var1);
            vo.GU.F(var1);
            vo.GU.L(var1, super.X, super.g_li, super.J);
        } else {
            super.y(var1);
        }
    }

    public final void A(int var1) {
        this.v_q5.f(var1);
    }

    public final void l() {
        this.v_q5.j();
        if (this.v_q5.m()) {
            super.J = this.v_q5.c();
        }

        if (_l.l_boolean && vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }
}
