package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _3 extends _u {
    public static _3 RL;
    private Vector Re;
    private byte[] R4;
    private byte RF;
    private Vector Ro;
    private byte[] RP;
    private byte RS;
    private Vector Rz;
    private li RX;
    private li RM;
    private boolean R8 = false;
    private static int R_;
    private static int RI;
    private int Rt = -1;
    private int RR;
    private int Rx;
    private boolean Rj = false;
    private boolean RK = false;
    private int Rb = 0;
    private boolean RQ = false;
    public boolean Rp = true;
    private static long lb_long;

    public static _3 f__3() {
        return RL == null ? (RL = new _3()) : RL;
    }

    public final void E() {
        this.Re = new Vector();
        this.RF = -1;
        this.R4 = new byte[0];
        super.S = -1;
        this.RP = new byte[0];
        this.RS = -1;
        super.f_int = -1;
        this.Ro = new Vector();
        super.E();
    }

    private static void f(Vector var0) {
        int var1 = var0.size();

        for (int var2 = 0; var2 < var1 - 1; var2++) {
            for (int var3 = var2 + 1; var3 < var1; var3++) {
                di var4 = (di)var0.elementAt(var2);
                di var5 = (di)var0.elementAt(var3);
                if (var4.D > var5.D) {
                    var4 = (di)var0.elementAt(var3);
                    var0.setElementAt(var0.elementAt(var2), var3);
                    var0.setElementAt(var4, var2);
                }
            }
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 20:
                this.Rt = -1;
                break;
            case 21:
                vo.F(cx.db_String, 70);
                break;
            case 70:
                super.f_int = -1;
                this.RQ = false;
                sx.D().c();
                vo.p();
        }

        super.K(var1, var2);
    }

    public _3() {
        this.RM = new li(cx.GP, 20);
        this.RX = new li(cx.JT, 21);
        this.o();
    }

    private void o() {
        this.Rx = vo.m_int - vo.y_int;
        if (vo.N < 150) {
            R_ = 26;
            RI = 32;
            this.Rx = vo.T - vo.y_int - 10;
        } else {
            R_ = 54;
            RI = 72;
        }

        if (_9.j_int == 2) {
            R_ = 144;
            RI = 194;
        }

        String[] var10000 = new String[]{"3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A", "Heo"};
    }

    public final void K() {
        super.K();
        this.o();
        if (_u.a_boolean) {
            this.L(false);
        }

        this.Re = null;
    }

    public final void L() {
        this.E();
        super.L();
    }

    private void c_void() {
        ((di)this.Rz.elementAt(super.S)).l_boolean = !((di)this.Rz.elementAt(super.S)).l_boolean;
        this.RP = this.m();
        this.RS = wj.k(this.RP);
        if (this.RS != -1) {
            _u.s(cx.GG[this.RS], 10, -1);
        }

        this.L(false);
    }

    protected final void U() {
        super.U();
        if (this.RQ) {
            boolean var1 = false;

            for (int var2 = 0; var2 < this.RP.length; var2++) {
                if (this.RP[var2] == 0) {
                    var1 = true;
                }
            }

            if (!var1) {
                _u.p(GameMidlet.a_m6.Y, cx.w_String);
                return;
            }

            this.RQ = false;
        }

        if (this.Re != null && this.Re.size() != 0) {
            boolean var6;
            label102: {
                byte var7 = this.RF;
                byte[] var5 = this.R4;
                byte var3 = this.RS;
                byte[] var4 = this.RP;
                switch (var7) {
                    case -1:
                        if (var3 != -1) {
                            var6 = true;
                            break label102;
                        }
                    case 0:
                        if (var3 == 0 && var4[0] > var5[0]) {
                            var6 = true;
                            break label102;
                        }

                        if (var5[0] / 4 == 12 && (var3 == 4 || var3 == 5 || var3 == 6)) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 1:
                        if (var3 == 1 && var4.length == var5.length && var4[var4.length - 1] > var5[var5.length - 1]) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 2:
                        if (var3 == 2 && var4[1] > var5[1]) {
                            var6 = true;
                            break label102;
                        }

                        if (var5[0] / 4 == 12 && (var3 == 6 || var3 == 5)) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 3:
                        if (var3 == 3 && var4[2] > var5[2]) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 4:
                        if (var3 == 4 && var4[5] > var5[5] || var3 == 6 || var3 == 5) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 5:
                        if (var3 == 5 && var4[7] > var5[7]) {
                            var6 = true;
                            break label102;
                        }
                        break;
                    case 6:
                        if (var3 == 6 && var4[3] > var5[3] || var3 == 5) {
                            var6 = true;
                            break label102;
                        }
                }

                var6 = false;
            }

            if (!var6) {
                _u.p(GameMidlet.a_m6.Y, cx.G4);
                return;
            }
        }

        sx.D().U(this.RP);
        super.f_int = -1;
        super.J = null;
    }

    private void x(boolean var1) {
        ((di)this.Rz.elementAt(super.S)).l_boolean = var1;
        this.RP = this.m();
        this.RS = wj.k(this.RP);
        this.L(false);
    }

    private void z(int var1) {
        if (this.Rt == -1) {
            super.S += var1;
            if (super.S >= this.Rz.size()) {
                super.S = 0;
            }

            if (super.S < 0) {
                super.S = this.Rz.size() - 1;
                return;
            }
        } else {
            if (this.Rt > 0 || this.Rt < this.Rz.size() - 1) {
                di var2 = (di)this.Rz.elementAt(this.Rt + var1);
                this.Rz.setElementAt(this.Rz.elementAt(this.Rt), this.Rt + var1);
                this.Rz.setElementAt(var2, this.Rt);
                this.Rt += var1;
                super.S = this.Rt;
            }

            this.L(true);
        }
    }

    public final void l() {
        super.l();
        if (_u.a_boolean) {
            int var1 = this.Rz.size();
            if (this.Rz != null && var1 > 0) {
                if (vo.r_boolean && vo.S(this.RR - R_ / 2, this.Rx - RI / 2 - 30, super.t_int * (var1 - 1) + R_, RI + 15)) {
                    this.RK = true;
                    vo.r_boolean = false;
                    this.Rb = (vo.Gj - (this.RR - R_ / 2)) / super.t_int;
                    this.Rj = true;
                    super.S = this.Rb;
                }

                if (this.RK) {
                    var1 = vo.u();
                    int var2 = vo.Z();
                    if (vo.W) {
                        if (var2 > 10) {
                            this.x(true);
                        } else if (var2 < -10) {
                            this.x(false);
                        } else if (tn.h(var1) > 10) {
                            if (this.Rj) {
                                this.Rt = super.S;
                            }

                            this.Rj = false;
                            int var3 = (vo.u_int - (this.RR - R_ / 2)) / super.t_int;
                            if (super.S != var3) {
                                if (this.Rt != -1) {
                                    if (var3 < this.Rt) {
                                        this.z(-1);
                                    } else if (var3 > this.Rt) {
                                        this.z(1);
                                    }

                                    super.S = this.Rt;
                                    this.Rj = true;
                                    return;
                                }

                                this.Rj = false;
                            }

                            super.S = var3;
                            if (super.S < 0) {
                                super.S = 0;
                            }

                            if (super.S >= this.Rz.size()) {
                                super.S = this.Rz.size() - 1;
                            }

                            this.L(true);
                        }
                    }

                    if (vo.G8) {
                        this.RK = false;
                        this.Rt = -1;
                        if (tn.h(var1) <= 10 && tn.h(var2) <= 10) {
                            this.x(!((di)this.Rz.elementAt(super.S)).l_boolean);
                        }
                    }
                }
            }

            if (vo.g(6)) {
                this.z(1);
            } else if (vo.g(4)) {
                this.z(-1);
            }

            if (vo.g(2)) {
                if (this.Rt != -1) {
                    this.Rt = -1;
                    this.L(true);
                    return;
                }

                this.c_void();
                this.L(true);
            }

            if (vo.g(8)) {
                if (((di)this.Rz.elementAt(super.S)).l_boolean) {
                    this.c_void();
                    this.L(true);
                    return;
                }

                this.Rt = super.S;
                this.L(true);
            }
        }
    }

    public final void i() {
        super.i();
        di var1;
        int var2;
        if (_u.a_boolean && this.Rz != null && this.Rz.size() > 0) {
            for (int var3 = this.Rz.size() - 1; var3 >= 0 && (var2 = (var1 = (di)this.Rz.elementAt(var3)).Y()) != 1; var3--) {
                if (var2 == -1) {
                    var1.Q = false;
                }
            }
        }

        if (_u.W != 0L && (_u.r_long = System.currentTimeMillis()) > _u.W) {
            if (super.f_int == GameMidlet.a_m6.Y) {
                sx.D().c();
                super.f_int = -1;
            }

            _u.W = 0L;
        }

        if (!_u.a_boolean && !_u.Q3) {
            this.f();
            super.J = null;
        } else {
            if (this.Rt != -1) {
                super.X = null;
                super.J = null;
                if (vo.O == 0) {
                    super.g_li = this.RM;
                    return;
                }
            } else {
                if (_u.Qh) {
                    super.X = null;
                    super.g_li = _u.O;
                    super.J = null;
                } else if (super.f_int == GameMidlet.a_m6.Y) {
                    super.J = this.RX;
                    if (this.m().length > 0) {
                        if (this.RS != -1) {
                            super.g_li = _u.QP;
                        } else {
                            super.g_li = null;
                        }
                    } else {
                        super.g_li = null;
                    }
                } else {
                    super.J = null;
                    super.g_li = null;
                }

                _3 var7 = this;
                if (this.Re != null && this.R8) {
                    for (int var4 = 0; var4 < var7.Re.size(); var4++) {
                        di var5;
                        if ((var5 = (di)var7.Re.elementAt(var4)) != null) {
                            var2 = var5.Y();
                            if (var4 == var7.Re.size() - 1 && var2 == 0) {
                                var7.R8 = false;
                            }
                        }
                    }
                }
            }
        }
    }

    private void L(boolean var1) {
        if (this.Rz.size() > 0 && !var1) {
            int var2 = 12;
            if (vo.K && (var2 = (vo.N - R_ / 2) / this.Rz.size()) > R_ / 3 << 1) {
                var2 = R_ / 3 << 1;
            }

            super.t_int = (vo.N - 60) / this.Rz.size() + 1;
            if (super.t_int > var2) {
                super.t_int = var2;
            }

            if (super.t_int < 9) {
                super.t_int = 9;
            }

            if (vo.K) {
                super.t_int = var2;
            }

            this.RR = (vo.N - (super.t_int * this.Rz.size() + (R_ - super.t_int)) >> 1) + R_ / 2;
            if (this.RR < R_ / 2) {
                this.RR = R_ / 2;
            }
        }

        int var7 = this.Rz.size();
        int var3 = this.RR;

        for (int var4 = 0; var4 < var7; var4++) {
            di var5 = (di)this.Rz.elementAt(var4);
            int var6 = 0;
            if (var5.l_boolean) {
                var6 = -8 * (vo.O + 1);
            }

            var6 = this.Rx + var6;
            var5.N = var3;
            var5.J = var6;
            var5.a_int = tn.W(var5.Y, var5.k_int, var5.N, var5.J);
            if (var4 == this.Rt && !vo.K) {
                var5.J = var5.J + 8 * (vo.O + 1);
            }

            var3 += super.t_int;
            if (var1) {
                var5.Y = var5.N;
                var5.k_int = var5.J;
            }
        }
    }

    public final void y(Graphics var1) {
        super.v(var1);
        this.R(var1);
        boolean var2 = true;
        if ((_u.a_boolean || _u.Q3) && this.Re != null && this.Re.size() != 0) {
            Graphics var5 = var1;
            _3 var6 = this;
            int var7 = this.Re.size();

            for (int var8 = 0; var8 < var7; var8++) {
                di var9 = (di)var6.Re.elementAt(var8);
                if (vo.N < 150) {
                    var9.J(var5, false);
                } else if (var8 == var7 - 1) {
                    var9.C(var5);
                } else {
                    var9.c(var5);
                }
            }

            if (!this.R8) {
                this.R8 = true;
            }
        }

        if (_u.a_boolean || _u.Q3) {
            Graphics var14 = var1;
            _3 var15 = this;

            for (int var16 = 0; var16 < 4; var16++) {
                m6 var17;
                if ((var17 = (m6)_u.QS.elementAt(var16)).Y != -1) {
                    byte var19 = 0;
                    byte var10 = 0;
                    if (_u.I[var16] == 2) {
                        var19 = -80;
                    }

                    if (_u.I[var16] == 1) {
                        var10 = -10;
                    } else if (_u.I[var16] == 3) {
                        var10 = 10;
                    }

                    if (vo.N > 160) {
                        vo.p_mr
                            .R(
                                var14,
                                var17.R() + " " + cx.C(),
                                _u.l_taArr[_u.I[var16]].e_int + var10,
                                _u.l_taArr[_u.I[var16]].X + 5 + var19,
                                _u.l_taArr[_u.I[var16]].A
                            );
                    }

                    if (var17.Y == var15.f_int && var15.g_li != _u.O) {
                        String var18 = "";
                        if (_u.W != 0L) {
                            long var12 = (_u.r_long - _u.W) / lb_long;
                            var18 = var18 + -var12;
                        }

                        int var20 = _u.l_taArr[_u.I[var16]].e_int;
                        int var13 = _u.l_taArr[_u.I[var16]].X + 13 * _9.j_int;
                        if (_u.I[var16] == 2) {
                            var13 = var15.Rx - RI / 2 - 20 * _9.j_int;
                        }

                        w1.f(var20 - 10 * _9.j_int, var13, 20 * _9.j_int, _9.z_byte, 16776365, var14);
                        var14.setColor(332544);
                        var14.drawRect(var20 - 10 * _9.j_int, var13, 20 * _9.j_int, _9.z_byte);
                        vo.GO.R(var14, var18, var20, var13 + 1, 2);
                    }
                }
            }
        }

        if (_u.a_boolean) {
            this.g(var1);
        }

        if (_u.a_boolean || _u.Q3) {
            this.M(var1);
        }

        _u.f(var1);
        vo.U(var1);
        super.y(var1);
    }

    public final void R(Graphics var1) {
        for (int var2 = 0; var2 < _u.q_int; var2++) {
            m6 var3;
            if ((var3 = (m6)_u.QS.elementAt(var2)).Y != -1) {
                if (var3.Y != GameMidlet.a_m6.Y || !_u.a_boolean) {
                    var3.B(var1, var3.H, var3.G, false);
                }

                var3.d(var1, var3.H, var3.G);
                _u.F(var1, var3.H, var3.G - 50, var3);
            }
        }
    }

    private void g(Graphics var1) {
        if (_u.a_boolean && this.Rz != null && this.Rz.size() > 0) {
            int var2 = this.Rz.size();
            int var3 = 0;
            int var4 = 0;

            for (int var5 = 0; var5 < var2; var5++) {
                di var6 = (di)this.Rz.elementAt(var5);
                di var7;
                (var7 = new di((byte)-1, false)).Y = var6.Y;
                var7.k_int = var6.k_int;
                if (!var6.Q) {
                    var7 = (di)this.Rz.elementAt(var5);
                }

                if (vo.N < 150) {
                    var7.J(var1, false);
                } else if (var5 != var2 - 1 && var5 != this.Rt && !var6.l_boolean && var5 != this.Rt - 1 && (var7 == null || !var7.l_boolean)) {
                    if (super.t_int <= 14 && var7.Y == var7.N && var7.k_int == var7.J) {
                        var7.c(var1);
                    } else {
                        var7.u(var1);
                    }
                } else {
                    var7.C(var1);
                }

                if (var5 == super.S) {
                    var4 = var7.k_int - RI / 2 - 2 + (vo.v_int % 10 > 4 ? 2 : 0);
                    var3 = var7.Y - R_ / 2 + 5 * _9.j_int;
                }

                if (vo.O == 0 && var5 == this.Rt && vo.v_int % 10 > 6 && _9.j_int == 1) {
                    w1.j_t.L(0, var6.Y - 40, var6.k_int - 30, 0, var1);
                    w1.j_t.L(0, var6.Y - 10, var6.k_int - 30, 3, var1);
                }
            }

            if (vo.O == 0) {
                _w.S().wt_t.H(0, var3, var4, 0, 33, var1);
            }
        }
    }

    private void M(Graphics var1) {
        if (this.Ro != null && this.Ro.size() != 0) {
            int var2 = this.Ro.size();
            int var3;
            if ((var3 = (vo.N - 60) / var2 + 1) > 12) {
                var3 = 12;
            }

            int var4 = vo.f_int - (var3 * var2 >> 1) + 6;
            int var5 = (vo.m_int + vo.y_int) / 2;

            for (int var6 = 0; var6 < var2; var6++) {
                di var7;
                (var7 = (di)this.Ro.elementAt(var6)).Y = var4;
                var7.k_int = var5;
                var4 += var3 * _9.j_int;
                if (vo.N < 150) {
                    var7.J(var1, false);
                } else if (var6 == var2 - 1) {
                    var7.C(var1);
                } else {
                    var7.c(var1);
                }
            }
        }
    }

    public final void p(int var1, byte var2, Vector var3) {
        _j.V();
        this.o();
        super.C();
        _u.a_boolean = true;
        this.RQ = false;
        if (this.Rp && var1 == GameMidlet.a_m6.Y) {
            for (int var4 = 0; var4 < var3.size(); var4++) {
                if (((di)var3.elementAt(var4)).D == 0) {
                    this.RQ = true;
                    break;
                }
            }
        }

        this.Ro = null;
        this.Re = new Vector();
        this.RF = -1;
        this.R4 = new byte[0];
        _u.Qh = false;
        this.Rz = var3;
        f(var3);

        for (int var6 = 0; var6 < this.Rz.size(); var6++) {
            di var5;
            (var5 = (di)this.Rz.elementAt(var6)).Y = vo.f_int;
            var5.k_int = (vo.m_int + vo.y_int) / 2;
            var5.Q = true;
        }

        for (int var7 = 0; var7 < _u.q_int; var7++) {
            _u.QS.elementAt(var7);
        }

        _u.QL = var2;
        _u.W = System.currentTimeMillis() + (long)(var2 * 1000);
        if (var1 == GameMidlet.a_m6.Y) {
            super.J = this.RX;
        }

        m6 var8 = _u.j(var1);
        _u.s(var8.H + cx.Jo, 20, var8.Y);
        this.RF = -1;
        this.R4 = new byte[0];
        super.S = 2;
        super.f_int = var1;
        this.O();
        this.L(false);
    }

    public final void Y(int var1, byte[] var2, int var3) {
        this.RQ = false;
        if (var1 != -1) {
            int var4 = _u.Q(var1);
            var4 = _u.I[var4];
            byte[] var5 = var2;
            _3 var6 = this;
            int var7 = 0;
            int var8 = 0;
            switch (var4) {
                case 0:
                    var7 = vo.f_int;
                    var8 = -27;
                    break;
                case 1:
                    var7 = -10;
                    var8 = (vo.m_int + vo.y_int) / 2 - 20;
                    break;
                case 2:
                    var7 = vo.f_int;
                    var8 = vo.m_int + vo.y_int - 20;
                    var4 = this.Rz.size() - 1;

                    for (; var4 >= 0; var4--) {
                        di var9 = (di)var6.Rz.elementAt(var4);

                        for (int var10 = 0; var10 < var5.length; var10++) {
                            if (var9.D == var5[var10]) {
                                var7 = var9.Y;
                                var8 = var9.k_int;
                                break;
                            }
                        }
                    }
                    break;
                case 3:
                    var7 = vo.N + 10;
                    var8 = (vo.m_int + vo.y_int) / 2 - 20;
            }

            var4 = vo.f_int + tn.v_Random.nextInt(20);
            int var18 = vo.m_int / 2 - 20 * _9.j_int + tn.v_Random.nextInt(25);
            int var19 = var5.length;
            int var11;
            if ((var11 = (vo.N - 60) / var19 + 1) > 12) {
                var11 = 12;
            }

            int var12 = (var11 * var19 >> 1) + 6;
            var6.R8 = true;
            var6.Re = new Vector();
            var6.R4 = var5;

            for (int var13 = 0; var13 < var19; var13++) {
                di var14;
                (var14 = new di(var5[var13])).Y = var7 + var13 * var6.t_int;
                var14.k_int = var8;
                var14.N = var4 - var12;
                var14.J = var18;
                var12 -= var11 * _9.j_int;
                var6.Re.addElement(var14);
            }

            var6.RF = wj.k(var6.R4);
        }

        if (var1 == GameMidlet.a_m6.Y) {
            this.A(var2);
            super.S = 0;
            this.L(false);
        }

        super.f_int = var3;
        if (super.f_int == GameMidlet.a_m6.Y) {
            if (this.m().length == 0) {
                super.J = this.RX;
            } else {
                super.J = _u.QP;
            }
        } else {
            super.J = null;
        }

        if (_u.QL == 0) {
            _u.QL = 30;
        }

        _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
    }

    public final void D(int var1, int var2, boolean var3) {
        if (var3) {
            _j.V();
        }

        m6 var4;
        String var5;
        if ((var4 = _u.j(var1)).S.equals("")) {
            var5 = cx.J4;
        } else {
            var5 = cx.JT;
        }

        _u.s(var5, 60, var4.Y);
        super.f_int = var2;
        if (var3) {
            this.Re = new Vector();
            this.RF = -1;
            this.R4 = new byte[0];
        }

        if (super.f_int == GameMidlet.a_m6.Y) {
            if (this.m().length == 0) {
                super.J = this.RX;
            } else {
                super.J = _u.QP;
            }
        } else {
            super.J = null;
        }

        _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
    }

    public final void p(int var1, byte[] var2) {
        m6 var3 = _u.j(var1);
        wj.t(var2);
        this.Ro = new Vector();

        for (int var4 = 0; var4 < var2.length; var4++) {
            this.Ro.addElement(new di(var2[var4]));
        }

        if (var3 != null && var3.Y == var1 && this.Rz != null) {
            this.Rz.removeAllElements();
        }
    }

    public static void w(int var0, byte var1, int var2, int var3) {
        m6 var4;
        if ((var4 = _u.j(var0)) != null) {
            var4.g_boolean = false;
            if ((var3 = var4.kU + var3) < 0) {
                var3 = 0;
            }

            var4.G(var3);
            var4.L(var4.R() + var2);
            if (var4.Y == GameMidlet.a_m6.Y) {
                GameMidlet.a_m6.L(var4.R());
            }
        }

        _u.p(var0, cx.GU + (var1 + 1));
    }

    public static void y() {
        _u.Qh = true;
    }

    public final void c(String var1) {
        _u.s(var1, 100, GameMidlet.a_m6.Y);
        super.f_int = GameMidlet.a_m6.Y;
    }

    public static void Q() {
        _j.V();
        _u.a_boolean = false;
    }

    private void A(byte[] var1) {
        for (int var2 = this.Rz.size() - 1; var2 >= 0; var2--) {
            di var3 = (di)this.Rz.elementAt(var2);

            for (int var4 = 0; var4 < var1.length; var4++) {
                if (var3.D == var1[var4]) {
                    this.Rz.removeElementAt(var2);
                }
            }
        }
    }

    private byte[] m() {
        Vector var1 = new Vector();
        int var2 = this.Rz.size();

        for (int var3 = 0; var3 < var2; var3++) {
            di var4;
            if ((var4 = (di)this.Rz.elementAt(var3)).l_boolean) {
                var1.addElement(var4);
            }
        }

        int var6;
        byte[] var7 = new byte[var6 = var1.size()];

        for (int var5 = 0; var5 < var6; var5++) {
            var7[var5] = ((di)var1.elementAt(var5)).D;
        }

        wj.t(var7);
        return var7;
    }

    static {
        long var0 = 7692690087205289507L;
        long var10002 = 7692690087205289419L ^ var0;
        byte var10001 = -1;
        lb_long = var10002;
        tn.v_Random.setSeed(System.currentTimeMillis());
    }
}
