package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;

public final class _w extends _j {
    public static _w wc__w;
    private t r_t;
    public t wt_t;
    private byte[] b_byteArr;
    private Vector u_Vector;
    private byte wH;
    private byte L;
    private byte wk_byte = 16;
    private int wK;
    private int d_int;
    private static Image m_Image;
    private static Image wW;
    public int o_int;
    private static int w_int;
    private static int G;
    private static int Q;
    private static int wz_int;
    private static int wu_int;
    private static int O;
    private static int I;
    private static int P;
    private static int s_int;
    private static int x_int;
    public hm t_hm;
    public static String c_String;
    private boolean w9_boolean;
    public static boolean A = false;
    public static Image[] wq_ImageArr = new Image[2];
    private static Vector l_Vector = new Vector();
    private static t wi_t;
    public li wy_li;
    private li wC;
    private int wM;
    private int Z;
    private int wU;
    private int W;
    boolean e_boolean = false;
    private int q_int;
    private int S;
    private long wJ;
    private long wP;
    public static hm wX;
    public static byte f_byte;
    private static long gb;

    public static _w S() {
        return wc__w == null ? (wc__w = new _w()) : wc__w;
    }

    public final void P() {
        super.P();
        if (!qb.n_boolean) {
            vo.p();
        }

        if (m9.P != -1) {
            vo.p();
        }

        super.X = this.wy_li;
        if (vo.Gh) {
            (vo.Gx = new d4()).m();
            super.X = null;
        } else if (_j.D > 0 && f_byte == 1) {
            _f.l__f().x(vo.GB);
        }

        if (vo.GL == 0) {
            vo.GL = 1;
        }

        vo.k_Vector.removeAllElements();
        this.r();
        d9.Tg = -1;
    }

