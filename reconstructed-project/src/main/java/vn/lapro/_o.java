package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _o extends _j implements wz {
    public static _o b__o;
    private int S;
    private int a_int;
    private int P6 = -1;
    private li o_li;
    private li PO;
    private li q_li;
    private static short O = 0;
    public static boolean r_boolean = false;
    private Vector PE;
    public byte P = -1;
    private int G = -1;
    public int A = -1;
    private int PM;
    public static boolean u_boolean = false;
    private vc[] f_vcArr;
    private ta P2;
    private ta L;
    private vm Q;
    private Image Pz;
    private int m_int = -1;
    private int I = -1;
    private int[] e_intArr = new int[]{1688583, 14744065};
    public int w_int;
    public int d_int;
    private short[] x_shortArr;
    private int PQ = 0;
    private Vector Pw;
    private Vector Z;
    private int l_int;
    private byte t_byte;
    static boolean W;
    static boolean s_boolean;

    public static _o d() {
        if (b__o == null) {
            b__o = new _o();
        }

        return b__o;
    }

    public final void P() {
        super.P();
        this.N();
    }

    public _o() {
        this.o_li = new li(cx.dX, 0);
        this.PO = new li(cx.J8, 1);
        this.q_li = new li(cx.Gi, 2);
        cs.F("/effect.av");
        this.Pz = cs.r("hand");
        cs.V();
    }

    private void N() {
        if (this.PM == GameMidlet.a_m6.Y) {
            super.g_li = d9.P_d9().d_li;
            super.g_li.R = cx.dZ;
            super.X = this.q_li;
        } else {
            super.X = this.q_li;
            if (vo.O == 0) {
                super.g_li = d9.P_d9().d_li;
            }
        }
    }

    private void t() {
        m9.M(GameMidlet.a_m6);
        GameMidlet.a_m6.H = this.L.e_int;
        GameMidlet.a_m6.G = this.L.X;
        GameMidlet.a_m6.w_byte = 0;
        qq.W().X(this.L.e_int * _9.j_int, this.L.X * _9.j_int);
    }

    public final void h() {
        d9.P_d9().a();
    }

    private void x() {
        super.g_li = new li(cx.dZ, 3);
        super.J = new li(cx.J8, 4);
        super.X = null;
        u_boolean = true;
        this.S = GameMidlet.a_m6.H / 24;
        this.a_int = GameMidlet.a_m6.G / 24;
        m9.e(GameMidlet.a_m6);
    }

    private void o() {
        ez.u();
        this.S = GameMidlet.a_m6.H / 24;
        this.a_int = GameMidlet.a_m6.G / 24;
        m9.e(GameMidlet.a_m6);
    }

    private static void O() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < m9.K.size(); var1++) {
            m8 var2;
            if ((var2 = (m8)m9.K.elementAt(var1)).b_byte == 0 && var2.Y != GameMidlet.a_m6.Y) {
                var0.addElement(new li(var2.S, 16, var1));
            }
        }

        __.G().b(var0, 0);
    }

    private void R_void() {
        this.o();
        if (this.x_shortArr == null) {
            this.x_shortArr = new short[m9.d_shortArr.length];

            for (int var1 = 0; var1 < m9.d_shortArr.length; var1++) {
                this.x_shortArr[var1] = m9.d_shortArr[var1];
            }
        }

        r_boolean = false;
        super.g_li = this.o_li;
        super.J = this.PO;
        super.X = new li(cx.dZ, 5);
        Vector var3 = new Vector();

        for (int var2 = 0; var2 < this.f_vcArr.length; var2++) {
            if (this.f_vcArr[var2].T != -1 || this.f_vcArr[var2].c_int != -1) {
                var3.addElement(new ur(this.f_vcArr[var2].u_String + "(" + vo.x(this.f_vcArr[var2].T, this.f_vcArr[var2].c_int, true) + ")", var2, var2));
            }
        }

        if (var3.size() > 0) {
            __.G().p(var3, vo.f_int, 27 * _9.j_int, 27 * _9.j_int);
        }
    }

    private void r() {
        this.A = -1;
        this.P6 = -1;
        u_boolean = false;
        r_boolean = false;
        this.N();
        super.J = null;
        if (m9.E(GameMidlet.a_m6.Y) == null) {
            this.t();
        }
    }

    private void K() {
        Vector var1 = new Vector();

        for (int var2 = 0; var2 < k9.z_Vector.size(); var2++) {
            v4 var3;
            int var4;
            if ((var3 = (v4)k9.z_Vector.elementAt(var2)).o_byte != 0
                && (this.P != 4 && (var3.o_byte == 1 || var3.o_byte == 2) || this.P == 4)
                && (var4 = var3.E.indexOf(":")) != -1) {
                boolean var5 = false;
                String var6 = var3.E.substring(0, var4);

                for (int var7 = 0; var7 < var1.size(); var7++) {
                    if (((li)var1.elementAt(var7)).R.equals(var6)) {
                        var5 = true;
                    }
                }

                if (!var5 || var1.size() == 0) {
                    var1.addElement(new li(var6, 18, var2));
                }
            }
        }

        __.G().b(var1, 2);
    }

    private void w(String var1) {
        this.r();
        Vector var2 = new Vector();

        for (int var3 = 0; var3 < k9.z_Vector.size(); var3++) {
            v4 var4;
            int var5 = (var4 = (v4)k9.z_Vector.elementAt(var3)).E.indexOf(var1);
            if (var4.o_byte != 0 && var5 != -1 && (this.P != 4 && (var4.o_byte == 1 || var4.o_byte == 2) || this.P == 4)) {
                String var7 = var4.E.substring(var4.E.indexOf(":") + 1);
                String var6 = vo.x(var4.l_int, var4.Y, true);
                var2.addElement(new u4("", new up(this, var3, var1), var4, var6, var7));
            }
        }

        if (var2.size() > 0) {
            __.G().p(var2, vo.f_int, 90, 90);
            __.S = new d(this);
        }
    }

    private boolean L(v4 var1) {
        if (var1.o_byte != 2 && var1.o_byte != 4) {
            if (m9.A[this.a_int * m9.h_short + this.S] != 80) {
                vo.I(cx.GH);
                return true;
            }

            for (int var5 = 0; var5 < var1.f_Vector.size(); var5++) {
                ta var7 = (ta)var1.f_Vector.elementAt(var5);
                if (m9.A[(this.a_int + var7.X) * m9.h_short + this.S + var7.e_int] != 80) {
                    vo.I(cx.GH);
                    return true;
                }
            }
        } else {
            String var2 = "";
            int var3 = 0;

            while (true) {
                if (var3 < this.PE.size()) {
                    m5 var4 = (m5)this.PE.elementAt(var3);
                    if (var3 == this.A || var4.f_short != var1.S || this.S != var4.H / 24 || this.a_int != var4.G / 24) {
                        var3++;
                        continue;
                    }

                    var2 = cx.B0;
                }

                if (!var2.equals("")) {
                    vo.I(var2);
                    return true;
                }

                if (var1.o_byte != 2 && var1.o_byte != 4) {
                    break;
                }

                var3 = (this.a_int - 1) * m9.h_short + this.S;
                if (m9.d_shortArr[var3] < O || m9.d_shortArr[this.a_int * m9.h_short + this.S] >= O) {
                    vo.I(cx.J5);
                    return true;
                }
                break;
            }
        }

        return false;
    }

    public final void r(m5 var1) {
        if (m_boolean(var1)) {
            var1.G++;
        }

        this.PE.addElement(var1);
        m9.i_Vector.addElement(var1);
        this.k(var1);
        m9.c(m9.i_Vector);
    }

    public final void l() {
        super.l();
        if (!u_boolean) {
            vo.q_m9.U();
            GameMidlet.a_m6.g();
        } else {
            int var1 = 0;
            if (vo.g(2)) {
                if (!o(this.S, this.a_int - 1)) {
                    this.a_int--;
                }

                if (this.a_int < 0) {
                    this.a_int = 0;
                }

                var1 = 1;
            } else if (vo.g(4)) {
                if (!o(this.S - 1, this.a_int)) {
                    this.S--;
                }

                if (this.S < 0) {
                    this.S = 0;
                }

                var1 = 1;
                GameMidlet.a_m6.r_byte = 2;
            } else if (vo.g(6)) {
                if (!o(this.S + 1, this.a_int)) {
                    this.S++;
                }

                if (this.S >= m9.h_short) {
                    this.S = m9.h_short - 1;
                }

                var1 = 1;
                GameMidlet.a_m6.r_byte = 0;
            } else if (vo.g(8)) {
                if (!o(this.S, this.a_int + 1)) {
                    this.a_int++;
                }

                if (this.a_int >= m9.Q) {
                    this.a_int = m9.Q - 1;
                }

                var1 = 1;
            }

            if (vo.G8) {
                var1 = (qq.W().u_int + vo.u_int) / (m9.z_int * _9.j_int);
                int var2 = (qq.W().g_int + vo.D) / (m9.z_int * _9.j_int);
                if (var1 == this.S && var2 == this.a_int && super.g_li != null) {
                    super.g_li.r();
                }

                this.S = var1;
                this.a_int = var2;
                var1 = 1;
                vo.G8 = false;
            }

            if (var1 != 0) {
                GameMidlet.a_m6.H = this.S * 24 + 12;
                GameMidlet.a_m6.G = this.a_int * 24 + 12;
                if (this.A != -1 && this.PE.size() > 0) {
                    m5 var4;
                    (var4 = (m5)this.PE.elementAt(this.A)).H = this.S * 24;
                    var4.G = this.a_int * 24;
                    m9.c(m9.i_Vector);
                }
            }
        }
    }

    private static boolean o(int var0, int var1) {
        return m9.d_shortArr[var1 * m9.h_short + var0] == m9.C.b_int - 2 || m9.d_shortArr[var1 * m9.h_short + var0] == -1;
    }

    public final void i() {
        d9.P_d9().i();
        if (!u_boolean && !r_boolean && super.J == null && d9.P_d9().J != null) {
            super.J = m9.b_li;
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
        vo.M(var1);
    }

    public final void v(Graphics var1) {
        vo.q_m9.U(var1);
        if (u_boolean && vo.j__m == null) {
            Graphics var2 = var1;
            _o var3 = this;
            if (!r_boolean && this.A == -1) {
                if (this.P6 != -1) {
                    for (int var8 = 0; var8 < m9.A.length; var8++) {
                        if (var3.G == 0
                                && m9.d_shortArr[var8] >= O
                                && m9.d_shortArr[var8] < var3.f_vcArr.length
                                && (var3.f_vcArr[m9.d_shortArr[var8]].c_int != -1 || var3.f_vcArr[m9.d_shortArr[var8]].T != -1)
                            || var3.G == 1 && m9.d_shortArr[var8] < O) {
                            var3.A(var2, 2 + var8 % m9.h_short * 24, 2 + var8 / m9.h_short * 24, 0, 20);
                        }
                    }

                    m9.C.H(var3.P6, var3.S * 24 * _9.j_int, var3.a_int * 24 * _9.j_int, 0, 0, var2);
                }
            } else if (this.P6 != -1) {
                v4 var4;
                if ((var4 = (v4)k9.z_Vector.elementAt(this.P6)).o_byte != 2 && var4.o_byte != 4) {
                    for (int var7 = 0; var7 < m9.A.length; var7++) {
                        if (m9.A[var7] == 80 && (var7 % m9.h_short != var3.S || var7 / m9.h_short != var3.a_int)) {
                            var3.A(var2, 2 + var7 % m9.h_short * 24, 2 + var7 / m9.h_short * 24, 0, 20);
                        }
                    }
                } else {
                    for (int var6 = 0; var6 < m9.d_shortArr.length; var6++) {
                        if (var6 > 0 && m9.d_shortArr[var6] < O && m9.d_shortArr[var6 - m9.h_short] >= O) {
                            var3.A(var2, 2 + var6 % m9.h_short * 24, 2 + var6 / m9.h_short * 24, 0, 20);
                        }
                    }
                }
            }

            var3.A(var2, var3.S * 24, var3.a_int * 24, 1, 24);
        }

        vo.q_m9.m(var1);
        if (u_boolean) {
            if (r_boolean && this.P6 != -1) {
                v4 var5 = (v4)k9.z_Vector.elementAt(this.P6);
                k9.J(var1, var5.h_short, (this.S * 24 + var5.A) * _9.j_int, (this.a_int * 24 + var5.c_short) * _9.j_int, 0);
            }

            if (vo.j__m == null) {
                var1.drawImage(this.Pz, (this.S * 24 + 12) * _9.j_int, (this.a_int * 24 + this.PQ) * _9.j_int, 33);
            }

            if (this.G != -1) {
                vo.GA
                    .R(
                        var1,
                        this.f_vcArr[this.P6].u_String + "(" + vo.x(this.f_vcArr[this.P6].T, this.f_vcArr[this.P6].c_int, true) + ")",
                        (this.S * 24 + 12) * _9.j_int,
                        (this.a_int * 24 - 40) * _9.j_int,
                        2
                    );
            }

            this.PQ++;
            if (this.PQ > 5) {
                this.PQ = 0;
            }
        }

        vo.U(var1);
        m9.h(var1);
    }

    private void A(Graphics var1, int var2, int var3, int var4, int var5) {
        var1.setColor(this.e_intArr[var4]);
        var1.drawRect(var2 * _9.j_int, var3 * _9.j_int, (var5 - 1) * _9.j_int, (var5 - 1) * _9.j_int);
    }

    public final void g(byte var1, int var2, short[] var3, byte var4, Vector var5, Vector var6) {
        this.P = var1;
        this.PM = var2;
        this.PE = var5;
        m9.h_short = (short)var4;
        m9.Q = (short)(var3.length / var4);
        m9.d_shortArr = var3;
        if (this.P == 4) {
            vo.q_m9.X(111);
        } else {
            vo.q_m9.X(68 + this.P);
        }

        m9.f_int = -1;
        int var7 = -1;
        int var9 = 0;

        for (int var13 = 0; var13 < var4; var13++) {
            for (int var19 = 0; var19 < m9.Q; var19++) {
                if (m9.d_shortArr[var19 * var4 + var13] < O) {
                    m9.A[var19 * var4 + var13] = 80;
                } else {
                    m9.A[var19 * var4 + var13] = 88;
                }
            }

            if (m9.d_shortArr[(m9.Q - 1) * var4 + var13] == this.Q.Z.getHeight() / (24 * _9.j_int) - 1) {
                m9.d_shortArr[(m9.Q - 1) * var4 + var13] = m9.d_shortArr[(m9.Q - 2) * var4 + var13];
                m9.A[(m9.Q - 1) * var4 + var13] = 21;
                var9++;
                if (var7 == -1) {
                    var7 = var13 * 24;
                }
            }
        }

        this.L = new ta(var7 + var9 * 24 / 2, m9.Q * 24 - 30);
        GameMidlet.a_m6.H = this.L.e_int;
        GameMidlet.a_m6.G = this.L.X;
        mi var14;
        if ((var14 = m9.k(GameMidlet.a_m6.Y)) != null) {
            var14.f(GameMidlet.a_m6.H, GameMidlet.a_m6.G);
            var14.P();
        }

        qq.W().v(70 + this.P);
        m9.C = new t(this.Q.Z, 24 * _9.j_int, 24 * _9.j_int);

        for (int var20 = 0; var20 < var6.size(); var20++) {
            m6 var10;
            m6 var10000 = var10 = (m6)var6.elementAt(var20);
            var10000.V = var10000.H;
            var10.h_int = var10.G;
            if (var10.Y != GameMidlet.a_m6.Y) {
                m9.M(var10);
            }
        }

        int var21 = 0;
        int var8 = 0;

        for (int var11 = 0; var11 < this.PE.size(); var11++) {
            m5 var15;
            if ((var15 = (m5)this.PE.elementAt(var11)).H == 0 && var15.G == 0) {
                boolean var17 = false;

                for (int var22 = 0; var22 < m9.d_shortArr.length; var22++) {
                    if (m9.A[var22] == 80) {
                        var15.H = var22 % m9.h_short * 24;
                        var15.G = var22 / m9.h_short * 24;
                        var21 = var15.H;
                        var8 = var15.G;
                        var17 = true;
                        this.k(var15);
                        sj.V().N(var15.f_short, 0, 0, var15.H / 24, var15.G / 24, var15.t_byte);
                        break;
                    }
                }

                if (!var17) {
                    var15.H = var21;
                    var15.G = var8;
                    sj.V().N(var15.f_short, 0, 0, var15.H / 24, var15.G / 24, var15.t_byte);
                }
            }

            if (m_boolean(var15)) {
                var15.G++;
            }
        }

        d9.P_d9();
        d9.s();
        Vector var12 = this.PE;
        _o var16 = this;

        for (int var18 = 0; var18 < var12.size(); var18++) {
            m5 var23 = (m5)var12.elementAt(var18);
            m9.i_Vector.addElement(var23);
            var16.k(var23);
        }

        m9.c(m9.i_Vector);
        this.P();
        vo.p();
    }

    private static boolean m_boolean(m5 var0) {
        if (k9.p(var0.f_short).o_byte != 2 && k9.p(var0.f_short).o_byte != 4) {
            int var1 = (var0.G / 24 - 1) * m9.h_short + var0.H / 24;
            if (m9.d_shortArr[var1] >= O && m9.d_shortArr[var0.G / 24 * m9.h_short + var0.H / 24] < O) {
                return true;
            }
        }

        return false;
    }

    private vm q() {
        DataInputStream var1;
        if ((var1 = k9.E("avatarTileMap")) == null) {
            return null;
        } else {
            this.Q = new vm();

            try {
                this.Q.h_short = var1.readShort();
                O = var1.readShort();
                byte[] var2 = new byte[var1.available()];
                var1.read(var2);
                vm var3;
                (var3 = this.Q).Z = tn.N(var2);
                var1.close();
            } catch (Exception var4) {
                var4.printStackTrace();
            }

            return this.Q;
        }
    }

    public final void W(byte[] var1, int var2) {
        O = (short)var2;
        vm var3;
        (var3 = this.Q).Z = tn.N(var1);
        ByteArrayOutputStream var6 = new ByteArrayOutputStream();
        DataOutputStream var4 = new DataOutputStream(var6);

        try {
            var4.writeShort(this.Q.h_short);
            var4.writeShort(var2);
            var4.write(var1);
            tn.v("avatarTileMap", var6.toByteArray());
            var4.close();
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        if (d9.a_int != -1) {
            sj.V().y(d9.a_int);
            d9.a_int = -1;
        } else {
            vo.p();
        }
    }

    static boolean K_boolean() {
        return m9.r_int == 70 || m9.r_int == 69 || m9.r_int == 68 || m9.r_int == 110;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                if (this.P6 == -1) {
                    return;
                } else {
                    var2 = this.a_int * m9.h_short + this.S;
                    if (this.f_vcArr[m9.d_shortArr[var2]].c_int == -1 && this.f_vcArr[m9.d_shortArr[var2]].T == -1) {
                        vo.I(cx.GH);
                        return;
                    } else if (this.P6 < O && m9.d_shortArr[var2] >= O || this.P6 >= O && m9.d_shortArr[var2] < O) {
                        vo.I(cx.GH);
                        return;
                    } else {
                        this.m_int = this.S;
                        this.I = this.a_int;
                        m9.d_shortArr[this.a_int * m9.h_short + this.S] = (short)this.P6;
                        return;
                    }
                }
            case 1:
                this.P6 = -1;
                this.G = -1;
                this.m_int = -1;
                this.I = -1;
                boolean var8 = false;

                for (int var11 = 0; var11 < this.x_shortArr.length; var11++) {
                    if (this.x_shortArr[var11] != m9.d_shortArr[var11]) {
                        var8 = true;
                        break;
                    }
                }

                if (var8) {
                    sj.V().e(m9.d_shortArr, 0);
                    vo.e();
                }

                this.t();
                u_boolean = false;
                this.N();
                super.J = null;
                return;
            case 2:
                Vector var10 = new Vector();
                if (this.PM == GameMidlet.a_m6.Y) {
                    var10.addElement(new li(cx.D, 1));
                    var10.addElement(new li(cx.Jh, 2));
                    var10.addElement(new li("Auto hôn: " + qu.v(W), 20));
                    var10.addElement(new li("Auto đánh: " + qu.v(s_boolean), 21));
                    int var7 = 0;

                    for (int var14 = 0; var14 < m9.K.size(); var14++) {
                        if (((mb)m9.K.elementAt(var14)).b_byte == 0) {
                            var7++;
                        }
                    }

                    if (var7 > 1) {
                        var10.addElement(new li(cx.B4, 3));
                    }

                    var10.addElement(new li(cx.JX, 4));
                }

                var10.addElement(new li(cx.JR, 5));
                __.G().b(var10, 0);
                return;
            case 3:
                Vector var3;
                (var3 = new Vector()).addElement(new li(cx.dc_String, 11));
                var3.addElement(new li(cx.r_String, 12));
                var3.addElement(new li(cx.d7_String, 13));
                __.G().b(var3, 2);
                __ var6 = __.G();
                var2 = this.S * 24 * _9.j_int - qq.W().u_int - __.G().P / 2 + 12;
                int var13 = this.a_int * 24 * _9.j_int - qq.W().g_int - __.G().T - 12;
                var6.d_int = var2;
                var6.u_int = var13;
                if (var6.d_int < 0) {
                    var6.d_int = 0;
                }

                if (var6.u_int < 0) {
                    var6.u_int = 0;
                }

                return;
            case 4:
                this.r();
                return;
            case 5:
                this.R_void();
                return;
            case 8:
                _a.S();
                vo.E = null;
                return;
            case 50:
                sj.V().e(m9.d_shortArr, 1);
                vo.e();
                return;
            case 51:
                m9.d_shortArr = this.x_shortArr;
                this.x_shortArr = null;
                s1.x();
                return;
            case 53:
                sa.r().g(0);
                vo.e();
                return;
            case 100:
                sj var15 = sj.V();
                d_ var5 = vo.J;
                var15.L(vo.J.v_q5.L(), 0, 0);
                vo.p();
                return;
            case 101:
                sa var10000 = sa.r();
                d_ var4 = vo.J;
                var10000.C(vo.J.v_q5.L());
        }
    }

    public final void z(short var1, String var2) {
        vo.p();
        if (var1 == 0) {
            Vector var3;
            (var3 = new Vector()).addElement(new li(cx.B7, 50));
            var3.addElement(new li(cx.dk_String, 51));
            vo.b(var2, var3);
        } else {
            vo.I(var2);
            if (var1 == 2) {
                m9.d_shortArr = this.x_shortArr;
            }

            this.x_shortArr = null;
            s1.x();
            GameMidlet.a_m6.H = this.L.e_int;
            GameMidlet.a_m6.G = this.L.X;
            super.g_li = d9.P_d9().d_li;
            qq.W().v(70 + this.P);
        }
    }

    public final void W(vc[] var1) {
        this.f_vcArr = var1;
        this.R_void();
        vo.p();
    }

    private void m(m5 var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < this.PE.size(); var3++) {
            m5 var4;
            if ((var4 = (m5)this.PE.elementAt(var3)).H / 24 == var1.H / 24 && var4.G / 24 == var1.G / 24) {
                var2++;
            }
        }

        if (var2 == 1) {
            v4 var6 = k9.p(var1.f_short);

            for (int var7 = 0; var7 < var6.f_Vector.size(); var7++) {
                ta var5 = (ta)var6.f_Vector.elementAt(var7);
                m9.A[(var1.G / 24 + var5.X) * m9.h_short + var1.H / 24 + var5.e_int] = 80;
            }
        }
    }

    public final void C(m5 var1) {
        var1 = var1;
        _o var2 = this;
        int var3 = 0;

        while (true) {
            if (var3 >= var2.PE.size()) {
                var1 = null;
                break;
            }

            m5 var4;
            if ((var4 = (m5)var2.PE.elementAt(var3)).H / 24 == var1.H && var4.G / 24 == var1.G && var4.f_short == var1.f_short) {
                var1 = var4;
                break;
            }

            var3++;
        }

        m9.i_Vector.removeElement(var1);
        this.PE.removeElement(var1);
        this.m(var1);
        s1.x();
        vo.p();
    }

    public final void k(m5 var1) {
        v4 var2 = k9.p(var1.f_short);
        byte var3 = 88;
        if (var2.S == 68) {
            var3 = 112;
        } else if (var2.S == 69) {
            var3 = 111;
        } else if (var2.b_short == 1) {
            var3 = 79;
        } else if (var2.b_short == 2) {
            var3 = 67;
        }

        for (int var4 = 0; var4 < var2.f_Vector.size(); var4++) {
            ta var5 = (ta)var2.f_Vector.elementAt(var4);
            m9.A[(var1.G / 24 + var5.X) * m9.h_short + var1.H / 24 + var5.e_int] = (short)var3;
        }
    }

    public final void C(int var1, int var2, short var3, Vector var4) {
        if (var1 != 0) {
            for (int var6 = 0; var6 < var4.size(); var6++) {
                m6 var8;
                m6 var9 = _c.V((var8 = (m6)var4.elementAt(var6)).Y);
                if (var8 != null && var9 != null) {
                    var9.kn_byte = var8.kn_byte;
                }
            }

            vo.p();
            this.Q();
        } else {
            boolean var5;
            label53: {
                GameMidlet.a_m6.kn_byte = (byte)var2;
                d9.P_d9().P();
                if (this.Q == null) {
                    this.q();
                    if (this.Q == null || var3 != this.Q.h_short) {
                        if (this.Q == null) {
                            this.Q = new vm();
                            this.Q.h_short = var3;
                        }

                        sj var7;
                        (var7 = sj.V()).W((byte)-73);
                        var7.U();
                        var5 = false;
                        break label53;
                    }
                }

                var5 = true;
            }

            if (var5) {
                if (d9.a_int != -1) {
                    sj.V().y(d9.a_int);
                    d9.a_int = -1;
                } else {
                    vo.GL = 1;
                    vo.p();
                }
            } else {
                vo.GL = 1;
            }
        }
    }

    public final void A(int var1) {
        dj.n().p(var1, this);
        super.A(var1);
    }

    public final void T(String var1) {
        if (!var1.trim().equals("")) {
            sr.S().d(var1);
        }
    }

    public final void Q() {
        if (_c.x_Vector == null) {
            vo.e();
            sx.D().H();
            _c.G = 2;
        } else if (_c.L) {
            _c.L = false;
            vo.e();
            sj.V().w(1);
        } else {
            Vector var1 = new Vector();

            for (int var2 = 0; var2 < _c.x_Vector.size(); var2++) {
                m6 var3;
                if ((var3 = (m6)_c.x_Vector.elementAt(var2)).kn_byte == this.P) {
                    var1.addElement(var3);
                }
            }

            if (var1.size() == 0) {
                if (vo.GB == _c.R__c()) {
                    _c.R__c().I.P();
                }

                vo.I(cx.JI);
            } else {
                _c.R__c().P();
                _c.w_Vector = var1;
                _c.R__c().y();
                _c.R__c().s();
            }
        }
    }

    public final void j(int var1, int var2) {
        int var4 = -1;
        int var5 = 0;

        for (boolean var3 = false; var5 < this.PE.size(); var5++) {
            m5 var6;
            if ((var6 = (m5)this.PE.elementAt(var5)).H / 24 == this.S && var6.G / 24 == this.a_int) {
                var4 = var5;
                break;
            }
        }

        m5 var18 = null;
        if (var4 != -1) {
            var18 = (m5)this.PE.elementAt(var4);
        }

        switch (var1) {
            case 1:
                sa var20;
                (var20 = sa.r()).W((byte)-87);
                var20.U();
                return;
            case 2:
                Vector var13;
                (var13 = new Vector()).addElement(new li(cx.BS, 6));
                var13.addElement(new li(cx.G5, 7));
                if (this.PE.size() > 0) {
                    var13.addElement(new li(cx.dr_String, 8));
                }

                __.G().b(var13, 2);
                return;
            case 3:
                O();
                return;
            case 4:
                vo.J.x(cx.Br + ":", 100, 2);
                return;
            case 5:
                d9.P_d9().a();
                return;
            case 6:
                this.K();
                return;
            case 7:
                u_boolean = true;
                if (this.f_vcArr == null) {
                    if (this.f_vcArr == null) {
                        ez.u();
                        sj var12;
                        (var12 = sj.V()).W((byte)-43);
                        var12.U();
                        vo.e();
                    }

                    return;
                }

                this.R_void();
                return;
            case 8:
                this.x();
                return;
            case 11:
                if (var4 == -1) {
                    vo.I(cx.Bo);
                    return;
                }

                this.A = var4;

                for (int var11 = 0; var11 < k9.z_Vector.size(); var11++) {
                    if (((v4)k9.z_Vector.elementAt(var11)).S == var18.f_short) {
                        this.P6 = var11;
                        break;
                    }
                }

                super.X = null;
                super.J = null;
                this.m(var18);
                this.P2 = new ta(this.S, this.a_int, var18.f_short);
                super.g_li = new li(cx.Jr, new tl(this, var18));
                return;
            case 12:
                if (var4 == -1) {
                    vo.I(cx.Bo);
                    return;
                }

                if (var18.t_byte == 0) {
                    var18.t_byte = 2;
                } else {
                    var18.t_byte = 0;
                }

                sj.V().N(var18.f_short, this.S, this.a_int, this.S, this.a_int, var18.t_byte);
                return;
            case 13:
                if (var4 != -1 && var18.f_short != 69) {
                    vo.U(cx.e_String, new em(var18));
                    return;
                }

                vo.I(cx.Bo);
                return;
            case 14:
                _z.C().h();
                vo.F(cx.Bb, 53);
                return;
            case 15:
                q5[] var10 = new q5[3];

                for (int var14 = 0; var14 < 3; var14++) {
                    var10[var14] = new q5();
                    var10[var14].c(2);
                }

                var10[0].F(true);
                li var15 = new li(cx.J8, new c5(var10));
                _z.C().h();
                _a.S().t(var10, cx.dn_String, cx.f_StringArr2, var15);
                vo.E = _a.S();
                _a.S().X = new li(cx.dp_String, 8);
                return;
            case 16:
                if (var2 < m9.K.size()) {
                    m8 var9 = (m8)m9.K.elementAt(var2);
                    sj.V().A(var9.Y);
                    return;
                }
            case 9:
            case 10:
            case 19:
            default:
                return;
            case 17:
                for (int var8 = 0; var8 < this.f_vcArr.length; var8++) {
                    if (var8 == var2) {
                        if (this.m_int != -1) {
                            this.S = this.m_int;
                            this.a_int = this.I;
                            GameMidlet.a_m6.H = this.m_int * 24;
                            GameMidlet.a_m6.G = this.I * 24;
                            qq.W().X(GameMidlet.a_m6.H * _9.j_int, GameMidlet.a_m6.G * _9.j_int);
                        }

                        this.P6 = var8;
                        if (this.P6 < O) {
                            this.G = 1;
                        } else {
                            this.G = 0;
                        }
                    }
                }

                return;
            case 18:
                for (int var7 = 0; var7 < k9.z_Vector.size(); var7++) {
                    v4 var16;
                    if (var7 == var2
                        && (var16 = (v4)k9.z_Vector.elementAt(var7)).o_byte != 0
                        && (this.P != 4 && (var16.o_byte == 1 || var16.o_byte == 2) || this.P == 4)
                        && (var5 = var16.E.indexOf(":")) != -1) {
                        String var17 = var16.E.substring(0, var5);
                        this.w(var17);
                    }
                }

                return;
            case 20:
                s_boolean = false;
                W = !W;
                return;
            case 21:
                W = false;
                s_boolean = !s_boolean;
        }
    }

    public final void J_void() {
        this.Pw = null;
        this.Z = null;
        sr.S().B(21, 0);
        m9.f_int = -1;
    }

    public final void R(Vector var1, Vector var2, int var3, byte var4) {
        this.Z = var1;
        this.Pw = var2;
        this.l_int = var3;
        this.t_byte = var4;
        Vector var8 = d9.P_d9().g(var1, GameMidlet.a_m6.Y, 3);
        Vector var6 = d9.P_d9().g(var2, GameMidlet.a_m6.Y, 2);
        if (vo.GB != _k.c__k) {
            d9.K(GameMidlet.a_m6);
            _z.C().a7 = false;
            _z.C().Q(new String[]{cx.BA, cx.D}, new Vector[]{var8, var6}, null);
            li var5 = d9.P_d9().y(var1, 1, 1, false);
            li var7 = new li(cx.Gi, new tk());
            _z.C().U(var5, 0);
            _z.C().U(var7, 1);
            if (vo.GB != _z.C()) {
                _z.C().P();
            }
        }
    }

    public static void p() {
        vo.J.x(cx.Br, 101, 2);
    }

    public final void f(boolean var1, String var2) {
        if (!var1) {
            vo.I(var2);
        } else {
            int var7 = _z.aw; // bytecode reuses the boolean parameter slot as an int
            int var6 = _z.x_int;
            if (var7 == 0) {
                e var4 = (e)this.Z.elementAt(var6);
                this.Pw.addElement(var4);
                this.Z.removeElement(var4);
            } else {
                e var5 = (e)this.Pw.elementAt(var6);
                this.Z.addElement(var5);
                this.Pw.removeElement(var5);
            }

            this.b();
            vo.p();
        }
    }

    public final void b() {
        int var1 = _z.aw;
        int var2 = _z.x_int;
        _z.C().h();
        this.R(this.Z, this.Pw, this.l_int, this.t_byte);
        _z.aw = var1;
        _z.C().a();
        if (var2 >= _z.C().l_VectorArr[var1].size()) {
            var2 = 0;
        }

        _z.x_int = var2;
        _z.C().R_void();
        vo.G0.G(_z.x_int);
    }

    public final void x(byte var1, String var2, String[] var3, short[] var4, short[] var5, String[] var6, String[] var7, int[] var8, short[] var9) {
        d9.P_d9();
        d9.K(GameMidlet.a_m6);
        Vector var10 = new Vector();

        for (int var11 = 0; var11 < var3.length; var11++) {
            var10.addElement(
                new ub(
                    cx.dZ, new cj(var1, var5[var11], var7[var11]), var11, var3[var11], var4[var11], var6[var11], var8 == null ? -1 : var8[var11], var9[var11]
                )
            );
        }

        if (var10.size() > 0) {
            _z.C().P();
            _z.aN = true;
            _z.C().Q(new String[]{var2}, new Vector[]{var10}, null);
        }
    }

    static void x(_o var0) {
        var0.o();
    }

    static int Q(_o var0) {
        return var0.m_int;
    }

    static void e(_o var0, int var1) {
        var0.S = var1;
    }

    static int O(_o var0) {
        return var0.I;
    }

    static void f(_o var0, int var1) {
        var0.a_int = var1;
    }

    static void L(_o var0, int var1) {
        var0.P6 = var1;
    }

    static int U(_o var0) {
        return var0.S;
    }

    static void q(_o var0, int var1) {
        var0.m_int = var1;
    }

    static int p(_o var0) {
        return var0.a_int;
    }

    static void O(_o var0, int var1) {
        var0.I = var1;
    }

    static void S(_o var0, int var1, String var2) {
        v4 var3 = (v4)k9.z_Vector.elementAt(var1);
        if (!var0.L(var3)) {
            vo.B(var3.l_int, var3.Y, new uz(var0, var3, var2), new t7(var0, var3, var2), new u3(var0));
        }
    }

    static void S(_o var0) {
        var0.K();
    }

    static boolean i(_o var0, v4 var1) {
        return var0.L(var1);
    }

    static ta u(_o var0) {
        return var0.P2;
    }

    static boolean h(m5 var0) {
        return m_boolean(var0);
    }

    static void R(_o var0) {
        var0.x();
    }

    static void Q(_o var0, String var1) {
        var0.w(var1);
    }

    static void C(_o var0) {
        var0.r();
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
