package vn.lapro;

import vn.lapro.GameMidlet;
import vn.lapro._0;
import vn.lapro._2;
import vn.lapro._6;
import vn.lapro._9;
import vn.lapro.__;
import vn.lapro._a;
import vn.lapro._c;
import vn.lapro._d;
import vn.lapro._f;
import vn.lapro._h;
import vn.lapro._j;
import vn.lapro._k;
import vn.lapro._l;
import vn.lapro._n;
import vn.lapro._o;
import vn.lapro._p;
import vn.lapro._t;
import vn.lapro._v;
import vn.lapro._w;
import vn.lapro._z;
import vn.lapro.b;
import vn.lapro.c1;
import vn.lapro.c9;
import vn.lapro.c;
import vn.lapro.co;
import vn.lapro.cq;
import vn.lapro.cs;
import vn.lapro.cv;
import vn.lapro.cx;
import vn.lapro.d4;
import vn.lapro.de;
import vn.lapro.dj;
import vn.lapro.ds;
import vn.lapro.du;
import vn.lapro.e1;
import vn.lapro.e7;
import vn.lapro.e8;
import vn.lapro.e;
import vn.lapro.ee;
import vn.lapro.eg;
import vn.lapro.ei;
import vn.lapro.eu;
import vn.lapro.f;
import vn.lapro.h1;
import vn.lapro.h_;
import vn.lapro.k5;
import vn.lapro.k9;
import vn.lapro.ke;
import vn.lapro.kh;
import vn.lapro.km;
import vn.lapro.kn;
import vn.lapro.kp;
import vn.lapro.ku;
import vn.lapro.ky;
import vn.lapro.l2;
import vn.lapro.l8;
import vn.lapro.l_;
import vn.lapro.lf;
import vn.lapro.li;
import vn.lapro.lp;
import vn.lapro.lq;
import vn.lapro.lt;
import vn.lapro.lv;
import vn.lapro.m0;
import vn.lapro.m6;
import vn.lapro.m8;
import vn.lapro.m9;
import vn.lapro.mb;
import vn.lapro.mh;
import vn.lapro.mi;
import vn.lapro.mj;
import vn.lapro.mp;
import vn.lapro.n;
import vn.lapro.q5;
import vn.lapro.q8;
import vn.lapro.qb;
import vn.lapro.qi;
import vn.lapro.qq;
import vn.lapro.qu;
import vn.lapro.qx;
import vn.lapro.r;
import vn.lapro.s9;
import vn.lapro.s;
import vn.lapro.sa;
import vn.lapro.sg;
import vn.lapro.sj;
import vn.lapro.so;
import vn.lapro.sr;
import vn.lapro.su;
import vn.lapro.t5;
import vn.lapro.t8;
import vn.lapro.t;
import vn.lapro.ta;
import vn.lapro.tb;
import vn.lapro.th;
import vn.lapro.tn;
import vn.lapro.tr;
import vn.lapro.ts;
import vn.lapro.tx;
import vn.lapro.ty;
import vn.lapro.u_;
import vn.lapro.ua;
import vn.lapro.ue;
import vn.lapro.uh;
import vn.lapro.um;
import vn.lapro.uo;
import vn.lapro.uq;
import vn.lapro.v3;
import vn.lapro.v5;
import vn.lapro.va;
import vn.lapro.vb;
import vn.lapro.vo;
import vn.lapro.vu;
import vn.lapro.vy;
import vn.lapro.w1;
import vn.lapro.w9;
import vn.lapro.w;
import vn.lapro.wa;
import vn.lapro.wn;
import vn.lapro.wp;
import vn.lapro.wx;
import vn.lapro.wy;
import vn.lapro.wz;
import vn.lapro.y;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class d9 extends _j implements wz {
    public static d9 q_d9;
    public static byte Td;
    public static byte G;
    public static Image l_Image;
    private li f_li;
    public li d_li;
    public li TV;
    private li O;
    private li b_li;
    public static byte Z = -1;
    public static m6 TM;
    public static byte Tx = -1;
    public static String t_String;
    public static Image o_Image;
    public static Vector S = new Vector();
    public static int TW = -1;
    public static Vector L;
    public static Vector I;
    public static Vector Tz;
    public static Vector Tu;
    public static boolean u_boolean = false;
    public static boolean m_boolean = false;
    public static boolean T5 = false;
    public static boolean x_boolean = false;
    public static int a_int = -1;
    static byte[] Tt = new byte[]{10, 4, 3, 5};
    private byte W = 0;
    private byte A = -1;
    public static boolean w_boolean = false;
    private Vector Q = new Vector();
    private int c_int;
    public boolean r_boolean = true;
    public static byte T6;
    public static short[] TX;
    public static m6 e_m6;
    public static int s_int = -1;
    public static int P;
    public static int Tq;
    public static int Tg = -1;
    static boolean T9;
    static long TC;
    static Vector T4 = new Vector();

    static void B() {
        String var0 = "";
        if (T4.size() > 0) {
            for (int var1 = 0; var1 < T4.size(); var1++) {
                var0 = var0 + (String)T4.elementAt(var1);
                if (var1 < T4.size() - 1) {
                    var0 = var0 + mp.t_StringArr[0];
                }
            }
        }

        tn.b(mp.d_StringArr[1], var0);
    }

    private static void O(String var0, String var1) {
        if (T4.size() > 0) {
            for (int var2 = 0; var2 < T4.size(); var2++) {
                String[] var3 = qu.E((String)T4.elementAt(var2), mp.t_StringArr[1]);
                if (var0.toLowerCase().equals(var3[0])) {
                    vo.I("Đã có NPC này trong danh sách.");
                    return;
                }
            }
        }

        T4.addElement(var0.toLowerCase() + mp.t_StringArr[1] + var1);
        B();
    }

    public final void P() {
        this.F();
        super.P();
    }

    public static d9 P_d9() {
        if (q_d9 == null) {
            q_d9 = new d9();
        }

        return q_d9;
    }

    public final void F() {
        this.f_li = new li(cx.Gi, 0, this);
        super.X = this.f_li;
        this.TV = _k.D().i(cx.JB, new ee(this), 15);
        this.d_li = new li(vo.K ? (vo.O == 0 ? cx.dZ : cx.Gi) : "", 1, this);
        if (vo.O > 0 && vo.Gx == null) {
            super.X = this.d_li;
        }

        this.O = new li(cx.JR, 2, this);
        this.b_li = new li(cx.dg_String, 2);
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                this.r();
                return;
            case 1:
                if (!T5) {
                    _k.D().r();
                    return;
                }
            default:
                return;
            case 2:
                this.a();
                return;
            case 3:
                X();
                return;
            case 4:
                this.I();
                return;
            case 5:
                vo.e();
                sr.S().S(Td);
                return;
            case 6:
                Vector var8;
                (var8 = new Vector()).addElement(new li(qu.m_StringArr[0], 7, this));
                var8.addElement(new li(qu.m_StringArr[1], 8, this));
                var8.addElement(new li(qu.m_StringArr[2], 5, 23));
                var8.addElement(new li(qu.m_StringArr[3], 5, 9));
                var8.addElement(new li(qu.m_StringArr[4], 5, 17));
                __.G().b(var8, 2);
                return;
            case 7:
                Vector var7;
                (var7 = new Vector()).addElement(new li(qu.Q[0], 5, 11));
                var7.addElement(new li(qu.Q[1], 5, 0));
                var7.addElement(new li(qu.Q[2], 5, 7));
                var7.addElement(new li(qu.Q[3], 5, 10));
                var7.addElement(new li(qu.Q[4], 5, 4));
                var7.addElement(new li(qu.Q[5], 5, 6));
                var7.addElement(new li(qu.Q[6], 5, 8));
                var7.addElement(new li(qu.Q[7], 5, 3));
                var7.addElement(new li(qu.Q[8], 5, 5));
                var7.addElement(new li(qu.Q[9], 5, 2));
                var7.addElement(new li(qu.Q[10], 5, 1));
                __.G().b(var7, 2);
                return;
            case 8:
                Vector var6;
                (var6 = new Vector()).addElement(new li(qu.Y[0], 5, 13));
                var6.addElement(new li(qu.Y[1], 5, 14));
                var6.addElement(new li(qu.Y[2], 5, 15));
                var6.addElement(new li(qu.Y[3], 5, 16));
                __.G().b(var6, 2);
                return;
            case 9:
                X();
                return;
            case 10:
                Vector var5;
                (var5 = new Vector()).addElement(new li(qu.v(!T9), 11, this));
                var5.addElement(vo.Gp);
                vo.b(qu.O[1], var5);
                return;
            case 11:
                vo.I((T9 = !T9) ? qu.O[2] : qu.O[3]);
                return;
            case 12:
                e1.X = ++e1.X % 3;
                this.I();
                __.G().E = eu.v().K() ? 9 : 6;
                __.G().B = false;
                __.G().g();
                return;
            case 13:
                eg.d_boolean = !eg.d_boolean;
                return;
            case 14:
                f.b_boolean = !f.b_boolean;
                return;
            case 15:
                new c1().start();
                return;
            case 16:
                O(TM.S, String.valueOf(TM.Y));
                return;
            case 17:
                Vector var4 = new Vector();

                for (int var9 = T4.size() - 1; var9 >= 0; var9--) {
                    String[] var3 = qu.E((String)T4.elementAt(var9), mp.t_StringArr[1]);
                    var4.addElement(new li(var3[0], new v5(this, Integer.parseInt(var3[1]))));
                }

                var4.addElement(new li("Xoá hết danh sách", 18, this));
                __.G().b(var4, 2);
                return;
            case 18:
                T4.removeAllElements();
                B();
                return;
            case 19:
                Vector var2;
                (var2 = new Vector()).addElement(new li(qu.v(!kh.X), 20, this));
                var2.addElement(new li(mp.F[1], new kh()));
                __.G().b(var2, 2);
                return;
            case 20:
                kh.k();
        }
    }

    private void I() {
        Vector var1 = new Vector();
        if (eu.v().K()) {
            var1.addElement(new li("GM Tools", new wp(this)));
            var1.addElement(new li("NPC Thủy Tổ", new h1(this)));
            var1.addElement(new li("Thợ Rèn", new c(this)));
        }

        var1.addElement(new li("Chuyển khu", 5, this));
        var1.addElement(new li("Chuyển map", 6, this));
        var1.addElement(new li(qu.O[0], 10, this));
        var1.addElement(new li(mp.Z[0], new kn(2)));
        var1.addElement(new li(mp.F[0], 19, this));
        var1.addElement(new li(mp.X[0], new co()));
        var1.addElement(new li(qu.b_StringArr[0] + qu.b_StringArr[e1.X + 1], 12, this));
        __.G().b(var1, 0);
    }

    public final void h() {
        this.O.r();
    }

    public d9() {
        this.F();
    }

    public final void a() {
        vo.e();
        Z = -1;
        Tx = -1;
        if (GameMidlet.a_int == 8) {
            this.K();
        } else {
            sa.r().D(8);
        }
    }

    protected static void Z() {
        _f.l__f().x(vo.GB);
    }

    protected static void Y() {
        if (TM != null) {
            c(100);
        }
    }

    protected static void c_void() {
        if (TM != null) {
            sr.S().k(0, TM.Y);
        }
    }

    public final void G(byte var1, int var2) {
        vo.p();
        m6 var3;
        if ((var3 = m9.E(var2)) != null) {
            if (var1 == 0) {
                vo.U(cx.Jl + var3.S + ". " + cx.B1, new b(var2));
                return;
            }

            if (var1 == 1) {
                a_int = var2;
                sa.r().D(11);
                vo.e();
            }
        }
    }

    protected final void d() {
        _f var10000 = _f.l__f();
        String var3 = TM.S;
        int var2 = TM.Y;
        _f var1 = var10000;
        kp var4;
        if ((var4 = var10000.W(var2)) == null) {
            var4 = new kp(var3, var2, new li(cx.J_, 3), _f.W.c(), true);
            var1.n(var4);
            var4.Q(cx.JA + var3);
        }

        for (int var5 = 0; var5 < var1.u_Vector.size(); var5++) {
            if (var1.u_Vector.elementAt(var5) == var4) {
                var1.b_int = var5;
            }
        }

        var1.y();
        _f.l__f().x(this);
    }

    private void r() {
        Vector var1 = new Vector();
        short[] var2 = null;
        if (TM != null && mj.O(GameMidlet.a_m6.S)) {
            var1.addElement(new li("Chặn vĩnh viễn " + TM.S, new qx(this)));
        }

        if (r.V) {
            var1.addElement(new li("Dừng auto treo", 21, _6._s__6));
        }

        if (wx.i_boolean) {
            var1.addElement(new li(qu.G[0], new wx(1)));
        }

        if (TM != null && TM.Y > 2000000000) {
            var1.addElement(new li("Thêm NPC " + TM.S, 16, this));
        }

        if (m9.r_int == 6) {
            var1.addElement(new li("Auto anh - việt: " + qu.v(eg.d_boolean), 13, this));
        } else if (m9.r_int == 58) {
            var1.addElement(new li(mp.N[0] + qu.v(f.b_boolean), 14, this));
        } else if (m9.r_int == 33) {
            var1.addElement(new li("Tự động cứu nữ hoàng", 15, this));
        }

        if (T4.size() > 0) {
            var1.addElement(new li("Danh sách NPC", 17, this));
        }

        var1.addElement(new li(qu.v(!_j.T) + " hiện thông tin", new q8(this)));
        var1.addElement(new li("Auto Tài Xỉu", new tx(this)));
        if (m9.r_int != 25 && L != null && L.size() > 0) {
            var1.addElement(new li("Nâng cao", 4, this));
            var2 = new short[L.size()];

            for (int var3 = 0; var3 < L.size(); var3++) {
                mh var4 = (mh)L.elementAt(var3);
                var2[var3] = (short)var4.t_int;
                var1.addElement(new li(var4.i_String, 2, var3));
            }
        }

        var1.addElement(new li("Chuyển tài khoản", new tb()));
        var1.addElement(new li("Đăng xuất", 9, this));
        var1.addElement(this.O);
        __ var6;
        (var6 = __.G()).b(var1, 0);
        __.Z = var2;
        if (var2 != null) {
            var6.P = var6.P + var6.i_int;
        }
    }

    public static void x(byte var0) {
        GameMidlet.a_m6.Z(var0);
        sj.V().N(var0);
    }

    public static void U(int var0) {
        GameMidlet.a_m6.U(var0);
        GameMidlet.a_m6.kb_short = GameMidlet.a_m6.ks_short;
        GameMidlet.a_m6.kG = 0;
        sj.V().N(var0 + 100);
    }

    public static void p(int var0, byte var1) {
        m6 var2;
        if ((var2 = m9.E(var0)) != null) {
            if (var1 >= 100) {
                var2.U(var1 - 100);
                var2.kb_short = var2.ks_short;
                var2.kG = 0;
                return;
            }

            var2.Z(var1);
        }
    }

    protected final void t() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < 4; var2++) {
            li var3 = _k.D().i(cx.BT[var2], new ts(this, var2), var2 + 7);
            var1.addElement(var3);
        }

        _k.D();
        _k.D().c(var1);
    }

    public final void i() {
        vo.q_m9.r();
        if (vo.O == 0 && m9.u_mb != null) {
            if (TM != null && m9.u_mb.b_byte != 5 && TM.Y > 2000000000) {
                super.g_li = this.b_li;
            } else {
                super.g_li = null;
            }

            super.J = m9.b_li;
            if (m9.u_mb.b_byte == 0) {
                super.J.R = ((m6)m9.u_mb).S;
                if (super.J.R.length() > 8) {
                    super.J.R = super.J.R.substring(0, 8) + "..";
                }
            }
        }

        if (m9.u_mb == null && super.J == m9.b_li) {
            super.J = null;
            super.g_li = null;
        }

        if (T5) {
            if (this.W == 1 && vo.GL == -1) {
                new StringBuffer().append("updateWedding1111111111111: ").append(this.W).toString();
                this.W = 2;
                m6 var1 = m9.E(-100);
                m6 var2 = m9.E(P);
                m6 var3 = m9.E(Tq);
                if (var2 != null && var3 != null) {
                    qq.W().l_m8 = var1;
                    var1.q(150, cx.dU[0] + var2.H + cx.dU[1] + var3.H + cx.dU[2], (byte)1);
                } else {
                    this.L();
                }
            }

            if (this.W == 2 && vo.v_int % 4 == 2 && m9.E(-100).m_qe == null) {
                this.W = 3;
                m6 var4 = m9.E(P);
                m6 var10 = m9.E(Tq);
                if (var4 != null && var10 != null) {
                    var10.V = 26 * m9.z_int - m9.z_int;
                    var10.M = -5;
                    var4.V = 26 * m9.z_int - (m9.z_int << 1);
                    var4.M = -5;
                    qq.W().l_m8 = var4;
                } else {
                    this.L();
                }
            }

            if (this.W == 3) {
                m6 var5 = m9.E(P);
                m6 var11 = m9.E(Tq);
                if (var5 != null && var11 != null && var5.M == 0 && var11.M == 0) {
                    this.W = 4;
                    m6 var14 = m9.E(-100);
                    qq.W().l_m8 = var14;
                    var14.q(200, cx.B3[0] + var5.H + cx.dU[1] + var11.H, (byte)1);
                    var14.q(200, cx.B3[1], (byte)1);
                    var14.q(150, cx.B3[2], (byte)1);
                    var14.q(100, cx.B3[3], (byte)1);
                }
            }

            if (this.W == 4) {
                m6 var6 = m9.E(P);
                m6 var12 = m9.E(Tq);
                var6.O = 4;
                var12.O = 4;
                m6 var15;
                if ((var15 = m9.E(-100)).m_qe == null && var15.i_Vector.size() == 0) {
                    if (P == GameMidlet.a_m6.Y) {
                        sr.S().Z(Tq, 101);
                    }

                    this.A = 0;
                    this.W = 5;
                }
            }
        }

        if (this.W == 5 && this.A >= 0) {
            this.A++;
            if (this.A > 20) {
                if (this.A == 21) {
                    ky var7 = new ky(2, 0);
                    vo.k_Vector.addElement(var7);
                    qq.W().l_m8 = GameMidlet.a_m6;
                    GameMidlet.a_m6.O = 4;
                }

                if (GameMidlet.a_m6.Y != P) {
                    T5 = false;
                    this.A = -1;
                }

                if (GameMidlet.a_m6.M == 0 && GameMidlet.a_m6.Y == P) {
                    T5 = false;
                    m6 var8 = m9.E(P);
                    m6 var13 = m9.E(Tq);
                    if (var8 != null && var13 != null) {
                        var8.O = 4;
                        var13.O = 4;
                    }

                    this.W = 6;
                    this.A = -1;
                    sr.S().Z(Tq, 102);
                }
            }
        }

        if (super.g_li == null && vo.O == 0 && vo.Gx == null) {
            super.g_li = this.d_li;
        } else if (vo.Gx != null) {
            super.g_li = null;
        }

        if (S.size() > 0) {
            for (int var9 = 0; var9 < S.size(); var9++) {
                ((lq)S.elementAt(var9)).y();
            }
        }

        if (this.c_int > 0) {
            this.c_int--;
            if (this.c_int == 0) {
                if (this.Q.size() > 0) {
                    this.Q.removeElementAt(0);
                }

                if (this.Q.size() > 0) {
                    this.c_int = 60;
                }
            }
        }
    }

    private void L() {
        T5 = false;
        this.W = 0;

        for (int var1 = 0; var1 < m9.K.size(); var1++) {
            mb var2;
            if ((var2 = (mb)m9.K.elementAt(var1)).b_byte == 0) {
                ((m6)var2).O = 4;
            }
        }
    }

    public final void l() {
        if (vo.r_boolean && vo.S(0, 0, vo.N, 0)) {
            vo.r_boolean = false;
            sa.r().Y(GameMidlet.a_m6.Y);
        }

        if (vo.Gx == null || !d4.u_boolean) {
            super.l();
        }

        vo.q_m9.U();
        GameMidlet.a_m6.g();
    }

    public final void y(Graphics var1) {
        this.v(var1);
        if (vo.Gx == null || !d4.u_boolean) {
            super.y(var1);
        }

        vo.M(var1);
        if (m9.r_int == 23 && System.currentTimeMillis() - e7.t_long < (long)(e7.e_int * 60 * 1000)) {
            mr var10000 = vo.GA;
            StringBuffer var10002 = new StringBuffer().append("Time: ");
            long var2;
            long var4 = (var2 = ((long)(e7.e_int * 60 * 1000) - (System.currentTimeMillis() - e7.t_long)) / 1000L) / 60L;
            long var6 = var2 % 60L;
            StringBuffer var8 = new StringBuffer();
            if (var4 < 10L) {
                var8.append("0");
            }

            var8.append(var4).append(":");
            if (var6 < 10L) {
                var8.append("0");
            }

            var8.append(var6);
            var10000.R(var1, var10002.append(var8.toString()).toString(), vo.f_int, 14, 2);
        }
    }

    public final void v(Graphics var1) {
        vo.U(var1);
        vo.q_m9.U(var1);
        if (S.size() > 0) {
            for (int var2 = 0; var2 < S.size(); var2++) {
                ((lq)S.elementAt(var2)).m(var1);
            }
        }

        vo.q_m9.m(var1);
        vo.U(var1);
        if (this.Q.size() != 0) {
            String var6 = (String)this.Q.elementAt(0);
            int var3;
            if ((var3 = 60 - this.c_int) > 10) {
                var3 = 10;
            }

            int var4 = vo.N;

            for (int var5 = 0; var5 < var3; var5++) {
                var4 >>= 1;
            }

            vo.GA.R(var1, var6, var4 + 15, 2, 0);
        }

        vo.U(var1);
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.r();
                return;
            case 2:
                sa.r().C(TM.Y);
                return;
            case 52:
                if (vo.GB == _w.wc__w && m9.r_int == -1) {
                    vo.e();
                    sa.r().D(8);
                }
        }
    }

    public final void E(byte var1, byte var2, short var3, short var4, Vector var5, Vector var6, Vector var7) {
        if (var2 == -1) {
            vo.U(cx.JD, 52, null);
        } else {
            if (m9.P == -1) {
                m9.V = var6;
                m9.M = var7;
            }

            vo.GU.k(var1);
            vo.r();
            Td = var1;
            G = var2;
            TM = null;
            m9.u_mb = null;
            GameMidlet.a_m6.M = 0;
            if (vo.Gh || var1 != m9.r_int || var1 == m9.r_int && m9.P == -1 || m9.P == -1 && (m9.r_int == 14 || m9.r_int == 15 || m9.r_int == 16)) {
                GameMidlet.a_m6.Z = false;
                if (var1 != m9.r_int) {
                    GameMidlet.a_m6.H = var3;
                    GameMidlet.a_m6.G = var4;
                }

                m9.i_Vector.removeAllElements();
                vo.q_m9.X(var1 + 1);
            } else {
                S.removeAllElements();
                m9.K.removeAllElements();
                m9.F.removeAllElements();
                vo.k_Vector.removeAllElements();
                m9.M(GameMidlet.a_m6);
            }

            if (var6 != null) {
                m9.n();
            }

            if (m9.T != -1) {
                GameMidlet.a_m6.f(m9.T, m9.m_int);
                m9.m_int = -1;
                m9.T = -1;
            }

            if (m9.I != -1) {
                GameMidlet.a_m6.H = m9.I;
                GameMidlet.a_m6.G = m9.t_int;
                m9.t_int = -1;
                m9.I = -1;
                b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r_byte, 0);
            }

            vo.n_vo.f();
            if (vo.GB != this) {
                if (_l.Z == 0) {
                    P_d9().P();
                } else {
                    _l.Z = 2;
                    _0.c__0().P();
                }
            }

            for (int var8 = 0; var8 < var5.size(); var8++) {
                mb var9;
                if ((var9 = (mb)var5.elementAt(var8)).b_byte == 0) {
                    m6 var10;
                    ((m6)var9).V = (var10 = (m6)var9).H;
                    var10.h_int = var10.G;
                    var10.T = var10.r_byte;
                    var10.G();
                    if (var10.Y != GameMidlet.a_m6.Y && !s9.I.contains(var10.S.toLowerCase())) {
                        if (ku.c(var10.S)) {
                            sa.r().R(107, var10.Y);
                        } else {
                            Y(var10);
                            m9.M(var10);
                        }
                    }
                } else if (var9.b_byte == 5) {
                    m0 var11;
                    ((m0)var9).f_int = (var11 = (m0)var9).H;
                    var11.E = var11.G;
                    m9.K.addElement(var11);
                }
            }

            if (th.i_boolean) {
                b(th.t_ta.e_int, th.t_ta.X, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.t_short);
            } else {
                GameMidlet.a_m6.G++;
                s();
            }

            U(GameMidlet.a_m6.ks_short);
            if (vo.O == 0 && vo.Gx == null) {
                super.X = this.f_li;
            }

            TM = null;
            if (m9.r_int != 25) {
                vo.p();
            }

            vo.n_vo.sizeChanged(0, 0);
            if (vo.Gh) {
                if (m9.r_int == 9 && d4.i_int != 0) {
                    (vo.Gx = new d4()).C();
                } else if (!th.i_boolean && m9.r_int == 23) {
                    (vo.Gx = new d4()).S();
                } else if (m9.r_int == 25 && d4.P > 0) {
                    (vo.Gx = new d4()).U(q_d9);
                }

                super.X = null;
                super.g_li = null;
            }

            GameMidlet.a_m6.D = false;
            GameMidlet.a_m6.t_short = 0;
            GameMidlet.a_m6.O = 4;
            u_boolean = false;
            T5 = false;
            vo.E = null;
            if (m9.r_int == 108) {
                qq.W().D();
                qq.W().b();
            }

            if (vo.GL == 0) {
                vo.GL = 1;
            }

            if (Td == 13 && !GameMidlet.a_m6.kK) {
                vo.I("Để sử dụng auto câu cá các bạn hãy ra chỗ chọn map, mở menu rồi cài đặt auto (Treo game)");
                return;
            }
        }

        if (Td == 6) {
            eg.b();
        }

        if (Td == 23 && var3 == 685 && var4 == 56) {
            sa.r().F(_d.s1_int, (byte)0, 0);
        }

        if (wx.A) {
            kn.k_long = System.currentTimeMillis() - (long)(kn.v_int * 1000) + 1000L;
            kn.P = true;
        }

        de.A = false;
    }

    public static void y() {
        byte var0 = 0;
        switch (Tx) {
            case 0:
                var0 = 3;
                break;
            case 1:
                var0 = 7;
                break;
            case 2:
                var0 = 21;
                break;
            case 3:
                var0 = 22;
                break;
            case 4:
                var0 = 21;
                break;
            case 5:
                var0 = 22;
        }

        sa.r().e(var0);
    }

    public final void P(byte var1) {
        if (Z == -1) {
            s();
            new StringBuffer().append("doJoinShop: ").append((int)var1).toString();
            vo.e();
            Z = var1;
            sa.r().D(8);
        }
    }

    public static void b(int var0, int var1, int var2, int var3) {
        if ((GameMidlet.a_int == 9 || GameMidlet.a_int == 11) && !T5) {
            GameMidlet.a_m6.V = var0;
            GameMidlet.a_m6.h_int = var1;
            sr.S().m(var0, var1, var2, var3);
        }
    }

    public static void s() {
        b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.t_short);
    }

    public static void s(int var0, int var1, int var2, int var3, short var4) {
        m6 var5 = m9.E(var0);
        if (var0 != GameMidlet.a_m6.Y && !T5 && var5 != null) {
            if (var5.Z && var5.M == 0) {
                var5.Z = false;
                var5.f(var1, var2);
                var5.t_short = var4;
            }

            if (var5.w_byte == -3) {
                var5.w_byte = 0;
            }

            var5.k__int = -1;
            if (var5.M == 0) {
                ta var6;
                (var6 = new ta(var1, var2, var3)).k_short = var4;
                var5.f_Vector.addElement(var6);
            }
        }
    }

    public static void z(m6 var0) {
        if (ku.c(var0.S)) {
            sa.r().R(107, TM.Y);
        } else {
            if (!s9.I.contains(var0.S.toLowerCase())) {
                Y(var0);
                var0.G();
                var0.Z = true;
                m6 var1;
                if ((var1 = m9.E(var0.Y)) != null) {
                    m9.K.removeElement(var1);
                }

                m9.M(var0);
            }
        }
    }

    private static void Y(m6 var0) {
        wy var1;
        if ((var1 = k9.I(var0.kS, 50)) != null) {
            var0.n_byte = var1.L;
        }
    }

    public static void S(int var0) {
        m6 var1;
        if ((var1 = m9.E(var0)) != null) {
            var1.B();
            var1.v_boolean = true;
            lq var2;
            if ((var2 = _p.E(var0)) != null) {
                S.removeElement(var2);
            }
        }
    }

    public final void A(int var1) {
        dj.n().p(var1, this);
        super.A(var1);
    }

    private static boolean O(String var0) {
        try {
            Integer.parseInt(var0);
            return true;
        } catch (NumberFormatException var1) {
            return false;
        }
    }

    public final void T(String var1) {
        if (!var1.trim().equals("")) {
            if (var1.indexOf("dmw") != -1) {
                if (TM != null) {
                    sa.r().a(TM.Y, var1);
                    return;
                }
            } else {
                if (var1.indexOf("ptw") == 0 && TM != null && TM.m_qe != null && TM.m_qe.t_StringArr != null) {
                    var1 = var1 + " (";

                    for (int var2 = 0; var2 < TM.m_qe.t_StringArr.length; var2++) {
                        var1 = var1 + " " + TM.m_qe.t_StringArr[var2];
                    }

                    var1 = var1 + ").";
                    sa.r().a(TM.Y, var1);
                    return;
                }

                if (var1.startsWith("k") && O(var1.substring(1, var1.length()))) {
                    sr.S().B(m9.r_int, Integer.parseInt(var1.substring(1, var1.length())));
                    return;
                }

                if (var1.startsWith("m") && O(var1.substring(1, var1.length()))) {
                    if (Integer.parseInt(var1.substring(1, var1.length())) != m9.r_int) {
                        m9.T = 300;
                        m9.m_int = 100;
                    }

                    sr.S().B(Integer.parseInt(var1.substring(1, var1.length())), -1);
                    return;
                }

                if (var1.startsWith("r") && O(var1.substring(1, var1.length()))) {
                    if (TM != null) {
                        sa.r().R(Integer.parseInt(var1.substring(1, var1.length())), TM.Y);
                        return;
                    }

                    sa.r().R(Integer.parseInt(var1.substring(1, var1.length())), -1);
                    return;
                }

                if (var1.startsWith("delaywheel") && O(var1.substring(10, var1.length()))) {
                    _h.Q = Integer.parseInt(var1.substring(10, var1.length()));
                    vo.I("Đã set tốc độ quay số = " + _h.Q);
                    return;
                }

                if (var1.equals("xyzcaophim")) {
                    dj.W = dj.W == 2000 ? 600 : 2000;
                    return;
                }

                if (var1.equals("iamdev")) {
                    tr.E = true;
                    vo.I("Turn on dev mode");
                    return;
                }

                if (var1.equals("unblock")) {
                    vo.I("Đã gỡ hết tất cả người bị chặn");
                    ku.b();
                    return;
                }

                sr.S().d(var1);
            }
        }
    }

    public static void y(int var0, String var1) {
        m6 var2;
        if (m9.r_int != 24 && m9.r_int != 53 && (var2 = m9.E(var0)) != null && !_k.A(var2.S) && !ku.c(var2.S) && !s9.I.contains(var2.S.toLowerCase())) {
            var2.m_qe = null;
            var2.q(100, var1, (byte)(var0 >= 2000000000 ? 1 : 0));
            if (var0 < 2000000000) {
                _f var3 = _f.l__f();
                var1 = "(" + _f.W() + ") " + var2.S + ": " + var1;
                var3.x_kp.Q(var1);
            }

            if (var0 >= 2000000000 && m9.r_int == 6) {
                eg.N(var2.S, var1);
            }

            if (var0 >= 2000000000 && m9.r_int == 58) {
                f.E(var1);
            }
        }
    }

    protected static void S() {
        if (TM != null && TM.M == 0) {
            sr.S().Z(TM.Y, 101);
        }
    }

    public final void N(int var1) {
        if (TM != null) {
            wy var2;
            vo.B((var2 = (wy)k9.J((short)var1)).P[0], var2.P[1], new h_(var2), new vy(var2), null);
        }
    }

    public static void c(int var0) {
        sr.S().Z(TM.Y, var0);
    }

    public final void Z(int var1, int var2, int var3, String var4, int var5) {
        if (var3 == -1) {
            vo.I(var4);
        } else {
            this.d(1, var1, var2, var3, var5);
        }
    }

    public final void K(int var1, int var2, int var3, String var4, int var5, int var6, int var7, int var8) {
        if (var3 == -1) {
            vo.I(var4);
        } else {
            if (var1 == GameMidlet.a_m6.Y) {
                new StringBuffer().append("onGiftGiving: ").append(var5).toString();
                GameMidlet.a_m6.Q(var6, var7, var8);
            }

            this.d(0, var1, var2, var3, 0);
        }
    }

    private void d(int var1, int var2, int var3, int var4, int var5) {
        m6 var6 = m9.E(var2);
        m6 var7 = m9.E(var3);
        if (var6 != null && var7 != null && var6.M == 0 && var7.M == 0) {
            var6.kd_int = var7.Y;
            var6.kr_int = var6.Y;
            var7.kr_int = var6.Y;
            var7.kd_int = var7.Y;
            if (var2 == GameMidlet.a_m6.Y) {
                GameMidlet.a_m6.h_int = var7.G;
                if (GameMidlet.a_m6.H < var7.H) {
                    var2 = var7.H - 15;
                } else {
                    var2 = var7.H + 15;
                }

                GameMidlet.a_m6.V = var2;
                b(var2, var7.G, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.t_short);
            }

            if (var3 == GameMidlet.a_m6.Y) {
                b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, var6.r_byte == 0 ? 2 : 0, GameMidlet.a_m6.t_short);
            }

            if (var1 == 1) {
                var7.k__int = -1;
                switch (var4) {
                    case 0:
                        var7.M = var6.M = -3;
                        this.y(var6.S + " " + cx.JC + var7.S);
                        break;
                    case 100:
                        if (var7.M == 0) {
                            var6.M = -2;
                            var7.M = -2;
                            var6.f_Vector.removeAllElements();
                            var7.f_Vector.removeAllElements();
                            var6.kc_m6 = var7;
                            var6.a(var7.H, var7.G + 5);
                        }
                        break;
                    case 101:
                        if (var7.M == 0) {
                            var6.M = 11;
                            var7.M = 11;
                            var6.f_Vector.removeAllElements();
                            var7.f_Vector.removeAllElements();
                            var6.kc_m6 = var7;
                            if (var6.H < var7.H) {
                                var6.a(var7.H - 20, var7.G + 2);
                            } else {
                                var6.a(var7.H + 20, var7.G + 2);
                            }
                        }
                        break;
                    case 102:
                    case 103:
                        var7.M = var6.M = 12;
                        var7.ke_short = var6.ke_short = (short)var5;
                        this.y(var6.S + " " + cx.BR + " " + var7.S);
                        break;
                    default:
                        this.y(var6.H + " " + "tặng quà" + " " + var7.H);
                }
            } else {
                var6.M = 9;
                var7.M = 8;
                var7.k__int = -1;
                var7.kk_int = var4;
                wn var9 = k9.J((short)var4);
                this.y(var6.S + " " + cx.BV + " " + var9.m_String + " " + cx.By + " " + var7.S);
            }

            var7.kb_short = var7.ks_short;
            var7.kG = 0;
            var6.kb_short = var6.ks_short;
            var6.kG = 0;
        }
    }

    public static void f(m6 var0) {
        e var1;
        if ((var1 = k9.g(((wy)k9.J((short)var0.kk_int)).A, var0.kS)) == null) {
            var0.Q(new e((short)var0.kk_int));
            var0.G();
        } else {
            var1.X = (short)var0.kk_int;
        }
    }

    public static void G(m6 var0) {
        if (var0 != null) {
            sr.S().B(var0.Y);
            vo.I(cx.p_String + " " + var0.S + "  " + cx.d0_String);
        }
    }

    public final void v(m6 var1, String var2) {
        kp var3;
        (var3 = new kp(cx.BX, -2, new li(cx.d0_String, new v3(var1)), new li(cx.GW, new ke(var1)), false)).Q(var2);
        _f var4 = _f.l__f();
        var3.t_boolean = true;
        var4.n(var3);
        if (vo.GB != _f.l__f()) {
            _j.D++;
        }
    }

    public static void D(boolean var0, String var1) {
        if (var0) {
            _c.R__c();
            _c.Y();
        }

        vo.I(var1);
    }

    protected static void g() {
        if (TM != null) {
            vo.k(cx.p_String);
            sr.S().a(TM.Y);
        }
    }

    public static void i(int var0, int var1) {
        m6 var2;
        e var3;
        if (var0 != GameMidlet.a_m6.Y && (var2 = m9.E(var0)) != null && (var3 = k9.e(var2.kS, var1)) != null) {
            var2.kS.removeElement(var3);
        }
    }

    public final void g(int[] var1) {
        if (e7.m_boolean) {
            e7.m_boolean = false;
            e7.R = var1;
        } else {
            wa.Y().l_intArr = var1;
            int[] var2 = var1;
            if (var1 == null) {
                String var10000 = "[]";
            } else {
                StringBuffer var3;
                (var3 = new StringBuffer()).append("[");

                for (int var4 = 0; var4 < var2.length; var4++) {
                    if (var4 > 0) {
                        var3.append(", ");
                    }

                    var3.append(var2[var4]);
                }

                var3.append("]");
                var3.toString();
            }

            _2 var5;
            (var5 = _2.f()).I = var1;
            vo.G0
                .C(
                    vo.f_int - (var5.w_int * 5 + 10) / 2 + 4,
                    vo.V - var5.w_int * var5.u_int / 2,
                    var5.w_int,
                    var5.w_int,
                    5 * var5.w_int,
                    var5.I.length / 5 * var5.w_int,
                    var5.w_int * 5,
                    var5.w_int * var5.u_int - (vo.O == 0 ? 30 : 0),
                    var1.length
                );
            _2.f().h(this);
        }
    }

    public final void E(Vector var1) {
        GameMidlet.a_Vector = var1;
        if (_k.D().Q) {
            _k.D();
            _k.b();
        } else {
            this.O();
        }
    }

    public static void E(int var0, short var1) {
        m6 var2;
        if ((var2 = m9.E(var0)) != null) {
            if (k9.J(var1).A == -1) {
                if (var2.kL == var1) {
                    mi var3;
                    if ((var3 = m9.k(var2.Y)) != null) {
                        m9.K.removeElement(var3);
                        var2.kL = -1;
                    }
                } else {
                    var2.v(var1);
                    sj.V().I(var2.Y);
                }
            } else {
                e var4;
                if ((var4 = k9.e(var2.kS, var1)) != null) {
                    var2.kS.removeElement(var4);
                } else {
                    var2.H(new e(var1));
                    var2.G();
                }
            }

            if (var0 == GameMidlet.a_m6.Y) {
                if (vo.GB == _z.C()) {
                    _z.C().h();
                }

                GameMidlet.a_Vector = null;
                vo.p();
            }

            u_boolean = false;
        }
    }

    public final li y(Vector var1, int var2, int var3, boolean var4) {
        li var5 = new li(cx.C, new l8(this, var1, var2, var3));
        return var4 ? new li(cx.Gi, new va(var5)) : var5;
    }

    protected final void O() {
        m6 var1 = GameMidlet.a_m6;
        if (vo.GB != _k.c__k) {
            _z.C().a7 = false;
            _z.C().Q(new String[]{cx.D}, new Vector[]{this.g(GameMidlet.a_Vector, var1.Y, 1)}, null);
            _z.C().U(this.y(GameMidlet.a_Vector, 1, 0, true), 0);
            if (vo.GB != _z.C()) {
                _z.C().P();
            }
        }
    }

    public final Vector x(m6 var1) {
        m6 var2;
        (var2 = new m6()).H = var1.H;
        var2.g(var1.d());
        var2.Y = var1.Y;
        var2.kL = var1.kL;
        var2.R = var1.R;

        for (int var3 = 0; var3 < var1.kS.size(); var3++) {
            e var4;
            wn var5;
            if ((var5 = k9.J((var4 = (e)var1.kS.elementAt(var3)).X)) != null && var5.A != 30 && var5.A != 40) {
                var2.Q(var4);
            }
        }

        if (var2.kL != -1) {
            e var6;
            (var6 = new e(var2.kL)).I = (byte)(100 - var2.R);
            var2.kS.addElement(var6);
        }

        new Vector();
        return this.g(var2.kS, var2.Y, 0);
    }

    public final Vector g(Vector var1, int var2, int var3) {
        Vector var4 = new Vector();

        for (int var5 = 0; var5 < var1.size(); var5++) {
            e var6;
            wn var7 = k9.J((var6 = (e)var1.elementAt(var5)).X);
            String var8 = null;
            if (var2 == GameMidlet.a_m6.Y && (!k9.Y(var7.A) || var3 != 0)) {
                if (var3 == 1) {
                    var8 = cx.V;
                } else if (var3 == 4) {
                    var8 = "Bỏ ra";
                } else {
                    var8 = cx.BH;
                }
            }

            lp var9 = new lp(var8, new vu(var6, var2, var3, var5), var6, var5, var3);
            var4.addElement(var9);
        }

        return var4;
    }

    private li K(cv var1) {
        return new uo(var1);
    }

    public final void z(cv var1) {
        Vector var2;
        (var2 = new Vector()).addElement(this.K(var1));
        _z.C().a7 = true;
        _z.C().Q(new String[]{cx.BA}, new Vector[1], var2);
        if (vo.GB != _z.C()) {
            _z.C().P();
        }
    }

    public static void U(Graphics var0, String var1, int var2, int var3, int var4) {
        var0.drawImage(o_Image, var2, var3 + 2, 17);
        int var5 = o_Image.getWidth() - 4 * _9.j_int;
        int var6;
        if ((var6 = var4 * var5 / 100) > var5) {
            var6 = var5;
        }

        if (var6 < 0) {
            var6 = 0;
        }

        vo.GO.R(var0, var1, var2 - 32 * _9.j_int, var3 + 4 * _9.j_int - _9.z_byte / 2, 1);
        w1.f(var5 = var2 - 27 * _9.j_int, var3 + 4 * _9.j_int - 1, var6, 4 * _9.j_int, 47084, var0);
        w1.f(var5, var3 + 5 * _9.j_int - 1, var6, 1 * _9.j_int, 8575990, var0);
        w1.f(var5 + var6, var3 + 4 * _9.j_int - 1, 1, 4 * _9.j_int, 13379, var0);
        if (!var1.equals("")) {
            vo.GO.R(var0, String.valueOf(var4), var2 + 29 * _9.j_int + vo.GO.Q("100"), var3 + 4 * _9.j_int - _9.z_byte / 2, 1);
        }
    }

    public static String J_String() {
        return cx.Je + ": " + vo.b(GameMidlet.a_m6.kQ[0]) + cx.Jd;
    }

    private static void q(int var0, int var1) {
        if (var0 != var1) {
            vo.V((var1 - var0 > 0 ? "+" : "") + (var1 - var0), GameMidlet.a_m6.H, GameMidlet.a_m6.G - 40, 0, -1);
        }
    }

    public final void h(int var1, cv var2, m6 var3, String var4, short var5, byte var6, byte var7, String var8, short var9, String var10) {
        if (var1 == GameMidlet.a_m6.Y) {
            q(GameMidlet.a_cv.z_short, var2.z_short);
            q(GameMidlet.a_cv.V, var2.V);
            q(GameMidlet.a_cv.i_byte, var2.i_byte);
            q(GameMidlet.a_cv.C, var2.C);
            q(GameMidlet.a_cv.v_byte, var2.v_byte);
            q(GameMidlet.a_cv.r_byte, var2.r_byte);
            GameMidlet.a_cv = var2;
        }

        vo.p();
        m6 var15;
        if ((var15 = m9.E(var1)) != null && w_boolean) {
            w_boolean = false;
            Vector var11 = new Vector();
            if (var15.Y != GameMidlet.a_m6.Y) {
                var11 = this.x(var15);
            }

            Vector var12 = new Vector();
            String var13 = cx.Je + ": " + vo.c(GameMidlet.a_m6.kQ[0], GameMidlet.a_m6.kQ[2], GameMidlet.a_m6.k5_int);
            mh var17 = new mh(var13, vo.GO.Q(var13));
            mi var14 = m9.k(var15.Y);
            lf var18 = new lf(var15, var14, var17);
            var15.r_byte = 0;
            var12.addElement(var18);
            if (var3 != null) {
                var3.k4_short = var15.k4_short;
                um var16 = new um("", var4, var15, var3, var5, var6, var7, var8);
                var12.addElement(var16);
            }

            if (GameMidlet.a_m6.Y != var15.Y) {
                var12.addElement(this.K(var2));
            }

            if (vo.GB != _k.c__k) {
                _z.C().a7 = true;
                if (GameMidlet.a_m6.Y == var15.Y) {
                    if (var3 != null) {
                        _z.C().Q(new String[]{cx.BA, cx.J9}, new Vector[2], var12);
                        if (var9 != -1) {
                            _z.C().U(new li(var10, new qi(var9)), 1);
                        }
                    } else {
                        _z.C().Q(new String[]{cx.BA}, new Vector[1], var12);
                    }
                } else if (var3 != null) {
                    _z.C().Q(new String[]{cx.BA, cx.J9, cx.Jn, cx.BA}, new Vector[]{null, null, null, var11}, var12);
                    if (var9 != -1) {
                        _z.C().U(new li(var10, new sg(var9)), 1);
                    }
                } else {
                    _z.C().Q(new String[]{cx.BA, cx.Jn, cx.BA}, new Vector[]{null, null, var11}, var12);
                }

                if (vo.GB != _z.C()) {
                    _z.C().P();
                }
            }
        }
    }

    public final void l(String var1, int var2) {
        Vector var3 = new Vector();

        for (int var4 = 0; var4 < k9.B.size(); var4++) {
            y var5;
            if ((var5 = (y)k9.B.elementAt(var4)).M == var2) {
                var3.addElement(var5);
            }
        }

        Vector var8 = new Vector();

        for (int var9 = 0; var9 < var3.size(); var9++) {
            y var6 = (y)var3.elementAt(var9);
            u_ var7 = new u_(cx.B5, new cq(this, var6), var6, var9);
            var8.addElement(var7);
        }

        _z.C().P();
        _z.C().Q(new String[]{var1}, new Vector[]{var8}, null);
    }

    protected final void P(y var1) {
        vo.U(cx.A, new su(var1));
    }

    public static void T(short var0, int var1) {
        vo.p();
        _z.aI = true;
        y var2;
        if ((var2 = y.w(k9.B, var0)) != null) {
            if (var2.M == 5) {
                sj.V().I(GameMidlet.a_m6.Y);
            }

            GameMidlet.a_m6.g(var1);
        }
    }

    public final void U(byte var1, int var2, String var3, short[] var4, int var5, String[] var6) {
        if (vo.GB != _z.C()) {
            K(GameMidlet.a_m6);
            if (var2 == 26) {
                if (TM == null) {
                    return;
                }

                K(TM);
            } else {
                K(GameMidlet.a_m6);
            }

            Vector var8 = new Vector();
            m6 var9;
            if (var2 == 0 && var3.equals("Đá") && (var9 = m9.E(var5)) != null && var9.S.equalsIgnoreCase("tho.kim.hoan")) {
                short[] var25 = new short[var4.length + 2];

                for (int var10 = 0; var10 < var4.length; var10++) {
                    var25[var10] = var4[var10];
                }

                var25[var25.length - 2] = 2134;
                var25[var25.length - 1] = 2133;
                var4 = var25;
                Vector var30 = new Vector();

                for (int var11 = 0; var11 < var6.length; var11++) {
                    var30.addElement(var6[var11]);
                }

                var30.addElement(mp.p_StringArr[0]);
                var30.addElement(mp.p_StringArr[1]);
                var6 = new String[var30.size()];
                var30.copyInto(var6);
            } else if (var2 == 0 && var3.equals("Đá") && (var9 = m9.E(var5)) != null) {
                var9.S.equalsIgnoreCase("tho.kim.hoan");
            }

            if (var1 == 0) {
                if (var4 != null && var4.length != 0) {
                    for (int var27 = 0; var27 < var4.length; var27++) {
                        var8.addElement(k9.J(var4[var27]));
                    }
                } else {
                    for (int var26 = 0; var26 < k9.K.length; var26++) {
                        wn var31;
                        if ((var31 = k9.K[var26]) != null && (var31.P[0] > 0 || var31.P[1] > 0) && var2 == var31.H) {
                            var8.addElement(var31);
                        }
                    }
                }

                if (var2 == 26) {
                    Vector[] var29 = new Vector[6];

                    for (int var33 = 0; var33 < 6; var33++) {
                        var29[var33] = new Vector();
                    }

                    int[] var34 = new int[6];

                    for (int var37 = 0; var37 < var8.size(); var37++) {
                        wn var14 = (wn)var8.elementAt(var37);
                        String var40 = "";
                        if (var6 != null && var6.length > 0) {
                            var40 = var6[var37];
                        }

                        var3 = "Tặng";
                        if (var14.A == 20) {
                            var29[0]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[0]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[0],
                                        var5
                                    )
                                );
                            var34[0]++;
                        } else if (var14.A == 10) {
                            var29[1]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[1]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[1],
                                        var5
                                    )
                                );
                            var34[1]++;
                        } else if (var14.A == 52 || var14.A == 53 || var14.A == 5) {
                            var29[2]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[2]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[2],
                                        var5
                                    )
                                );
                            var34[2]++;
                        } else if (var14.A == 60) {
                            var29[3]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[3]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[3],
                                        var5
                                    )
                                );
                            var34[3]++;
                        } else if (var14.A == 70) {
                            var29[4]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[4]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[4],
                                        var5
                                    )
                                );
                            var34[4]++;
                        } else {
                            var29[5]
                                .addElement(
                                    new ua(
                                        this,
                                        var3,
                                        new n(this, var14, var4 != null ? var4[var37] : -1, var2, var40, var5, var34[5]),
                                        var14,
                                        var4 != null ? var4[var37] : -1,
                                        var34[5],
                                        var5
                                    )
                                );
                            var34[5]++;
                        }
                    }

                    int var38 = 0;

                    for (int var15 = 0; var15 < var29.length; var15++) {
                        if (var29[var15].size() > 0) {
                            var38++;
                        }
                    }

                    String[] var16 = new String[]{"Áo", "Quần", "Trang sức", "Nón", "Cầm tay", "Khác"};
                    byte[] var41 = new byte[]{0, 1, 2, 3, 4, 5};
                    Vector[] var17 = new Vector[var38];
                    byte[] var19 = new byte[var38];
                    String[] var20 = new String[var38];
                    var5 = 0;

                    for (int var22 = 0; var22 < var29.length; var22++) {
                        if (var29[var22].size() > 0 || var22 == 5) {
                            if (var22 == 5) {
                                int var23 = var29[5].size();

                                for (int var35 = 0; var35 < Tu.size(); var35++) {
                                    uh var39 = (uh)Tu.elementAt(var35);
                                    var29[5].addElement(new l2(cx.BR, new ds(this, var35, var39.b_short), var35, var39, var23));
                                }
                            }

                            var17[var5] = var29[var22];
                            var19[var5] = var41[var22];
                            var20[var5] = var16[var22];
                            var5++;
                        }
                    }

                    _z.C().P();
                    _z.aN = true;
                    _z.C().Q(var20, var17, null);
                } else {
                    Vector var28 = new Vector();

                    for (int var32 = 0; var32 < var8.size(); var32++) {
                        wn var36 = (wn)var8.elementAt(var32);
                        String var13 = "";
                        if (var6 != null && var6.length > 0) {
                            var13 = var6[var32];
                        }

                        String var12;
                        if (var2 == 100) {
                            var12 = cx.Bz;
                        } else if (var2 == 26) {
                            var12 = "Tặng";
                        } else {
                            var12 = cx.B5;
                        }

                        var28.addElement(
                            new ua(
                                this,
                                var12,
                                new n(this, var36, var4 != null ? var4[var32] : -1, var2, var13, var5, var32),
                                var36,
                                var4 != null ? var4[var32] : -1,
                                var32,
                                var5
                            )
                        );
                    }

                    if (var28.size() > 0) {
                        _z.C().P();
                        _z.aN = true;
                        _z.C().Q(new String[]{var3}, new Vector[]{var28}, null);
                        _z.C().U(new li("Menu", new e8(this, var3)), 0);
                    }
                }

                vo.p();
            }
        }
    }

    public static void M(int var0, byte var1) {
        if (var0 == GameMidlet.a_m6.Y) {
            GameMidlet.a_m6.R = (short)var1;
        } else {
            m6 var2;
            if ((var2 = m9.E(var0)) != null) {
                var2.R = (short)var1;
            }
        }
    }

    public final void l(int var1, int var2, String var3, String[] var4) {
        if (var3.indexOf(qu.D[0]) == -1 || !GameMidlet.a_m6.C) {
            Vector var5 = new Vector();

            for (int var6 = 0; var6 < var4.length; var6++) {
                if ((var3.indexOf("muốn biến hình kirby") != -1 && var3.indexOf("8000 xu") != -1 || var3.indexOf("Bạn có muốn biến hình tiếp nữa không?") != -1)
                    && var4[var6].indexOf("Yes") != -1) {
                    var5.addElement(new li(var4[var6], new so(this, this, var1, var2, var6, var3, var4)));
                } else {
                    var5.addElement(new li(var4[var6], new t5(this, this, var1, var2, var6)));
                }
            }

            vo.b(var3, var5);
        }
    }

    public static void g(int var0, short var1) {
        m6 var2;
        if ((var2 = m9.E(var0)) != null) {
            var2.s_short = var1;
        }
    }

    public final void y(String var1) {
        this.Q.addElement(var1);
        if (this.c_int == 0) {
            this.c_int = 60;
        }
    }

    public final void a(Vector var1) {
        if (var1.size() != 0) {
            Vector var2 = new Vector();

            for (int var3 = 0; var3 < var1.size(); var3++) {
                mh var4 = (mh)var1.elementAt(var3);
                var2.addElement(new lv(var4.i_String, new s(var4), var4));
            }

            _k.D().c(var2);
        }
    }

    public static void p(byte var0, int var1, short var2, int var3, short var4, short var5) {
        m0 var6;
        m0 var7 = var6 = new m0(var0, var2, var3);
        if (var1 == -2) {
            var7.H = var4;
            var7.G = var5;
            var7.K = 2;
        } else {
            m6 var9;
            if ((var9 = m9.E(var1)) != null) {
                var7.H = var9.H;
                var7.G = var9.G;
                var7.K = 0;
                var7.A = 6;
                var7.n_short = 0;
            } else {
                var7.K = 4;
                var7.H = var4;
                var7.G = var5;
                var7.n_short = 100;
                var7.A = 0;
            }
        }

        var7.f_int = var4;
        var7.E = var5;
        m9.K.addElement(var6);
        m9.c(m9.i_Vector);
    }

    public static void f(int n2, int n3) {
        mb mb2;
        int n4 = 0;
        while (true) {
            if (n4 >= m9.K.size()) {
                mb2 = null;
                break;
            }
            mb mb3 = (mb)m9.K.elementAt(n4);
            if (mb3.b_byte == 5) {
                mb3 = (m0)mb3;
                if (((m0)mb3).z_int == n2) {
                    mb2 = mb3;
                    break;
                }
            }
            ++n4;
        }
        if (mb2 != null) {
            m6 m62 = m9.E(n3);
            if (m62 != null) {
                ((m0)mb2).f_int = m62.H;
                ((m0)mb2).E = m62.G;
                ((m0)mb2).K = 1;
                ((m0)mb2).n_short = 0;
            } else {
                ((m0)mb2).n_short = 0;
                ((m0)mb2).K = (byte)3;
            }
            ((m0)mb2).A = (byte)6;
        }
    }

    public static void w(km var0) {
        if (m9.S == null) {
            m9.S = new Vector();
        }

        m9.S.addElement(var0);
    }

    public static void s(int var0, Vector var1) {
        m6 var2;
        if ((var2 = m9.E(var0)) != null) {
            var2.q_Vector = var1;
            var2.k1_short = 0;
        }
    }

    public final void f() {
        if (this.r_boolean) {
            this.r_boolean = true;
            vo.e();
            if (_w.S().o_int == 2) {
                sa.r().M((byte)-1);
                return;
            }

            byte[] var1 = new byte[]{0, 13, 20, 9, 23, 11, 17};
            if (_w.S().o_int < var1.length) {
                sr.S().B(var1[_w.S().o_int], -1);
            }
        }
    }

    public final void K() {
        if (GameMidlet.a_m6.n_byte == 0) {
            if (!qb.n_boolean) {
                _n.C().P();
                vo.p();
                return;
            }
        } else {
            if (vo.GB != _f.S && vo.GB != _v.G) {
                vo.GL = 0;
            }

            if (!this.r_boolean) {
                sa.r().D(9);
                sa.r().M((byte)0);
                return;
            }

            int var1 = 16 * _9.j_int;
            m9.P = -1;
            cs.F("/main.av");
            t var10 = t.j("ct", var1, var1);
            cs.V();
            Vector var2 = new Vector();
            byte[] var3 = new byte[884];
            int var4 = 0;
            InputStream var5 = tn.J(cx.s() + "/citiMap");

            try {
                for (int var6 = 0; var6 < 26; var6++) {
                    for (int var7 = 0; var7 < 34; var7++) {
                        var3[var6 * 34 + var7] = (byte)var5.read();
                        if (var3[var6 * 34 + var7] == 69) {
                            k5 var8;
                            (var8 = new k5()).z_byte = (byte)var7;
                            var8.E = (byte)var6;
                            var8.M = (short)(var4 + 819);
                            var8.W = cx.K[var4];
                            var2.addElement(var8);
                            var4++;
                        }
                    }
                }

                var5.close();
            } catch (IOException var9) {
                var9.printStackTrace();
            }

            m9.r_int = -1;
            _w.A = true;
            _w.S().j(var10, var3, var2, 16 * _9.j_int, new li(cx.dZ, new w()));
            _w.S().t_hm = new du();
            _w.S().o_int = 3;
            _w.S().P();
            vo.p();
            if (_w.wX != null && _w.f_byte == 0 && !vo.Gh) {
                _w.wX.l();
                _w.f_byte = 1;
            }
        }
    }

    protected final void C() {
        q5[] var1 = new q5[3];

        for (int var2 = 0; var2 < 3; var2++) {
            var1[var2] = new q5();
            var1[var2].c(2);
        }

        var1[0].F(true);
        li var3 = new li(cx.J8, new c9(this, var1));
        _a.S().t(var1, cx.dn_String, cx.f_StringArr2, var3);
        vo.E = _a.S();
    }

    public static boolean A(q5[] var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < 3; var2++) {
            if (var0[var2].L().equals("")) {
                var1 = var2;
            }
        }

        if (!var0[1].L().equals(var0[2].L())) {
            var1 = 3;
        }

        if (var0[0].L().equals(var0[1].L())) {
            var1 = 4;
        }

        if (var1 != -1) {
            vo.I(cx.Bv[var1]);
            return false;
        } else {
            return true;
        }
    }

    public static void F(byte[] var0, byte var1, byte var2, byte var3, Image var4, short[] var5, Vector var6, Vector var7) {
        TX = var5;
        vo.GL = 0;
        Td = var1;
        m9.V = var6;
        m9.M = var7;
        ByteArrayInputStream var11 = new ByteArrayInputStream(var0);
        m9.d_shortArr = new short[var0.length];
        m9.h_short = (short)var3;
        m9.Q = (short)(var0.length / var3);
        m9.U = var4;
        if (var4 != null) {
            int[] var9 = new int[4];
            var4.getRGB(var9, 0, 2, 0, 0, 2, 2);
            m9.E = var9[0];
        }

        try {
            for (int var10 = 0; var10 < m9.d_shortArr.length; var10++) {
                m9.d_shortArr[var10] = (short)var11.read();
            }
        } catch (Exception var8) {
            var8.printStackTrace();
        }

        if (var2 != m9.P) {
            sa.r().n(var2);
        } else {
            vo.q_m9.G();
        }
    }

    public final void W() {
        vo.U(cx.JH, new vb());
    }

    public static void X() {
        if (GameMidlet.a_m6.kS != null) {
            GameMidlet.a_m6.kS.removeAllElements();
        }

        m9.f_int = -1;
        m9.C = null;
        m9.z_int = 24;
        w9.g().O();
        _t.o().P();
        _t.o().L();
        _l.l_boolean = false;
        _6._z_Vector = null;
        _l.Z = 0;
        _c.x_Vector = null;
        m9.K.removeAllElements();
        GameMidlet.a_m6 = new m6();
        GameMidlet.a_cv = new cv();
        vo.d_Vector.removeAllElements();
        s9.j().h_tt = null;
        l_.m();
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 0:
                sj.V().y(GameMidlet.a_m6.Y);
                vo.e();
                return;
            case 1:
                _o.d().Q();
                return;
            case 2:
                sa.r().C(var2);
                return;
            case 3:
                P_d9().g(GameMidlet.a_m6, 0);
                return;
            case 4:
                P_d9().g(GameMidlet.a_m6, 1);
                return;
            case 5:
                m9.T = 300;
                m9.m_int = 100;
                sr.S().B(var2, -1);
                return;
        }
    }

    public static void V(int var0) {
        _o.d().P = (byte)var0;
        if (GameMidlet.a_m6.kn_byte != var0 && GameMidlet.a_m6.kn_byte != -1) {
            _o.d().Q();
        } else {
            Vector var1;
            (var1 = new Vector()).addElement(new li(cx.R, 0));
            var1.addElement(new li(cx.t_String, 1));
            __.G().b(var1, 2);
        }
    }

    public static void K(m6 var0) {
        (e_m6 = new m6()).kS = new Vector();
        e_m6.r_byte = 0;
        e_m6.n_byte = var0.n_byte;
        e_m6.kW = var0.kW;

        for (int var1 = 0; var1 < var0.kS.size(); var1++) {
            e var2;
            (var2 = new e()).X = ((e)var0.kS.elementAt(var1)).X;
            e_m6.Q(var2);
        }
    }

    private void g(m6 var1, int var2) {
        K(var1);
        byte[] var3 = null;
        byte[] var4 = new byte[2];
        if (Z == 3) {
            var4[0] = 3;
            var4[1] = 8;
        }

        new StringBuffer().append("typeJoin: ").append(Z).toString();
        byte[] var5;
        Vector[] var6;
        String[] var7;
        switch (Z) {
            case 1:
            case 6:
                var3 = new byte[]{10, 20};
                (var6 = new Vector[2])[0] = new Vector();
                var6[1] = new Vector();
                (var7 = new String[2])[0] = cx.dd_String;
                var7[1] = cx.Bs;
                var4[0] = 1;
                var4[1] = 6;
                var5 = new byte[2];
                break;
            case 2:
            case 7:
                var3 = new byte[]{40, 50};
                (var6 = new Vector[2])[0] = new Vector();
                var6[1] = new Vector();
                (var7 = new String[2])[0] = cx.dw_String;
                var7[1] = cx.Ja;
                var5 = new byte[2];
                var4[0] = 2;
                var4[1] = 7;
                break;
            case 3:
            case 4:
            case 5:
            default:
                (var6 = new Vector[1])[0] = new Vector();
                (var7 = new String[1])[0] = cx.Gk;
                var5 = new byte[1];
        }

        for (int var8 = 0; var8 < k9.K.length; var8++) {
            if (k9.K[var8].Y != -2) {
                wn var9;
                byte var10;
                if ((var9 = k9.K[var8]).Y >= 0) {
                    var10 = ((wy)k9.K[var9.Y]).L;
                } else {
                    var10 = ((wy)var9).L;
                }

                if (var9 != null
                    && (var9.P[0] > 0 || var9.P[1] > 0)
                    && (var1.n_byte == var10 || var10 == 0)
                    && (var4[0] == var9.H || var4[1] == var9.H)
                    && var9.Y > -2) {
                    if (var3 == null) {
                        var10 = var5[0];
                        var6[0].addElement(new lt(this, cx.dZ, new ty(this, var9), var9, var10));
                        var5[0]++;
                    } else {
                        for (int var12 = 0; var12 < var6.length; var12++) {
                            if (var3[var12] == var9.A) {
                                byte var11 = var5[var12];
                                var6[var12].addElement(new uq(this, cx.dZ, new ue(this, var9), var9, var11));
                                var5[var12]++;
                            }
                        }
                    }
                }
            }
        }

        _z.C().P();
        _z.aN = true;
        _z.C().Q(var7, var6, null);
        _z.aw = var2;
        _z.C().a();
        vo.p();
        if (m9.r_int == 57 && vo.Gh) {
            (vo.Gx = new d4()).W(_z.ah);
        }
    }

    public static void G(wn var0) {
        (e_m6 = new m6()).r_byte = 0;
        e_m6.kS = new Vector();
        boolean var1 = false;

        for (int var2 = 0; var2 < GameMidlet.a_m6.kS.size(); var2++) {
            e var3;
            (var3 = new e()).X = ((e)GameMidlet.a_m6.kS.elementAt(var2)).X;
            if (k9.J(var3.X).A == var0.A) {
                var3.X = var0.n_short;
                var1 = true;
            }

            e_m6.Q(var3);
        }

        if (!var1) {
            e var4;
            (var4 = new e()).X = var0.n_short;
            e_m6.Q(var4);
            e_m6.G();
        }
    }

    public static void s(int var0) {
        D(k9.J((short)var0));
    }

    public static void D(wn var0) {
        vo.B(var0.P[0], var0.P[1], new t8(var0), new ei(var0), null);
    }

    public static void x(short var0, String var1, int var2, int var3, int var4) {
        vo.I(var1);
        GameMidlet.a_m6.g(var2);
        GameMidlet.a_m6.b(var3);
        GameMidlet.a_m6.k5_int = var4;
        wn var5;
        if ((var5 = k9.J(var0)).Y != -2) {
            e var6;
            if ((var6 = k9.g(var5.A, GameMidlet.a_m6.kS)) != null) {
                var6.X = var0;
            } else if (var5.A == -1 && GameMidlet.a_m6.kL != -1) {
                GameMidlet.a_m6.v(var0);
                sj.V().I(GameMidlet.a_m6.Y);
            } else {
                GameMidlet.a_m6.Q(new e(var0));
                GameMidlet.a_m6.G();
            }

            GameMidlet.a_m6.U(11);
            if (var5.A == -1 && GameMidlet.a_m6.kL == -1) {
                GameMidlet.a_m6.Y();
                sj.V().I(GameMidlet.a_m6.Y);
            }
        }

        GameMidlet.a_Vector = null;
    }

    public static void u() {
        sr.S().B(Td, -1);
        Z = -1;
    }

    public final void q() {
        this.j(3, -1);
    }

    public final void t(byte var1, Vector var2, Vector var3, Vector var4) {
        byte[] var5 = new byte[]{59, 60, 58, 104, 105, 101, 102};
        m9.V = var3;
        m9.M = var4;
        vo.q_m9.X(var5[var1]);
        if (var3 != null) {
            m9.n();
        }

        for (int var6 = 0; var6 < var2.size(); var6++) {
            mb var7;
            if ((var7 = (mb)var2.elementAt(var6)).b_byte == 0) {
                m6 var8;
                ((m6)var7).V = (var8 = (m6)var7).H;
                var8.h_int = var8.G;
                var8.T = var8.r_byte;
                var8.G();
                if (var8.Y != GameMidlet.a_m6.Y) {
                    Y(var8);
                    m9.M(var8);
                }
            } else if (var7.b_byte == 5) {
                m0 var9;
                ((m0)var7).f_int = (var9 = (m0)var7).H;
                var9.E = var9.G;
                m9.K.addElement(var9);
            }
        }

        if (th.i_boolean) {
            b(th.t_ta.e_int, th.t_ta.X, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.t_short);
        } else {
            GameMidlet.a_m6.G++;
            s();
        }

        U(GameMidlet.a_m6.ks_short);
        if (vo.Gh && var5[var1] == 101) {
            (vo.Gx = new d4()).w();
        }
    }

    public static void W(int var0) {
        s_int = var0;
        Tg = m9.r_int;
        P_d9();
        s();
        sa.r().D(8);
        vo.e();
    }

    public final void s(int var1, int var2) {
        if (vo.GB == _z.ah) {
            _z.C().h();
        }

        vo.GL = 1;
        P = var1;
        Tq = var2;
        T5 = true;
        this.W = 0;

        for (int var3 = 0; var3 < Tz.size() - 1; var3++) {
            ta var4 = (ta)Tz.elementAt(var3);

            for (int var5 = var3 + 1; var5 < Tz.size(); var5++) {
                ta var6 = (ta)Tz.elementAt(var5);
                if (var4.j_short > var6.j_short) {
                    Tz.setElementAt(var6, var3);
                    Tz.setElementAt(var4, var5);
                    var4 = var6;
                }
            }
        }

        for (int var10 = 0; var10 < m9.K.size() - 1; var10++) {
            mb var13;
            if ((var13 = (mb)m9.K.elementAt(var10)).b_byte == 0) {
                for (int var16 = var10 + 1; var16 < m9.K.size(); var16++) {
                    mb var19;
                    if ((var19 = (mb)m9.K.elementAt(var16)).b_byte == 0 && ((m6)var13).Y > ((m6)var19).Y) {
                        m9.K.setElementAt(var19, var10);
                        m9.K.setElementAt(var13, var16);
                        var13 = var19;
                    }
                }
            }
        }

        for (int var11 = 0; var11 < m9.K.size(); var11++) {
            mb var14;
            if ((var14 = (mb)m9.K.elementAt(var11)).b_byte == 0) {
                m6 var17;
                (var17 = (m6)var14).f_Vector.removeAllElements();
                if (var17.Y == var2) {
                    var17.H = var17.V = 0;
                    var17.G = var17.h_int = 8 * m9.z_int + m9.z_int / 2 - m9.z_int / 2;
                    var17.O = 2;
                    this.W = 1;
                    var17.x(2475, 20);
                    var17.x(2476, 10);
                    var17.x(300, 60);
                    var17.x(302, 70);
                    var17.G();
                } else if (var17.Y == var1) {
                    var17.H = var17.V = 0;
                    var17.G = var17.h_int = 8 * m9.z_int + m9.z_int / 2 + m9.z_int / 2;
                    var17.O = 2;
                    this.W = 1;
                    var17.x(2477, 20);
                    var17.x(2478, 10);
                    var17.G();
                }
            }
        }

        m6 var12 = m9.E(var1);
        m6 var15 = m9.E(var2);
        m9.K.removeElement(var12);
        m9.K.removeElement(var15);
        int var18 = 0;

        for (int var20 = 0; var20 < m9.K.size(); var20++) {
            mb var7;
            m6 var8;
            if ((var7 = (mb)m9.K.elementAt(var20)).b_byte == 0 && (var8 = (m6)var7).Y != -100) {
                ta var9;
                vo.u_int = vo.Gj = (var9 = (ta)Tz.elementAt(var18 / 2)).e_int - qq.W().u_int + m9.z_int / 2;
                vo.D = vo.GR = var9.X - qq.W().g_int + m9.z_int / 2 + var20 % 2 * (m9.z_int - 5);
                var18++;
                var8.f(vo.u_int + qq.W().u_int, vo.D + qq.W().g_int);
            }
        }

        m9.K.addElement(var12);
        m9.K.addElement(var15);
        m9.c(m9.K);
        vo.p();
        new StringBuffer().append("onWeddingStart 2222222222222222222: ").append(T5).append("     ").append(this.W).toString();
    }

    static {
        String var23;
        if ((var23 = tn.R(mp.d_StringArr[1])) != null) {
            String[] var25 = qu.E(var23, mp.t_StringArr[0]);

            for (int var24 = 0; var24 < var25.length; var24++) {
                T4.addElement(var25[var24]);
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
