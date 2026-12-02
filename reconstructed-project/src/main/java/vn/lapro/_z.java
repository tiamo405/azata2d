package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _z extends _j {
    public static _z ah;
    private static String[] m_StringArr;
    private static int b_int;
    public static int aH;
    public static int q_int;
    public static int L;
    public static int aJ;
    private static int aX = 5;
    private static int ax;
    public static int aY = 5;
    private static int c_int;
    private static int f_int;
    public static int aw;
    private int O;
    public Vector[] l_VectorArr;
    private Vector aM;
    private li[] P;
    private boolean[] aP;
    private String[] aB;
    public static String Q;
    public static int x_int = 0;
    public static boolean A = false;
    private static int s_int = 0;
    public static int a0 = 0;
    private static Vector t_Vector = new Vector();
    private static _j o__j;
    private static boolean aV;
    private int d_int;
    private int u_int = 0;
    public boolean a7 = false;
    public static boolean aI = false;
    public static boolean aN = false;
    private static boolean I = false;
    private static int W = 0;
    private static int a_int;
    private static String S = "";
    private int aF;
    private int G;
    private boolean w_boolean = false;
    private int r_int = 0;
    private int Z = 80 * _9.j_int;
    public static int e_int = 5;

    public static _z C() {
        if (ah == null) {
            ah = new _z();
        }

        return ah;
    }

    public final void P() {
        if (!(vo.GB instanceof _b)) {
            o__j = vo.GB;
        }

        this.d_int = vo.m_int + 50;
        this.u_int = vo.I();
        aI = true;
        W = 86;
        if (vo.O != 0) {
            W = 86 + 40 * vo.O;
        }

        aN = false;
        if (m_StringArr != null && this.O > 0) {
            w1.W().e(m_StringArr[aw], q_int, L, this.O);
            w1.W().F(m_StringArr[aw], aw);
        }

        super.P();
    }

    public final void c_void() {
        this.d_int = vo.m_int + 50;
        this.u_int = vo.I();
        aI = true;
        W = 86;
        if (vo.O != 0) {
            W = 86 + 40 * vo.O;
        }

        if (m_StringArr != null && this.O > 0) {
            w1.W().e(m_StringArr[aw], q_int, L, this.O);
            w1.W().F(m_StringArr[aw], aw);
        }

        super.P();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.h();
                return;
            case 1:
                if (x_int < this.l_VectorArr[aw].size()) {
                    ((li)this.l_VectorArr[aw].elementAt(x_int)).s_hm.l();
                    this.R_void();
                }

                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 14:
            default:
                return;
            case 7:
                _6.w().w(var2, 0);
                return;
            case 8:
                if (var2 < t1.s_Vector.size()) {
                    ul var7 = (ul)t1.s_Vector.elementAt(var2);
                    _6.w().E(var7);
                    return;
                }
                break;
            case 9:
                if (var2 < t1.o_Vector.size()) {
                    e6 var6 = (e6)t1.o_Vector.elementAt(var2);
                    _6.w().w(var6.J, 4);
                    return;
                }
                break;
            case 10:
                if (var2 < _6._z_Vector.size()) {
                    y var5 = (y)_6._z_Vector.elementAt(var2);
                    _6.w().b(var5.B, var5.C);
                    return;
                }
                break;
            case 11:
                if (var2 < _6._f_Vector.size()) {
                    e6 var4 = _6.i(((y)_6._f_Vector.elementAt(var2)).B);
                    _6.w().b(var4.J, var4.w_String);
                    return;
                }
                break;
            case 12:
            case 13:
                return;
            case 15:
                byte[] var3 = new byte[]{0, 102};
                if (var2 != 0 || m9.O == -1) {
                    super.J.r();
                    d9.c(var3[var2]);
                }

                C().h();
        }
    }

    public final void j(int var1, int var2) {
        if (o__j != null) {
            o__j.j(var1, var2);
        }
    }

    public final void h() {
        if (A) {
            A = false;
        } else {
            vo.G0.k_boolean = false;
            this.a7 = false;
            if (o__j != null) {
                o__j.P();
            } else {
                d9.P_d9().P();
            }

            if (vo.Gh) {
                if (m9.r_int == 25 && d4.P != 0) {
                    vo.Gx = new d4();
                    if (d4.P == 2) {
                        d4.P = 3;
                    }

                    d4 var1 = vo.Gx;
                    vo.Gx.U(d9.q_d9);
                    GameMidlet.a_m6.r_byte = 2;
                    return;
                }

                if (m9.r_int == 57) {
                    (vo.Gx = new d4()).W(d9.q_d9);
                }
            }
        }
    }

    public _z() {
        c_int = _9.z_byte;
        aJ = 30 * _9.j_int;
        if (vo.N < 150) {
            aJ = 24;
        }

        if (vo.O == 1) {
            aJ = 35;
        }

        A();
        super.J = new li(cx.dp_String, 0);
        super.g_li = new li(cx.dZ, 1);
        a_int = 25 * (2 - _9.j_int) + 40 * (vo.O + 1) + 10 * (_9.j_int - 1);
    }

    public static void A() {
        q_int = aJ * e_int + 11 + _9.M + 2;
        L = aJ * 6 + 20 + _9.M;
        b_int = vo.f_int - aJ * e_int / 2;
        aH = (vo.m_int - _j.v_int) / 2 - L / 2;
    }

    public static int X() {
        return s_int;
    }

    public static void E() {
        A = true;
        D();
    }

    public static boolean Q() {
        return A;
    }

    public static void k(String var0) {
        if (var0 != null) {
            t_Vector.addElement(new mh(var0, vo.S.Q(var0)));
        }
    }

    public final void Q(String[] var1, Vector[] var2, Vector var3) {
        if (vo.n_vo.getWidth() < 200) {
            e_int = 5;
        } else if (vo.n_vo.getWidth() < 240) {
            e_int = 6;
        } else if (vo.n_vo.getWidth() < 300) {
            e_int = 7;
        } else if (vo.n_vo.getWidth() < 400) {
            e_int = 8;
        } else if (vo.n_vo.getWidth() > 400) {
            e_int = 10;
        }

        A();
        aw = 0;
        this.l_VectorArr = var2;
        this.P = new li[var2.length];
        this.aP = new boolean[var2.length];
        this.aB = new String[var2.length];
        this.aM = var3;
        m_StringArr = var1;
        new StringBuffer().append("addElement: ").append(this.l_VectorArr.length).toString();
        this.O = this.l_VectorArr.length;
        A = false;
        w1.W().e(m_StringArr[aw], q_int, L, this.O);
        this.a();
    }

    public final void a() {
        x_int = 0;
        f_int = 0;
        if (aN || this.aP[aw]) {
            f_int = _9.z_byte;
        }

        if (this.l_VectorArr[aw] != null) {
            if ((ax = this.l_VectorArr[aw].size() / e_int) >= 3 && !this.a7 && !aN && !this.aP[aw]) {
                aY = 5;
            } else {
                aY = 2;
            }

            if (this.l_VectorArr[aw].size() % e_int != 0) {
                ax++;
            }

            if (ax < aY) {
                ax = aY;
            }
        }

        aX = 1;
        if (this.l_VectorArr[aw] == null) {
            aX = 1;
        } else {
            aX = this.l_VectorArr[aw].size();
            aX = e_int;
        }

        a0 = -aJ / 2;
        if (aY > 2 || aN || this.aP[aw]) {
            a0 = 0;
        }

        vo.G0.C(b_int, w1.W().R + w1.o_byte + _9.M + (!aN && !this.aP[aw] ? 0 : f_int), aJ, aJ, aJ * aX, aJ * ax, aJ * 5, aY * aJ - a0, aX);
        this.R_void();
        w1.W().F(m_StringArr[aw], aw);
    }

    public final void i() {
        if (!aV) {
            aV = true;

            try {
                if (o__j != null) {
                    o__j.i();
                }
            } finally {
                aV = false;
            }

            if (this.d_int != 0) {
                this.d_int = this.d_int + (-this.d_int >> 1);
            }

            if (this.d_int == -1) {
                this.d_int = 0;
            }

            if (this.l_VectorArr[aw] != null) {
                int var1 = this.l_VectorArr[aw].size();

                for (int var2 = 0; var2 < var1; var2++) {
                    if (aI) {
                        ((li)this.l_VectorArr[aw].elementAt(var2)).Z();
                    }
                }
            }

            if (this.P[aw] != null) {
                super.X = this.P[aw];
            } else {
                super.X = null;
            }
        }
    }

    public static void W() {
        GameMidlet.b_String = "frp1qr";
        tn.S = "frp2qr";
        w1.U = vo.i(GameMidlet.b_String, -2);
    }

    public final void U(li var1, int var2) {
        this.P[var2] = var1;
    }

    public final void l() {
        if (A) {
            if (vo.g(4)) {
                this.H(-1);
                this.aF = 5;
            } else if (vo.g(6)) {
                this.H(1);
                this.G = 5;
            }

            if (vo.S(0, 0, vo.N, vo.m_int - vo.y_int)) {
                vo.r_boolean = false;
            }

            if (vo.G8) {
                int var1 = x_int % aX * aJ;
                int var2 = (x_int / aX + 1) * aJ;
                if (var1 + aJ / 2 - W / 2 + b_int + 5 < 0) {
                    var1 = -aJ / 2 + W / 2 - b_int - 5;
                } else if (var1 + aJ / 2 - W / 2 + W > vo.N) {
                    var1 = vo.N - W - aJ / 2 + W / 2;
                }

                var1 += b_int;
                var2 += aH + w1.o_byte + _9.M;
                int var3 = (a_int - (_9.M << 1)) / 4;
                var2 += _9.M + 8;
                var1 = var1 + aJ / 2 - 35 * (vo.O + 1) / 2 - 2 - 10 - 10 * _9.j_int;
                var2 = var2 + var3 / 2 + var3 + _9.U / 2;
                if (vo.S(var1, var2 - 15 * _9.j_int - 5, 20 + 20 * _9.j_int, 30 * _9.j_int)) {
                    this.H(-1);
                    this.aF = 5;
                } else if (vo.S(var1 + 35 * (vo.O + 1), var2 - 15 * _9.j_int - 5, 20 + 20 * _9.j_int, 30 * _9.j_int)) {
                    this.H(1);
                    this.G = 5;
                } else if (vo.S(var1 + 20 + 20 * _9.j_int, var2 - 15 * _9.j_int - 5, var1 + 35 * (vo.O + 1) - (var1 + 20 + 20 * _9.j_int), 30 * _9.j_int)) {
                    super.g_li.r();
                }
            }

            if (this.aF > 0) {
                this.aF--;
            }

            if (this.G > 0) {
                this.G--;
            }
        } else {
            _z var6 = this;
            if (vo.g(6)) {
                if (x_int % aX != aX - 1 && aX != 1 && !I) {
                    x_int++;
                } else {
                    this.I(1);
                }

                vo.G0.G(x_int);
                this.R_void();
            } else if (vo.g(4)) {
                if (x_int % aX != 0 && aX != 1 && !I) {
                    x_int--;
                } else {
                    this.I(-1);
                }

                vo.G0.G(x_int);
                this.R_void();
            } else if (vo.g(2)) {
                if (this.l_VectorArr[aw] != null && this.l_VectorArr[aw].size() > 0 && !I) {
                    if (x_int / aX > 0) {
                        x_int = x_int - aX;
                    } else {
                        for (int var11 = 0; var11 < var6.l_VectorArr.length; var11++) {
                            if (var11 != aw) {
                                w1.W().b(4, var11);
                            }
                        }

                        I = true;
                    }
                }

                vo.G0.G(x_int);
                var6.R_void();
            } else if (vo.g(8)) {
                if (I) {
                    I = false;

                    for (int var10 = 0; var10 < var6.l_VectorArr.length; var10++) {
                        if (var10 != aw) {
                            w1.W().b(0, var10);
                        }
                    }
                } else if (aX > 1 && x_int / aX + 1 < ax) {
                    x_int = x_int + aX;
                }

                vo.G0.G(x_int);
                var6.R_void();
            }

            int var12;
            if (vo.r_boolean && (var12 = w1.W().A()) != 0) {
                var6.I(var12);
                vo.r_boolean = false;
            }
        }

        super.l();
    }

    private void H(int var1) {
        if ((s_int += var1) < 0) {
            s_int = 99;
        }

        if (s_int > 99) {
            s_int = 0;
        }

        this.R_void();
        D();
    }

    public final void Z(int var1, boolean var2) {
        if (!A) {
            if (x_int == var1 && super.g_li != null && !var2) {
                super.g_li.r();
            }

            x_int = var1;
            this.R_void();
        }
    }

    private static void D() {
        if (aw == 1) {
            e6 var0;
            S = vo.x((var0 = (e6)t1.o_Vector.elementAt(x_int)).j_int * s_int, var0.o_int * s_int, true);
        } else {
            S = vo.x(t1.F[x_int].K[0] * s_int, t1.F[x_int].K[1] * s_int, true);
        }

        if ((W = vo.S.Q(S) + 16 + 30 * vo.O) < 86 * _9.j_int) {
            W = 86 * _9.j_int;
        }

        if (vo.O != 0) {
            W = 86 + 40 * vo.O;
        }
    }

    public final void I(int var1) {
        if ((aw += var1) == this.O) {
            aw = 0;
        }

        if (aw < 0) {
            aw = this.O - 1;
        }

        this.a();
    }

    public final void R_void() {
        if (this.l_VectorArr[aw] != null && x_int < this.l_VectorArr[aw].size()) {
            super.g_li = (li)this.l_VectorArr[aw].elementAt(x_int);
        } else if (this.aM == null || aw >= this.aM.size()) {
            super.g_li = null;
        } else {
            li var1;
            if ((var1 = (li)this.aM.elementAt(aw)) != null) {
                super.g_li = var1;
            }
        }

        aI = true;
        this.u_int = vo.I();
    }

    public final void o(boolean var1) {
        this.w_boolean = var1;
    }

    public final void y(Graphics var1) {
        if (ts.G(o__j)) {
            var1.setClip(0, 0, vo.N, vo.m_int);
            var1.setColor(0);
            var1.fillRect(0, 0, vo.N, vo.m_int);
        }

        if (o__j != null) {
            o__j.v(var1);
        }

        vo.U(var1);
        w1.W().F(var1);
        var1.setColor(0);
        var1.translate(b_int, w1.W().R + w1.o_byte + _9.M);
        if (aN) {
            String var3 = vo.c(GameMidlet.a_m6.kQ[0], GameMidlet.a_m6.kQ[2], GameMidlet.a_m6.k5_int);
            int var4 = vo.GO.Q(var3);
            int var5 = this.r_int;
            if (tn.h(this.r_int) > var4 + 20 - (q_int - 20)) {
                var5 = 0;
            }

            var1.setClip(0, 0, q_int - 20, 20);
            vo.GO.R(var1, var3, var5, 0, 0);
            if (var4 > q_int - 20) {
                if (tn.h(this.r_int) > var4 + 50 - (q_int - 20)) {
                    this.r_int = 0;
                }

                this.r_int--;
            }

            var1.translate(0, f_int);
        }

        if (this.l_VectorArr[aw] != null) {
            if (this.aP[aw]) {
                vo.GO.R(var1, this.aB[aw], 0, 0, 0);
                var1.translate(0, f_int);
            }

            var1.setClip(0, 0, aX * aJ, aY * aJ - a0);
            var1.translate(0, -uc.I);

            for (int var10 = 0; var10 < ax * aX; var10++) {
                w1.K(var1, aJ * (var10 % aX), aJ * (var10 / aX), aJ, aJ);
            }

            if (!this.w_boolean && !I) {
                w1.f(3 + x_int % aX * aJ, x_int / aX * aJ + 3, aJ - 5, aJ - 5, 2293623, var1);
            }

            int var11 = this.l_VectorArr[aw].size();
            int var14;
            if ((var14 = uc.I / aJ * aX) < 0) {
                var14 = 0;
            }

            int var18;
            if ((var18 = uc.I / aJ * aX + (aY + 1) * aX) > this.l_VectorArr[aw].size()) {
                var18 = this.l_VectorArr[aw].size();
            }

            for (int var15 = var14; var15 < var18 && var15 < var11; var15++) {
                ((li)this.l_VectorArr[aw].elementAt(var15)).O(var1, aJ * (var15 % aX), aJ * (var15 / aX));
            }

            var1.translate(0, uc.I - a0);
            var1.setClip(0, 0, q_int - 9, L);
            if (aY == 2) {
                if (aN && d9.e_m6 != null) {
                    var1.translate(0, f_int);
                    var1.setColor(10674392);
                    var1.fillTriangle(
                        30 * _9.j_int,
                        aY * aJ - (_9.j_int == 2 ? 10 : 0),
                        8 * _9.j_int,
                        aY * aJ + 40 * _9.j_int,
                        30 * _9.j_int + 22 * _9.j_int,
                        aY * aJ + 40 * _9.j_int
                    );
                    var1.setColor(13364969);
                    var1.fillArc(8 * _9.j_int, aY * aJ + 40 * _9.j_int - 10 * _9.j_int, 44 * _9.j_int, 20 * _9.j_int, 0, 360);
                    d9.e_m6.B(var1, 30 * _9.j_int, aY * aJ + 45 * _9.j_int, false);
                    var1.translate(60 * _9.j_int, 0);
                }

                Graphics var17 = var1;
                if (t_Vector != null && x_int < this.l_VectorArr[aw].size()) {
                    var11 = aN ? 80 : 0;
                    var1.setClip(0, aY * aJ - 20, q_int - var11 + 5, L);

                    for (int var21 = 0; var21 < t_Vector.size(); var21++) {
                        mh var23 = (mh)t_Vector.elementAt(var21);
                        int var25 = 0;
                        if (var23.N > q_int + 5 - var11) {
                            var23.R(q_int + 5 - var11);
                            if (var23.t_int >= 0) {
                                var25 = var23.t_int;
                            }
                        }

                        vo.GO.R(var17, var23.i_String, 2 - var25, aY * aJ + var21 * (c_int - 4) - 5, 0);
                    }
                }
            } else {
                Graphics var16 = var1;
                _z var12 = this;
                if (vo.I() - this.u_int > 0 && !A && t_Vector != null && x_int < this.l_VectorArr[aw].size()) {
                    var18 = x_int % aX * aJ - this.Z / 2 + aJ / 2;
                    int var6 = (x_int / aX + 1) * aJ - uc.I + 5;
                    int var7 = t_Vector.size() * _9.z_byte + (_9.M << 1) + 8;
                    if (var6 + var7 + aH + 12 > vo.m_int) {
                        var6 -= var7 + aJ + 10;
                    }

                    if (var6 + aH < 0) {
                        var6 = -aH;
                    }

                    if (var18 + b_int + 5 + this.Z > vo.N) {
                        var18 = vo.N - (b_int + 5 + this.Z);
                    } else if (var18 + b_int < 0) {
                        var18 = -b_int;
                    }

                    var1.setClip(var18, var6, this.Z, var7 * _9.j_int);
                    vo.GU.M(var1, var18, var6, this.Z, var7, w1.H[2], w1.H[3], 1);
                    var18 += _9.M;
                    var6 += _9.M - _9.z_byte / 2;

                    for (int var24 = 0; var24 < t_Vector.size(); var24++) {
                        mh var8 = (mh)t_Vector.elementAt(var24);
                        int var9 = 0;
                        if (var8.N > var12.Z + 5) {
                            var8.R(var12.Z);
                            if (var8.t_int >= 0) {
                                var9 = var8.t_int;
                            }
                        }

                        vo.GO.R(var16, var8.i_String, var18 - var9, var6 + 5 + var24 * c_int, 0);
                    }
                }
            }

            if (A) {
                vo.U(var1);
                var1.translate(b_int, vo.G0.v_int);
                vo.GU.n(var1, x_int, aX, aJ, W, a_int, aw, s_int, S, this.aF, this.G);
            }
        } else {
            var1.setClip(-5, 0, q_int - 10, L);
            ((li)this.aM.elementAt(aw)).O(var1, 0, 0);
        }

        if (vo.Gx == null || d4.x_boolean || !d4.u_boolean) {
            super.y(var1);
        }

        vo.M(var1);
    }

    public static void f() {
        aI = false;
        t_Vector.removeAllElements();
        if (A) {
            D();
        }
    }
}
