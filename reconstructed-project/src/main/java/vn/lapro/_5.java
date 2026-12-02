package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _5 extends _u {
    public static _5 Nz;
    private Vector Nu = new Vector();
    private Vector NX = new Vector();
    private Vector N1 = new Vector();
    private Vector N4 = new Vector();
    private Vector N_ = new Vector();
    li No;
    private li Ny;
    private int Nq;
    private int NZ;
    private byte N0 = -1;
    private byte Nk = -1;
    private byte N9;
    byte Nb;
    byte Ns;
    byte N5;
    private byte NH;
    public static int Nh;
    public static int Nj;
    boolean[] NW = new boolean[6];
    public byte[][] NR = new byte[5][6];
    byte[] NF = new byte[3];
    public byte N6;
    private byte ND = 0;
    byte NJ;
    boolean Na;
    boolean Nv;
    boolean NE;
    private boolean Ni;
    public boolean Nm;
    private int[] NN;
    private Image N2;
    private static int Nn;
    private static int NY;
    private static ta[] NL;
    Vector Nd = new Vector();
    private li Nr;
    private static long lb_long;

    public final void P() {
        this.K();
        super.P();
    }

    private void y() {
        for (int var1 = 0; var1 < this.NF.length; var1++) {
            this.NF[var1] = -1;
        }

        for (int var3 = 0; var3 < this.NW.length; var3++) {
            this.NW[var3] = false;
        }

        for (int var4 = 0; var4 < this.NR.length; var4++) {
            for (int var2 = 0; var2 < this.NR[var4].length; var2++) {
                this.NR[var4][var2] = 0;
            }
        }
    }

    public _5() {
        try {
            this.N2 = Image.createImage(cx.s() + "/on/p.on");
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.y();
        this.NN = null;
        this.No = new li(cx.JT, 7);
        this.Ny = new li(cx.BM, 8);
        this.Nr = new li(cx.JT, 9);
        if (vo.N > 200) {
            Nj = 23;
            Nh = 23;
            NY = 48;
            Nn = 48;
            if (_9.j_int == 2) {
                NY = 96;
                Nn = 96;
            }
        } else {
            Nj = 12;
            Nh = 12;
            NY = 32;
            Nn = 32;
        }

        this.v();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 7:
                s();
                break;
            case 8:
                this.L();
                this.Nd.removeAllElements();
                _u.Qh = false;
                _u.a_boolean = false;
                _u.Q3 = false;
                super.f_int = -1;
                this.NN = null;
                this.Nu.removeAllElements();
                this.NX.removeAllElements();
                this.N0 = -1;
                this.Nk = -1;
                break;
            case 9:
                if (!this.Na) {
                    if (!this.NW[_u.Q(GameMidlet.a_m6.Y)]) {
                        this.NJ = 1;
                        this.e();
                    }
                } else if (this.N0 != -1) {
                    this.N0 = -1;
                    super.g_li.R = "Chọn";
                    super.J = this.No;
                }
        }

        super.K(var1, var2);
    }

    public final void K() {
        super.K();
        if (vo.N > 150) {
            NL = new ta[]{
                new ta(20 * _9.j_int, 50 + 30 * _9.j_int, 6),
                new ta(20 * _9.j_int, vo.V + 60, 6),
                new ta(vo.f_int, vo.T - vo.y_int - 10, 33),
                new ta(vo.N - 14 * _9.j_int, vo.V + 60, 10),
                new ta(vo.N - 14 * _9.j_int, 50 + 30 * _9.j_int, 10)
            };
        } else {
            NL = new ta[]{
                new ta(20, 13, 6),
                new ta(20, vo.V - 5, 6),
                new ta(vo.f_int, vo.T - vo.y_int - 10, 33),
                new ta(vo.N - 14, vo.V - 5, 10),
                new ta(vo.N - 14, 13, 10)
            };
        }
    }

    private void t() {
        this.N0 = -1;
        this.Nk = -1;
        this.Nb = 0;
        this.Ns = 0;
        this.N5 = 0;
        this.Na = false;
        this.Nv = false;
        this.NE = false;
        this.ND = 0;
        this.Nm = false;
        this.Nu.removeAllElements();
        this.NX.removeAllElements();
        this.N4.removeAllElements();
        this.NH = 0;
        this.Ni = false;
        _u.a_boolean = false;
        super.f_int = -1;
        this.NJ = 0;
        _u.Q3 = false;
        this.y();

        for (int var1 = 0; var1 < this.N_.size(); var1++) {
            ((vj)this.N_.elementAt(var1)).i_int = 0;
        }
    }

    private void v() {
        this.N_.removeAllElements();
        this.Nq = vo.N / 2 - Nn - Nn / 2 - 10;
        this.NZ = vo.m_int / 2 - NY - 12;

        for (int var1 = 0; var1 < 6; var1++) {
            vj var2;
            (var2 = new vj()).C = var1;
            var2.O = this.Nq + var1 % 3 * (Nn + 10);
            var2.l_int = this.NZ + var1 / 3 * (NY + 8);
            this.N_.addElement(var2);
        }
    }

    void c_void() {
        if (this.N4.size() <= 0) {
            if (vo.N > 200) {
                int var3 = vo.N / 2 - 64 * _9.j_int;

                for (int var4 = 0; var4 < 3; var4++) {
                    this.j(var3 + (var4 << 6) * _9.j_int, 10, var4, var4);
                }

                return;
            }

            int var1 = vo.N / 2 - 49;

            for (int var2 = 0; var2 < 3; var2++) {
                this.j(var1 + var2 * 49, 0, var2, var2);
            }
        }
    }

    private void D() {
        if (!this.Nv) {
            _u.b();
            this.Nm = true;
            sx.D().n(this.N0, this.Nk);
            _u.Q3 = true;
            super.f_int = -1;
        }
    }

    private static void s() {
        _u.b();
        _u.Q3 = true;
        sx var0 = sx.D();

        try {
            var0.s((byte)49);
        } catch (Exception var1) {
        }

        var0.U();
    }

    private void G() {
        ((vj)this.N_.elementAt(this.N9)).i_int++;
        _5 var1 = this;

        for (int var2 = 0; var2 < 6; var2++) {
            vj var3 = (vj)var1.N_.elementAt(var2);
            int var4 = w(var1.N1, _u.Q(GameMidlet.a_m6.Y));
            int var5 = var3.O + Nn / 2;
            int var6 = var3.l_int + NY / 2;
            int var8 = var3.i_int;
            int var7 = o(var4);
            v2 var9 = new v2(var5, var6, var8, var7);
            var1.Nu.addElement(var9);
        }
    }

    void T() {
        for (int var1 = 0; var1 < 6; var1++) {
            vj var2 = (vj)this.N_.elementAt(var1);
            int var3 = w(this.N1, this.N5);
            this.s(var2.O, var2.l_int, var2.O, var2.l_int, this.NR[this.N5][var1], o(var3), var1, var1);
        }
    }

    private void Q(Graphics var1) {
        if (this.N4.size() > 0) {
            for (int var2 = 0; var2 < this.N4.size(); var2++) {
                ((ch)this.N4.elementAt(var2)).J(var1);
            }
        }
    }

    private static int o(int var0) {
        switch (var0) {
            case 0:
                return 3;
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                return -1;
        }
    }

    private void j(int var1, int var2, int var3, int var4) {
        ch var5 = new ch(var1, var2, var3, var4, false);
        this.N4.addElement(var5);
    }

    private void s(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        lm var9 = new lm(var1, var2, var3, var4, var5, var6, var7, false);
        this.NX.addElement(var9);
    }

    public final void y(Graphics var1) {
        this.v(var1);
        vo.U(var1);
        Graphics var2 = var1;
        _5 var3 = this;

        for (int var4 = 0; var4 < var3.Nd.size(); var4++) {
            mg var5;
            if ((var5 = (mg)var3.Nd.elementAt(var4)).o_byte >= 0) {
                vo.h_mr.R(var2, "+" + var5.u_short, var5.H, var5.G, 2);
            }
        }

        super.y(var1);
    }

    public final void v(Graphics var1) {
        super.v(var1);
        if (_u.a_boolean || _u.Q3) {
            vo.U(var1);
            Graphics var3 = var1;
            _5 var4 = this;
            if (this.N_.size() > 0) {
                if (this.N0 != -1) {
                    var1.setColor(16777215);
                    if (vo.v_int % 20 > 10) {
                        var1.fillRect(this.Nq + this.N0 % 3 * (Nn + 10), this.NZ + this.N0 / 3 * (NY + 8), Nn, NY);
                    }
                }

                if (this.Nk != -1) {
                    var1.setColor(1112500);
                    if (vo.v_int % 20 > 10) {
                        var1.fillRect(this.Nq + this.Nk % 3 * (Nn + 10), this.NZ + this.Nk / 3 * (NY + 8), Nn, NY);
                    }
                }

                for (int var5 = 0; var5 < var4.N_.size(); var5++) {
                    vj var6 = (vj)var4.N_.elementAt(var5);
                    if (k9.I((short)(vo.N > 200 ? 872 : 873)).T != -1) {
                        int var7 = var6.C * NY;
                        int var8 = var4.Nq + var5 % 3 * (Nn + 10);
                        int var9 = var4.NZ + var5 / 3 * (NY + 8);
                        var3.drawRegion(k9.I((short)(vo.N > 200 ? 872 : 873)).g_Image, 0, var7, Nn, NY, 0, var8, var9, 0);
                    }
                }
            }
        }

        this.R(var1);
        if (_u.a_boolean || _u.Q3) {
            vo.U(var1);
            Graphics var10 = var1;
            _5 var13 = this;

            for (int var14 = 0; var14 < _u.QS.size(); var14++) {
                m6 var18;
                if ((var18 = (m6)_u.QS.elementAt(var14)).Y == _u.Qp || var18.Y != -1) {
                    if (var13.f_int != var18.Y || vo.v_int % 10 >= 5) {
                        vo.p_mr.R(var10, var18.R() + cx.C(), var18.H, var18.G + 5, 2);
                    }

                    int var23;
                    if ((var23 = w(var13.N1, _u.Q(var18.Y))) != -1 && k9.I((short)871).T != -1) {
                        var10.drawRegion(k9.I((short)871).g_Image, 0, o(var23) * 12, 12, 12, 0, var18.H, var18.G + 5 + _9.N, 17);
                    }
                }
            }

            if (_u.a_boolean || _u.Q3) {
                int var15;
                if ((var15 = (int)((long)_u.QL - _u.W)) > 0 && !_u.Qh && this.N4.size() <= 0) {
                    vo.h_mr.R(var1, String.valueOf(var15), vo.f_int, 10, 2);
                }

                if (this.NE) {
                    if (this.ND < 100) {
                        this.ND++;
                    } else {
                        this.ND = 100;
                    }

                    if (this.ND < 50) {
                        vo.GA.R(var1, "Bắt đầu tả", vo.f_int, this.NZ - 40, 2);
                    }
                }
            }

            if (this.Nu.size() > 0) {
                for (int var16 = 0; var16 < this.Nu.size(); var16++) {
                    v2 var19;
                    qs var20 = null; // assigned in the condition before every use
                    if ((var19 = (v2)this.Nu.elementAt(var16)).K > 0 && (var20 = k9.I((short)(vo.N > 200 ? 870 : 871))).T != -1) {
                        var1.drawRegion(var20.g_Image, 0, var19.t_int * Nj, Nh, Nj, 0, var19.N, var19.F, 3);
                        mr var21 = vo.h_mr;
                        if (vo.N <= 200) {
                            var21 = vo.p_mr;
                        }

                        if (vo.O > 0) {
                            var21 = vo.S;
                        }

                        var21.R(var1, String.valueOf(var19.K), var19.N, var19.F - _9.U / 2, 2);
                    }
                }
            }

            if (this.NX.size() > 0) {
                for (int var17 = 0; var17 < this.NX.size(); var17++) {
                    lm var22;
                    if ((var22 = (lm)this.NX.elementAt(var17)).m_int > 0 && !var22.A) {
                        mr var24 = vo.h_mr;
                        if (vo.N <= 200) {
                            var24 = vo.p_mr;
                        }

                        if (vo.O > 0) {
                            var24 = vo.S;
                        }

                        int var25 = var22.D + Nn / 4 + var22.Z % 2 * Nn / 2;
                        int var26 = var22.R + NY / 4 + var22.Z / 2 * NY / 2;
                        if (k9.I((short)(vo.N > 200 ? 870 : 871)).T != -1) {
                            int var12 = var22.Z * Nj;
                            var1.drawRegion(k9.I((short)(vo.N > 200 ? 870 : 871)).g_Image, 0, var12, Nh, Nj, 0, var25, var26, 3);
                        }

                        var24.R(var1, String.valueOf(var22.m_int), var25, var26 - var24.n() / 2, 2);
                    }
                }
            }

            if (GameMidlet.a_m6.Y != _u.Qp && _u.a_boolean && this.N4.size() == 0) {
                var1.drawImage(this.N2, this.Nq + Nn / 2 + this.N9 % 3 * (Nn + 10), this.NZ + NY / 2 + this.N9 / 3 * (NY + 8) + vo.v_int % 4 + 5, 3);
            }

            this.Q(var1);
        }
    }

    private void e() {
        _u.b();
        this.Nm = true;
        sx.D().k(this.N_);
        this.Nu.removeAllElements();
    }

    public final void l() {
        super.l();
        if (!this.NW[_u.Q(GameMidlet.a_m6.Y)] && GameMidlet.a_m6.Y != _u.Qp) {
            _5 var1 = this;
            if (!this.Nm && _u.a_boolean && !_u.Qh && this.N_.size() > 0 && vo.r_boolean) {
                vo.r_boolean = false;

                for (int var2 = 0; var2 < var1.N_.size(); var2++) {
                    vj var3 = (vj)var1.N_.elementAt(var2);
                    if (vo.u_int >= var3.O && vo.u_int <= var3.O + Nn && vo.D >= var3.l_int && vo.D <= var3.l_int + NY) {
                        var1.N9 = (byte)var2;
                        if (!var1.Na) {
                            if (!var1.NW[_u.Q(GameMidlet.a_m6.Y)]) {
                                if (var1.NH < 6) {
                                    var1.G();
                                }

                                var1.NH++;
                            }
                        } else if (var1.Nk == -1) {
                            if (var1.N0 == -1) {
                                var1.N0 = var1.N9;
                                var1.g_li.R = "Tả";
                                var1.A();
                            } else {
                                var1.Nk = var1.N9;
                                var1.D();
                            }
                        }
                        break;
                    }
                }
            }

            if (vo.g(6)) {
                this.N9++;
                if (this.N9 > 5) {
                    this.N9 = 0;
                }

                return;
            }

            if (vo.g(4)) {
                this.N9--;
                if (this.N9 < 0) {
                    this.N9 = 5;
                }

                return;
            }

            if (vo.g(8)) {
                if (this.N9 / 3 <= 0) {
                    this.N9 = (byte)(this.N9 + 3);
                    return;
                }
            } else if (vo.g(2) && this.N9 > 2) {
                this.N9 = (byte)(this.N9 - 3);
            }
        }
    }

    public final void w() {
        super.w();
        if (!_u.a_boolean && !_u.Q3) {
            this.t();
        }
    }

    public final void i() {
        super.i();
        if (!_u.a_boolean && !_u.Q3) {
            this.f();
        } else {
            _u.W = (long)((int)(System.currentTimeMillis() / lb_long - _u.r_long));
            if (_u.a_boolean && !_u.Qh && !_u.Q3 && (long)_u.QL - _u.W < 0L) {
                this.Nm = true;
                if (GameMidlet.a_m6.Y != _u.Qp) {
                    if (this.NJ == 0) {
                        this.NJ = 1;
                        this.e();
                    }

                    if (this.NJ == 2) {
                        this.NJ = 3;
                        s();
                    }
                }
            }

            _5 var1 = this;
            if (this.NX.size() > 0 && this.N_.size() > 0) {
                for (int var2 = 0; var2 < var1.NX.size(); var2++) {
                    lm var3;
                    lm var4;
                    if ((var4 = var3 = (lm)var1.NX.elementAt(var2)).D != var4.W) {
                        if (var4.W - var4.D >> 1 == 0) {
                            var4.D = var4.W;
                        } else {
                            var4.D = var4.D + (var4.W - var4.D >> 1);
                        }
                    }

                    if (var4.R != var4.T) {
                        if (var4.T - var4.R >> 1 == 0) {
                            var4.R = var4.T;
                        } else {
                            var4.R = var4.R + (var4.T - var4.R >> 1);
                        }
                    }

                    if (var4.M && var4.D == var4.W && var4.R == var4.T) {
                        var4.A = true;
                    }

                    if (var3.A) {
                        var1.NX.removeElement(var3);
                        if (var1.Nv) {
                            vj var5 = (vj)var1.N_.elementAt(var1.Ns);
                            int var9 = w(var1.N1, var1.N5);
                            var1.s(var5.O, var5.l_int, var5.O, var5.l_int, var1.NR[var1.N5][var1.Ns], o(var9), var1.Ns, var1.Ns);
                            var1.Nv = false;
                        }
                    }
                }

                vj var6 = (vj)var1.N_.elementAt(var1.Ns);
                if (var1.Nv) {
                    for (int var10 = 0; var10 < var1.NX.size(); var10++) {
                        lm var13;
                        if ((var13 = (lm)var1.NX.elementAt(var10)).V == var1.Nb) {
                            var13.W = var6.O;
                            var13.T = var6.l_int;
                            var13.M = true;
                        }
                    }
                }
            }

            if (this.N4.size() > 0) {
                for (int var7 = 0; var7 < this.N4.size(); var7++) {
                    ch var11;
                    (var11 = (ch)this.N4.elementAt(var7)).q();
                    if (this.Ni) {
                        var11.P = this.NF[var7];
                        var11.x_boolean = true;
                    }
                }
            }

            for (int var8 = 0; var8 < this.Nd.size(); var8++) {
                mg var12;
                int var14;
                if (tn.h((var14 = tn.q((var12 = (mg)this.Nd.elementAt(var8)).q_short - var12.H, -(var12.X - var12.G))) - var12.v_int) > 10) {
                    var12.v_int = var12.v_int - var12.p_short * var12.b_byte;
                    var12.v_int = tn.G(var12.v_int);
                } else {
                    var12.v_int = var14;
                    var12.o_byte = (byte)(var12.o_byte + 2);
                }

                if (var12.f_int >= 4) {
                    var12.f_int = 0;
                }

                var12.f_int++;
                var14 = var12.o_byte * tn.L(var12.v_int) >> 10;
                int var16 = -(var12.o_byte * tn.V(var12.v_int)) >> 10;
                if (tn.W(var12.H, var12.G, var12.q_short, var12.X) >= var12.o_byte) {
                    var12.H += var14;
                    var12.G += var16;
                } else {
                    this.Nd.removeElement(var12);
                }
            }
        }
    }

    public final void B(int[] var1) {
        this.NN = var1;
        this.Ni = true;
        _u.Qh = true;
        super.J = null;
        this.NE = false;
        this.ND = 0;
        super.g_li = this.Ny;
        _5 var4 = this;

        for (byte var2 = 0; var2 < 5; var2++) {
            m6 var3;
            if ((var3 = (m6)_u.QS.elementAt(var2)).Y != -1) {
                _u.p(var3.Y, String.valueOf(var4.NN[var2]));
                var3.L(var3.R() + var4.NN[var2]);
            }
        }
    }

    public final void m() {
        _u.a_boolean = false;
        _u.Q3 = true;
        this.N1.removeAllElements();
        this.O();

        for (int var1 = 0; var1 < _u.QS.size(); var1++) {
            if (((m6)_u.QS.elementAt(var1)).Y != _u.Qp) {
                this.N1.addElement(String.valueOf(var1));
            }
        }

        this.T();
        super.g_li = _u.x_li;
    }

    public final void U() {
        if (!this.Na) {
            if (!this.NW[_u.Q(GameMidlet.a_m6.Y)]) {
                if (this.NH < 6) {
                    this.G();
                }

                this.NH++;
                return;
            }
        } else if (this.Nk == -1) {
            if (this.N0 == -1) {
                this.N0 = this.N9;
                super.g_li.R = "Tả";
                this.A();
                return;
            }

            this.Nk = this.N9;
            this.D();
        }
    }

    public final void o() {
        super.g_li = _u.QP;
        super.J = this.Nr;
        super.g_li.R = "Đặt";
        super.J.R = "Xong";
    }

    private void A() {
        super.J = this.Nr;
        super.J.R = "Chọn lại";
    }

    private static int w(Vector var0, int var1) {
        for (int var2 = 0; var2 < var0.size(); var2++) {
            if (((String)var0.elementAt(var2)).equals(String.valueOf(var1))) {
                return var2;
            }
        }

        return -1;
    }

    public final void p() {
        super.p();
        this.N1.removeAllElements();

        for (int var1 = 0; var1 < _u.QS.size(); var1++) {
            if (((m6)_u.QS.elementAt(var1)).Y != _u.Qp) {
                this.N1.addElement(String.valueOf(var1));
            }
        }
    }

    public final void c(byte var1) {
        super.C();
        vo.p();
        this.t();
        _u.a();
        this.N1.removeAllElements();
        this.O();

        for (int var2 = 0; var2 < _u.QS.size(); var2++) {
            if (((m6)_u.QS.elementAt(var2)).Y != _u.Qp) {
                this.N1.addElement(String.valueOf(var2));
            }
        }

        if (GameMidlet.a_m6.Y != _u.Qp) {
            this.o();
        } else {
            super.g_li = null;
            super.J = null;
        }

        _u.Qh = false;
        _u.a_boolean = true;
        _u.QL = var1;
        _u.r_long = (long)vo.I();
    }

    public final void O() {
        for (int var1 = 0; var1 < _u.q_int; var1++) {
            m6 var2;
            if ((var2 = (m6)_u.QS.elementAt(var1)).Y != -1) {
                var2.k0_byte = 0;
                var2.B((byte)0);
                var2.H(var2.w_byte);
                var2.f(NL[_u.I[var1]].e_int, NL[_u.I[var1]].X);
                if (_u.I[var1] != 2 && _u.I[var1] != 3 && _u.I[var1] != 4) {
                    var2.r_byte = var2.T = 0;
                } else {
                    var2.r_byte = var2.T = 2;
                }
            }
        }
    }

    private static IOException a(IOException var0) {
        return var0;
    }

    static {
        long var0 = 8186093894543932192L;
        long var10002 = 8186093894543931592L ^ var0;
        byte var10001 = -1;
        lb_long = var10002;
    }
}