    public _w() {
        cs.F("/main.av");
        this.wt_t = t.j("up", 13 * _9.j_int, 11 * _9.j_int);
        cs.V();
        cs.F("/effect.av");
        m_Image = cs.r("sIc");
        wW = cs.r("b_p");
        cs.V();
        this.wy_li = new li(cx.Gi, 0);
        super.X = this.wy_li;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                if (vo.Gx == null || !d4.u_boolean) {
                    Vector var3;
                    (var3 = new Vector()).addElement(new li("Treo Game", new k_(this)));
                    var3.addElement(new li("Hành động nhanh", new qh()));
                    var3.addElement(new li("Chuyển tài khoản", new tb()));
                    if (vo.O == 0) {
                        var3.addElement(d9.P_d9().TV);
                    }

                    var3.addElement(new li(cx.GB, 1));
                    var3.addElement(new li(cx.J1, 2));
                    if (!_t.c_boolean) {
                        var3.addElement(new li(cx.dn_String, 3));
                    }

                    var3.addElement(new li(cx.dh_String, 4));
                    var3.addElement(new li(cx.GQ, 5));
                    var3.addElement(new li(cx.JR, 6));
                    __.G().b(var3, 0);
                }

                return;
            case 1:
                d9.P_d9().P();
                wi_t = null;
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 1:
                _v.i__v().P();
                return;
            case 2:
                sa.r().W((byte)6, "");
                return;
            case 3:
                d9.P_d9().C();
                return;
            case 4:
                Form var5 = new Form(cx.Gw);
                TextField var6 = new TextField(cx.Jq, "", 50, 3);
                var5.append(var6);
                var5.append(cx.JV);
                Command var3 = new Command(cx.Jr, 4, 1);
                var5.addCommand(var3);
                Command var4 = new Command(cx.dp_String, 2, 1);
                var5.addCommand(var4);
                var5.setCommandListener(new tg(var3, var6));
                Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(var5);
                return;
            case 5:
                sa.r().W((byte)3, null);
                return;
            case 6:
                d9.P_d9().W();
                return;
            case 7:
                d4.O();
                (vo.Gx = new d4()).m();
                super.X = null;
        }
    }

    public final void h() {
        if (!A && vo.GB != _r.t__r) {
            d9.P_d9().P();
            wi_t = null;
        } else {
            d9.P_d9().W();
        }
    }

    public final void j(t var1, byte[] var2, Vector var3, int var4, li var5) {
        k9.I((short)839);
        GameMidlet.a_m6.Z = false;
        this.wk_byte = (byte)var4;
        this.r_t = var1;
        this.b_byteArr = var2;
        this.u_Vector = var3;
        this.wH = 34;
        this.wC = var5;
        if (vo.O == 0) {
            super.g_li = var5;
        }

        this.L = (byte)(var2.length / this.wH);
        super.J = null;
        this.w();
        this.t_hm = null;
        l_Vector.removeAllElements();

        for (int var6 = 0; var6 < 7; var6++) {
            int var7 = var6 * this.wH * this.wk_byte / 10 + 50;
            int var8 = tn.W(10) * (this.L * this.wk_byte / 10) + 20;
            l_Vector.addElement(new ta(var7, var8, tn.W(2)));
        }

        O = I = G = w_int = this.o_int = 0;
        this.r();
        if (A) {
            cs.F("/effect.av");
            wi_t = new t(cs.r("k"), 40 * _9.j_int, 40 * _9.j_int);
            cs.V();
        }
    }

    public final void w() {
        this.wK = (vo.N - this.wH * this.wk_byte) / 2;
        this.d_int = (vo.T - vo.y_int - this.L * this.wk_byte) / 2;
        if (this.wK < 0) {
            this.wK = 0;
        }

        if (this.d_int < 0) {
            this.d_int = 0;
        }

        wu_int = this.wH * this.wk_byte - vo.N;
        x_int = this.L * this.wk_byte - vo.T;
        if (wu_int < 0) {
            G = 0;
            wu_int = 0;
        }

        if (x_int < 0) {
            I = 0;
            x_int = 0;
        }
    }

    public final void i() {
        if (this.wM != 0) {
            if (I < 0 || I > x_int) {
                this.wM = this.wM - this.wM / 4;
                I = I + this.wM / 20;
                if (this.wM / 10 <= 1) {
                    this.wM = 0;
                }
            }

            O = I = I + this.wM / 10;
            this.wM = this.wM - this.wM / 10;
            if (this.wM / 10 == 0) {
                this.wM = 0;
            }
        }

        if (I < 0) {
            O = 0;
            this.wM = 0;
        } else if (I > x_int) {
            O = x_int;
            this.wM = 0;
        }

        if (this.Z != 0) {
            if (G < 0 || G > wu_int) {
                this.Z = this.Z - this.Z / 4;
                G = G + this.Z / 20;
                if (this.Z / 10 <= 1) {
                    this.Z = 0;
                }
            }

            G = G + this.Z / 10;
            this.Z = this.Z - this.Z / 10;
            w_int = G;
            if (this.Z / 10 == 0) {
                this.Z = 0;
            }
        }

        if (G < 0) {
            w_int = 0;
            this.Z = 0;
        } else if (G > wu_int) {
            w_int = wu_int;
            this.Z = 0;
        }

        if (I != O) {
            s_int = O - I << 2;
            P = P + s_int;
            I = I + (P >> 4);
            P &= 15;
        }

        if (G != w_int) {
            wz_int = w_int - G << 2;
            Q = Q + wz_int;
            G = G + (Q >> 4);
            Q &= 15;
        }

        if (O < 0 || I < 0) {
            I = 0;
            O = 0;
        }

        if (O > x_int || I > x_int) {
            O = I = x_int;
        }

        if (w_int < 0 || G < 0) {
            G = 0;
            w_int = 0;
        }

        if (w_int > wu_int || G > wu_int) {
            w_int = G = wu_int;
        }

        for (int var1 = 0; var1 < l_Vector.size(); var1++) {
            ta var2;
            (var2 = (ta)l_Vector.elementAt(var1)).e_int = var2.e_int - (var2.A + (vo.v_int % 5 == 1 ? 1 : 0));
            if (var2.e_int < -this.wK - 50) {
                int var3 = this.wK;
                var2.e_int = var3 + tn.W(4) * 50 + this.wH * this.wk_byte;
                var2.X = tn.W(10) * (this.L * this.wk_byte / 10) + 10;
                var2.A = tn.W(2);
            }
        }
    }

    public static void s() {
        _6._4_String = "e";
        _z.Q = "f";
        _t.f_String = "a";
        d9.t_String = vo.i(c_String, -2);
    }

    public final void l() {
        this.wP++;
        if (vo.Gx == null || !d4.u_boolean) {
            super.l();
        }

        this.e_boolean = false;
        if (vo.S(0, 0, vo.N, vo.m_int)) {
            int var1 = vo.u();
            int var2 = vo.Z();
            if (vo.Gx == null && vo.r_boolean) {
                vo.r_boolean = false;

                for (int var3 = 0; var3 < this.u_Vector.size(); var3++) {
                    k5 var4 = (k5)this.u_Vector.elementAt(var3);
                    if (vo.S(
                        this.wK + var4.z_byte * this.wk_byte + this.wk_byte / 2 - 24 * _9.j_int - G,
                        this.d_int + var4.E * this.wk_byte - 56 * _9.j_int - I,
                        48 * _9.j_int,
                        56 * _9.j_int
                    )) {
                        this.o_int = var3;
                        return;
                    }
                }
            }

            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.q_int = vo.D;
                    this.S = vo.u_int;
                    this.wJ = this.wP;
                }

                this.wM = 0;
                this.Z = 0;
                if (!this.w9_boolean) {
                    this.w9_boolean = true;
                    this.wU = G;
                    this.W = I;
                }

                O = this.W + var2;
                w_int = this.wU + var1;
                S_void();
                I = O;
                G = w_int;
            }

            if (vo.G8) {
                int var6 = (int)(this.wP - this.wJ);
                int var7 = this.q_int - vo.D;
                if (var6 < 10) {
                    if (O >= 0 && O < x_int) {
                        this.wM = var7 / var6 * 10;
                    }

                    var7 = this.S - vo.u_int;
                    if (w_int >= 0 && w_int < wu_int) {
                        this.Z = var7 / var6 * 10;
                    }
                }

                this.wJ = gb;
                this.w9_boolean = false;
                if (tn.h(var1) < 10 && tn.h(var2) < 10) {
                    k5 var5 = (k5)this.u_Vector.elementAt(this.o_int);
                    if (vo.S(
                        this.wK + var5.z_byte * this.wk_byte + this.wk_byte / 2 - 24 * _9.j_int - G,
                        this.d_int + var5.E * this.wk_byte - 56 * _9.j_int - I,
                        48 * _9.j_int,
                        56 * _9.j_int
                    )) {
                        this.wC.r();
                        return;
                    }

                    w_int = vo.u_int + G - vo.f_int;
                    O = vo.D + I - vo.f_int;
                    S_void();
                }
            }
        }

        if (this.t_hm == null) {
            if (vo.g(2) || vo.g(4)) {
                this.o_int--;
                if (this.o_int < 0) {
                    this.o_int = this.u_Vector.size() - 1;
                }

                this.e_boolean = true;
            } else if (vo.g(8) || vo.g(6)) {
                this.o_int++;
                if (this.o_int >= this.u_Vector.size()) {
                    this.o_int = 0;
                }

                this.e_boolean = true;
            }
        } else if (vo.Gx == null) {
            this.t_hm.l();
        }

        if (this.e_boolean) {
            this.r();
        }
    }

    private void r() {
        k5 var1;
        w_int = (var1 = (k5)this.u_Vector.elementAt(this.o_int)).z_byte * this.wk_byte - vo.N / 2;
        O = var1.E * this.wk_byte - vo.T / 2;
        S_void();
    }

    private static void S_void() {
        if (O < 0) {
            O = 0;
        }

        if (O > x_int) {
            O = x_int;
        }

        if (w_int < 0) {
            w_int = 0;
        }

        if (w_int > wu_int) {
            w_int = wu_int;
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        if (vo.Gx == null || !d4.u_boolean) {
            super.y(var1);
        }

        vo.M(var1);
    }

    public final void v(Graphics var1) {
        vo.U(var1);
        var1.setColor(0);
        var1.fillRect(0, 0, vo.N, vo.T);
        var1.translate(this.wK, this.d_int);
        var1.translate(-G, -I);
        int var3 = 0;

        for (boolean var2 = false; var3 < this.b_byteArr.length; var3++) {
            byte var4;
            int var5 = (var4 = this.b_byteArr[var3]) / this.r_t.b_int;
            this.r_t.h(var5, var4 % this.r_t.b_int, var3 % this.wH * this.wk_byte, var3 / this.wH * this.wk_byte, var1);
        }

        for (int var9 = 0; var9 < this.u_Vector.size(); var9++) {
            k5 var11 = (k5)this.u_Vector.elementAt(var9);
            if (var9 == this.o_int) {
                var1.drawImage(wW, var11.z_byte * this.wk_byte + this.wk_byte / 2, var11.E * this.wk_byte, 33);
                if (A) {
                    wi_t.H(var9, var11.z_byte * this.wk_byte + this.wk_byte / 2, var11.E * this.wk_byte - 12 * _9.j_int, 0, 33, var1);
                } else {
                    k9.J(var1, var11.M, var11.z_byte * this.wk_byte + this.wk_byte / 2, var11.E * this.wk_byte - 12 * _9.j_int, 33);
                }
            } else {
                var1.drawImage(m_Image, var11.z_byte * this.wk_byte + this.wk_byte / 2, var11.E * this.wk_byte - var11.o_int / 3, 33);
                var11.o_int++;
                if (var11.o_int >= 9) {
                    var11.o_int = 0;
                }
            }
        }

        Graphics var10 = var1;
        _w var12 = this;

        for (int var13 = 0; var13 < var12.u_Vector.size(); var13++) {
            k5 var6;
            int var7 = (var6 = (k5)var12.u_Vector.elementAt(var13)).z_byte * var12.wk_byte;
            int var8;
            if ((var8 = var6.E * var12.wk_byte) < I + 50) {
                var8 = I + 50;
            }

            if (var8 > I + vo.T - 20) {
                var8 = I + vo.T - 20;
            }

            if (var7 < G + 20) {
                var7 = G + 20;
            }

            if (var7 > G + vo.N - 47) {
                var7 = G + vo.N - 47;
            }

            vo.GA.R(var10, var6.W, var7 + 10, var8 - (var13 == var12.o_int ? 70 * _9.j_int : 35 * _9.j_int) - var6.o_int / 3, 2);
        }

        Graphics var14 = var1;

        for (int var15 = 0; var15 < l_Vector.size(); var15++) {
            ta var16;
            if ((var16 = (ta)l_Vector.elementAt(var15)).e_int > G - 30 && var16.e_int < G + 30 + vo.N && var16.X > I - 20 && var16.X < I + 20 + vo.m_int) {
                var14.drawImage(wq_ImageArr[var16.A], var16.e_int, var16.X, 3);
            }
        }

        vo.U(var1);
    }

    public final void o(byte var1, String var2, String var3, String var4) {
        new StringBuffer().append("onRegisterByEmail: ").append(var3).append("   ").append(var4).toString();
        if (var1 == 0) {
            wX = new mc(this, var2);
        } else if (var1 == 1) {
            wX = new q0(this, var2);
        } else {
            if (var1 == 2) {
                _t.o().HD.M(var3);
                _t.o().Hb.M(var4);
                _t.o().O();
                vo.I("Đăng ký thành công.");
                wX = null;
            }
        }
    }

    static {
        long var0 = 5758894015724293672L;
        long var10002 = -5758894015724293673L ^ var0;
        byte var10001 = -1;
        gb = var10002;
    }
}
