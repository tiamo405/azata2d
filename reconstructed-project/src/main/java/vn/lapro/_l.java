package vn.lapro;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _l extends _j {
    public static _l s__l;
    private li gO;
    private int A = 0;
    private int f_int;
    private int u_int;
    private int I;
    private int gu;
    private int W;
    private int gI;
    private static t d_t;
    private static int P;
    private static int gM;
    private static int q_int;
    private static int G;
    private static int w_int;
    public static boolean l_boolean = true;
    private static boolean o_boolean;
    private static Image gx;
    public static int Z = 0;
    private int e_int = 0;
    private int b_int;
    private int S;
    private int L;
    private int t_int;
    private int a_int;
    private int gm;
    private boolean O = false;
    private int m_int;
    private int x_int = 0;
    private int Q = -40;
    private int r_int = 1;

    public static void z() {
        d_t = null;
        gx = null;
        _8.c_Image = null;
    }

    public static _l X() {
        if (s__l == null) {
            s__l = new _l();
        }

        return s__l;
    }

    public final void P() {
        super.K = 2;
        vo.j__m = null;
        vo.p();
        if (d_t == null) {
            cs.F("/main.av");
            t.j("up", 13 * _9.j_int, 11 * _9.j_int);
            cs.V();

            try {
                int var1 = 70 * _9.j_int;
                if (vo.O == 0) {
                    var1 = 40;
                }

                d_t = new t(Image.createImage(cx.s() + "/on/iconGame0.on"), var1, var1);
                gx = Image.createImage(cx.s() + "/on/select.on");
                if (_8.c_Image == null) {
                    _8.c_Image = Image.createImage(cx.s() + "/on/logo.on");
                }
            } catch (IOException var2) {
                var2.printStackTrace();
            }
        }

        super.P();
        this.u_int = vo.m_int / 2 - _9.U;
        this.W = 4;
        this.gI = 70 * _9.j_int;
        if (vo.O == 0) {
            this.gI = 40;
        }

        this.I = vo.N / this.W;
        if (this.I > 100 * _9.j_int) {
            this.I = 100 * _9.j_int;
        }

        this.gu = d_t.R + _9.U + 5 * _9.j_int;
        this.f_int = (vo.N - this.W * this.I) / 2 + this.I / 2;
        if ((w_int = this.W * this.I - vo.N) < 0) {
            w_int = 0;
        }

        x();
        if (vo.GL == 0) {
            vo.GL = 1;
        }

        o_boolean = true;
        l_boolean = true;
    }

    private static void x() {
        vo.y_int = _j.i_int;
        if (vo.O == 0) {
            vo.y_int = _9.C + 5;
        }

        vo.m_int = vo.n_vo.getHeight() - vo.y_int;

        for (int var0 = 0; var0 < 3; var0++) {
            vo.l_taArr[var0].X = vo.T - vo.y_int;
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                switch (this.A) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        var1 = this.A;
                        vo.e();
                        sa.r().D(3);
                        d9.Tx = (byte)var1;
                        return;
                    case 4:
                        da.O().M();
                    default:
                        return;
                }
            case 1:
                Z = 1;
                vo.G0.k_boolean = false;
                sa var3;
                (var3 = sa.r()).W((byte)-96);
                var3.U();
                vo.e();
                return;
            case 2:
                sa.r().C(1);
                vo.e();
                return;
            case 3:
                this.b();
        }
    }

    public _l() {
        this.gO = new li(cx.dZ, 0);
        super.J = new li(cx.JR, 1);
        super.X = new li("Top", 2);
        if (vo.O == 0) {
            super.g_li = new li(cx.dZ, 3);
        }
    }

    public final void h() {
        this.K(1, -1);
    }

    private void b() {
        o_boolean = true;
        this.gO.r();
    }

    public final void i() {
        if (this.L > 0) {
            this.L--;
            if (this.L == 0 && vo.GB != _z.ah) {
                this.b();
            }
        }

        if (this.b_int != 0) {
            if (gM < 0 || gM > w_int) {
                if (this.b_int > 500) {
                    this.b_int = 500;
                } else if (this.b_int < -500) {
                    this.b_int = -500;
                }

                this.b_int = this.b_int - this.b_int / 5;
                if (tn.h(this.b_int / 10) <= 10) {
                    this.b_int = 0;
                }
            }

            P = gM = gM + this.b_int / 15;
            this.b_int = this.b_int - this.b_int / 20;
        } else if (gM < 0) {
            P = 0;
        } else if (gM > w_int) {
            P = w_int;
        }

        if (gM != P) {
            G = P - gM << 2;
            q_int = q_int + G;
            gM = gM + (q_int >> 4);
            q_int &= 15;
        }

        if (this.x_int >= 0) {
            this.Q = this.Q + this.r_int * this.x_int;
            this.x_int = this.x_int + (this.r_int << 1);
            if (this.x_int <= 0) {
                this.r_int = -this.r_int;
            }

            if (this.Q > 0) {
                this.r_int = -this.r_int;
                this.x_int -= 4;
            }
        }
    }

    public final void l() {
        this.t_int++;
        if (vo.g(4)) {
            if (this.A % this.W > 0) {
                this.A--;
            }
        } else if (vo.g(6)) {
            if (this.A < d_t.b_int - 1 && this.A % this.W < this.W - 1) {
                this.A++;
            }
        } else if (vo.g(2)) {
            if (this.A / this.W > 0) {
                this.A = this.A - this.W;
            }
        } else if (vo.g(8) && this.A / this.W < d_t.b_int / this.W && this.A + this.W < d_t.b_int) {
            this.A = this.A + this.W;
        }

        if (vo.r_boolean) {
            for (int var2 = 0; var2 < cx.BP.length; var2++) {
                if (vo.g(this.f_int + var2 % this.W * this.I - this.gI / 2, this.u_int + var2 / this.W * this.gu - this.gI / 2, this.gI, this.gI + _9.U + 10)) {
                    this.m_int = vo.Gj;
                    this.a_int = this.t_int;
                    this.e_int = gM;
                    this.b_int = 0;
                    vo.r_boolean = false;
                    this.O = true;
                    break;
                }
            }
        }

        if (this.O) {
            int var5 = this.t_int - this.a_int;
            int var3 = this.m_int - vo.u_int;
            this.m_int = vo.u_int;
            if (vo.W) {
                if (this.t_int % 2 == 0) {
                    this.S = vo.u_int;
                    this.gm = this.t_int;
                }

                this.b_int = 0;
                if (P > 0 && P < w_int) {
                    P = this.e_int + var3;
                    this.e_int = P;
                } else {
                    P = this.e_int + vo.u() / 2;
                }

                gM = P;
                if (var5 < 20) {
                    var3 = (P + vo.u_int - (this.f_int - this.I / 2)) / this.I;
                    int var4 = (vo.D - (this.u_int - this.I / 2)) / this.gu;
                    this.A = var4 * this.W + var3;
                    if (this.A < 0) {
                        this.A = 0;
                    }

                    if (this.A >= cx.BP.length) {
                        this.A = cx.BP.length - 1;
                    }
                }

                if (tn.h(vo.Z()) >= 10 * _9.j_int || tn.h(vo.u()) >= 10 * _9.j_int) {
                    o_boolean = true;
                } else if (var5 > 3 && var5 < 8) {
                    o_boolean = false;
                }
            }

            if (vo.G8) {
                var3 = this.S - vo.u_int;
                int var8 = this.t_int - this.gm;
                if (tn.h(var3) > 40 && var8 < 20 && P > 0 && P < w_int) {
                    this.b_int = var3 / var8 * 10;
                }

                this.gm = -1;
                if (tn.h(vo.Z()) < 10 * _9.j_int && tn.h(vo.u()) < 10 * _9.j_int) {
                    if (var5 <= 4) {
                        this.L = 5;
                        o_boolean = false;
                    } else if (!o_boolean) {
                        this.b();
                    }
                }

                this.O = false;
                vo.G8 = false;
            }
        }

        if (vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public final void v(Graphics var1) {
        vo.GU.y(var1);
        if (vo.b_int != 2) {
            vo.GU.s(var1, vo.f_int, (this.u_int - d_t.R / 2) / 2);
        }

        var1.translate(this.f_int, this.u_int);
        var1.translate(-gM, 0);

        for (int var2 = 0; var2 < cx.BP.length; var2++) {
            d_t.H(var2, var2 % this.W * this.I, var2 / this.W * this.gu, 0, 3, var1);
            vo.a_mr.R(var1, cx.BP[var2], var2 % this.W * this.I, var2 / this.W * this.gu + d_t.R / 2 + 5, 2);
            if (this.A == var2 && (!vo.K || !o_boolean)) {
                var1.drawImage(gx, var2 % this.W * this.I, var2 / this.W * this.gu, 3);
            }
        }
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        this.v(var1);
        R(var1, super.X, super.g_li, super.J);
        vo.U(var1);
        vo.k(var1);
    }

    public static void R(Graphics var0, li var1, li var2, li var3) {
        vo.U(var0);
        vo.GU.F(var0);
        if (vo.j__m == null && (vo.Gs == null || vo.Gs == da.d_da)) {
            vo.GU.L(var0, var1, var2, var3);
        }
    }

    public static void G() {
        if (l_boolean && _v.P) {
            _v.P = false;
            _v.i__v().O[4] = 0;
            vo.n_vo.f();
            x();
        }
    }

    private static IOException a(IOException var0) {
        return var0;
    }
}
