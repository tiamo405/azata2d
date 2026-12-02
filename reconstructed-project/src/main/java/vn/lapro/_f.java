package vn.lapro;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _f extends _j {
    Vector u_Vector = new Vector();
    private _j f__j;
    public kp x_kp;
    public int b_int;
    public static q5 W;
    public static _f S;
    public static int o_int;
    private static int Z;
    public li A;
    private boolean I;

    public static _f l__f() {
        if (S == null) {
            S = new _f();
        }

        return S;
    }

    public final void x(_j var1) {
        this.f__j = var1;
        _j.D = 0;
        l__f().b_int = l__f().u_Vector.size() - 1;
        this.k();
        w1.W().Z = this.b_int;
        l__f().y();
        this.I = this.I(this.b_int).I;
        this.g();
        w1.W().F(this.I(this.b_int).k_String, this.b_int);
        super.P();
    }

    private void k() {
        if (_l.l_boolean && vo.O == 0) {
            w1 var5 = w1.W();
            int var7 = vo.N - (o_int << 1);
            var5.e(this.I(this.b_int).k_String, var7, vo.T - vo.y_int - (o_int << 1), this.u_Vector.size());
        } else {
            w1 var1 = w1.W();
            int var2 = vo.N - (o_int << 1);
            int var3 = vo.m_int - vo.H - vo.y_int - 10;
            var1.e(this.I(this.b_int).k_String, var2, var3 + (_l.l_boolean && this.f__j != _u.G ? -20 : 0), this.u_Vector.size());
            var1 = w1.W();
            var2 = 10 + vo.H;
            var1.R = var2;
            Z = var2;
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 2:
                this.f__j.P();
                this.f__j = null;
                return;
            case 10:
                this.F(this.I(this.b_int));
                return;
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 1:
                sr.S().d(W.L());
                W.M("");
                return;
            case 2:
                this.f__j.P();
                this.f__j = null;
                return;
            case 3:
                if (W.L().equals("")) {
                    return;
                } else {
                    kp var5 = this.I(this.b_int);
                    String var7;
                    if ((var7 = W.L()).indexOf("hack") == -1) {
                        sa.r().o(var5.v_int, var7);
                        W.M("");
                        var5.Q("(" + W() + ") " + GameMidlet.a_m6.H + ": " + var7);
                        return;
                    } else {
                        var5.Q(GameMidlet.a_m6.H + ": " + var7);
                        String var8 = var7 + " ";

                        for (int var4 = 0; var4 < var5.z_Vector.size(); var4++) {
                            var8 = var8 + (String)var5.z_Vector.elementAt(var4);
                        }

                        sa.r().a(var5.v_int, var8);
                        W.M("");
                    }
                }
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return;
            case 4:
                this.f__j.P();
                this.f__j = null;
                return;
            case 5:
                Vector var6 = new Vector();
                if (this.I(this.b_int) != this.x_kp) {
                    var6.addElement(new li(cx.v_String, 10));
                }

                var6.addElement(new li(cx.dp_String, 2));
                __.G().b(var6, 0);
                return;
            case 10:
                this.F(this.I(this.b_int));
        }
    }

    public final void F() {
        if (vo.O == 0) {
            if (_l.l_boolean) {
                super.X = new li(cx.dp_String, 4);
            } else {
                super.X = new li(cx.Gi, 5);
            }
        } else if (this.I(this.b_int) == this.x_kp) {
            super.X = new li(cx.dp_String, 4);
        } else {
            super.X = new li(cx.v_String, 10);
        }

        this.x_kp = new kp(cx.BD, -1, null, null, false);
    }

    public _f() {
        boolean var1 = false;
        this.I = true;
        this.A = new li(cx.v_String, 10);
        if (vo.O == 0) {
            Z = 10;
            o_int = 10;
        } else {
            o_int = Z = _9.Y;
        }

        (W = new q5()).R = o_int + 5;
        this.g();
        W.F(true);
        W.z();
        this.F();
        kp var2 = this.x_kp;
        this.x_kp.Q += 20;
        this.u_Vector.addElement(this.x_kp);
        this.b_int = 0;
        this.y();
    }

    public final void g() {
        if (vo.GB == this) {
            this.k();
            this.I(this.b_int).s();
        }

        W.t_int = w1.W().R + w1.W().V - W.A - 6;
        W.D = vo.N - (w1.W().T << 1) - 10;
    }

    void y() {
        this.I(this.b_int).t_boolean = false;
        super.g_li = this.I(this.b_int).S;
        super.J = this.I(this.b_int).h_li;
        if (super.g_li != null) {
            W.M(this.I(this.b_int).d_String);
        }

        this.I = this.I(this.b_int).I;
        this.I(this.b_int).s();
        if (vo.GB == this) {
            w1.W().F(this.I(this.b_int).k_String, this.b_int);
        }
    }

    public final void x(int var1, String var2, String var3) {
        kp var4;
        if ((var4 = this.W(var1)) == null) {
            var4 = new kp(var2, var1, var2.equals("admin") ? null : new li(cx.J_, 3), var2.equals("admin") ? null : W.c(), !var2.equals("admin"));
            this.n(var4);
        } else {
            var4.t_boolean = true;
            if (vo.GB == this) {
                this.E();
            }
        }

        var4.P("(" + W() + ") " + var2, var3);
    }

    public static String W() {
        Calendar var0 = Calendar.getInstance();
        TimeZone var1 = TimeZone.getTimeZone("Asia/Ho_Chi_Minh");
        var0.setTimeZone(var1);
        return var0.get(11) + ":" + var0.get(12);
    }

    kp W(int var1) {
        for (int var2 = 0; var2 < this.u_Vector.size(); var2++) {
            if (((kp)this.u_Vector.elementAt(var2)).v_int == var1) {
                return (kp)this.u_Vector.elementAt(var2);
            }
        }

        return null;
    }

    public final kp I(int var1) {
        return var1 < this.u_Vector.size() ? (kp)this.u_Vector.elementAt(var1) : null;
    }

    public final void y(Graphics var1) {
        this.f__j.v(var1);
        vo.U(var1);
        w1.W().F(var1);
        var1.translate(o_int, Z + w1.o_byte + _9.M);
        this.I(this.b_int).Q(var1);
        if (this.I) {
            var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
            W.f(var1);
        }

        if (_l.l_boolean) {
            _l.R(var1, super.X, super.g_li, super.J);
        } else {
            super.y(var1);
        }
    }

    private void n(int var1) {
        this.I(this.b_int).d_String = W.L();
        this.b_int += var1;
        if (this.b_int < 0) {
            this.b_int = this.u_Vector.size() - 1;
        }

        if (this.b_int >= this.u_Vector.size()) {
            this.b_int = 0;
        }

        this.y();
        this.I(this.b_int).u();
        kp.O = kp.e_int;
    }

    public final void A(int var1) {
        if (var1 == -3) {
            this.n(-1);
        }

        if (var1 == -4) {
            this.n(1);
        }

        if (this.I) {
            int var2 = var1;
            if (e1.X == 1 && var1 == 432) {
                var2 = 119;
            }

            W.f(var2);
            if (e1.X > 0) {
                W.M(e1.i(W.L()));
            }
        }

        super.A(var1);
    }

    public final void l() {
        if (_l.l_boolean && vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }

        int var1;
        if (vo.r_boolean && (var1 = w1.W().A()) != 0) {
            this.n(var1);
            vo.r_boolean = false;
        }

        this.I(this.b_int).p();
    }

    public final void i() {
        if (this.I) {
            W.j();
        }

        if (this.f__j != null) {
            this.f__j.i();
        }
    }

    public final void F(kp var1) {
        this.u_Vector.removeElement(var1);
        if (this.b_int >= this.u_Vector.size()) {
            this.b_int = this.u_Vector.size() - 1;
        }

        w1.W().Z = this.b_int;
        w1.W().V(this.u_Vector.size());
        this.E();
        this.y();
    }

    public final void n(kp var1) {
        this.u_Vector.addElement(var1);
        if (vo.GB == this) {
            w1.W().V(this.u_Vector.size());
            this.E();
        }
    }

    private void E() {
        for (int var1 = 0; var1 < this.u_Vector.size(); var1++) {
            if (this.I(var1).t_boolean) {
                w1.W().b(4, var1);
            } else {
                w1.W().b(0, var1);
            }
        }
    }
}
