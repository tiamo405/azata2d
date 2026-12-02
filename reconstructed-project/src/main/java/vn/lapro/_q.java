package vn.lapro;

import vn.lapro.GameMidlet;
import vn.lapro._7;
import vn.lapro._9;
import vn.lapro.__;
import vn.lapro._j;
import vn.lapro._x;
import vn.lapro.cx;
import vn.lapro.d4;
import vn.lapro.dj;
import vn.lapro.e;
import vn.lapro.k9;
import vn.lapro.li;
import vn.lapro.m6;
import vn.lapro.m8;
import vn.lapro.m9;
import vn.lapro.mb;
import vn.lapro.mn;
import vn.lapro.qe;
import vn.lapro.qq;
import vn.lapro.qs;
import vn.lapro.sa;
import vn.lapro.sc;
import vn.lapro.t;
import vn.lapro.tn;
import vn.lapro.vo;
import vn.lapro.w1;
import vn.lapro.wn;
import vn.lapro.wy;
import vn.lapro.wz;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _q extends _j implements wz {
    public static _q Ip;
    private li e_li;
    private li Ii;
    public li Q;
    private li I9;
    private li l_li;
    private li IK;
    public mn[] P;
    private short ID;
    boolean IU;
    public boolean I0;
    private boolean O;
    private long s_long;
    public byte II = 0;
    public byte m_byte = 1;
    public byte I7;
    public static Image Ih;
    public static Image I2;
    public static Image[] L;
    public static Image[] IY;
    private qe IT;
    public _7 IB;
    public static byte[][] r_byteArr2;
    private int Ib;
    private int W;
    private int I;
    private int IQ;
    private int In;
    private int I8;
    private int f_int;
    private int It;
    private int IS;
    private int d_int;
    private int IJ;
    private int t_int;
    private int IZ;
    private int IX;
    private int IG;
    private int w_int;
    private t I1;
    private t I_;
    private t Ig;
    private t If;
    private boolean IN = false;
    private byte u_byte = 0;
    private byte Ic;
    public short Iq = 0;
    public long Iz;
    public Vector I4 = new Vector();
    private int G;
    private int S;
    private int I3 = -1;
    private int IP = 0;
    private int IR = 0;
    private byte IM;
    private boolean IF = false;
    private long Iv;
    private long IA;
    private int[] Z = new int[]{100, 500, 1000, 2000, 5000, 10000, 20000, 30000, 50000};
    boolean Im = false;
    short IW;
    short o_short;
    String x_String;
    byte b_byte;
    byte I5;
    byte q_byte;

    public static _q x() {
        return Ip == null ? (Ip = new _q()) : Ip;
    }

    public _q() {
        (r_byteArr2 = new byte[3][])[0] = new byte[]{0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1};
        r_byteArr2[1] = new byte[]{2, 2, 2, 3, 3, 3, 2, 2, 2, 3, 3, 3};
        r_byteArr2[2] = new byte[]{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4};
        this.e_li = new li(cx.JF, 3, this);
        this.I9 = new li(cx.F, 1, this);
        this.Ii = new li(cx.Gi, 7, this);
        this.l_li = new li(cx.Jr, 6, this);
        this.IK = new li(cx.dp_String, 8, this);
        this.Q = new li(cx.JR, 2, this);
        this.Ib = 220 * _9.j_int;
        this.W = 240 * _9.j_int;
        this.In = 8 * _9.j_int;
        this.I8 = this.d_int = 23 * _9.j_int;
        this.f_int = 105 * _9.j_int;
        this.It = this.t_int = 211 * _9.j_int;
        this.IJ = 95 * _9.j_int;
        this.IS = this.Ib - this.IJ - 8 * _9.j_int;
        this.IG = 180 * _9.j_int + 10 * _9.j_int + 10 * _9.j_int;
        this.w_int = 110 * _9.j_int;
        this.IZ = (vo.N - this.IG) / 2;
        this.IX = (vo.m_int - this.w_int) / 2;
    }

    public final void P() {
        super.P();
    }

    public final void f(mn[] var1, short var2, boolean var3, boolean var4) {
        this.O = false;
        this.m_byte = 1;
        this.G = -1;
        vo.Gs = null;
        vo.E = null;
        this.IN = false;
        if (Ih == null) {
            try {
                this.I1 = new t(Image.createImage(cx.s() + "/race/popup/tile1.png"), 20 * _9.j_int, 20 * _9.j_int);
                this.I_ = new t(Image.createImage(cx.s() + "/race/popup/bt1.png"), 31 * _9.j_int, 31 * _9.j_int);
                this.If = new t(Image.createImage(cx.s() + "/race/popup/bt0.png"), 60 * _9.j_int, 24 * _9.j_int);
                this.Ig = new t(Image.createImage(cx.s() + "/race/popup/time.png"), 14 * _9.j_int, 14 * _9.j_int);
                Ih = Image.createImage(cx.s() + "/race/28.png");
                I2 = Image.createImage(cx.s() + "/race/29.png");
                L = new Image[5];

                for (int var5 = 0; var5 < 5; var5++) {
                    L[var5] = Image.createImage(cx.s() + "/race/bui/d0" + var5 + ".png");
                }

                IY = new Image[3];

                for (int var9 = 0; var9 < 3; var9++) {
                    IY[var9] = Image.createImage(cx.s() + "/race/bui/w" + var9 + ".png");
                }
            } catch (Exception var7) {
                var7.printStackTrace();
            }
        }

        if (!var3) {
            if (var4) {
                for (int var10 = 0; var10 < m9.K.size(); var10++) {
                    mb var6;
                    if ((var6 = (mb)m9.K.elementAt(var10)).b_byte == 10) {
                        m9.d(var6);
                    }
                }
            }

            if (Ip != vo.GB) {
                m9.c(m9.K);
                x().P();
                m9.f_int = -1;
                this.H(1);
                this.H(2);
                vo.q_m9.X(108);
                m9.e(GameMidlet.a_m6);
                _q var11 = x();
                qq.W().v(m9.r_int);
                var11.I = (vo.N - var11.Ib) / 2;
                var11.IQ = (vo.m_int - var11.W) / 2;
                var11.Ic = (byte)(35 * _9.j_int);
                if (vo.n_vo.getHeight() <= 240) {
                    var11.Ic = 30;
                    var11.W = 215;
                    var11.It = var11.t_int = 185;
                }

                qq.T = false;
            }

            this.P = null;
            this.P = var1;
            if (var1 != null) {
                for (int var12 = 0; var12 < 6; var12++) {
                    this.P[var12].H = 20;
                    this.P[var12].G = 80 + var12 * 12;
                    m9.K.addElement(this.P[var12]);
                }

                qq.W().l_m8 = this.P[2];
                this.I7 = 3;
            }

            GameMidlet.a_m6.H = GameMidlet.a_m6.V = 0;
        }

        GameMidlet.a_m6.G = GameMidlet.a_m6.h_int = 96 * _9.j_int;
        this.I0 = var3;
        this.IU = var4;
        this.ID = var2;
        this.s_long = System.currentTimeMillis();
        if (var3) {
            this.II = 48;
            super.g_li = null;
            super.J = this.e_li;
            super.X = this.Ii;
        } else {
            super.X = this.Ii;
            super.J = null;
            super.g_li = null;
            if (!var4) {
                super.J = this.e_li;

                for (int var13 = 0; var13 < 6; var13++) {
                    short var14 = 0;

                    for (int var8 = 0; var8 < this.P[var13].A.length; var8++) {
                        var14 += this.P[var13].A[var8];
                        this.P[var13].H = this.P[var13].H + this.P[var13].v_shortArr[var8] * this.P[var13].A[var8];
                        this.P[var13].N++;
                        if (var14 >= (var2 - 4) * 20) {
                            break;
                        }
                    }
                }
            } else {
                sa.r().m(this.P[0].Y);
                super.g_li = this.I9;
            }
        }

        this.IT = new qe();
    }

    private void H(int var1) {
        Vector var2 = new Vector();
        Vector var3 = new Vector();
        Vector var4 = new Vector();
        Vector var5 = new Vector();
        Vector var6 = new Vector();

        for (int var7 = 0; var7 < k9.K.length; var7++) {
            wn var8;
            wy var9;
            if ((var8 = k9.K[var7]).Y == -1 && var8.n_short < 2000 && var8.H > 0 && ((var9 = (wy)var8).L == var1 || var9.L == 0)) {
                if (var9.A == 10) {
                    var2.addElement(var9);
                } else if (var8.A == 20) {
                    var3.addElement(var9);
                } else if (var8.A == 30) {
                    var4.addElement(var9);
                } else if (var8.A == 40) {
                    var5.addElement(var9);
                } else if (var8.A == 50) {
                    var6.addElement(var9);
                }
            }
        }

        for (int var10 = 0; var10 < 10; var10++) {
            m6 var11;
            (var11 = new m6()).n_byte = (byte)var1;
            e var12;
            (var12 = new e()).X = ((wn)var2.elementAt(tn.W(var2.size()))).n_short;
            var11.Q(var12);
            (var12 = new e()).X = ((wn)var3.elementAt(tn.W(var3.size()))).n_short;
            var11.Q(var12);
            (var12 = new e()).X = ((wn)var4.elementAt(tn.W(var4.size()))).n_short;
            var11.Q(var12);
            (var12 = new e()).X = ((wn)var5.elementAt(tn.W(var5.size()))).n_short;
            var11.Q(var12);
            (var12 = new e()).X = ((wn)var6.elementAt(tn.W(var6.size()))).n_short;
            var11.Q(var12);
            var11.G();
            this.I4.addElement(var11);
        }
    }

    public final void d(int n2) {
        block10: while (true) {
            switch (n2) {
                case 0: {
                    sa sa2 = sa.r();
                    sa2.W((byte)8);
                    sa2.U();
                    vo.e();
                    return;
                }
                case 1: {
                    if (this.IP < 0) break block10;
                    this.IN = true;
                    this.g_li = this.l_li;
                    this.X = null;
                    this.J = this.IK;
                    return;
                }
                case 2: {
                    sc sc2 = new sc();
                    if (this.I0) {
                        vo.U(cx.JG, sc2);
                        return;
                    }
                    vo.U(cx.Go, sc2);
                    return;
                }
                case 3: {
                    byte by = this.I7;
                    this.I7 = (byte)(by + 1);
                    qq.W().l_m8 = this.P[by];
                    if (this.I7 >= 6) {
                        this.I7 = 0;
                        return;
                    }
                }
                default: {
                    return;
                }
                case 5: {
                    if (this.I0 || !this.IU) {
                        this.X = this.e_li;
                    }
                    this.J = null;
                    return;
                }
                case 6: {
                    sa.r().J(this.P[this.IP].Y, this.Z[this.IR]);
                    n2 = 8;
                    continue block10;
                }
                case 7: {
                    Vector vector = new Vector();
                    vector.addElement(new li(cx.Bx, 0, this));
                    vector.addElement(new li(cx.JR, 2, this));
                    __.G().b(vector, 0);
                    return;
                }
                case 8: {
                    this.g_li = this.I9;
                    this.X = this.Ii;
                    this.J = null;
                    this.IN = false;
                }
            }
            break;
        }
    }

    public final void i() {
        if (this.IM >= 0) {
            this.IM--;
            if (this.IM == 0) {
                this.a();
            }
        }

        if ((this.I0 || !this.IU) && System.currentTimeMillis() - this.Iz >= 1000L) {
            this.Iz = System.currentTimeMillis();
            this.Iq--;
            if (this.Iq < 0) {
                this.Iq = 0;
            }
        }

        GameMidlet.a_m6.f(qq.W().u_int + vo.f_int, qq.W().g_int + vo.m_int - 40 * _9.j_int);
        if (System.currentTimeMillis() - this.s_long >= 1000L) {
            this.s_long = System.currentTimeMillis();
            this.ID--;
            if (this.ID < 0) {
                this.ID = 0;
            } else {
                this.S++;
                if (this.IU && !this.I0 && this.S > 0) {
                    this.S = 0;
                    if (this.IP >= 0 && this.P != null && this.IP < 6 && this.P[this.IP] != null && this.P[this.IP].Y != this.G) {
                        this.G = this.P[this.IP].Y;
                        sa.r().m(this.G);
                    }
                }
            }
        }

        if (this.P != null) {
            int var1 = 0;

            for (int var2 = 0; var2 < 6; var2++) {
                if ((this.I0 || !this.IU) && this.P[var2].N >= this.P[var2].v_shortArr.length) {
                    var1++;
                }
            }

            if (!this.O && var1 == 6) {
                this.O = true;

                for (int var5 = 0; var5 < 6; var5++) {
                    m9.d(this.P[var5]);
                }
            }

            if (this.O && this.IB != null) {
                this.O = false;
                vo.E = this.IB;
                GameMidlet.a_m6.kQ[0] = GameMidlet.a_m6.kQ[0] + this.IB.L;
                vo.j(this.IB.L, vo.f_int, vo.m_int - 30 * _9.j_int, -1);
                this.IB = null;
            }
        }

        vo.q_m9.r();
        if (this.I0 && this.II > 0) {
            this.II--;
        }

        if (this.IT != null && this.IT.k()) {
            this.IT.t_StringArr = null;
        }

        if (this.I0 || !this.IU) {
            for (int var4 = 0; var4 < m9.K.size(); var4++) {
                m8 var6;
                if ((var6 = (m8)m9.K.elementAt(var4)).b_byte == 9) {
                    m6 var7 = (m6)var6;
                    if (System.currentTimeMillis() / 1000L - (long)var7.kU > (long)var7.kx_short) {
                        var7.kU = (int)(System.currentTimeMillis() / 1000L);
                        var7.kx_short = (short)(tn.W(10) + 6);
                        int var3;
                        if ((var3 = tn.W(6)) == 1) {
                            var7.B((byte)0);
                        } else if (var3 == 3) {
                            var7.B((byte)0);
                            var7.h();
                        } else if (var3 == 2) {
                            var7.B((byte)7);
                        } else {
                            var7.B((byte)2);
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

    public final void l() {
        super.l();
        this.Iv++;
        if (vo.Gx == null || !d4.u_boolean) {
            super.l();
        }

        if (vo.g(2)) {
            if (this.IN) {
                if (this.IR / 3 > 0) {
                    this.IR -= 3;
                }
            } else {
                this.IP--;
                if (this.IP < 0) {
                    this.IP = 0;
                }
            }
        } else if (vo.g(8)) {
            if (this.IN) {
                if (this.IR / 3 < 2) {
                    this.IR += 3;
                }
            } else {
                this.IP++;
                if (this.IP > 5) {
                    this.IP = 5;
                }
            }
        } else if (vo.g(4)) {
            if (this.IN && this.IR % 3 > 0) {
                this.IR--;
            }
        } else if (vo.g(6) && this.IN && this.IR % 3 < 2) {
            this.IR++;
        }

        if (vo.r_boolean && this.P != null && !this.I0 && this.IU) {
            if (this.IN) {
                if (vo.g(this.IZ + this.IG - 30 * _9.j_int, this.IX, 30 * _9.j_int, 30 * _9.j_int)) {
                    vo.r_boolean = false;
                    this.u_byte = 5;
                    this.IF = true;
                    this.IA = this.Iv;
                } else {
                    for (int var1 = 0; var1 < 9; var1++) {
                        if (vo.g(
                            this.IZ + 5 * _9.j_int + var1 % 3 * (5 * _9.j_int + this.If.G),
                            this.IX + (this.w_int - 29 * _9.j_int * 3) + var1 / 3 * 29 * _9.j_int - 1 * _9.j_int,
                            60 * _9.j_int,
                            26 * _9.j_int
                        )) {
                            this.IR = var1;
                            vo.r_boolean = false;
                            this.IF = true;
                            this.IA = this.Iv;
                            break;
                        }
                    }
                }
            } else {
                for (int var2 = 0; var2 < 6; var2++) {
                    if (vo.g(
                        this.I + this.IS + 32 * _9.j_int / 2 - 15 * _9.j_int,
                        this.IQ + this.d_int + 3 * _9.j_int + 35 * _9.j_int * var2 + 31 * _9.j_int / 2 - 15 * _9.j_int,
                        31 * _9.j_int,
                        31 * _9.j_int
                    )) {
                        this.I3 = var2;
                        this.IF = true;
                        vo.r_boolean = false;
                        this.IA = this.Iv;
                        break;
                    }

                    if (vo.g(
                        this.I + this.IS + this.IJ - 1 * _9.j_int - this.If.G,
                        this.IQ + this.d_int + 3 * _9.j_int + 35 * _9.j_int * var2 + 31 * _9.j_int / 2 - 15 * _9.j_int,
                        60 * _9.j_int,
                        31 * _9.j_int
                    )) {
                        this.IP = var2;
                        this.IF = true;
                        vo.r_boolean = false;
                        this.IA = this.Iv;
                        break;
                    }
                }
            }
        }

        if (this.IF) {
            if (vo.W) {
                if (this.IR != -1) {
                    if (!vo.g(
                        this.IZ + 5 * _9.j_int + this.IR % 3 * (5 * _9.j_int + this.If.G),
                        this.IX + (this.w_int - 29 * _9.j_int * 3) + this.IR / 3 * 29 * _9.j_int - 1 * _9.j_int,
                        60 * _9.j_int,
                        26 * _9.j_int
                    )) {
                        this.IR = -1;
                    }
                } else if (this.u_byte != 0) {
                    if (!vo.g(this.IZ + this.IG - 30 * _9.j_int, this.IX, 30 * _9.j_int, 30 * _9.j_int)) {
                        this.u_byte = 0;
                    }
                } else if (this.I3 != -1) {
                    if (!vo.g(
                        this.I + this.IS + 32 * _9.j_int / 2 - 15 * _9.j_int,
                        this.IQ + this.d_int + 3 * _9.j_int + 35 * _9.j_int * this.I3 + 31 * _9.j_int / 2 - 15 * _9.j_int,
                        31 * _9.j_int,
                        31 * _9.j_int
                    )) {
                        this.I3 = -1;
                    }
                } else if (this.IP != -1
                    && !this.IN
                    && !vo.g(
                        this.I + this.IS + this.IJ - 1 * _9.j_int - this.If.G,
                        this.IQ + this.d_int + 3 * _9.j_int + 35 * _9.j_int * this.IP + 31 * _9.j_int / 2 - 15 * _9.j_int,
                        60 * _9.j_int,
                        31 * _9.j_int
                    )) {
                    this.IP = -1;
                }
            }

            if (vo.G8) {
                if (this.Iv - this.IA <= 4L) {
                    this.IM = 5;
                } else {
                    this.a();
                }

                this.IF = false;
                vo.G8 = false;
            }
        }

        if (this.I0 || !this.IU) {
            vo.q_m9.U();
        }
    }

    private void a() {
        if (this.IR != -1) {
            sa.r().J(this.P[this.IP].Y, this.Z[this.IR]);
            this.IR = -1;
            this.IP = -1;
            this.IN = false;
            this.d(8);
        } else if (this.u_byte > 0) {
            this.u_byte = 0;
            this.IN = false;
            this.IP = -1;
        } else if (this.I3 != -1) {
            sa.r().m(this.P[this.I3].Y);
            this.I3 = -1;
        } else {
            if (this.IP != -1) {
                this.IN = true;
                super.g_li = this.l_li;
                super.X = null;
                super.J = this.IK;
            }
        }
    }

    private static void t(Graphics var0, int var1, int var2, int var3, int var4, t var5, int var6) {
        var5.L(0, var1, var2, 0, var0);
        var5.L(2, var1 + var3 - var5.G, var2, 0, var0);
        var5.L(5, var1, var2 + var4 - var5.R, 0, var0);
        var5.L(7, var1 + var3 - var5.G, var2 + var4 - var5.R, 0, var0);

        for (int var7 = 0; var7 < (var3 - (var5.G << 1)) / var5.G; var7++) {
            var5.L(1, var1 + (var7 + 1) * var5.G, var2, 0, var0);
            var5.L(6, var1 + (var7 + 1) * var5.G, var2 + var4 - var5.R, 0, var0);
        }

        var5.L(1, var1 + var3 - (var5.G << 1), var2, 0, var0);
        var5.L(6, var1 + var3 - (var5.G << 1), var2 + var4 - var5.R, 0, var0);

        for (int var8 = 0; var8 < (var4 - (var5.R << 1)) / var5.R; var8++) {
            var5.L(3, var1, var2 + (var8 + 1) * var5.R, 0, var0);
            var5.L(4, var1 + var3 - var5.G, var2 + (var8 + 1) * var5.R, 0, var0);
        }

        var5.L(3, var1, var2 + var4 - (var5.R << 1), 0, var0);
        var5.L(4, var1 + var3 - var5.G, var2 + var4 - (var5.R << 1), 0, var0);
        if (var6 != -1) {
            var0.setColor(var6);
            var0.fillRect(var1 + var5.G, var2 + var5.R, var3 - (var5.G << 1), var4 - (var5.R << 1));
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        vo.U(var1);
        boolean var2 = true;
        if (this.IU) {
            vo.GU.M(var1, this.I, this.IQ, this.Ib, this.W, w1.H[2], w1.H[3], 1);
            var1.translate(this.I, this.IQ);
            vo.S.R(var1, cx.F, this.Ib / 2, 6 * _9.j_int, 2);
            t(var1, this.In, this.I8, this.f_int, this.It, this.I1, -1);
            t(var1, this.IS, this.d_int, this.IJ, this.t_int, _x.r_t, -12335933);

            for (int var3 = 0; var3 < 6; var3++) {
                this.I_.H(this.I3 == var3 ? 1 : 0, this.IS + 32 * _9.j_int / 2, this.d_int + 3 * _9.j_int + this.Ic * var3 + 31 * _9.j_int / 2, 0, 3, var1);
                k9.J(var1, this.P[var3].x_short, this.IS + 32 * _9.j_int / 2, this.d_int + 3 * _9.j_int + this.Ic * var3 + 31 * _9.j_int / 2, 3);
                vo.a_mr
                    .R(
                        var1,
                        "x" + this.P[var3].B,
                        this.IS + 32 * _9.j_int / 2 + this.I_.G / 2 - 5 * _9.j_int,
                        this.d_int + 3 * _9.j_int + this.Ic * var3 + 31 * _9.j_int / 2 + this.I_.R / 2 - _9.z_byte,
                        2
                    );
                this.If.L(this.IP == var3 ? 1 : 0, this.IS + this.IJ - 1 * _9.j_int - this.If.G, this.d_int + 7 * _9.j_int + this.Ic * var3, 0, var1);
                if (this.P[var3].g_int > 0) {
                    vo.S
                        .R(
                            var1,
                            "" + this.P[var3].g_int,
                            this.IS + this.IJ - 1 * _9.j_int - this.If.G / 2,
                            this.d_int + 7 * _9.j_int + this.Ic * var3 + this.If.R / 2 - _9.U / 2 - _9.j_int - 1,
                            2
                        );
                } else {
                    vo.S
                        .R(
                            var1,
                            cx.F,
                            this.IS + this.IJ - 1 * _9.j_int - this.If.G / 2,
                            this.d_int + 7 * _9.j_int + this.Ic * var3 + this.If.R / 2 - _9.U / 2 - _9.j_int - 1,
                            2
                        );
                }
            }

            if (this.Im && this.P != null) {
                vo.S.R(var1, this.x_String, this.In + this.f_int / 2, this.I8 + 6 * _9.j_int, 2);
                k9.J(var1, this.IW, this.In + this.f_int / 2, this.I8 + 40 * _9.j_int, 3);
                int var5 = this.I8 + 70 * _9.j_int;
                vo.S.R(var1, cx.BE, this.In + 5 * _9.j_int, var5, 0);
                vo.GO.R(var1, this.o_short + "%", this.In + this.f_int - 8 * _9.j_int, var5 + _9.U / 2 - _9.z_byte / 2, 1);
                var5 += _9.U;
                vo.S.R(var1, cx.dB, this.In + 5 * _9.j_int, var5, 0);
                vo.GO.R(var1, "X" + this.b_byte, this.In + this.f_int - 8 * _9.j_int, var5 + _9.U / 2 - _9.z_byte / 2, 1);
                var5 += _9.U;
                vo.S.R(var1, cx.GE, this.In + 5 * _9.j_int, var5, 0);
                vo.GO.R(var1, cx.Z[this.I5], this.In + this.f_int - 8 * _9.j_int, var5 + _9.U / 2 - _9.z_byte / 2, 1);
                var5 += _9.U;
                vo.S.R(var1, cx.j_String, this.In + 5 * _9.j_int, var5, 0);
                vo.GO.R(var1, cx.Z[this.q_byte], this.In + this.f_int - 8 * _9.j_int, var5 + _9.U / 2 - _9.z_byte / 2, 1);
                this.Ig.H(0, this.In + this.Ig.G / 2 + 8 * _9.j_int, this.I8 + this.It - _9.C - this.Ig.R - 8 * _9.j_int, 0, 3, var1);
                vo.S
                    .R(
                        var1,
                        String.valueOf(this.ID),
                        this.In + 8 * _9.j_int + this.Ig.G + 2 * _9.j_int,
                        this.I8 + this.It - _9.C - this.Ig.R - 8 * _9.j_int - vo.S.n() / 2,
                        0
                    );
                this.Ig.H(1, this.In + this.Ig.G / 2 + 8 * _9.j_int, this.I8 + this.It - _9.C - _9.j_int, 0, 3, var1);
                vo.S
                    .R(
                        var1,
                        String.valueOf(GameMidlet.a_m6.kQ[0]),
                        this.In + 8 * _9.j_int + this.Ig.G + 2 * _9.j_int,
                        this.I8 + this.It - _9.C - _9.j_int - _9.U / 2,
                        0
                    );
            }

            if (this.IN) {
                this.M(var1);
            }
        } else {
            qs var9;
            if (this.I0 && this.II > 0 && (var9 = k9.I((short)1065)).T != -1) {
                int var4 = var9.s_short / 4;
                var1.drawRegion(var9.g_Image, 0, (3 - this.II / 12) * var4, var9.p_short, var4, 0, vo.N / 2, vo.m_int / 2, 3);
            }
        }

        vo.U(var1);
        if (this.IT != null && this.IT.t_StringArr != null) {
            this.IT.r(var1);
        }

        if (vo.Gx == null || !d4.u_boolean) {
            super.y(var1);
        }

        if ((this.I0 || !this.IU) && vo.Gs == null && this.O) {
            vo.GA.R(var1, String.valueOf(this.Iq), vo.f_int, 5, 2);
        }

        vo.M(var1);
    }

    private void M(Graphics var1) {
        vo.U(var1);
        vo.GU.M(var1, this.IZ, this.IX, this.IG, this.w_int, w1.H[2], w1.H[3], 1);
        var1.translate(this.IZ, this.IX);
        vo.S.R(var1, cx.Gs, this.IG / 2, 10 * _9.j_int, 2);

        for (int var2 = 0; var2 < 9; var2++) {
            this.If
                .L(
                    this.IR == var2 ? 1 : 0,
                    5 * _9.j_int + var2 % 3 * (5 * _9.j_int + this.If.G),
                    this.w_int - 29 * _9.j_int * 3 + var2 / 3 * 29 * _9.j_int,
                    0,
                    var1
                );
            vo.p_mr
                .R(
                    var1,
                    String.valueOf(this.Z[var2]),
                    5 * _9.j_int + var2 % 3 * (5 * _9.j_int + this.If.G) + this.If.G / 2,
                    this.w_int - 29 * _9.j_int * 3 + var2 / 3 * 29 * _9.j_int + this.If.R / 2 - _9.N / 2,
                    2
                );
        }
    }

    public final void v(Graphics var1) {
        vo.U(var1);
        vo.q_m9.U(var1);

        for (int var2 = 0; var2 < 6; var2++) {
            int var10001 = 4 * m9.z_int;
            if (qq.W().u_int <= var10001 * _9.j_int) {
                m9.C.E(0, var2 % 2 == 0 ? 2 : 3, 3 * m9.z_int * _9.j_int, (var2 + 6) * m9.z_int * _9.j_int, 0, var1);
            }

            if (qq.W().u_int + vo.N >= (m9.h_short - 3) * m9.z_int * _9.j_int) {
                m9.C.E(0, var2 % 2 == 0 ? 2 : 3, (m9.h_short - 3) * m9.z_int * _9.j_int, (var2 + 6) * m9.z_int * _9.j_int, 0, var1);
            }
        }

        vo.q_m9.m(var1);
        vo.U(var1);
    }

    public final void T(String var1) {
        if (!var1.equals("")) {
            this.IT = new qe(50, var1, (byte)0);
            this.IT.W = vo.f_int;
            this.IT.n_int = vo.m_int - this.IT.v_int - _j.v_int - dj.n().y_q5.A;
            sa var2;
            (var2 = sa.r()).W((byte)9);
            var2.H(var1);
            var2.U();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
