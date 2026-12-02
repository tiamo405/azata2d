package vn.lapro;

import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _6 extends _j {
    public static _6 _s__6;
    public static int _v_int;
    private String _w_String;
    public static Vector _h_Vector;
    private static Vector _n_Vector = new Vector();
    public static Vector _2_Vector = new Vector();
    public static Vector _f_Vector = new Vector();
    public static Vector _z_Vector;
    public static Vector W;
    public static Vector _r_Vector;
    public static Vector _S = new Vector();
    public static Vector[] _E = new Vector[2];
    public static Image[] _N;
    public static String _4_String;
    public static Image t_Image;
    public static Image _Q;
    public static Image d_Image;
    public static t _W;
    public static t r_t;
    public static t _c_t;
    public static t _d_t;
    public static t _b_t;
    public static t G;
    public ta[] _C;
    public static int _K;
    public static int l_int;
    private short[] _6_shortArr = new short[]{33, 34, 35, 36, 37};
    private short[] _T = new short[]{33, 120, 121, 122, 123};
    private short[] _q_shortArr = new short[]{33, 126, 127, 128, 129};
    private Vector _y_Vector;
    public static boolean _H = false;
    public static boolean _e_boolean = false;
    public static ta _L;
    public static ta c_ta;
    public static ta _J;
    public static ta _A;
    public static byte Q = -1;
    public static byte I;
    private ta P;
    private int _Z;
    public static int _o_int = -1;
    public static int ___int = -1;
    private int _7_int;
    private long b_long;
    private long _X;
    private static int u_int = 0;
    private static byte[][] _B = new byte[][]{
        {0, 0, 0, 0, 0, 1, 1, 1, 1, 1},
        {2, 2, 2, 2, 2, 3, 3, 3, 3, 3},
        {4, 4, 4, 4, 4, 5, 5, 5, 5, 5},
        {6, 6, 6, 6, 6, 7, 7, 7, 7, 7},
        {8, 8, 8, 8, 8, 9, 9, 9, 9, 9}
    };
    private static li _0_li;
    private static li e_li;
    private static li _p_li;
    private static li a_li;
    private static li _8_li;
    private static li _G;
    public static md m_md;
    public Vector _Y;
    private boolean _a_boolean;
    private boolean _9_boolean;
    public static int L = -1;
    mq s_mq;
    private long o_long;
    public static boolean Z = false;
    private boolean w_boolean;
    private Vector _R;
    private boolean _P;
    private int _m_int;
    public static byte _g_byte;
    public static byte _x_byte;
    public static byte S;
    public static boolean x_boolean = false;
    public static int O = -1;
    public static int _D = -1;
    public static int _U;
    public static short q_short = 0;
    private boolean A;
    private int _O;
    public static int _I;
    public static int _5_int;

    public static _6 w() {
        if (_s__6 == null) {
            _s__6 = new _6();
        }

        return _s__6;
    }

    public final void P() {
        super.P();
    }

    public static void T() {
        if (_b_t == null) {
            cs.F("/farm.av");
            t_Image = cs.r("buyLand");
            _b_t = t.j("cut", 24 * _9.j_int, 24 * _9.j_int);
            _W = t.j("vp", 16 * _9.j_int, 16 * _9.j_int);
            (_N = new Image[2])[0] = cs.r("w");
            Image[] var0;
            (var0 = _N)[1] = cs.r("g");
            r_t = t.j("wg", 13 * _9.j_int, 9 * _9.j_int);
            _c_t = t.j("m", 27 * _9.j_int, 17 * _9.j_int);
            _d_t = t.j("tc", 13 * _9.j_int, 13 * _9.j_int);
            d_Image = cs.r("focus");
            cs.V();
        }
    }

    public final void F() {
        _0_li = new li(cx.dZ, 0);
        e_li = new li(cx.Gi, 7);
        _p_li = new li(null, 2);
        a_li = new li(null, 3);
        super.X = e_li;
    }

    public _6() {
        short[] var10000 = new short[]{33, 130, 131, 132, 133};
        this._y_Vector = new Vector();
        this._Y = new Vector();
        this._a_boolean = false;
        this._9_boolean = false;
        this.o_long = -1L;
        this._R = new Vector();
        this._P = false;
        this._m_int = 0;
        this.A = true;
        this._O = 0;
        _E[0] = new Vector();
        _E[1] = new Vector();
        this.F();
        cs.F("/farm.av");
        _Q = cs.r("coin");
        G = t.j("iB", 9 * _9.j_int, 13 * _9.j_int);
        cs.V();
        this.g();
        T();
        _8_li = new li(cx.J8, 8);
        _G = new li(cx.JF, 9);
        new li(cx.JF, 16, this);
        new li(cx.dp_String, 18, this);
    }

    public static int Q(int var0) {
        for (int var1 = 1; var1 <= 60; var1++) {
            if (t1.L(var0).Z.indexOf("Thời gian sống: " + var1 + " ngày") != -1) {
                return var1;
            }
        }

        return 0;
    }

    private void v() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < _2_Vector.size(); var2++) {
            y var3;
            e6 var4;
            if ((var4 = i((var3 = (y)_2_Vector.elementAt(var2)).B)).l_byte == 5 && (var4.Y == 4 || var4.Y == 101)) {
                var1.addElement(new l0(var4.w_String, new s8(this, var3), var4));
            }
        }

        i(var1);
    }

    private void g() {
        this._Y.addElement(d9.P_d9().TV);
        li var1 = new li(cx.JR, 20);
        this._Y.addElement(var1);
    }

    private void j() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < _n_Vector.size(); var2++) {
            y var3;
            if (t1.q((var3 = (y)_n_Vector.elementAt(var2)).B) != null) {
                var1.addElement(new u7(var3.C + "(" + var3.c_int + ")", var2, var3));
            }
        }

        i(var1);
    }

    public final void h() {
        vo.e();
        sa.r().D(8);
    }

    private void c_void() {
        int var1;
        if ((var1 = this.q(_L.e_int, _L.X)) - _h_Vector.size() == 0) {
            vo.e();
            ep.u().L(_v_int);
        } else {
            if (var1 >= 0 && var1 < _h_Vector.size()) {
                mu var7;
                if ((var7 = (mu)_h_Vector.elementAt(var1)).Z == 5) {
                    this.C();
                    return;
                }

                if (var7.V == -1
                    && (
                        var7.j_byte == 1 && var7.f_short == this._6_shortArr[1]
                            || var7.j_byte == 2 && var7.f_short == this._T[1]
                            || var7.j_byte == 3 && var7.f_short == this._q_shortArr[1]
                    )) {
                    if (_n_Vector.size() == 0) {
                        vo.I(cx.J0);
                        return;
                    }

                    if (Q == -1) {
                        Vector var8 = new Vector();
                        int var2 = this.q(_L.e_int, _L.X);
                        mu var3 = (mu)_h_Vector.elementAt(var2);
                        mu var4 = null;
                        if (var2 > 0) {
                            var4 = (mu)_h_Vector.elementAt(var2 - 1);
                        }

                        for (int var5 = 0; var5 < _n_Vector.size(); var5++) {
                            y var6;
                            if (t1.q((var6 = (y)_n_Vector.elementAt(var5)).B) != null) {
                                var8.addElement(new ls(var6.C + "(" + var6.c_int + ")", var5, var6));
                            }
                        }

                        if (_v_int == GameMidlet.a_m6.Y && (var3.j_byte == 1 && var2 == 0 || var2 > 0 && var3.j_byte < var4.j_byte)) {
                            var8.addElement(new lk(cx.G));
                        }

                        i(var8);
                    }

                    return;
                }

                this.p(var7);
            }
        }
    }

    public static void e(String var0) {
        Vector var1;
        (var1 = new Vector()).addElement(new li(cx.Gu, 51));
        var1.addElement(new li(cx.Ji, 52));
        var1.addElement(vo.Gp);
        vo.b(var0, var1);
    }

    private void Z(hm var1) {
        if (Q != -1) {
            this._y_Vector.addElement(var1);
        } else {
            var1.l();
        }
    }

    private boolean T(int var1, int var2) {
        boolean var3 = false;

        for (int var4 = 0; var4 < _2_Vector.size(); var4++) {
            e6 var5;
            if ((var5 = i(((y)_2_Vector.elementAt(var4)).B)).Y == 0 && var5.l_byte == var2) {
                this.Z(new qm(this, var5, var1));
                var3 = true;
                break;
            }
        }

        if (!var3) {
            vo.I(cx.GI);
        }

        return var3;
    }

    private void p(mu var1) {
        int var2 = this.q(_L.e_int, _L.X);
        mu var3 = (mu)_h_Vector.elementAt(var2);
        mu var4 = null;
        if (var2 > 0) {
            var4 = (mu)_h_Vector.elementAt(var2 - 1);
        }

        l5 var5 = null;
        if (_v_int == GameMidlet.a_m6.Y && (var3.j_byte < 3 && var2 == 0 || var2 > 0 && var3.j_byte < var4.j_byte)) {
            var5 = new l5(cx.G);
        }

        if (var1.V != -1 && var1.Z < 6 && var1.f_short == 36) {
            this.Z(new sn(this));
        }

        if (var1.V == -1 || var1.Z >= 6) {
            q var9 = new q(this, var1);
            if (var5 != null) {
                Vector var8;
                (var8 = new Vector()).addElement(new lw(cx.BB, var9));
                var8.addElement(var5);
                i(var8);
                return;
            }

            this.Z(var9);
        }

        if (var1.V != -1 && var1.Z < 6 && var2 < _h_Vector.size() && _2_Vector.size() > 0) {
            if (var1.A) {
                this.T(var2, 7);
            } else if (var1.y_boolean) {
                this.T(var2, 3);
            } else if (var1.C < 80) {
                this.T(var2, 2);
            }
        }

        if (Q == -1) {
            Vector var10 = new Vector();
            u6 var6 = new u6(cx.Gz);
            var10.addElement(var6);
            if (_v_int == GameMidlet.a_m6.Y) {
                var10.addElement(new ll(cx.BB, new q9(this, var1)));
            }

            if (var5 != null) {
                var10.addElement(var5);
            }

            for (int var7 = 0; var7 < _2_Vector.size(); var7++) {
                y var11;
                e6 var13;
                if ((var13 = i((var11 = (y)_2_Vector.elementAt(var7)).B)).Y == 0
                    && (var13.l_byte == 3 && var1.y_boolean || var13.l_byte == 7 && var1.A || var13.l_byte != 3 && var13.l_byte != 7)) {
                    String var12 = var13.w_String + "(" + var11.c_int + ")";
                    var10.addElement(new l0(var12, var7, var13));
                }
            }

            i(var10);
        }
    }

    public static void i(Vector var0) {
        int var1 = m9.z_int * _9.j_int;
        if (vo.K) {
            var1 += var1 / 3;
        }

        __.G().p(var0, vo.f_int, var1, var1);
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                vo.h(cx.n_String, 1, this);
                return;
            case 1:
                ep.u().G((short)-1);
                _z.C().h();
                return;
            case 2:
                _z.C().h();
                if (_U == 0) {
                    ep var4;
                    (var4 = ep.u()).W((byte)92);
                    var4.U();
                    return;
                }

                ep.u().n(0);
                return;
            case 3:
                ep.u().T(1, 0);
                return;
            case 4:
                ep.u().T(1, 1);
                return;
            case 5:
                ep.u().U(1, 0);
                return;
            case 6:
                ep.u().U(1, 1);
                return;
            case 7:
                ep.u().e(1);
                return;
            case 8:
                ep.u().v(1);
                return;
            case 9:
                ep.u().o(1, 1);
                return;
            case 10:
                ep.u().o(1, 2);
                return;
            case 11:
                ep.u().n(1);
                return;
            case 12:
                vo.U(cx.Gt, new eq());
                return;
            case 13:
                ep.u().Q(1, 1);
                return;
            case 14:
                ep.u().Q(1, 2);
                return;
            case 15:
                _c.R__c().A(true);
                return;
            case 16:
                ep.u().F(0);
                return;
            case 17:
                ep var3;
                (var3 = ep.u()).W((byte)95);
                var3.U();
                return;
            case 18:
                w().M();
                return;
            case 19:
                ep var2;
                (var2 = ep.u()).W((byte)98);
                var2.U();
                return;
            case 20:
                super.X = null;
                return;
            case 21:
                r.c().A(false);
                return;
            case 22:
                this.G();
                return;
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 1:
                this.q((byte)1, _o_int);
                return;
            case 2:
                if (m9.u_mb != null) {
                    vo.p();
                    ep.u().W(_v_int, ((m8)m9.u_mb).Y);
                    return;
                }
                break;
            case 3:
                if (m9.u_mb != null) {
                    ul var17 = t1.L(o(((m8)m9.u_mb).Y).A);

                    for (int var26 = 0; var26 < _2_Vector.size(); var26++) {
                        if (var2 == var26) {
                            y var32 = (y)_2_Vector.elementAt(var26);
                            this.O(var32, var17.Q == 1 ? 0 : 1);
                        }
                    }

                    return;
                }
                break;
            case 4:
                if (m9.u_mb != null) {
                    for (int var16 = 0; var16 < _2_Vector.size(); var16++) {
                        if (var2 == var16) {
                            y var25;
                            e6 var31 = i((var25 = (y)_2_Vector.elementAt(var16)).B);
                            this.O(var31, var25.B, (mq)m9.u_mb);
                        }
                    }

                    return;
                }
                break;
            case 5:
                for (int var15 = 0; var15 < _n_Vector.size(); var15++) {
                    if (var15 == var2) {
                        int var24;
                        if ((var24 = this.q(_L.e_int, _L.X)) >= _h_Vector.size()) {
                            return;
                        }

                        A(var15, var24);
                    }
                }

                return;
            case 6:
                for (int var14 = 0; var14 < _2_Vector.size(); var14++) {
                    if (var14 == var2) {
                        y var22;
                        if ((var22 = (y)_2_Vector.elementAt(var14)).c_int > 0) {
                            int var30;
                            if ((var30 = this.q(_L.e_int, _L.X)) < _h_Vector.size() && _2_Vector.size() != 0) {
                                e6 var23;
                                byte var33;
                                if ((var33 = (var23 = i(var22.B)).l_byte) != 7) {
                                    if (var33 == 1) {
                                        this.q((byte)2, var23.J);
                                    } else {
                                        this.q(var33, var23.J);
                                    }
                                }

                                ep.u().U(_v_int, var30, var23.J);
                            }
                        } else {
                            vo.I(cx.dJ + var22.C);
                        }
                    }
                }

                return;
            case 7:
                this.q(var2);
                return;
            case 8:
                this.K(5, -1);
                this.j();
                return;
            case 9:
                this._9_boolean = true;
                this.q(0);
                return;
            case 10:
                _H = true;

                for (int var13 = this._O; var13 < _S.size(); var13++) {
                    mq var21;
                    boolean var29;
                    if ((var21 = (mq)_S.elementAt(var13)).n_booleanArr[1]) {
                        m9.u_mb = var21;
                        qq.W().X(var21.H * _9.j_int, var21.G * _9.j_int);
                        qq.T = true;
                        super.g_li = new li(cx.df_String, new h7(this, var21));
                        super.X = _8_li;
                        super.J = _G;
                        var29 = true;
                    } else if (var21.n_booleanArr[0]) {
                        m9.u_mb = var21;
                        qq.W().X(var21.H * _9.j_int, var21.G * _9.j_int);
                        qq.T = true;
                        super.g_li = new li(cx.df_String, new lx(this, var21));
                        super.X = _8_li;
                        super.J = _G;
                        var29 = true;
                    } else if (var21.R && !(var21 instanceof mw) && !(var21 instanceof mt)) {
                        m9.u_mb = var21;
                        qq.W().X(var21.H * _9.j_int, var21.G * _9.j_int);
                        qq.T = true;
                        super.g_li = new li(cx.BF, new lg(this, var21));
                        super.X = _8_li;
                        super.J = _G;
                        var29 = true;
                    } else if (var21.K < 50) {
                        m9.u_mb = var21;
                        qq.W().X(var21.H * _9.j_int, var21.G * _9.j_int);
                        qq.T = true;
                        super.g_li = new li(cx.dY, new ex(this, var21));
                        super.X = _8_li;
                        super.J = _G;
                        var29 = true;
                    } else {
                        var29 = false;
                    }

                    if (var29) {
                        return;
                    }

                    this._O++;
                }

                this.K(8, -1);
                vo.I(cx.H);
                return;
            case 11:
                ep.u().o(0, 0);
                return;
            case 12:
                ep.u().I();
                return;
            case 13:
                if (m_md.x_int > 0) {
                    ep.u().v(0);
                    return;
                }

                ep.u().e(0);
                return;
            case 14:
                ep.u().g();
                return;
            case 15:
                Vector var12;
                (var12 = new Vector()).addElement(new li(cx.da_String, 10));
                var12.addElement(new li(cx.x_String, 8));
                var12.addElement(new li(cx.GV, 9));
                __.G().b(var12, 2);
                return;
            case 16:
                new wb(this).start();
                return;
            case 17:
                Vector var20;
                (var20 = new Vector()).addElement(new li(cx.c_String, 22));
                var20.addElement(new li(cx.x_String, 23));
                var20.addElement(new li(cx.BB, 25));
                var20.addElement(new li("Bón phân", 39));
                __.G().b(var20, 2);
                return;
            case 18:
                this.L();
                return;
            case 19:
                this.b();
                return;
            case 20:
                this.h();
                return;
            case 21:
                Vector var28;
                (var28 = new Vector()).addElement(new li(qu.W[0], 24));
                var28.addElement(new li(qu.W[1], 29));
                __.G().b(var28, 2);
                return;
            case 22:
                f();
                return;
            case 23:
                this.t_void();
                return;
            case 24:
                Vector var4 = new Vector();
                Vector var6 = new Vector();

                for (int var11 = 0; var11 < _S.size(); var11++) {
                    mq var27;
                    ul var19 = t1.L((var27 = (mq)_S.elementAt(var11)).A);
                    if (!var6.contains(String.valueOf(var27.A))) {
                        var6.addElement(String.valueOf(var27.A));
                        var4.addElement(new li("Bán " + var19.V, new df(this, var27)));
                    }
                }

                var4.addElement(new li(qu.x_StringArr[7], 28, -1));
                __.G().b(var4, 1);
                return;
            case 25:
                vo.J.c("Trồng từ ô:", new dn(this), 1);
                vo.J.v_q5.F(true);
                vo.J.v_q5.M(String.valueOf(1));
                return;
            case 26:
                for (int var10 = 0; var10 < _n_Vector.size(); var10++) {
                    if (var10 == var2) {
                        vo.J.c("Trồng từ ô:", new cm(this, var10), 1);
                        vo.J.v_q5.F(true);
                        vo.J.v_q5.M(String.valueOf(1));
                    }
                }

                return;
            case 27:
                hg.X();
                return;
            case 28:
                Q_void(var2);
                return;
            case 29:
                W();
                return;
            case 30:
                Vector var9;
                (var9 = new Vector()).addElement(new li("Quảng nghỉ", 31));
                var9.addElement(new li("Báo danh: " + qu.v(ed.n_boolean), 32));
                var9.addElement(new li("Thu tim: " + qu.v(ed.J), 33));
                __.G().b(var9, 1);
                return;
            case 31:
                vo.J.x(qu.A[7], 34, 1);
                vo.J.v_q5.M(String.valueOf(r.j_short));
                return;
            case 32:
                ed.n_boolean = !ed.n_boolean;
                this.j(30, -1);
                __.G().E = 1;
                __.G().B = false;
                return;
            case 33:
                ed.J = !ed.J;
                this.j(30, -1);
                __.G().E = 2;
                __.G().B = false;
                __.G().g();
                return;
            case 34:
                Vector var8;
                (var8 = new Vector()).addElement(new li("Tưới nước", 35));
                var8.addElement(new li("Chăm sóc hết", 36));
                __.G().b(var8, 2);
                return;
            case 35:
                new Thread(new ct(this, 1)).start();
                return;
            case 36:
                new Thread(new ct(this, 2)).start();
                return;
            case 37:
                e_.w_boolean = ed.K = !ed.K;
                this.j(30, -1);
                __.G().E = 3;
                __.G().B = false;
                __.G().g();
                return;
            case 38:
                Form var7 = new Form("Auto diamond config");
                ChoiceGroup var5;
                (var5 = new ChoiceGroup("", 2)).append("Tự động đi bán đá", null);
                var5.append("Tự động bỏ KCX", null);
                var5.append("Tự động bỏ NHB", null);
                var5.setSelectedIndex(0, e7.w_boolean);
                var5.setSelectedIndex(1, _d.s8_boolean);
                var5.setSelectedIndex(2, _d.sn_boolean);
                var7.append(var5);
                var7.addCommand(new Command("OK", 4, 0));
                var7.addCommand(new Command("CANCEL", 3, 0));
                var7.setCommandListener(new q3(this, var5));
                Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(var7);
                return;
            case 39:
                Vector var18;
                (var18 = new Vector()).addElement(new li("Phân trung cấp", 40));
                var18.addElement(new li("Phân Siêu Cấp", 41));
                var18.addElement(new li("Phâm giảm 15p", 42));
                var18.addElement(new li("Phâm giảm 30p", 43));
                var18.addElement(new li("Phâm giảm 60p", 44));
                __.G().b(var18, 2);
                return;
            case 40:
                this.c(111);
                return;
            case 41:
                this.c(112);
                return;
            case 42:
                this.c(113);
                return;
            case 43:
                this.c(114);
                return;
            case 44:
                this.c(115);
                return;
        }
    }

    private void c(int var1) {
        new Thread(new cg(this, var1)).start();
    }

    public final void O(mq var1, int var2) {
        while (true) {
            boolean var3 = false;

            for (int var4 = 0; var4 < _2_Vector.size(); var4++) {
                y var5;
                i((var5 = (y)_2_Vector.elementAt(var4)).B);
                if (var5.B == var2) {
                    de.Y = true;
                    vo.a("Đang chăm sóc vật nuôi...");
                    ep.u().U(_v_int, var1.Y, var5.B);
                    var3 = true;
                    long var6 = System.currentTimeMillis();

                    while (de.Y) {
                        if (System.currentTimeMillis() - var6 > 20000L) {
                            de.Y = false;
                            H(1000);
                            vo.I("Có lỗi xảy ra.");
                            return;
                        }

                        H(10);
                    }

                    H(550);
                    break;
                }
            }

            if (var3) {
                return;
            }

            de.N = true;
            ep.u().b((short)var2, (byte)50, 1);
            long var8 = System.currentTimeMillis();

            while (de.N) {
                if (System.currentTimeMillis() - var8 > 15000L) {
                    de.N = false;
                    vo.I("Có lỗi xảy ra.");
                    return;
                }

                H(10);
            }

            H(550);
        }
    }

    public final void C(int var1, int var2) {
        while (true) {
            boolean var3 = false;

            for (int var4 = 0; var4 < _2_Vector.size(); var4++) {
                e6 var5;
                if ((var5 = i(((y)_2_Vector.elementAt(var4)).B)).Y == 0 && var5.l_byte == var2) {
                    de.Y = true;
                    vo.a("Đang chăm sóc cây trồng...");
                    ep.u().U(_v_int, var1, var5.J);
                    new StringBuffer().append("id care=").append(var5.J).append(" case ").append(var2).toString();
                    var3 = true;
                    long var6 = System.currentTimeMillis();

                    while (de.Y) {
                        if (System.currentTimeMillis() - var6 > 20000L) {
                            de.Y = false;
                            H(1000);
                            vo.I("Có lỗi xảy ra.");
                            return;
                        }

                        H(10);
                    }

                    H(550);
                    break;
                }
            }

            if (var3) {
                return;
            }

            new StringBuffer().append("het thuoc case=").append(var2).toString();
            de.N = true;
            vo.a("Đang mua vật phẩm...");
            switch (var2) {
                case 2:
                    ep.u().b((short)112, (byte)50, 1);
                    break;
                case 3:
                    ep.u().b((short)123, (byte)50, 1);
                case 4:
                case 5:
                case 6:
                default:
                    break;
                case 7:
                    ep.u().b((short)124, (byte)50, 1);
            }

            long var8 = System.currentTimeMillis();

            while (de.N) {
                if (System.currentTimeMillis() - var8 > 15000L) {
                    de.N = false;
                    vo.I("Có lỗi xảy ra.");
                    return;
                }

                H(10);
            }

            H(550);
        }
    }

    private void t_void() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < _n_Vector.size(); var2++) {
            y var3;
            if (t1.q((var3 = (y)_n_Vector.elementAt(var2)).B) != null) {
                var1.addElement(new ly(var3.C + "(" + var3.c_int + ")", var2, var3));
            }
        }

        i(var1);
    }

    public static boolean F(short var0, int var1) {
        y var2;
        k7 var7;
        int var8;
        if ((var8 = (var2 = y.w(_n_Vector, var0)) != null ? var2.c_int : 0) < var1 && (var7 = t1.q(var0)) != null) {
            de.N = true;
            ep.u().b(var0, (byte)(99 - var8), var7.K[0] > 0 ? 1 : 2);
            long var5 = System.currentTimeMillis();

            while (de.N) {
                if (System.currentTimeMillis() - var5 > 10000L) {
                    de.N = false;
                    return false;
                }

                H(100);
            }

            H(1000);
        }

        return true;
    }

    private static void f() {
        if (GameMidlet.a_m6.Y != _v_int) {
            vo.I("Không thể sử dụng chức năng này tại nông trại của người khác.");
        } else {
            boolean var0 = false;

            for (int var1 = 0; var1 < _h_Vector.size(); var1++) {
                mu var2;
                (var2 = (mu)_h_Vector.elementAt(var1)).O = false;
                if (var2.Z == 5) {
                    var0 = true;
                    ep.u().n(_v_int, var1);
                }

                if (!var0) {
                    vo.I("Không có việc gì làm.");
                }
            }
        }
    }

    public static void W() {
        for (int var0 = 0; var0 < _S.size(); var0++) {
            mq var1;
            ul var2 = t1.L((var1 = (mq)_S.elementAt(var0)).A);
            if (var1.I > 0) {
                var1.I = 0;
                if (var2.Q == 1) {
                    b(var1);
                    W(-50);
                }

                if (var2.Q == 2) {
                    b(var1);
                    W(-51);
                }
            }
        }
    }

    private static void Q_void(int var0) {
        for (int var1 = 0; var1 < _S.size(); var1++) {
            mq var2;
            ul var3 = t1.L((var2 = (mq)_S.elementAt(var1)).A);
            if (var2.E <= var3.Y * 60 || var2.A != var0 && var0 != -1) {
                if (var2.E < var3.Y * 60 && (var2.A == var0 || var0 == -1)) {
                    var2.q(100, "Em chưa lớn mà anh.", (byte)0);
                }
            } else {
                ep.u().P(_v_int, (byte)var2.Y);
            }
        }
    }

    static void f(_6 var0) {
        if (GameMidlet.a_m6.Y != _v_int) {
            vo.I("Không thể sử dụng chức năng này tại nông trại của người khác.");
        } else {
            try {
                qk var1 = r.I.V("quick-buy-products");
                sa.r().F(Integer.parseInt(var1.P(0)), (byte)Integer.parseInt(var1.P(1)), Integer.parseInt(var1.P(2)));
                var1 = r.I.V("quick-care");
                sr.S().C(Integer.parseInt(var1.P(0)), Integer.parseInt(var1.P(1)), Integer.parseInt(var1.P(2)));
            } catch (NumberFormatException var6) {
                var6.printStackTrace();
            } catch (kd var7) {
                var7.printStackTrace();
            }

            ep.u().U(_v_int, 0, 100);
            var0.j(12, -1);

            for (int var9 = 0; var9 < _h_Vector.size(); var9++) {
                mu var2;
                (var2 = (mu)_h_Vector.elementAt(var9)).O = false;
                if (var2.Z == 5 && var2.V != -1) {
                    de.O = true;
                    ep.u().n(_v_int, var9);
                    long var4 = System.currentTimeMillis();

                    while (de.O) {
                        if (System.currentTimeMillis() - var4 > 20000L) {
                            de.O = false;
                            vo.I("Có lỗi xảy ra.");
                            return;
                        }

                        H(100);
                    }
                }
            }

            if (q_short != 0) {
                var0.G();
                if (_U == 0) {
                    var0.d(2);
                    H(500);
                }

                _z.C().h();
            }

            W();
            H(1000);
            vo.I("Đã chăm sóc xong.");
        }
    }

    static void Z(_6 var0, int var1) {
        Q_void(var1);
    }

    static void J(_6 var0, int var1, int var2) {
        var0 = var0;
        var1--;
        var2--;
        if (GameMidlet.a_m6.Y != _v_int) {
            vo.I("Không thể sử dụng chức năng này tại nông trại của người khác.");
        } else {
            for (int var3 = 0; var3 < _h_Vector.size(); var3++) {
                if (var3 >= var1 && var3 <= var2) {
                    mu var4;
                    (var4 = (mu)_h_Vector.elementAt(var3)).O = false;
                    var0.I(var4, 1);
                    var4.Z = 0;
                    m9.d_shortArr[var4.W * m9.h_short + var4.x_int] = var4.f_short;
                    if (var4.V != -1) {
                        ep.u().B(_v_int, var3, -1);
                    }

                    var4.V = -1;
                }
            }
        }
    }

    static void f(_6 var0, int var1, int var2, int var3) {
        var0 = var0;
        var2--;
        var3--;
        if (GameMidlet.a_m6.Y != _v_int) {
            vo.I("Không thể sử dụng chức năng này tại nông trại của người khác.");
        } else {
            y var8;
            if (!F((var8 = (y)_n_Vector.elementAt(var1)).B, _h_Vector.size())) {
                vo.I("Không thể mua hạt giống.");
            } else {
                for (int var4 = 0; var4 < _h_Vector.size(); var4++) {
                    if (var4 >= var2 && var4 <= var3) {
                        boolean var5 = false;
                        mu var6;
                        (var6 = (mu)_h_Vector.elementAt(var4)).O = false;
                        if (var6.V == -1 || var6.Z >= 6) {
                            var0.I(var6, 1);
                            var6.Z = 0;
                            m9.d_shortArr[var6.W * m9.h_short + var6.x_int] = var6.f_short;
                            if (var6.V != -1) {
                                ep.u().B(_v_int, var4, -1);
                            }

                            var6.V = -1;
                            var5 = true;
                            ep.u().B(_v_int, var4, var8.B);
                        }

                        if (!var5) {
                            vo.I("Không có việc gì làm.");
                        }
                    }
                }
            }
        }
    }

    public static void r(int var0) {
        for (int var1 = 0; var1 < t1.s_Vector.size(); var1++) {
            ul var2;
            if ((var2 = (ul)t1.s_Vector.elementAt(var1)).p_byte == var0) {
                if (var2.D[0] > 0) {
                    ep.u().X(var2, 1);
                    return;
                }

                ep.u().X(var2, 2);
                return;
            }
        }
    }

    private void q(int var1) {
        ___int = 0;
        super.X = new li(cx.J8, 5);
        super.J = null;
        qq.T = true;
        super.g_li = null;
        this._a_boolean = true;
        L = var1;
    }

    private void O(e6 var1, short var2, mq var3) {
        this.Z(new k(this, var1, var2, var3));
    }

    protected final void O(y var1, int var2) {
        int var3 = GameMidlet.a_m6.r_byte == 0 ? 1 : -1;
        int var4 = _E[var2].size();
        if (var1.c_int - var4 <= 0) {
            vo.I(cx.m_String);
        } else {
            for (int var5 = 0; var5 < 3 && var5 < var1.c_int - var4; var5++) {
                mg var6 = new mg(GameMidlet.a_m6.H, GameMidlet.a_m6.G - 40);
                e6 var7 = i(var1.B);
                var6.C = var1.B;
                var6.n_int = var6.v_int = 2;
                var6.Y = -(4 + tn.W(3));
                var6.I = var3 * (2 + tn.W(3));
                int var8 = GameMidlet.a_m6.G - 20;
                var6.J = var8 + tn.W(4) * 5;
                if (var7.Y == 4) {
                    int var9 = m9.d(GameMidlet.a_m6.H, GameMidlet.a_m6.G + 23);
                    if (m9.d_shortArr[var9] == 14) {
                        var6.J = 50 + tn.W(50);
                        var6.I = var3 * tn.W(3);
                    }
                }

                var6.K = new tj(var6);
                _E[var2].addElement(var6);
                m9.F.addElement(var6);
            }
        }
    }

    public static void J(int var0, int var1, mu var2, mq var3) {
        if (m9.r_int != 25 && var0 != var1) {
            String var4 = "";
            if (var1 - var0 > 0) {
                var4 = var4 + "+";
            }

            int var5;
            int var6;
            if (var2 != null) {
                var5 = var2.x_int * m9.z_int + m9.z_int / 2;
                var6 = var2.W * m9.z_int - m9.z_int / 2;
            } else {
                var5 = var3.H;
                var6 = var3.G - 30;
            }

            vo.V(var4 + (var1 - var0), var5, var6, 0, -1);
        }
    }

    private void C() {
        if (GameMidlet.a_m6.Y == _v_int) {
            int var1 = this.q(_L.e_int, _L.X);
            GameMidlet.a_m6.getClass();
            ep.u().n(_v_int, var1);
        }
    }

    private static void A(int var0, int var1) {
        if (vo.Gh) {
            d4.L();
        }

        y var2 = (y)_n_Vector.elementAt(var0);
        ep.u().B(_v_int, var1, var2.B);
    }

    private int q(int var1, int var2) {
        for (int var3 = 0; var3 < this._C.length; var3++) {
            for (int var4 = 0; var4 < 12; var4++) {
                int var5 = this._C[var3].e_int + var4 / 4;
                int var6 = this._C[var3].X + var4 % 4;
                if (var1 == var5 && var2 == var6) {
                    return var3 * 12 + var4;
                }
            }
        }

        return -1;
    }

    private void q(byte var1, int var2) {
        _o_int = var2;
        Q = var1;
        GameMidlet.a_m6.M = -1;
        GameMidlet.a_m6.kr_int = -1;
        GameMidlet.a_m6.kd_int = -1;
        if (Q == 4) {
            this.P = new ta(m9.u_mb.H / m9.z_int, m9.u_mb.G / m9.z_int);
        } else {
            this.P = new ta(_L.e_int, _L.X);
        }

        GameMidlet.a_m6.h_int = this.P.X * m9.z_int + m9.z_int / 2;
        GameMidlet.a_m6.V = this.P.e_int * m9.z_int;
        if (GameMidlet.a_m6.r_byte == 2) {
            m6 var3 = GameMidlet.a_m6;
            GameMidlet.a_m6.V = var3.V + m9.z_int;
        }
    }

    private void N() {
        for (int var1 = 0; var1 < this._C.length; var1++) {
            for (int var2 = 0; var2 < 12; var2++) {
                int var3 = this._C[var1].e_int + var2 / 4;
                int var4 = this._C[var1].X + var2 % 4;
                if (var1 * 12 + var2 < _h_Vector.size()) {
                    m9.D(var3, var4);
                    mu var5;
                    (var5 = (mu)_h_Vector.elementAt(var1 * 12 + var2)).k_short = (short)(var1 * 12 + var2);
                    var5.x_int = var3;
                    var5.W = var4;
                    var5.H = var3 * m9.z_int + m9.z_int / 2;
                    var5.G = var4 * m9.z_int + 18;
                    this.X(var1 * 12 + var2);
                    m9.i_Vector.addElement(var5);
                } else {
                    if (var1 * 12 + var2 == _h_Vector.size()) {
                        m9.i_Vector.addElement(new mf(-3, var3 * m9.z_int + 20, var4 * m9.z_int + 20, t_Image.getWidth()));
                        m9.D(var3, var4);
                        m9.c(m9.i_Vector);
                    }

                    if (m9.d_shortArr[var4 * m9.h_short + var3] == this._6_shortArr[0]) {
                        m9.c(m9.i_Vector);
                        return;
                    }

                    if (var3 == this._C[var1].e_int && var4 == this._C[var1].X) {
                        m9.d_shortArr[var4 * m9.h_short + var3] = 4;
                    }
                }
            }
        }

        m9.c(m9.i_Vector);
    }

    public final void i() {
        this._Z += 2;
        if (this._Z >= 10) {
            this._Z = 0;
        }

        if (Q != -1) {
            I = _B[Q][this._Z];
            this._7_int++;
            if (this._7_int > 10) {
                this._7_int = 0;
                this.I();
            }
        }

        if (m9.r_int == 24 && m9.r_int == 53 && (System.currentTimeMillis() - this.b_long) / 1000L > 300L) {
            this.b_long = System.currentTimeMillis();
            this.R(_v_int, true);
        }

        vo.q_m9.r();
        if (!_H && !Z && L == -1) {
            this.e();
        }

        label173: {
            if (Q != -1 && this.o_long == -1L && GameMidlet.a_m6.w_byte == 0) {
                this.o_long = System.currentTimeMillis() / 100L;
                int var1 = -1;
                if (this.P != null) {
                    var1 = this.q(this.P.e_int, this.P.X);
                }

                if (Q == 4) {
                    var1 = 0;
                }

                if (this.P.e_int * m9.z_int < GameMidlet.a_m6.H) {
                    GameMidlet.a_m6.r_byte = 2;
                } else {
                    GameMidlet.a_m6.r_byte = 0;
                }

                GameMidlet.a_m6.T = GameMidlet.a_m6.r_byte;
                if (this.s_mq != null) {
                    this.s_mq.o_boolean = false;
                    this.s_mq = null;
                }

                if (var1 == -1) {
                    this.I();
                    break label173;
                }

                mf var2 = new mf(-2, GameMidlet.a_m6.H, GameMidlet.a_m6.G - 5, _b_t.G);
                m9.i_Vector.addElement(var2);
                byte var4 = 0;
                if (Q == 0) {
                    var4 = 5;
                    var2.G = GameMidlet.a_m6.G - 8;
                }

                if (GameMidlet.a_m6.r_byte == 0) {
                    var2.H = GameMidlet.a_m6.H + 10 + var4;
                } else {
                    var2.H = GameMidlet.a_m6.H - 10 - var4;
                }
            }

            if (this.o_long != -1L && (Q == 1 || Q == 0 || Q == 2) && System.currentTimeMillis() / 100L - this.o_long > 2L) {
                this.o_long = System.currentTimeMillis() / 100L;
                if (GameMidlet.a_m6.w_byte == 6) {
                    GameMidlet.a_m6.B((byte)0);
                } else {
                    GameMidlet.a_m6.B((byte)6);
                }
            }
        }

        if ((m9.r_int == 24 || m9.r_int == 53) && _S.size() > 0 && ++u_int > 250) {
            u_int = 0;
            int var5 = tn.W(_S.size());
            mq var8 = (mq)_S.elementAt(var5);
            String var6 = "";
            if (var8.n_booleanArr[0]) {
                var6 = var6 + cx.dK;
            }

            if (var8.n_booleanArr[1]) {
                if (!var6.equals("")) {
                    var6 = var6 + ", ";
                }

                var6 = var6 + cx.T;
            }

            if (var8.R) {
                if (!var6.equals("")) {
                    var6 = var6 + ", ";
                }

                var6 = var6 + cx.dC;
            }

            if (var8.K < 20) {
                if (!var6.equals("")) {
                    var6 = var6 + ", ";
                }

                var6 = var6 + cx.JJ;
            }

            if (!var6.equals("")) {
                var8.m_qe = new qe(25, var6, (byte)0);
                var8.m_qe.L(var8.H, var8.G - 45);
            }
        }

        if (System.currentTimeMillis() / 1000L - this._X / 1000L >= 1L) {
            if (_U > 0) {
                _U--;
            }

            this._X = System.currentTimeMillis();

            try {
                for (int var7 = 0; var7 < _h_Vector.size(); var7++) {
                    mu var9;
                    if ((var9 = (mu)_h_Vector.elementAt(var7)).V != -1 && var9.Z < 5) {
                        var9.X++;
                        if ((long)(t1.q(var9.V).i_short * 60 * 60) - var9.X <= 0L) {
                            var9.Z = 5;
                        }
                    }
                }

                return;
            } catch (Exception var3) {
            }
        }
    }

    private void I() {
        for (int var1 = 0; var1 < m9.i_Vector.size(); var1++) {
            if (((mf)m9.i_Vector.elementAt(var1)).u_int == -2) {
                m9.i_Vector.removeElementAt(var1);
                if (var1 > 0) {
                    var1--;
                }
            }
        }

        this.o_long = -1L;
        int var6 = -1;
        if (this.P != null) {
            int var2 = this.P.X;
            var6 = this.P.e_int;
            int var3 = _h_Vector.size();
            int var4 = 0;

            while (true) {
                if (var4 >= var3) {
                    var6 = -1;
                    break;
                }

                mu var5;
                if ((var5 = (mu)_h_Vector.elementAt(var4)).x_int == var6 && var5.W == var2) {
                    var6 = var4;
                    break;
                }

                var4++;
            }

            var6 = var6;
        }

        if (var6 == -1) {
            Q = -1;
            GameMidlet.a_m6.w_byte = 0;
            GameMidlet.a_m6.M = 0;
            this.J_void();
        } else {
            if (_o_int == -1) {
                mu var9 = (mu)_h_Vector.elementAt(var6);
                switch (Q) {
                    case 0:
                        this.I(var9, 1);
                        var9.Z = 0;
                        m9.d_shortArr[var9.W * m9.h_short + var9.x_int] = var9.f_short;
                        if (var9.V != -1) {
                            ep.u().B(_v_int, var6, -1);
                        }

                        var9.V = -1;
                        if (vo.Gh) {
                            d4.L();
                        }
                        break;
                    case 1:
                        this.I(var9, 4);
                        var9.T = false;
                        m9.d_shortArr[var9.W * m9.h_short + var9.x_int] = var9.f_short;
                        ep.u().U(_v_int, var6, 100);
                    case 2:
                }
            }

            _o_int = -1;
            this.P = null;
            Q = -1;
            GameMidlet.a_m6.M = 0;
            GameMidlet.a_m6.w_byte = 0;
            this.J_void();
        }
    }

    private void J_void() {
        if (_H) {
            this.j(10, -1);
        } else if (this._y_Vector.size() > 0) {
            hm var1;
            (var1 = (hm)this._y_Vector.elementAt(0)).l();
            this._y_Vector.removeElement(var1);
        } else {
            if (this._9_boolean) {
                this.m();
            }
        }
    }

    private void e() {
        if (m9.r_int != 25) {
            int var1;
            if (GameMidlet.a_m6.r_byte == 2) {
                var1 = GameMidlet.a_m6.H - 23;
            } else {
                var1 = GameMidlet.a_m6.H + 23;
            }

            var1 /= m9.z_int;
            int var2 = GameMidlet.a_m6.G / m9.z_int;
            short var3 = m9.A[var2 * m9.h_short + var1];
            int var4 = this.q(var1, var2);
            if (var3 == 51 && var4 <= _h_Vector.size()) {
                _L.e_int = var1;
                _L.X = var2;
                if (Q != 0 && Q != 1) {
                    super.g_li = _0_li;
                    return;
                }

                super.g_li = null;
                return;
            }

            if (super.g_li == _0_li || super.g_li == a_li) {
                super.g_li = null;
            }

            _L.e_int = -1;
            _L.X = -1;
            if (m9.u_mb == null) {
                var2 = m9.d(GameMidlet.a_m6.H + 12, GameMidlet.a_m6.G);
                var1 = m9.d(GameMidlet.a_m6.H, GameMidlet.a_m6.G + 12);
                boolean var7;
                if ((m9.d_shortArr[var2] != 100 || GameMidlet.a_m6.r_byte != 0) && m9.d_shortArr[var1] != 14) {
                    super.g_li = null;
                    var7 = false;
                } else {
                    super.g_li = a_li;
                    var7 = true;
                }

                if (var7) {
                    return;
                }
            }

            if (m9.u_mb != null && super.g_li == null) {
                if (super.J == null) {
                    super.J = m9.b_li;
                }

                super.g_li = _p_li;
            }

            if (m9.u_mb == null) {
                super.J = null;
            }

            if (m9.u_mb == null && super.g_li == _p_li) {
                super.g_li = null;
            }
        }
    }

    public final void l() {
        try {
            if (this.w_boolean
                && GameMidlet.a_m6.w_byte == 0
                && GameMidlet.a_m6.M == 0
                && GameMidlet.a_m6.H == GameMidlet.a_m6.V
                && GameMidlet.a_m6.G == GameMidlet.a_m6.h_int) {
                this.w_boolean = false;
                GameMidlet.a_m6.r_byte = 0;
                this.e();
                if (Q == -1) {
                    if (L != -1) {
                        label297:
                        if (this._R.size() > 0 && L != -1) {
                            ta var1 = (ta)this._R.elementAt(0);
                            mu var2;
                            (var2 = (mu)_h_Vector.elementAt(var1.A)).O = false;
                            _L.e_int = var2.H / m9.z_int;
                            _L.X = var2.G / m9.z_int;
                            if (this._9_boolean) {
                                if (var2.Z == 5) {
                                    this.C();
                                    this.m();
                                } else {
                                    boolean var3 = false;
                                    if (var2.V != -1 && var2.Z < 6 && var2.f_short == 36) {
                                        this.Z(new tf(this, var2));
                                        var3 = true;
                                    }

                                    if (var2.V != -1 && var2.Z < 6) {
                                        if (var1.A >= _h_Vector.size()) {
                                            break label297;
                                        }

                                        if (var2.A && this.T(var1.A, 7)) {
                                            var3 = true;
                                        }

                                        if (var2.y_boolean && this.T(var1.A, 3)) {
                                            var3 = true;
                                        }

                                        if (var2.C < 80) {
                                            boolean var4 = false;

                                            for (int var17 = 0; var17 < _2_Vector.size(); var17++) {
                                                e6 var5;
                                                if ((var5 = i(((y)_2_Vector.elementAt(var17)).B)).l_byte == 2 && (var5.J == 111 || var5.J == 112)) {
                                                    var4 = true;
                                                    ep.u().U(_v_int, var1.A, var5.J);
                                                    break;
                                                }
                                            }

                                            if (!var4) {
                                                vo.I(cx.g_String);
                                            }
                                        }
                                    }

                                    if (!var3) {
                                        this.m();
                                    }
                                }
                            } else if (var2.Z == 5) {
                                this.C();
                                this.m();
                            } else {
                                this.Z(new eb(this, var2));
                                this.Z(new h(this, var1));
                            }

                            this._R.removeElement(var1);
                        }
                    } else {
                        L = -1;
                        this.c_void();
                    }
                }
            }

            if (___int != -1) {
                if (vo.g(2)) {
                    vo.GS[2] = false;
                    int var13 = ___int;
                    if (___int % 12 % 4 != 0) {
                        var13--;
                    }

                    if (var13 >= 0) {
                        ___int = var13;
                    }
                } else if (vo.g(4)) {
                    vo.GS[4] = false;
                    int var11 = ___int;
                    var11 -= 4;
                    if (var11 >= 0) {
                        ___int = var11;
                    }
                } else if (vo.g(6)) {
                    vo.GS[6] = false;
                    int var9 = ___int;
                    var9 += 4;
                    if (var9 < _h_Vector.size()) {
                        ___int = var9;
                    }
                } else if (vo.g(8)) {
                    vo.GS[8] = false;
                    int var8 = ___int;
                    if (___int % 12 % 4 != 3) {
                        var8++;
                    }

                    if (var8 < _h_Vector.size()) {
                        ___int = var8;
                    }
                } else {
                    label246:
                    if (vo.g(5)) {
                        int var7 = m9.z_int;
                        mu var18;
                        if ((var18 = (mu)_h_Vector.elementAt(___int)).V != -1 && var18.Z < 6) {
                            if (this._9_boolean) {
                                if (!var18.O) {
                                    this._R.addElement(new ta(var18.H / var7, var18.G / var7, ___int));
                                }

                                var18.O = true;
                                this.m();
                                break label246;
                            }
                        } else if (!this._9_boolean) {
                            if (!var18.O) {
                                this._R.addElement(new ta(var18.H / var7, var18.G / var7, ___int));
                            }

                            var18.O = true;
                            this.m();
                            break label246;
                        }

                        vo.I(cx.BI);
                    }
                }

                if (vo.O == 0) {
                    mu var14 = (mu)_h_Vector.elementAt(___int);
                    qq.W().X(var14.H, var14.G);
                }
            }

            if (vo.r_boolean) {
                int var15 = vo.u_int + qq.W().u_int;
                int var19 = vo.D + qq.W().g_int;
                int var21 = m9.z_int * _9.j_int;
                if (var19 / var21 * m9.h_short + var15 / var21 >= 0
                    && var19 / var21 * m9.h_short + var15 / var21 <= m9.A.length
                    && m9.A[var19 / var21 * m9.h_short + var15 / var21] == 51) {
                    this._P = true;
                    Z = true;
                    var21 = this.q(var15 / var21, var19 / var21);
                    mu var25 = (mu)_h_Vector.elementAt(var21);
                    _L.e_int = var25.H / m9.z_int;
                    _L.X = var25.G / m9.z_int;
                }
            }

            if (this._P && vo.G8) {
                this._P = false;
                Z = false;
                int var16 = vo.u_int + qq.W().u_int;
                int var20 = vo.D + qq.W().g_int;
                int var23 = m9.z_int * _9.j_int;
                if (!this._a_boolean && super.g_li != null && _L != null && var16 / var23 == _L.e_int && var20 / var23 == _L.X) {
                    super.g_li.r();
                } else if (var20 / var23 * m9.h_short + var16 / var23 >= 0
                    && var20 / var23 * m9.h_short + var16 / var23 <= m9.A.length
                    && m9.A[var20 / var23 * m9.h_short + var16 / var23] == 51) {
                    var23 = this.q(var16 / var23, var20 / var23);
                    mu var26 = (mu)_h_Vector.elementAt(var23);
                    _L.e_int = var26.H / m9.z_int;
                    _L.X = var26.G / m9.z_int;
                    if (this._a_boolean && var23 >= 0 && var23 < _h_Vector.size()) {
                        ___int = var23;
                        if (var26.V != -1 && var26.Z != 5 && var26.Z < 6) {
                            vo.G8 = false;
                            if (this._9_boolean) {
                                if (!var26.O) {
                                    this._R.addElement(new ta(var16 / m9.z_int, var20 / m9.z_int, var23));
                                }

                                var26.O = true;
                                this.m();
                            } else if (var26.Z != 5) {
                                vo.I(cx.JO);
                            }
                        } else {
                            vo.G8 = false;
                            if (this._9_boolean && var26.Z != 5) {
                                vo.I(cx.S);
                            } else {
                                if (!var26.O) {
                                    this._R.addElement(new ta(var16 / m9.z_int, var20 / m9.z_int, var23));
                                }

                                var26.O = true;
                                this.m();
                            }
                        }
                    } else {
                        vo.Gj = vo.u_int = vo.u_int - m9.z_int * _9.j_int;
                        this.w_boolean = true;
                    }
                }
            }

            if (vo.Gw[5] && (m9.r_int == 24 || m9.r_int == 53) && super.X != null && super.g_li == null) {
                super.X.r();
            }

            super.l();
            vo.q_m9.U();
            if (Q == -1) {
                GameMidlet.a_m6.g();
            }
        } catch (Exception var6) {
        }
    }

    private void m() {
        if (this._R.size() > 0 && L != -1) {
            this.w_boolean = true;
            ta var1 = (ta)this._R.elementAt(0);
            if (GameMidlet.a_m6.kO == null) {
                m9.g_ta = new ta();
                GameMidlet.a_m6.w();
            }

            m9.g_ta.e_int = var1.e_int * 24 - 24;
            m9.g_ta.X = var1.X * 24 + 12;
            GameMidlet.a_m6.M = -5;
            GameMidlet.a_m6.k__int = -1;
            GameMidlet.a_m6.V = GameMidlet.a_m6.H;
            GameMidlet.a_m6.h_int = GameMidlet.a_m6.G;
            GameMidlet.a_m6.x_ta = m9.g_ta;
            GameMidlet.a_m6.W();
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
        vo.q_m9.U(var1);
        vo.q_m9.m(var1);
        if (___int >= 0) {
            if (this._m_int >= 8) {
                this._m_int = 0;
            }

            mu var2 = (mu)_h_Vector.elementAt(___int);
            var1.drawImage(d9.l_Image, var2.H * _9.j_int, (var2.G - 24 + this._m_int / 2) * _9.j_int, 3);
            this._m_int++;
        } else if (vo.O == 0 && _L != null && _L.e_int != -1 && m9.r_int != 25) {
            if (this._m_int >= 8) {
                this._m_int = 0;
            }

            var1.drawImage(d9.l_Image, (_L.e_int * m9.z_int + m9.z_int / 2) * _9.j_int, (_L.X * m9.z_int - 4 + this._m_int / 2) * _9.j_int, 3);
            this._m_int++;
        }

        if (m9.r_int != 25) {
            vo.GO.R(var1, this._w_String != null ? this._w_String : "", (c_ta.e_int + 26) * _9.j_int, (c_ta.X - 14) * _9.j_int + (_9.j_int - 1) * 7, 2);
        }

        vo.U(var1);
        m9.h(var1);
    }

    public static void x(Vector var0, Vector var1, Vector var2, Vector var3, byte var4, boolean var5) {
        _n_Vector = var0;
        _e_boolean = var5;
        _g_byte = var4;
        int var7 = _n_Vector.size();

        for (int var8 = 0; var8 < var7; var8++) {
            k7 var6;
            y var10;
            if ((var6 = t1.q((var10 = (y)_n_Vector.elementAt(var8)).B)) != null) {
                var10.C = var6.H;
            }
        }

        _z_Vector = var1;

        for (int var9 = 0; var9 < _z_Vector.size(); var9++) {
            k((y)_z_Vector.elementAt(var9));
        }

        _2_Vector = var2;
        _f_Vector = var3;
    }

    private static void k(y var0) {
        if (var0.B < 50) {
            var0.f_intArr[0] = t1.q(var0.B).L;
            var0.C = t1.q(var0.B).H;
        } else {
            if (var0.B < 100) {
                var0.f_intArr[0] = t1.L(var0.B).H;
                if (t1.L(var0.B).Q == 1) {
                    var0.C = cx.d8_String + " " + t1.L(var0.B).V;
                    return;
                }

                if (t1.L(var0.B).Q == 2) {
                    if (var0.B == 55) {
                        var0.C = cx.Jc + " " + t1.L(var0.B).V;
                        return;
                    }

                    var0.C = cx.o_String + " " + t1.L(var0.B).V;
                }
            }
        }
    }

    public static e6 i(int var0) {
        for (int var1 = 0; var1 < t1.o_Vector.size(); var1++) {
            e6 var2;
            if ((var2 = (e6)t1.o_Vector.elementAt(var1)).J == var0) {
                return var2;
            }
        }

        return null;
    }

    public static void t(y var0, int var1, int var2, int var3) {
        GameMidlet.a_m6.Q(var1, var2, var3);
        _z.aI = true;
        if (var0.B >= 50 && var0.B <= 100) {
            _h_Vector = null;
        }

        if (var0.c_int > 0) {
            if (var0.B >= 111) {
                y var4;
                if ((var4 = y.w(_2_Vector, var0.B)) == null) {
                    e6 var5 = i(var0.B);
                    var0.C = var5.w_String;
                    _2_Vector.addElement(var0);
                    return;
                }

                var4.c_int = var4.c_int + var0.c_int;
            } else if (var0.B <= 100 && var0.B < 50) {
                y var6;
                if ((var6 = y.w(_n_Vector, var0.B)) != null) {
                    var6.c_int = var6.c_int + var0.c_int;
                } else {
                    _n_Vector.addElement(var0);
                    var0.C = t1.q(var0.B).H;
                }

                if (_n_Vector.size() == 0) {
                    _n_Vector.addElement(var0);
                }
            }
        }
    }

    public final void K(int var1, Vector var2, Vector var3, byte var4, byte var5, short var6, int var7) {
        eu var10000 = eu.v();
        Vector var8 = var2;
        byte var9 = 0;

        for (int var10 = 0; var10 < var8.size(); var10++) {
            mu var11;
            (var11 = (mu)var8.elementAt(var10)).I = var10;
            var9 += var11.j_byte;
        }

        var10000.w(var9, var4 + 10, var5 + 2, m_md.X);
        _x_byte = var4;
        S = var5;
        q_short = (short)var6;
        _U = var7;
        _v_int = var1;
        if (var1 != GameMidlet.a_m6.Y) {
            m6 var13;
            if ((var13 = _c.V(var1)) == null) {
                vo.I(cx.d2_String);
                return;
            }

            if (var13.e_String == null) {
                var13.Z(var13.S);
            }

            this._w_String = var13.e_String != null ? var13.e_String : "";
            _E[0].removeAllElements();
            _E[1].removeAllElements();
        } else {
            this._w_String = GameMidlet.a_m6.e_String;
        }

        _h_Vector = var2;
        if (m9.r_int != 24 && m9.r_int != 53 && _S.size() == 0) {
            _S = var3;
        }

        a();
        if (this.A) {
            if (x_boolean || m9.r_int != 24 && m9.r_int != 53) {
                x_boolean = false;
                _L = new ta();
                Q = -1;
                this._7_int = 0;
                mt.c_short = -1;
                mw.C = -1;
                this._C = new ta[4];
                vo.q_m9.X(25);
                vo.GL = 0;

                try {
                    l_int = 7;
                    _K = 7;
                    var1 = _A.e_int / 24;
                    int var18 = _J.e_int / 24 + 2;
                    InputStream var21;
                    m9.d_shortArr = new short[(var21 = m9.u(25)).available()];

                    for (int var24 = 0; var24 < m9.d_shortArr.length; var24++) {
                        m9.d_shortArr[var24] = (short)var21.read();
                    }

                    short[] var25 = new short[m9.d_shortArr.length + (m9.Q << 2)];
                    int var22 = 0;

                    for (int var26 = 0; var26 < m9.d_shortArr.length; var26++) {
                        var25[var22] = m9.d_shortArr[var26];
                        var22++;
                        if (var26 % m9.h_short == var1) {
                            for (int var28 = 0; var28 < 2; var28++) {
                                var25[var22] = m9.d_shortArr[var26];
                                var22++;
                            }
                        }

                        if (var26 % m9.h_short == var18) {
                            for (int var29 = 0; var29 < 2; var29++) {
                                var25[var22] = m9.d_shortArr[var26];
                                var22++;
                            }
                        }
                    }

                    m9.h_short = (short)(m9.h_short + 2 + 2);
                    m9.d_shortArr = var25;
                    m9.i_Vector.removeAllElements();
                    m9.v(null, m9.r_int + 1, true);
                    m6 var27 = GameMidlet.a_m6;
                    GameMidlet.a_m6.H += 48;
                    int var6Int = _A.e_int + 12 + tn.W(l_int - 2) * 24; // bytecode reuses the short parameter slot as an int
                    var1 = _A.X + 12;
                    m9.G(849, var6Int, var1 + tn.W(3) * 24);
                } catch (Exception var12) {
                    var12.printStackTrace();
                }

                W = new Vector();
                _r_Vector = new Vector();
                M(1, mk.s_ta, (byte)87, -8, W);
                M(2, mt.x_ta, (byte)86, -7, _r_Vector);
                var1 = _S.size();

                for (int var19 = 0; var19 < var1; var19++) {
                    mq var23;
                    if ((var23 = (mq)_S.elementAt(var19)) instanceof mo) {
                        ((mo)var23).q();
                    } else if (var23 instanceof mk) {
                        ((mk)var23).q();
                    } else if (var23 instanceof mw) {
                        ((mw)var23).q();
                    } else if (var23 instanceof mt) {
                        ((mt)var23).q();
                    } else {
                        var23.q();
                    }

                    m9.K.addElement(var23);
                }

                vo.GL = 1;
                vo.p();
            }

            for (int var17 = 0; var17 < m9.i_Vector.size(); var17++) {
                mf var20;
                if ((var20 = (mf)m9.i_Vector.elementAt(var17)).u_int < 800 && var20.u_int >= 100 || var20.u_int == -3 || var20 instanceof mu) {
                    m9.i_Vector.removeElement(var20);
                    var17--;
                }
            }

            this.N();
            this.b_long = System.currentTimeMillis();
            this._X = System.currentTimeMillis();
            if (vo.GB != this) {
                this.P();
            }

            if (vo.Gh) {
                d4.L();
            }

            GameMidlet.a_m6.V = GameMidlet.a_m6.H;
            GameMidlet.a_m6.h_int = GameMidlet.a_m6.G;
        }

        this.A = true;
        if (O != -1) {
            GameMidlet.a_m6.H = GameMidlet.a_m6.V = O;
            GameMidlet.a_m6.G = GameMidlet.a_m6.h_int = _D;
            O = -1;
            _D = -1;
        }

        super.X = e_li;
        super.J = null;
        super.g_li = null;
    }

    public static int S() {
        int var0 = 0;

        for (int var1 = 0; var1 < _S.size(); var1++) {
            mq var2;
            if (!((var2 = (mq)_S.elementAt(var1)) instanceof mo)) {
                w();
                var0 += R(var2.A);
            }
        }

        return var0;
    }

    public static int t() {
        int var0 = 0;

        for (int var1 = 0; var1 < _S.size(); var1++) {
            mq var2;
            if ((var2 = (mq)_S.elementAt(var1)) instanceof mo) {
                w();
                var0 += h(var2.A);
            }
        }

        return var0;
    }

    public static int R(int var0) {
        for (int var1 = 1; var1 <= 5; var1++) {
            if (t1.L(var0).Z.indexOf(var1 + " đơn vị nông trại") != -1) {
                return var1;
            }
        }

        return 0;
    }

    public static int h(int var0) {
        for (int var1 = 1; var1 <= 5; var1++) {
            if (t1.L(var0).Z.indexOf(var1 + " đơn vị hồ cá") != -1) {
                return var1;
            }
        }

        return 0;
    }

    private static void M(int var0, ta var1, byte var2, int var3, Vector var4) {
        int var5 = 0;

        for (int var6 = 0; var6 < _S.size(); var6++) {
            mq var7;
            ul var8;
            if ((var8 = t1.L((var7 = (mq)_S.elementAt(var6)).A)).Q == var0 && var8.O != -1) {
                boolean var11 = false;

                for (int var9 = 0; var9 < var4.size(); var9++) {
                    if (((ta)var4.elementAt(var9)).A == var7.A) {
                        var11 = true;
                        break;
                    }
                }

                if (!var11) {
                    int var12 = var1.e_int + var5 * 24;
                    var4.addElement(new ta(var12, var1.X, var7.A));
                    int var10 = m9.d(var12, var1.X);
                    m9.A[var10] = (short)var2;
                    m9.G(var3, var12, var1.X);
                    var5++;
                }
            }
        }
    }

    public static void a() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < _S.size(); var1++) {
            mq var2;
            ul var3 = t1.L((var2 = (mq)_S.elementAt(var1)).A);
            if (var2 instanceof ms) {
                boolean var4 = false;

                for (int var5 = 0; var5 < var0.size(); var5++) {
                    ta var6;
                    if ((var6 = (ta)var0.elementAt(var5)).A == var2.A) {
                        ((ms)var2).g_int = var6.e_int;
                        var4 = true;
                        break;
                    }
                }

                if (!var4) {
                    ((ms)var2).g_int = var2.Y;
                    var0.addElement(new ta(var2.Y, 0, var2.A));
                }
            }

            int var7;
            if ((var7 = var3.Y * 60 / 3) > 0) {
                var2.M = var2.E / var7;
            }

            if (var2.M > 2) {
                var2.M = 2;
            }

            if (var2.E == -1 || var3.Q == 3) {
                var2.M = 0;
            }
        }
    }

    public final void Z(int var1, int var2) {
        y var3;
        if ((m9.r_int == 24 || m9.r_int == 53) && (var3 = y.w(_n_Vector, var2)) != null) {
            mu var4;
            (var4 = (mu)_h_Vector.elementAt(var1)).V = var2;
            this.I(var4, 4);
            m9.d_shortArr[var4.W * m9.h_short + var4.x_int] = var4.f_short;
            var4.Z = 0;
            var4.y_boolean = false;
            var4.A = false;
            var4.B = 0;
            var4.X = 0L;
            var4.C = 100;
            var4.m_byte = 0;
            var3.c_int--;
            if (var3.c_int <= 0) {
                _n_Vector.removeElement(var3);
            }
        }
    }

    public final void X(int var1) {
        mu var4;
        if ((var4 = (mu)_h_Vector.elementAt(var1)).V == -1) {
            this.I(var4, 2);
        } else {
            k7 var2;
            int var3 = (var2 = t1.I(var4.V)).i_short * 60 / 5;
            var4.Z = var4.B / var3;
            if (var4.Z >= 5) {
                var4.Z = 5;
            }

            if (var4.B < 0 || var2.v_short != -1 && var4.B - var2.i_short * 60 > var2.v_short * 60 || var4.m_byte == 100 || var4.Z < 0) {
                var4.Z = 6;
            }

            if (var4.T) {
                this.I(var4, 3);
            } else {
                this.I(var4, 4);
            }
        }

        m9.d_shortArr[var4.W * m9.h_short + var4.x_int] = var4.f_short;
    }

    public final void I(mu var1, int var2) {
        if (var1.j_byte == 2) {
            var1.f_short = this._T[var2];
        } else if (var1.j_byte == 3) {
            var1.f_short = this._q_shortArr[var2];
        } else {
            var1.f_short = this._6_shortArr[var2];
        }
    }

    public static void L(int var0, int var1) {
        mu var5 = (mu)_h_Vector.elementAt(var0);
        if (var1 > 0) {
            k7 var2;
            if ((var2 = t1.q(var5.V)).A) {
                vo.u(var1, var5.x_int * m9.z_int + 11, var5.W * m9.z_int, var2.y_shortArr[var5.Z]);
            } else {
                kt var3 = t1.m_ktArr[var2.y_shortArr[var5.Z]];
                int var6 = var5.x_int * m9.z_int + 11;
                int var4 = var5.W * m9.z_int;
                vo.y(var1, var6, var4, tn.M(var3.w_short * _9.j_int, var3.Z * _9.j_int, var3.p_short * _9.j_int, var3.U * _9.j_int, t1.N[var3.V]), -1);
            }
        }

        if (_v_int == GameMidlet.a_m6.Y) {
            var5.Z = 6;
            var5.m_byte = 100;
            var5.y_boolean = false;
            var5.A = false;
        }

        k7 var7;
        if ((var7 = t1.q(var5.V)).A) {
            y var8;
            if ((var8 = x(var7.N)) == null) {
                (var8 = new y()).B = var7.N;
                var8.c_int = var1;
                var8.f_intArr[0] = var7.L;
                var8.C = var7.H;
                _f_Vector.addElement(var8);
                return;
            }

            var8.c_int += var1;
        } else {
            y var10;
            if ((var10 = y.w(_z_Vector, var7.V)) != null) {
                var10.c_int += var1;
                return;
            }

            (var10 = new y()).B = var7.V;
            var10.c_int = var1;
            var10.f_intArr[0] = t1.q(var7.V).L;
            var10.C = t1.q(var7.V).H;
            _z_Vector.addElement(var10);
        }
    }

    public static void m(int var0, int var1) {
        mq var4 = o(var0);
        if (var1 > 0 && var4 != null) {
            ul var2 = t1.L(var4.A);
            y var3;
            if ((var3 = y.w(_z_Vector, var2.p_byte)) != null) {
                var3.c_int += var1;
            } else {
                (var3 = new y()).B = (short)var2.p_byte;
                var3.c_int = var1;
                var3.C = var2.V;
                var3.f_intArr[0] = var2.H;
                k(var3);
                _z_Vector.addElement(var3);
            }

            if (k9.I(var2.O) != null) {
                ta var6 = null;
                if (var2.Q == 1) {
                    var6 = n(W, var4.A);
                } else if (var2.Q == 2) {
                    var6 = n(_r_Vector, var4.A);
                }

                if (var6 != null) {
                    vo.y(var1, var6.e_int, var6.X - 25, k9.I(var2.O).g_Image, -1);
                }
            }
        }
    }

    private static ta n(Vector var0, int var1) {
        for (int var2 = 0; var2 < var0.size(); var2++) {
            ta var3;
            if ((var3 = (ta)var0.elementAt(var2)).A == var1) {
                return var3;
            }
        }

        return null;
    }

    public static void Z(int var0, int var1, byte var2, String var3, int var4, int var5, int var6) {
        if (var0 == _v_int) {
            new StringBuffer().append("onOpenLand: ").append(var1).append("    ").append((int)var2).toString();
            GameMidlet.a_m6.Q(var4, var5, var6);
            vo.I(var3);
        }
    }

    public final void R(int var1, boolean var2) {
        this.A = var2;
        ep.u().U(var1);
    }

    public final void b(int var1, String var2) {
        vo.U(cx.JL + " " + var2 + "?", new k0(var1));
    }

    public final void b() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < t1.F.length; var2++) {
            u8 var3 = new u8(cx.dZ, t1.F[var2].V, var2);
            var1.addElement(var3);
        }

        int var5 = t1.s_Vector.size();

        for (int var6 = 0; var6 < var5; var6++) {
            ul var4 = (ul)t1.s_Vector.elementAt(var6);
            ld var7 = new ld(cx.dZ, var6, var4, var6);
            var1.addElement(var7);
        }

        _z.C().P();
        _z.C().Q(new String[]{cx.GY, cx.JN, cx.Gd}, new Vector[]{var1, this.B(), this.o()}, null);
        if (vo.Gh && !d4.x_boolean) {
            (vo.Gx = new d4()).U(_z.ah);
        }
    }

    private Vector B() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < t1.o_Vector.size(); var2++) {
            e6 var3;
            if ((var3 = (e6)t1.o_Vector.elementAt(var2)).B && (var3.o_int > 0 || var3.j_int > 0)) {
                var1.addElement(new ux(cx.dZ, var2, var3, var2));
            }
        }

        return var1;
    }

    private Vector o() {
        Vector var1 = new Vector();
        int var2 = _z_Vector.size();

        for (int var3 = 0; var3 < var2; var3++) {
            y var4;
            if (t1.q((var4 = (y)_z_Vector.elementAt(var3)).B) != null || var4.B >= 50) {
                uy var5 = new uy(cx.d7_String, new d2(var3), var3, var4);
                var1.addElement(var5);
            }
        }

        for (int var6 = 0; var6 < _f_Vector.size(); var6++) {
            y var7;
            e6 var8 = i((var7 = (y)_f_Vector.elementAt(var6)).B);
            new StringBuffer().append("aaaaaaaaaa: ").append(var8).append("    ").append(var7.B).toString();
            var1.addElement(new un("", var6, var8, var6, var7));
        }

        return var1;
    }

    public final void L() {
        if (GameMidlet.a_m6.Y != _v_int) {
            vo.I(cx.k_String);
        } else {
            Vector var1 = new Vector();

            for (int var2 = 0; var2 < _n_Vector.size(); var2++) {
                y var3;
                if (t1.q((var3 = (y)_n_Vector.elementAt(var2)).B) != null) {
                    lu var6 = new lu("", var2, var3, var2);
                    var1.addElement(var6);
                }
            }

            for (int var4 = 0; var4 < _2_Vector.size(); var4++) {
                ui var7 = new ui("", var4, var4);
                var1.addElement(var7);
            }

            _z.C().P();
            _z.C().Q(new String[]{cx.Gd, cx.dI}, new Vector[]{this.o(), var1}, null);

            for (int var5 = 0; var5 < _z_Vector.size(); var5++) {
                _z_Vector.elementAt(var5);
            }
        }
    }

    public final void w(int var1, int var2) {
        if (var2 != 3 && !_z.Q()) {
            _z.E();
            if (vo.Gh) {
                vo.Gx = new d4();
                if (d4.P > 2) {
                    d4.P--;
                }

                vo.Gx.U(_z.ah);
                return;
            }
        } else {
            int var3 = _z.X();
            int var4 = 0;
            int var5 = 0;
            if (var2 == 0) {
                k7 var6;
                var4 = (var6 = t1.I(var1)).K[0];
                var5 = var6.K[1];
            } else if (var2 == 2) {
                var4 = t1.O(var1).f_intArr[0];
                var5 = t1.O(var1).f_intArr[1];
            } else {
                e6 var7;
                if (var2 == 4 && (var7 = i(var1)) != null) {
                    var4 = var7.j_int;
                    var5 = var7.o_int;
                }
            }

            vo.B(var4 * var3, var5 * var3, new sl(var1, var3, var4), new dt(var1, var3, var5), null);
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.c_void();
                return;
            case 1:
                if (vo.Gx != null && !d4.u_boolean) {
                    break;
                }

                __.G().b(this._Y, 0);
                return;
            case 2:
                _6 var12 = this;
                Vector var13 = new Vector();
                mq var3;
                ul var4 = t1.L((var3 = o(((m8)m9.u_mb).Y)).A);

                for (int var15 = 0; var15 < _2_Vector.size(); var15++) {
                    y var6;
                    e6 var7;
                    if ((var7 = i((var6 = (y)_2_Vector.elementAt(var15)).B)).Y == var4.Q && var7.l_byte == 5 && (var4.Q == 4 || var4.Q == 1)) {
                        int var8 = var6.c_int;
                        if (var4.Q == 4) {
                            var8 -= _E[1].size();
                        } else if (var4.Q == 1) {
                            var8 -= _E[0].size();
                        }

                        var13.addElement(new ln(var7.w_String + "(" + var8 + ")", new k8(var12, var6, var4), var7));
                    }
                }

                for (int var16 = 0; var16 < _2_Vector.size(); var16++) {
                    y var17;
                    e6 var18;
                    if ((var18 = i((var17 = (y)_2_Vector.elementAt(var16)).B)).l_byte != 5
                        && var18.Y != 0
                        && (var18.Y == var4.Q || var18.Y == 101 || var18.Y == 100 && var4.Q != 4)
                        && (var18.l_byte != 4 || var3.n_booleanArr[0] || var3.n_booleanArr[1])
                        && (var18.l_byte != 6 || var3.K < 100)) {
                        var13.addElement(new le(var18.w_String + "(" + var17.c_int + ")", new sq(var12, var18, var17), var18));
                    }
                }

                if (_v_int == GameMidlet.a_m6.Y) {
                    var13.addElement(new us(cx.d7_String));
                }

                i(var13);
                return;
            case 3:
                this.v();
                return;
            case 4:
                this.g();
                return;
            case 5:
                super.X = e_li;
                super.J = null;
                this._a_boolean = false;
                qq.T = false;
                this._9_boolean = false;
                this._R.removeAllElements();

                for (int var14 = 0; var14 < _h_Vector.size(); var14++) {
                    ((mu)_h_Vector.elementAt(var14)).O = false;
                }

                ___int = -1;
                L = -1;
                Z = false;
                return;
            case 6:
                this.j();
                return;
            case 7:
                Vector var5 = new Vector();
                if (_v_int != GameMidlet.a_m6.Y) {
                    var5.addElement(new li("Chăm cho bạn bè", 34));
                } else {
                    var5.addElement(new li(qu.X[0], 16));
                    var5.addElement(new li(qu.X[1], 17));
                    var5.addElement(new li(qu.X[2], 21));
                    var5.addElement(new li(qu.A[0], 27));
                    var5.addElement(new li(cx.Gd, 18));
                    var5.addElement(new li(qu.X[4], 22, this));
                    var5.addElement(new li(qu.X[3], 19));
                }

                var5.addElement(new li("Chuyển tài khoản", new tb()));
                var5.addElement(new li("Đăng xuất", 9, d9.P_d9()));
                var5.addElement(new li(cx.JR, 20));
                __.G().b(var5, 0);
                return;
            case 8:
                _H = false;
                super.J = null;
                super.g_li = null;
                super.X = e_li;
                this._O = 0;
                qq.T = false;
                return;
            case 9:
                this._O++;
                this.j(10, -1);
                return;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            default:
                break;
            case 34:
                try {
                    d_ var10 = vo.J;
                    if (vo.J.v_q5.L().equals("")) {
                        return;
                    }

                    d_ var11 = vo.J;
                    r.j_short = Short.parseShort(vo.J.v_q5.L());
                    return;
                } catch (Exception var9) {
                    return;
                }
            case 51:
                ep.u().B(_v_int, 1);
                this.b_long = System.currentTimeMillis();
                this.R(_v_int, true);
                return;
            case 52:
                ep.u().B(_v_int, 2);
                this.b_long = System.currentTimeMillis();
                this.R(_v_int, true);
                return;
            case 53:
                this.q((byte)0, -1);
                vo.p();
                return;
            case 54:
                this.M();
        }
    }

    public final void E(ul var1) {
        vo.B(var1.D[0], var1.D[1], new sv(this, var1), new dp(this, var1), null);
    }

    public static void X() {
        if (m9.r_int == 24 || m9.r_int == 53) {
            vo.j__m = null;
            vo.U(cx.y_String, 54, null);
        }
    }

    public static boolean y(short var0, int var1) {
        if (y.w(_2_Vector, var0) == null) {
            return false;
        } else {
            ep.u().U(_v_int, var1, var0);
            return false;
        }
    }

    public final void f(byte var1) {
        Vector var2 = new Vector();

        for (int var3 = 0; var3 < _2_Vector.size(); var3++) {
            y var4;
            e6 var5;
            if (((var5 = i((var4 = (y)_2_Vector.elementAt(var3)).B)).Y == var1 || var5.Y == 101) && var5.l_byte == 5) {
                var2.addElement(new l0(var5.w_String + "(" + var4.c_int + ")", new m4(var1, var4), var5));
            }
        }

        __.G().p(var2, vo.f_int, m9.z_int * _9.j_int, m9.z_int * _9.j_int);
    }

    private static void b(mq var0) {
        ep.u().d(_v_int, var0.Y);
    }

    public static void j(int var0, int var1, Vector var2) {
        if (GameMidlet.a_m6.Y == _v_int && var1 >= 0 && var1 < var2.size()) {
            ta var5 = (ta)var2.elementAt(var1);

            for (int var6 = 0; var6 < _S.size(); var6++) {
                mq var3;
                ul var4 = t1.L((var3 = (mq)_S.elementAt(var6)).A);
                if (var3.I > 0 && var5.A == var3.A) {
                    var3.I = 0;
                    if (var0 == 1 && var4.Q == var0) {
                        b(var3);
                        W(-50);
                    }

                    if (var0 == 2 && var4.Q == var0) {
                        b(var3);
                        W(-51);
                    }
                }
            }
        }
    }

    public final void R(int var1, int var2, short var3) {
        GameMidlet.a_m6.kQ[0] = var2;
        _z.aI = true;
        vo.I(cx.dH + var1 + cx.Jd);
        y var4;
        if ((var4 = y.w(_z_Vector, var3)) == null) {
            y var5 = y.w(_f_Vector, var3);
            _f_Vector.removeElement(var5);
        } else {
            _z_Vector.removeElement(var4);
        }

        if (vo.GB == _z.C()) {
            _z.C().h();
            if (m9.r_int == 25) {
                this.b();
                _z.C().I(2);
            } else {
                this.L();
            }
        }

        vo.p();
    }

    public static void E(int var0, int var1) {
        mq var6;
        if ((var6 = o(var0)) != null) {
            int var2 = var1 - GameMidlet.a_m6.kQ[0];
            m9.u_mb = null;
            Image var3 = k9.I(t1.L(var6.A).A[var6.M]).g_Image;
            int var4 = var6.H;
            int var5 = var6.G - 7;
            vo.y(var2, var4, var5, tn.M(0, var6.U * var6.p_short, var3.getWidth(), var6.p_short, var3), -1);
            _S.removeElement(var6);
            m9.K.removeElement(var6);
        }

        _z.aI = true;
        GameMidlet.a_m6.kQ[0] = var1;
    }

    public final void f(byte var1, String var2) {
        vo.U(var2, new ek(var1));
    }

    public final void M() {
        mt.c_short = -1;
        mw.C = -1;
        super.J = null;
        sr.S().B(25, 0);
    }

    public static mq o(int var0) {
        for (int var1 = 0; var1 < _S.size(); var1++) {
            mq var2;
            if ((var2 = (mq)_S.elementAt(var1)).Y == var0) {
                return var2;
            }
        }

        return null;
    }

    public final void R_void() {
        if (GameMidlet.a_m6.Y == _v_int) {
            Vector var1 = new Vector();
            if (m_md.o_short > 0) {
                var1.addElement(new uk(cx.c_String + "(" + m_md.o_short + ")"));
            }

            var1.addElement(new lc(m_md.x_int > 0 ? cx.Gl : cx.G));
            var1.addElement(new u1(cx.J1));
            i(var1);
        }
    }

    private static void W(int var0) {
        for (int var1 = 0; var1 < m9.i_Vector.size(); var1++) {
            mf var2;
            if ((var2 = (mf)m9.i_Vector.elementAt(var1)).b_byte == 8 && var2.u_int == var0) {
                m9.i_Vector.removeElement(var2);
                return;
            }
        }
    }

    public final void G() {
        if (_v_int == GameMidlet.a_m6.Y) {
            Vector var1 = new Vector();
            Vector var2 = new Vector();

            for (int var3 = 0; var3 < t1.v_Vector.size(); var3++) {
                if (!var2.contains(t1.v_Vector.elementAt(var3))) {
                    var2.addElement(t1.v_Vector.elementAt(var3));
                }
            }

            t1.v_Vector = var2;

            for (int var6 = 0; var6 < t1.v_Vector.size(); var6++) {
                l var4 = (l)t1.v_Vector.elementAt(var6);
                var1.addElement(new lo(cx.dz_String, new wr(var4), var4, var6));
            }

            Vector var7 = new Vector();
            if (q_short > 0) {
                var7.addElement(null);
                lz var5 = new lz(_U == 0 ? cx.JP : cx.BC, this);
                var7.addElement(var5);
            }

            _z.C().P();
            _z.C().a7 = true;
            if (q_short > 0) {
                _z.C().Q(new String[]{cx.dz_String, cx.Jk}, new Vector[]{var1, null}, var7);
                _z.C().U(new li(cx.z_String, 0, this), 1);
                _z.aw = 1;
                _z.C().a();
                _z.C().R_void();
                return;
            }

            _z.C().Q(new String[]{cx.dz_String}, new Vector[]{var1}, null);
        }
    }

    public static void m(short var0, short var1) {
        try {
            for (int var2 = 0; var2 < m_md.q_byteArr.length; var2++) {
                vo.u(0, m_md.H + m_md.q_byteArr[var2], m_md.G - 45 + m_md.J[var2], m_md.s_short);
            }

            vo.j(var1, GameMidlet.a_m6.H, GameMidlet.a_m6.G - GameMidlet.a_m6.p_short, 10);
            m_md.o_short = 0;
            y var4;
            if ((var4 = x(var0)) != null) {
                var4.c_int += var1;
            } else {
                (var4 = new y()).B = var0;
                var4.c_int = var1;
                _f_Vector.addElement(var4);
            }

            vo.p();
        } catch (Exception var3) {
        }
    }

    public static y x(int var0) {
        for (int var1 = 0; var1 < _f_Vector.size(); var1++) {
            y var2;
            if ((var2 = (y)_f_Vector.elementAt(var1)).B == var0) {
                return var2;
            }
        }

        return null;
    }

    public static y Z(int var0) {
        for (int var1 = 0; var1 < _z_Vector.size(); var1++) {
            y var2;
            if ((var2 = (y)_z_Vector.elementAt(var1)).B == var0) {
                return var2;
            }
        }

        return null;
    }

    public static void A() {
        _c.R__c().A(true);
    }

    static void f(_6 var0, byte var1, int var2) {
        var0.q(var1, var2);
    }

    static void B(_6 var0, mu var1) {
        if (var1.V != -1 && var1.Z < 6) {
            vo.F(cx.GT, 53);
        } else {
            var0.q((byte)0, -1);
            vo.p();
        }
    }

    static void l(int var0, int var1) {
        A(var0, var1);
    }

    static void i(_6 var0) {
        var0.m();
    }

    public static Vector c_Vector() {
        return _n_Vector;
    }

    static void i(_6 var0, e6 var1, short var2, mq var3) {
        var0.O(var1, var2, var3);
    }

    public static String P_String() {
        return GameMidlet.a_GameMidlet.getAppProperty("MIDlet-Version");
    }

    public final Vector q() {
        Vector var1;
        (var1 = new Vector()).addElement("Avatar LAPRO v".concat(P_String()));
        var1.addElement("Được chia sẻ tại avt.ezway.mobi");
        return var1;
    }

    public static void H(int var0) {
        try {
            Thread.sleep((long)var0);
        } catch (InterruptedException var1) {
            var1.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
