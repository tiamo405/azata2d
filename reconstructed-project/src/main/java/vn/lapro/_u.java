package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class _u extends _j implements wz {
    public static _u G;
    public static boolean a_boolean;
    public static boolean Q3;
    public static boolean Qh;
    public static Vector QS;
    public int f_int;
    public int S;
    public static byte u_byte;
    public static byte Z;
    public static int Qp;
    private static int Q;
    public static byte s_byte;
    public static long W;
    public static long r_long;
    public static int QL;
    public static int Qq;
    public static int[] I = new int[4];
    public int t_int = 10;
    public static int QH;
    public static int w_int;
    public int d_int = -1;
    private static li L;
    private static li e_li;
    public static li O;
    public static li QP;
    private static li QK;
    public static li x_li;
    private static Image[] A;
    public static ta[] l_taArr;
    private static Vector m_Vector = new Vector();
    public static Image P;
    public static int q_int = 4;
    public static Vector b_Vector = new Vector();
    public static Vector c_Vector = new Vector();
    private static qe o_qe;

    public final void h() {
        this.g();
    }

    public void P() {
        vo.B();
        super.P();
        G = this;
    }

    public _u() {
        this.K();
        L = new li(cx.Gi, 0);
        new li(cx.Jr, 1);
        e_li = new li(cx.dF, 2);
        O = new li(cx.BM, 3);
        QP = new li(cx.dL, 4);
        QK = new li(cx.dV, 5);
        x_li = new li(cx.p_String, 6);
    }

    public void K() {
        l_taArr = new ta[]{
            new ta(vo.f_int, 30 + 23 * _9.j_int, 2),
            new ta(13 * _9.j_int, vo.V - 20, 0),
            new ta(vo.f_int, vo.m_int - 28, 2),
            new ta(vo.N - 13 * _9.j_int, vo.V - 20, 1)
        };
        if (vo.N < 200) {
            QH = 26;
            w_int = 32;
            l_taArr = new ta[]{
                new ta(vo.f_int, 30 + 23 * _9.j_int, 2),
                new ta(13 * _9.j_int, vo.V - 20, 0),
                new ta(vo.f_int, vo.T - vo.y_int - 5, 2),
                new ta(vo.N - 13 * _9.j_int, vo.V - 20, 1)
            };
        } else {
            QH = 54;
            w_int = 72;
        }

        if (_9.j_int == 2) {
            QH = 144;
            w_int = 194;
        }

        if (a_boolean || Q3) {
            this.O();
        }

        _j.k_Image = null;
    }

    private static void J_void() {
        m_Vector.removeAllElements();
        I();
        dm.m().x();
    }

    public final void Q(String var1) {
        super.X = null;
        super.g_li = null;
        if (!e_.w_boolean) {
            vo.U(var1, 50, null);
        } else {
            this.K(50, -1);
        }
    }

    public void w() {
        if (j(GameMidlet.a_m6.Y).w_byte != 1) {
            if (d9.x_boolean && Q > GameMidlet.a_m6.kQ[3]) {
                _g.c__g().w();
                return;
            }

            boolean var1;
            if (var1 = !((m6)QS.elementAt(s_byte)).g_boolean) {
                Qq = 100;
            }

            b();
            vo.e();
            sx.D().Y(var1);
        }
    }

    public static void b() {
        G.g_li = x_li;
        G.J = null;
    }

    protected void U() {
    }

    private static void R_void() {
        if (!a_boolean) {
            if (d9.x_boolean && Q > GameMidlet.a_m6.kQ[3]) {
                _g.c__g().w();
                return;
            }

            int var0 = 0;
            int var1 = 0;

            for (int var2 = 0; var2 < q_int; var2++) {
                m6 var3;
                if ((var3 = (m6)QS.elementAt(var2)).Y != GameMidlet.a_m6.Y && var3.Y != -1) {
                    if (var3.g_boolean) {
                        var0++;
                    } else {
                        var1++;
                    }
                }
            }

            if (var0 != 0 && var1 <= 0) {
                if (G == _e.s7__e) {
                    G.g_li = x_li;
                    G.J = null;
                } else {
                    vo.e();
                }

                _j.V();
                sx var5 = sx.D();

                try {
                    var5.s((byte)20);
                } catch (IOException var4) {
                }

                var5.U();
                return;
            }

            vo.I(cx.du_String);
        }
    }

    public void j(int var1, int var2) {
        switch (var1) {
            case 1:
                Vector var7 = new Vector();
                li var8 = new li(cx.B6, 10);
                li var3 = new li(cx.G2, 11);
                li var4 = new li(cx.JX, 12);
                var7.addElement(var8);
                if (m9.r_int == 61) {
                    var7.addElement(var3);
                }

                var7.addElement(var4);
                __.G().b(var7, 0);
                return;
            case 2:
                S();
                return;
            case 3:
                Y();
                return;
            case 4:
                _f.l__f().x(G);
                return;
            case 5:
                this.g();
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return;
            case 10:
                vo.J.x(cx.GX, 100, 1);
                return;
            case 11:
                j();
                return;
            case 12:
                vo.J.x(cx.JX, 101, 3);
                return;
            case 13:
                if (var2 < QS.size()) {
                    m6 var6 = (m6)QS.elementAt(var2);
                    super.J.r();
                    d9.G(var6);
                    return;
                }
                break;
            case 14:
                if (var2 >= 0 && var2 < QS.size()) {
                    m6 var5 = (m6)QS.elementAt(var2);
                    sx.D().k(var5.Y);
                    return;
                }
                break;
            case 15:
                sx.D().S(var2 + 2);
        }
    }

    protected void E() {
        r_long = 0L;
        W = 0L;
        a_boolean = false;
        Q3 = false;
        Qh = false;
    }

    private static void I() {
        qq.W().g_int = qq.W().c_int = (m9.Q * m9.z_int * _9.j_int - vo.m_int) / 2;
        qq.W().u_int = qq.W().j_int = (m9.h_short * m9.z_int * _9.j_int - vo.N) / 2;
    }

    public final void x() {
        this.O();
    }

    public final void L(int var1, m6 var2) {
        QS.setElementAt(var2, var1);
        this.p();
        this.O();
    }

    public void L() {
        I();
        _j.V();
    }

    public void l() {
        if (vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public void i() {
        if (Qq > 0) {
            Qq--;
        }

        if (!a_boolean) {
            super.X = L;
            qq.W().H();
        }

        for (int var1 = 0; var1 < q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)).Y != -1) {
                var2.J();
            }
        }

        if (o_qe != null && o_qe.k()) {
            o_qe = null;
        }
    }

    public final void f() {
        if (Qp == GameMidlet.a_m6.Y) {
            if (super.g_li != x_li) {
                super.g_li = e_li;
                e_li.R = cx.dF;
            }

            boolean var4 = true;

            for (int var5 = 0; var5 < q_int; var5++) {
                m6 var3;
                if ((var3 = (m6)QS.elementAt(var5)).Y == -1) {
                    var4 = false;
                } else if (var3.Y != GameMidlet.a_m6.Y && !var3.g_boolean) {
                    var4 = false;
                }
            }

            if (var4 && vo.v_int % 10 > 7) {
                e_li.R = "";
            }

            if (var4 && e_.w_boolean) {
                R_void();
            }
        } else {
            if (!Q3) {
                super.g_li = QK;
                QK.R = cx.dV;

                for (int var1 = 0; var1 < q_int; var1++) {
                    m6 var2;
                    if ((var2 = (m6)QS.elementAt(var1)).Y == GameMidlet.a_m6.Y) {
                        if (!var2.g_boolean) {
                            if (vo.v_int % 10 > 7) {
                                QK.R = "";
                            }

                            if (e_.w_boolean) {
                                e_.n();
                            }
                        } else {
                            QK.R = cx.B9;
                            if (Qq == 0) {
                                super.g_li = QK;
                            } else {
                                super.g_li = null;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void A(int var1) {
        dj.n().p(var1, this);
        super.A(var1);
    }

    public void y(Graphics var1) {
        if (o_qe != null) {
            o_qe.r(var1);
        }

        if (_l.l_boolean) {
            _l.R(var1, super.X, super.g_li, super.J);
        } else {
            super.y(var1);
        }

        m9.h(var1);
        vo.k(var1);
    }

    public void R(Graphics var1) {
        vo.U(var1);

        for (int var2 = 0; var2 < q_int; var2++) {
            m6 var3;
            if ((var3 = (m6)QS.elementAt(var2)).Y != -1) {
                var3.d(var1, var3.H, var3.G);
                F(var1, var3.H, var3.G - 50 - (!a_boolean && m9.P == -1 ? 10 * _9.j_int : 0), var3);
                var3.B(var1, var3.H, var3.G, false);
            }
        }
    }

    public static void f(Graphics var0) {
        for (int var1 = 0; var1 < QS.size(); var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)).Y != -1 && var2.m_qe != null) {
                var2.m_qe.r(var0);
            }
        }
    }

    public void v(Graphics var1) {
        vo.U(var1);
        var1.setClip(0, 0, vo.N, vo.m_int + vo.y_int);
        if (!a_boolean && !Q3) {
            vo.U(var1);
            if (!_l.l_boolean) {
                var1.setClip(0, 0, vo.N, vo.m_int + vo.y_int);
                var1.setColor(0);
                var1.fillRect(0, 0, vo.N, vo.m_int + vo.y_int);
                var1.translate(-qq.W().u_int, -qq.W().g_int);
                vo.q_m9.Y(var1);
                if (vo.N > 150) {
                    vo.GA.R(var1, _i.t_String, qq.W().u_int + vo.f_int, qq.W().g_int + vo.V - _9.z_byte - _9.z_byte / 2 - 5, 2);
                    vo.GA.R(var1, "P: " + u_byte + " - B: " + Z, qq.W().u_int + vo.f_int, qq.W().g_int + vo.V - _9.z_byte / 2 - 5, 2);
                    vo.p_mr.R(var1, Q + cx.C(), qq.W().u_int + vo.f_int, qq.W().g_int + vo.V - 5 + _9.z_byte / 2, 2);
                    f(var1);
                    return;
                }

                return;
            }
        }

        u(var1);
    }

    private static void u(Graphics var0) {
        vo.GU.y(var0);
        if (!a_boolean) {
            vo.GA.R(var0, "P: " + u_byte + " - B: " + Z, vo.f_int, vo.m_int / 2 - 10 * _9.j_int, 2);
            vo.p_mr.R(var0, Q + cx.C(), vo.f_int, vo.m_int / 2 + 10 * _9.j_int, 2);
        } else {
            if (vo.GB == _d.sI) {
                _d.sI.B(var0);
            }
        }
    }

    public static void F(Graphics var0, int var1, int var2, m6 var3) {
        if (!a_boolean) {
            if (var3.Y == Qp) {
                var0.drawImage(A[1], var1, var2, 3);
                return;
            }

            if (var3.g_boolean) {
                var0.drawImage(A[0], var1, var2, 3);
            }
        }
    }

    private void g() {
        if (a_boolean && !Q3 && !Qh) {
            vo.h(cx.GZ, 0, this);
        } else {
            this.d(0);
        }
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                vo.GL = 0;
                this.E();
                sx var3 = sx.D();

                try {
                    var3.s((byte)15);
                } catch (IOException var2) {
                }

                var3.U();
                sx.D().A(u_byte);
                if (q_int == 2) {
                    this.Q("");
                }

                I();
                vo.e();
        }
    }

    public void K(int var1, int var2) {
        switch (var1) {
            case 0:
                li var10 = new li(cx.GB, 1);
                li var11 = new li(cx.B4, 2);
                int var4 = 0;

                for (int var5 = 0; var5 < q_int; var5++) {
                    if (((m6)QS.elementAt(var5)).Y != -1) {
                        var4++;
                    }
                }

                Vector var12 = new Vector();
                if (Qp == GameMidlet.a_m6.Y && !a_boolean) {
                    var12.addElement(var10);
                    if (var4 > 1) {
                        var12.addElement(var11);
                    }
                }

                if (var4 > 1) {
                    var12.addElement(new li(cx.BX, 3));
                }

                var12.addElement(new li(cx.dD, 4));
                var12.addElement(new li(cx.J4, 5));
                __.G().b(var12, 0);
                return;
            case 1:
                J_void();
                return;
            case 2:
                R_void();
                return;
            case 3:
                G.L();
                return;
            case 4:
                G.U();
                return;
            case 5:
                G.w();
                return;
            case 6:
                return;
            case 50:
                this.L();
                J_void();
                a_boolean = false;
                this.d_int = -1;
                QL = 0;
                return;
            case 100:
                try {
                    d_ var8 = vo.J;
                    if ((var1 = Integer.parseInt(vo.J.v_q5.L())) < 0) {
                        return;
                    } else {
                        vo.p();
                        if (d9.x_boolean && var1 > GameMidlet.a_m6.kQ[3]) {
                            _g.c__g().w();
                            return;
                        }

                        sx.D().o(var1);
                        return;
                    }
                } catch (Exception var6) {
                    return;
                }
            case 101:
                sx var10000 = sx.D();
                d_ var7 = vo.J;
                var10000.A(vo.J.v_q5.L());
                vo.I(cx.Gq);
        }
    }

    private static void j() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < 3; var1++) {
            var0.addElement(new li(cx.h_StringArr[var1], 15, var1));
        }

        __.G().b(var0, 0);
    }

    private static void S() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)).Y != GameMidlet.a_m6.Y && var2.Y != -1) {
                var0.addElement(new li(var2.e_String, 14, var1));
            }
        }

        __.G().b(var0, 0);
    }

    private static void Y() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)).Y != GameMidlet.a_m6.Y && var2.Y != -1) {
                var0.addElement(new li(var2.S, 13, var1));
            }
        }

        if (var0.size() == 1) {
            ((li)var0.elementAt(0)).r();
        }

        __.G().b(var0, 0);
    }

    public final void Z(int var1) {
        m6 var2;
        if ((var2 = j(var1)) != null) {
            s(var2.S + cx.Gb, 30, var2.Y);
            var2.Y = -1;
            var2.Z("");
            var2.G(0);
            var2.g_boolean = false;
        }

        this.p();
        if (a_boolean || Q3) {
            this.O();
        }
    }

    public static void S(int var0) {
        Qp = var0;
        m6 var1;
        if ((var1 = j(var0)) != null) {
            var1.g_boolean = true;
        }
    }

    public void Q(byte var1, byte var2, int var3, int var4, Vector var5) {
        if (A == null) {
            A = new Image[2];

            try {
                A[0] = Image.createImage(cx.s() + "/on/ready.on");
                A[1] = Image.createImage(cx.s() + "/on/owner.on");
            } catch (IOException var7) {
                var7.printStackTrace();
            }
        }

        u_byte = var1;
        Z = var2;
        Q = var4;
        if (QS != null) {
            QS.removeAllElements();
        }

        QS = var5;
        S(var3);

        for (int var6 = 0; var6 < q_int; var6++) {
            m6 var8;
            (var8 = (m6)QS.elementAt(var6)).r_byte = 0;
            var8.B((byte)2);
            var8.H(var8.w_byte);
            if (var8.Y == GameMidlet.a_m6.Y) {
                s_byte = (byte)var6;
                break;
            }
        }

        this.p();
        if (q_int > 2) {
            vo.GU.V();
        }
    }

    public static void a() {
        for (int var0 = 0; var0 < q_int; var0++) {
            ((m6)QS.elementAt(var0)).g_boolean = false;
        }
    }

    public static void H(int var0) {
        Q = var0;
        a();
    }

    public static void v(int var0, boolean var1) {
        m6 var2;
        if ((var2 = j(var0)) != null) {
            var2.g_boolean = var1;
        }
    }

    public final void T(String var1) {
        if (!var1.trim().equals("")) {
            sx.D().Z(var1);
            p(GameMidlet.a_m6.Y, var1);
        }
    }

    public static void p(int var0, String var1) {
        m6 var3 = j(var0);
        m6 var2 = new m6();
        if (var3 != null) {
            var2.H = var3.H;
            var2.G = var3.G;
            var2.Y = var3.Y;
            if (var2.Y != -1) {
                if (a_boolean && _g.P == 0) {
                    var2.H = vo.f_int;
                    if (var2.Y != GameMidlet.a_m6.Y) {
                        var2.G = 30;
                    } else {
                        var2.G = vo.m_int - 40;
                    }
                }

                s(var1, 50, var2.Y);
            }
        }
    }

    public static void G(int var0, int var1) {
        if (var1 != 0) {
            if (!a_boolean) {
                var0 = Q(var0);
                vo.j(var1, l_taArr[I[var0]].e_int, l_taArr[I[var0]].X, -1);
                return;
            }

            m6 var2 = j(var0);
            vo.j(var1, var2.H, var2.G, -1);
        }
    }

    public static boolean W(byte var0, byte var1) {
        return u_byte == var0 && Z == var1;
    }

    public final void C() {
        this.p();
    }

    public static void s(String var0, int var1, int var2) {
        if (var2 == -1) {
            if (o_qe == null) {
                (o_qe = new qe(var1, var0, (byte)0)).L(vo.f_int, vo.V - 20);
            } else {
                o_qe.p(var1, var0);
            }
        } else {
            for (int var3 = 0; var3 < QS.size(); var3++) {
                m8 var4;
                if ((var4 = (m8)QS.elementAt(var3)).Y == var2) {
                    if (var4.m_qe == null) {
                        var4.m_qe = new qe(var1, var0, (byte)0);
                        var4.m_qe.L(var4.H, var4.G - 45);
                    } else {
                        var4.m_qe.p(var1, var0);
                    }
                }
            }
        }
    }

    public void p() {
        int var1 = 0;
        int var2 = 0;

        for (int var3 = 0; var3 < q_int; var3++) {
            m6 var4;
            (var4 = (m6)QS.elementAt(var3)).B((byte)0);
            if (var4.Y != -1) {
                var1++;
                if (var4.Y != GameMidlet.a_m6.Y) {
                    var2 = var3;
                }
            }
        }

        int[] var7 = new int[q_int];
        int var8 = 2;
        if (var1 == 2) {
            var7[s_byte] = 2;
            var7[var2] = 0;
        } else {
            for (int var5 = s_byte; var5 < s_byte + q_int; var5++) {
                var2 = var5;
                if (var5 > q_int - 1) {
                    var2 = var5 - q_int;
                }

                var7[var2] = var8++;
                if (var8 >= q_int) {
                    var8 = 0;
                }
            }
        }

        I = var7;
    }

    public static m6 j(int var0) {
        for (int var1 = 0; var1 < q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)) != null && var2.Y == var0) {
                return var2;
            }
        }

        return null;
    }

    public static int Q(int var0) {
        for (int var1 = 0; var1 < q_int; var1++) {
            if (((m6)QS.elementAt(var1)).Y == var0) {
                return var1;
            }
        }

        return -1;
    }

    public void O() {
        qq.W().f();

        for (int var1 = 0; var1 < q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)QS.elementAt(var1)).Y != -1) {
                var2.k0_byte = 0;
                var2.B((byte)0);
                var2.H(var2.w_byte);
                var2.V = var2.H = l_taArr[I[var1]].e_int;
                var2.h_int = var2.G = l_taArr[I[var1]].X;
                if (I[var1] != 2 && I[var1] != 3) {
                    var2.r_byte = var2.T = 0;
                } else {
                    var2.r_byte = var2.T = 2;
                }
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
