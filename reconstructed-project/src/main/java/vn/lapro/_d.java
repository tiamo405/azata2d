package vn.lapro;

import vn.lapro.GameMidlet;
import vn.lapro._6;
import vn.lapro._9;
import vn.lapro.__;
import vn.lapro._j;
import vn.lapro._k;
import vn.lapro._l;
import vn.lapro._u;
import vn.lapro.c2;
import vn.lapro.cs;
import vn.lapro.cx;
import vn.lapro.dm;
import vn.lapro.e7;
import vn.lapro.e_;
import vn.lapro.k9;
import vn.lapro.kn;
import vn.lapro.li;
import vn.lapro.m6;
import vn.lapro.m9;
import vn.lapro.mb;
import vn.lapro.mg;
import vn.lapro.qq;
import vn.lapro.qs;
import vn.lapro.qu;
import vn.lapro.r;
import vn.lapro.sa;
import vn.lapro.sr;
import vn.lapro.sx;
import vn.lapro.t;
import vn.lapro.ta;
import vn.lapro.tn;
import vn.lapro.tr;
import vn.lapro.vo;
import vn.lapro.w1;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _d extends _u {
    public static _d sI;
    private mg[][] sW = new mg[8][8];
    private int st_int;
    private int s__int;
    private int sh_int;
    private int sO;
    private int sY = -1;
    private int sX;
    private int sz_int;
    private byte sH = -1;
    private Vector sK = new Vector();
    private boolean sU = false;
    private boolean so_boolean = false;
    private li s0_li;
    private li sC;
    private t sr_t;
    private byte sd_byte;
    private int sl_int = 0;
    public int sJ = -1;
    private boolean sv_boolean = false;
    public boolean sb_boolean = false;
    private boolean se_boolean = false;
    private int[][] s6_intArr2 = new int[][]{
        {1, -2}, {1, -1}, {1, -1}, {1, 3}, {1, 2}, {1, 2}, new int[2], {0, -1}, {0, 1}, new int[2], {0, -1}, {0, 1}, {-1, 1}, {-1, 1}, {-1, -1}, {1, 1}
    };
    private int[][] sw_intArr2 = new int[][]{
        new int[2], {0, -1}, {0, 1}, new int[2], {0, -1}, {0, 1}, {1, 3}, {1, 2}, {1, 2}, {1, -2}, {1, -1}, {1, -1}, {-1, -1}, {1, 1}, {-1, 1}, {-1, 1}
    };
    private int[][] sc_intArr2 = new int[][]{{-1, -2}, new int[2], {1, 2}, new int[2], {-1, 1}, new int[2]};
    private int[][] su_intArr2 = new int[][]{new int[2], {-1, -2}, new int[2], {1, 2}, new int[2], {-1, 1}};
    private boolean sj_boolean = false;
    private int si_int;
    private Vector sp_Vector = new Vector();
    private boolean sx_boolean = false;
    private boolean ss_boolean = false;
    private e_ sG;
    private boolean sP;
    public static int s1_int = 0;
    public static boolean s8_boolean;
    public static boolean sn_boolean;
    public static int s4_int;
    public static int sE;
    public static boolean s2_boolean;

    public static _d D() {
        return sI == null ? (sI = new _d()) : sI;
    }

    public _d() {
        this.s0_li = new li(cx.dZ, 20);
        this.sC = new li(cx.JT, 21);
        cs.F("/dialLucky.av");
        this.sr_t = t.j("st", 11 * _9.j_int, 11 * _9.j_int);
        cs.V();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                li var5 = new li(cx.GB, 1);
                li var6 = new li(cx.B4, 2);
                int var3 = 0;

                for (int var4 = 0; var4 < _u.q_int; var4++) {
                    if (((m6)_u.QS.elementAt(var4)).Y != -1) {
                        var3++;
                    }
                }

                Vector var7 = new Vector();
                if (!r.V) {
                    var7.addElement(new li("Auto kim cương", 24));
                } else {
                    r.c();
                    if (!r.K()) {
                        var7.addElement(new li("Bán đá ngay", 22));
                    }
                }

                var7.addElement(new li(qu.F[2], 18));
                var7.addElement(new li(qu.F[3], new kn(2)));
                if (_u.Qp == GameMidlet.a_m6.Y && !_u.a_boolean) {
                    var7.addElement(var5);
                    if (var3 > 1) {
                        var7.addElement(var6);
                    }
                }

                if (var3 > 1) {
                    var7.addElement(new li(cx.BX, 3));
                }

                var7.addElement(new li(cx.dD, 4));
                var7.addElement(new li(cx.J4, 5));
                __.G().b(var7, 0);
                return;
            case 20:
                if (!this.sU) {
                    if (this.sO == -1 && super.g_li == this.s0_li && super.d_int == GameMidlet.a_m6.Y && !this.so_boolean) {
                        this.sO = this.sl_int;
                    } else {
                        this.sO = -1;
                    }
                }
            default:
                super.K(var1, var2);
                return;
            case 21:
                this.y();
                return;
            case 22:
        }
    }

    private void y() {
        sx var1 = sx.D();

        try {
            var1.s((byte)49);
        } catch (Exception var2) {
        }

        var1.U();
        super.d_int = -1;
        super.g_li = _u.x_li;
        super.J = null;
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 16:
                e_.w_boolean = !e_.w_boolean;
                return;
            case 17:
                this.d(0);
                sa.r().D(9);
                _l.Z = 1;
                vo.G0.k_boolean = false;
                m9.T = 685;
                m9.m_int = 56;
                sr.S().B(23, c2.X().e(20, 40));
                return;
            case 18:
                _k.D().j(6, -1);
                return;
            case 19:
                Vector var3;
                (var3 = new Vector()).addElement(new li(qu.S[0] + qu.v(s8_boolean), 20));
                var3.addElement(new li(qu.S[1] + qu.v(sn_boolean), 21));
                __.G().b(var3, 0);
                return;
            case 20:
                s8_boolean = !s8_boolean;
                return;
            case 21:
                sn_boolean = !sn_boolean;
                return;
            case 22:
                e7.Q = true;
                return;
            case 23:
                e7.w_boolean = !e7.w_boolean;
                return;
            case 24:
                vo.I("Chức năng auto kim cương chỉ kích hoạt được ở city map (chỗ đổi mật khẩu), button treo game");
                return;
            default:
                super.j(var1, var2);
        }
    }

    public final void K() {
        super.K();
        if (vo.T > 250) {
            this.sh_int = 24 * _9.j_int;
            this.sd_byte = (byte)(24 * _9.j_int);
        } else {
            this.sh_int = 16;
            this.sd_byte = 16;
        }

        this.si_int = 40 * _9.j_int;
        if (this.sH == -1 || !_u.a_boolean) {
            this.st_int = (vo.N - (this.sh_int << 3)) / 2;
        }

        this.s__int = this.sh_int / 2 + 2;
        if (vo.N < 160) {
            this.s__int = 0;
        }
    }

    public final void e(int var1, int var2, byte[][] var3) {
        _j.V();
        super.C();
        this.sv_boolean = false;
        super.d_int = var1;
        _u.QL = var2;
        super.g_li = null;
        super.J = null;
        this.sJ = -1;
        _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
        System.currentTimeMillis();
        if (GameMidlet.a_m6.Y == super.d_int) {
            this.se_boolean = true;
        }

        this.K();
        this.O();
        _u.a_boolean = true;
        this.sO = -1;
        this.W(var3);
        vo.p();
    }

    public final void O() {
        qq.W().f();
        int var1 = this.st_int;
        int var2 = this.sh_int << 3;
        if (vo.T < 250) {
            var2 = vo.N - 50;
            var1 = 25;
        }

        for (int var3 = 0; var3 < _u.q_int; var3++) {
            m6 var4;
            if ((var4 = (m6)_u.QS.elementAt(var3)).Y != -1) {
                if (var4.Y != GameMidlet.a_m6.Y) {
                    m9.M(var4);
                }

                var4.h_int = var4.G = vo.T - vo.y_int - _9.N / 2;
                if (var4.G < this.sh_int << 3 && (var1 = this.st_int - this.si_int - 15 * _9.j_int) < 0) {
                    var1 = 0;
                }

                if (vo.N < 160) {
                    var4.h_int = var4.G = vo.T - 10;
                }

                if (vo.O == 0 && vo.N > 200) {
                    var4.h_int = var4.G -= 10;
                }

                if (var4.Y == GameMidlet.a_m6.Y) {
                    this.sX = var1 + 15 * _9.j_int + this.si_int;
                    var4.V = var4.H = this.sX;
                    var4.r_byte = var4.T = 0;
                } else {
                    this.sz_int = var1 + var2 - 15 * _9.j_int - this.si_int;
                    var4.V = var4.H = this.sz_int;
                    var4.r_byte = var4.T = 2;
                }

                var4.k0_byte = 0;
                var4.B((byte)0);
                var4.H(var4.w_byte);
            }
        }
    }

    private void W(byte[][] var1) {
        this.so_boolean = true;

        for (int var2 = 7; var2 >= 0; var2--) {
            int var3 = 20;

            for (int var4 = 7; var4 >= 0; var4--) {
                this.sW[var2][var4] = new mg(var4 * this.sh_int, var2 * this.sh_int, var1[var2][var4]);
                this.sW[var2][var4].f_int = this.sW[var2][var4].G;
                this.sW[var2][var4].v_int = -var3;
                var3--;
                this.sW[var2][var4].Z = true;
                this.sW[var2][var4].G = -(var4 * this.sh_int + 24);
            }
        }
    }

    public final void i() {
        int n2;
        int n3;
        super.i();
        if (!_u.a_boolean && !_u.Q3) {
            if (e7.X == 0L) {
                e7.X = System.currentTimeMillis();
            }
            if (r.V && e_.w_boolean && e7.X != 0L && System.currentTimeMillis() - e7.X > 60000L && !e7.i_boolean) {
                e7.i_boolean = true;
            }
            this.f();
            return;
        }
        e7.X = System.currentTimeMillis();
        if (_u.W != 0L && (_u.r_long = System.currentTimeMillis()) > _u.W) {
            _u.W = 0L;
            if (this.d_int == GameMidlet.a_m6.Y && this.g_li == this.s0_li) {
                this.y();
            }
        }
        int n4 = 0;
        int n5 = 0;
        for (n3 = 63; n3 >= 0; --n3) {
            int n6;
            if (this.sW[n3 / 8][n3 % 8] == null || this.sW[n3 / 8][n3 % 8].b_byte != 1) continue;
            mg mg2 = this.sW[n3 / 8][n3 % 8];
            if (mg2.H == mg2.q_short && mg2.G == mg2.X) {
                n6 = -1;
            } else if (Math.abs((mg2.q_short - mg2.H) / 2) <= 1 && Math.abs((mg2.X - mg2.G) / 2) <= 1) {
                mg2.H = mg2.q_short;
                mg2.G = mg2.X;
                n6 = 0;
            } else {
                int n7;
                if (mg2.H != mg2.q_short) {
                    mg2.H += (mg2.q_short - mg2.H) / 2;
                }
                if (mg2.G != mg2.X) {
                    mg2.G += (mg2.X - mg2.G) / 2;
                }
                n6 = n7 = tn.W(mg2.H, mg2.G, mg2.q_short, mg2.X) <= mg2.u_short / 5 ? 2 : 1;
            }
            if (n6 == -1) {
                this.sW[n3 / 8][n3 % 8].b_byte = 0;
                n5 = 1;
                continue;
            }
            n4 = 1;
        }
        if (n5 != 0 && this.sU) {
            if (!this.s(this.sl_int) && !this.s(this.sO)) {
                n3 = this.sl_int;
                this.sl_int = this.sO;
                this.sO = n3;
                this.B();
                this.g_li = this.s0_li;
                this.J = this.sC;
            } else if (this.d_int == GameMidlet.a_m6.Y) {
                sx.D().m(this.sO, this.sl_int);
            }
            this.sU = false;
            this.sO = -1;
        }
        if (n4 == 0) {
            n3 = 0;
            for (int i2 = 63; i2 >= 0; --i2) {
                if (this.sW[i2 / 8][i2 % 8] == null || !this.sW[i2 / 8][i2 % 8].Z) continue;
                mg mg3 = this.sW[i2 / 8][i2 % 8];
                this.sW[i2 / 8][i2 % 8].H = mg3.H + this.sW[i2 / 8][i2 % 8].Y;
                if (this.sW[i2 / 8][i2 % 8].Y > 1 || this.sW[i2 / 8][i2 % 8].Y < -1) {
                    mg3 = this.sW[i2 / 8][i2 % 8];
                    n4 = mg3.Y;
                    n5 = this.sW[i2 / 8][i2 % 8].Y;
                    mg3.Y = n4 - n5 / tn.h(this.sW[i2 / 8][i2 % 8].Y);
                }
                mg3 = this.sW[i2 / 8][i2 % 8];
                this.sW[i2 / 8][i2 % 8].G = mg3.G + this.sW[i2 / 8][i2 % 8].v_int;
                mg3 = this.sW[i2 / 8][i2 % 8];
                mg3.v_int += 2;
                if (this.sW[i2 / 8][i2 % 8].G >= this.sW[i2 / 8][i2 % 8].f_int) {
                    this.sW[i2 / 8][i2 % 8].G = this.sW[i2 / 8][i2 % 8].f_int;
                    this.sW[i2 / 8][i2 % 8].Z = false;
                    continue;
                }
                n3 = 1;
            }
            if (n3 == 0 && this.so_boolean) {
                if (this.d_int == GameMidlet.a_m6.Y) {
                    if (!this.se_boolean) {
                        if (this.ss_boolean) {
                            this.T();
                        }
                    } else if (this.V_boolean()) {
                        this.g_li = this.s0_li;
                        this.J = this.sC;
                        this.sP = true;
                    } else {
                        sx.D().E();
                    }
                    this.se_boolean = false;
                }
                this.so_boolean = false;
            }
        }
        if (this.sY != -1) {
            if (this.sY % 10 == 0) {
                _d _d2 = this;
                for (int i3 = 4 - this.sY / 10; i3 < 4 + _d2.sY / 10; ++i3) {
                    for (int i4 = 4 - _d2.sY / 10; i4 < 4 + _d2.sY / 10; ++i4) {
                        _d2.o(_d2.sW[i3][i4].H + 12, _d2.sW[i3][i4].G + 12, _d2.sW[i3][i4].C);
                        _d2.sW[i3][i4].C = (short)-1;
                    }
                }
            }
            this.sY += 2;
            if (this.sY >= 50) {
                this.H();
                this.sY = -1;
            }
        }
        for (n2 = 0; n2 < this.sK.size(); ++n2) {
            int n8;
            mg mg4 = (mg)this.sK.elementAt(n2);
            if (mg4.J > 0) {
                ++mg4.J;
                if (mg4.J == 3) {
                    this.sK.removeElement(mg4);
                    continue;
                }
            }
            if (!mg4.Z) {
                n8 = tn.q(mg4.q_short - mg4.H, -(mg4.X - mg4.G));
                if (tn.h(n8 - mg4.v_int) > 10) {
                    mg4.v_int -= mg4.p_short * mg4.b_byte;
                    mg4.v_int = tn.G(mg4.v_int);
                } else {
                    mg4.v_int = n8;
                    mg4.o_byte = (byte)(mg4.o_byte + 2);
                }
                if (mg4.f_int >= 4) {
                    mg4.f_int = 0;
                }
                ++mg4.f_int;
                byte by = mg4.o_byte;
                n4 = by;
                n5 = by * tn.L(mg4.v_int) >> 10;
                byte by2 = mg4.o_byte;
                n4 = by2;
                n8 = -(by2 * tn.V(mg4.v_int)) >> 10;
                if (tn.W(mg4.H, mg4.G, mg4.q_short, mg4.X) >= mg4.o_byte) {
                    mg4.H += n5;
                    mg4.G += n8;
                    continue;
                }
                this.sK.removeElement(mg4);
                continue;
            }
            mg4.H += mg4.Y;
            if (mg4.Y > 1 || mg4.Y < -1) {
                n8 = mg4.Y;
                n4 = mg4.Y;
                mg4.Y = n8 - n4 / tn.h(mg4.Y);
            }
            mg4.G += mg4.v_int;
            ++mg4.v_int;
            if (mg4.b_byte == 1 && mg4.f_int < 19) {
                ++mg4.f_int;
            }
            if (mg4.G + this.s__int <= vo.m_int) continue;
            this.sK.removeElement(mg4);
        }
        for (n2 = 0; n2 < 2; ++n2) {
            int n9;
            m6 m62 = (m6)_u.QS.elementAt(n2);
            if (m62.M == -1 && tn.h(m62.V - m62.H) < 10) {
                if (this.sH == -2) {
                    this.sH = (byte)-1;
                    m62.M = 0;
                    if (m62.Y == this.sJ) {
                        m62.Z((byte)10);
                        m62.U(10);
                    } else {
                        m62.w_byte = 0;
                        if (this.sJ != -1) {
                            m62.U(9);
                        }
                    }
                    this.sb_boolean = false;
                    if (m62.Y == GameMidlet.a_m6.Y) {
                        m62.r_byte = 0;
                    }
                } else if (m62.M == -1) {
                    if (m62.L && vo.v_int % 6 == 3) {
                        this.R(m62.H, m62.G - m62.p_short, 0);
                    }
                    if (this.sH != -1) {
                        if (this.sH >= 0) {
                            this.sH = (byte)(this.sH - 1);
                            if (this.sH == -1) {
                                this.sH = (byte)-2;
                                m62.V = m62.Y == GameMidlet.a_m6.Y ? this.sX : this.sz_int;
                            }
                        }
                    } else {
                        for (n9 = 0; n9 < 2; ++n9) {
                            m6 m63 = (m6)_u.QS.elementAt(n9);
                            if (m63.Y == m62.Y) continue;
                            m63.U(20);
                            m63.w_byte = (byte)4;
                            m63.Z = true;
                            m62.Z = true;
                        }
                        this.sH = (byte)20;
                        if (this.sb_boolean) {
                            this.sH = (byte)30;
                        }
                    }
                }
            }
            if (m62.kR > 0) {
                n9 = m62.j_short / 100 + 1;
                if (m62.kR - n9 < 0) {
                    n9 = m62.kR;
                }
                m62.kR = (short)(m62.kR - n9);
                m62.k9_short = (short)(m62.k9_short + n9);
            } else if (m62.kR < 0) {
                n9 = m62.j_short / 100 + 1;
                if (m62.kR + n9 > 0) {
                    n9 = -m62.kR;
                }
                m62.k9_short = (short)(m62.k9_short - n9);
                m62.kR = (short)(m62.kR + n9);
            }
            if (m62.kN > 0) {
                n9 = m62.j_short / 100 + 1;
                if (m62.kN - n9 < 0) {
                    n9 = m62.kN;
                }
                m62.kN = (short)(m62.kN - n9);
                m62.c_short = (short)(m62.c_short + n9);
                continue;
            }
            if (m62.kN >= 0) continue;
            n9 = m62.j_short / 100 + 1;
            if (m62.kN + n9 > 0) {
                n9 = -m62.kN;
            }
            m62.c_short = (short)(m62.c_short - n9);
            m62.kN = (short)(m62.kN + n9);
        }
        for (n2 = 0; n2 < this.sp_Vector.size(); ++n2) {
            mg mg5 = (mg)this.sp_Vector.elementAt(n2);
            --mg5.J;
            if (mg5.J > 0) continue;
            this.sp_Vector.removeElement(mg5);
        }
        if (e_.w_boolean && this.sP) {
            this.sG = new e_(this.sW);
            if (this.sG.N() != -1) {
                this.sl_int = this.sG.K();
                this.sO = this.sG.N();
                this.so_boolean = false;
                this.B();
            } else {
                this.y();
            }
            this.sP = false;
        }
    }

    private boolean V_boolean() {
        for (int var1 = 0; var1 < 8; var1++) {
            for (int var2 = 0; var2 < 8; var2++) {
                for (int var3 = 0; var3 < this.s6_intArr2.length; var3++) {
                    if (var1 + this.sw_intArr2[var3][0] >= 0
                        && var1 + this.sw_intArr2[var3][0] < 8
                        && var1 + this.sw_intArr2[var3][1] >= 0
                        && var1 + this.sw_intArr2[var3][1] < 8
                        && var2 + this.s6_intArr2[var3][0] >= 0
                        && var2 + this.s6_intArr2[var3][0] < 8
                        && var2 + this.s6_intArr2[var3][1] >= 0
                        && var2 + this.s6_intArr2[var3][1] < 8
                        && this.sW[var1][var2].C == this.sW[var1 + this.sw_intArr2[var3][0]][var2 + this.s6_intArr2[var3][0]].C
                        && this.sW[var1][var2].C == this.sW[var1 + this.sw_intArr2[var3][1]][var2 + this.s6_intArr2[var3][1]].C) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private void o(int var1, int var2, int var3) {
        m6 var4;
        if (var3 != -1 && (var4 = _u.j(super.d_int)) != null) {
            int var5 = 0;
            int var6 = 0;
            switch (var3) {
                case 0:
                    this.R(var1 + this.st_int, var2 + this.s__int, 0);
                    return;
                case 1:
                    var5 = var4.H;
                    var6 = var4.G - var4.p_short / 2;
                    if (var4.kx_short > 0) {
                        if (var4.Y == GameMidlet.a_m6.Y) {
                            var5 = this.sX - 20 - 7;
                        } else {
                            var5 = this.sz_int + 7 + 20;
                        }

                        var6 = var4.G - 22;
                    }
                    break;
                case 2:
                    if (var4.Y == GameMidlet.a_m6.Y) {
                        var5 = this.sX - 20 - this.si_int + var4.k9_short * this.si_int / var4.j_short;
                    } else {
                        var5 = this.sz_int + (this.si_int - var4.k9_short * this.si_int / var4.j_short) + 20 - var4.k9_short * this.si_int / var4.j_short;
                    }

                    var6 = var4.G - 2 - 10 * _9.j_int;
                    break;
                case 3:
                    if (var4.Y == GameMidlet.a_m6.Y) {
                        var5 = this.sX - 20 - this.si_int + var4.c_short * this.si_int / var4.u_short;
                    } else {
                        var5 = this.sz_int + (this.si_int - var4.c_short * this.si_int / var4.u_short) + 20 - var4.k9_short * this.si_int / var4.j_short;
                    }

                    var6 = var4.G - 5 * _9.j_int;
                    break;
                case 4:
                    this.R(var1 + this.st_int, var2 + this.s__int, 4);
                    return;
                case 5:
                    return;
            }

            mg var10;
            (var10 = new mg(var1 + this.st_int, var2 + this.s__int)).J = 1;
            this.sK.addElement(var10);

            for (int var11 = 0; var11 < (var3 != 1 ? 3 : 1); var11++) {
                mg var7;
                (var7 = new mg(var1 + this.st_int, var2 + this.s__int)).u_short = (short)var3;
                var7.f_int = tn.W(3);
                int var8 = tn.q(var5 - var1, -(var6 - var2));
                var7.Y = var8;
                var7.b_byte = (byte)tn.p(-1, 1);
                var7.v_int = tn.G(var7.Y + var7.b_byte * 90);
                var8 = 10 * tn.L(var7.v_int) >> 10;
                int var9 = -(10 * tn.V(var7.v_int)) >> 10;
                var7.q_short = (short)var5;
                var7.X = (short)var6;
                var7.H += var8;
                var7.G += var9;
                var7.f_int = 0;
                var7.o_byte = (byte)(tn.W(4) + 4);
                var7.p_short = (short)(10 + tn.W(5));
                this.sK.addElement(var7);
            }
        }
    }

    private void R(int var1, int var2, int var3) {
        if (var3 != -1) {
            mg var4;
            (var4 = new mg(var1, var2)).J = 1;
            this.sK.addElement(var4);

            for (int var7 = 0; var7 < 3; var7++) {
                int var5 = tn.p(-1, 1);
                mg var6;
                (var6 = new mg(var1, var2)).Z = true;
                var6.f_int = tn.W(3);
                var6.Y = var5 * (tn.W(100) / 10);
                var6.v_int = -tn.W(100) / 10;
                var6.o_byte = (byte)var3;
                var6.b_byte = 1;
                var6.J = 0;
                this.sK.addElement(var6);
            }
        }
    }

    private boolean s(int var1) {
        if (this.sO != -1 && !this.so_boolean) {
            for (int var2 = 0; var2 < this.sc_intArr2.length; var2++) {
                if (var1 / 8 + this.su_intArr2[var2][0] >= 0
                    && var1 / 8 + this.su_intArr2[var2][0] < 8
                    && var1 / 8 + this.su_intArr2[var2][1] >= 0
                    && var1 / 8 + this.su_intArr2[var2][1] < 8
                    && var1 % 8 + this.sc_intArr2[var2][0] >= 0
                    && var1 % 8 + this.sc_intArr2[var2][0] < 8
                    && var1 % 8 + this.sc_intArr2[var2][1] >= 0
                    && var1 % 8 + this.sc_intArr2[var2][1] < 8
                    && this.sW[var1 / 8][var1 % 8].C == this.sW[var1 / 8 + this.su_intArr2[var2][0]][var1 % 8 + this.sc_intArr2[var2][0]].C
                    && this.sW[var1 / 8][var1 % 8].C == this.sW[var1 / 8 + this.su_intArr2[var2][1]][var1 % 8 + this.sc_intArr2[var2][1]].C) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public final void l() {
        super.l();
        if (vo.r_boolean && vo.S(this.st_int, this.s__int, this.sh_int << 3, this.sh_int << 3) && this.sO == -1) {
            vo.r_boolean = false;
            this.sj_boolean = true;
            int var1 = (vo.u_int - this.st_int) / this.sh_int;
            int var2 = (vo.D - this.s__int) / this.sh_int;
            this.sl_int = (var2 << 3) + var1;
        }

        if (!this.sU && !this.so_boolean && super.g_li == this.s0_li && super.g_li != _u.x_li && this.sj_boolean) {
            if (vo.W) {
                int var3 = vo.u();
                int var4 = vo.Z();
                if (var3 < -this.sh_int / 2) {
                    if (this.sl_int % 8 < 7) {
                        this.sO = this.sl_int++;
                        this.sj_boolean = false;
                        this.B();
                    }
                } else if (var3 > this.sh_int / 2) {
                    if (this.sl_int % 8 > 0) {
                        this.sO = this.sl_int--;
                        this.sj_boolean = false;
                        this.B();
                    }
                } else if (var4 < -this.sh_int / 2) {
                    if (this.sl_int / 8 < 7) {
                        this.sO = this.sl_int;
                        this.sl_int += 8;
                        this.sj_boolean = false;
                        this.B();
                    }
                } else if (var4 > this.sh_int / 2 && this.sl_int >= 8) {
                    this.sO = this.sl_int;
                    this.sl_int -= 8;
                    this.sj_boolean = false;
                    this.B();
                }
            }

            if (vo.G8) {
                vo.G8 = false;
                this.sj_boolean = false;
            }
        }

        if (_u.a_boolean && super.g_li != _u.x_li) {
            if (vo.g(2)) {
                if (!this.sU && !this.so_boolean) {
                    if (this.sl_int >= 8) {
                        this.sl_int -= 8;
                    }

                    this.B();
                    return;
                }
            } else if (vo.g(4)) {
                if (!this.sU && !this.so_boolean) {
                    if (this.sl_int % 8 > 0) {
                        this.sl_int--;
                    }

                    this.B();
                    return;
                }
            } else if (vo.g(6)) {
                if (!this.sU && !this.so_boolean) {
                    if (this.sl_int % 8 < 7) {
                        this.sl_int++;
                    }

                    this.B();
                    return;
                }
            } else if (vo.g(8) && !this.sU && !this.so_boolean) {
                if (this.sl_int / 8 < 7) {
                    this.sl_int += 8;
                }

                this.B();
            }
        }
    }

    private void B() {
        if (this.sO != -1 && !this.so_boolean) {
            super.g_li = _u.x_li;
            super.J = null;
            this.sU = true;
            this.sj_boolean = false;
            mg var1 = this.sW[this.sl_int / 8][this.sl_int % 8];
            mg var2 = this.sW[this.sO / 8][this.sO % 8];
            int var3 = var1.H;
            int var4 = var1.G;
            short var5 = var1.C;
            var1.H = var2.H;
            var1.G = var2.G;
            var1.C = var2.C;
            var2.H = var3;
            var2.G = var4;
            var2.C = var5;
            var2.b_byte = 1;
            var1.b_byte = 1;
        }
    }

    private void T() {
        boolean var1 = false;

        for (int var2 = 0; var2 < 64; var2++) {
            if (this.sW[var2 / 8][var2 % 8].C != -2) {
                int var3 = 0;

                for (int var4 = var2 + 1;
                    var4 % 8 < 8 && var4 < 64 && var4 / 8 == var2 / 8 && this.sW[var2 / 8][var2 % 8].C == this.sW[var4 / 8][var4 % 8].C;
                    var4++
                ) {
                    var3++;
                }

                if (var3 > 1) {
                    for (int var6 = var2; var6 < var2 + var3 + 1; var6++) {
                        this.sW[var6 / 8][var6 % 8].j_boolean = true;
                        var1 = true;
                    }
                }

                var3 = 0;

                for (int var7 = var2 + 8; var7 < 64 && var7 % 8 == var2 % 8 && this.sW[var2 / 8][var2 % 8].C == this.sW[var7 / 8][var7 % 8].C; var7 += 8) {
                    var3++;
                }

                if (var3 > 1) {
                    for (int var8 = var2; var8 < var2 + (var3 + 1 << 3); var8 += 8) {
                        this.sW[var8 / 8][var8 % 8].j_boolean = true;
                        var1 = true;
                    }
                }
            }
        }

        if (var1) {
            sx.D().r(this.sW);
        } else {
            if (this.sx_boolean) {
                this.sx_boolean = false;
                this.y();
            }
        }
    }

    private void H() {
        for (int var1 = 0; var1 < 8; var1++) {
            for (int var2 = 7; var2 >= 0; var2--) {
                if (this.sW[((var2 << 3) + var1) / 8][((var2 << 3) + var1) % 8].C == -1) {
                    int var3 = (var2 << 3) + var1;
                    int var4 = 4;
                    _d var5 = this;
                    this.so_boolean = true;

                    for (int var6 = var3; var6 / 8 > 0; var6 -= 8) {
                        var5.sW[var6 / 8][var6 % 8].C = var5.sW[(var6 - 8) / 8][(var6 - 8) % 8].C;
                        var5.sW[var6 / 8][var6 % 8].f_int = var6 / 8 * var5.sh_int;
                        if (!var5.sW[var6 / 8][var6 % 8].Z) {
                            var5.sW[var6 / 8][var6 % 8].v_int = -var4;
                            var4++;
                            var5.sW[var6 / 8][var6 % 8].Z = true;
                        }

                        var5.sW[var6 / 8][var6 % 8].G = var5.sW[(var6 - 8) / 8][(var6 - 8) % 8].G;
                    }

                    var5.sW[0][var3 % 8].C = -2;
                    var5.sW[0][var3 % 8].f_int = 0;
                    if (!var5.sW[0][var3 % 8].Z) {
                        var5.sW[0][var3 % 8].v_int = -var4;
                        var5.sW[0][var3 % 8].Z = true;
                        var5.sW[0][var3 % 8].G = 0;
                    }

                    var5.sW[0][var3 % 8].G -= 24;
                    var2++;
                }
            }
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
    }

    public final void v(Graphics graphics) {
        int n2;
        super.v(graphics);
        if (!_u.a_boolean) {
            this.R(graphics);
            return;
        }
        vo.U(graphics);
        Graphics graphics2 = graphics;
        _d _d2 = this;
        graphics.translate(this.st_int, this.s__int);
        if (k9.I((short)876).T != -1) {
            for (int i2 = 0; i2 < _d2.sp_Vector.size(); ++i2) {
                mg mg2 = (mg)_d2.sp_Vector.elementAt(i2);
                n2 = i2 * 17 - _d2.sh_int / 2 + 8;
                if (mg2.f_int != GameMidlet.a_m6.Y) {
                    n2 = (_d2.sh_int << 3) - i2 * 17 + _d2.sh_int / 2 - 8;
                }
                int n3 = mg2.C << 4;
                int n4 = (_d2.sh_int << 3) + _d2.sh_int;
                graphics2.drawRegion(k9.I((short)876).g_Image, 0, n3, 16, 16, 0, n2, n4, 3);
                vo.p_mr.R(graphics2, String.valueOf(mg2.o_byte), n2, (_d2.sh_int << 3) + _d2.sh_int - _9.N / 2, 2);
            }
        }
        graphics2.setClip(-_d2.sh_int / 2, -_d2.sh_int / 2, (_d2.sh_int << 3) + _d2.sh_int, (_d2.sh_int << 3) + _d2.sh_int);
        if (_d2.sl_int >= 0 && _d2.sW[_d2.sl_int / 8][_d2.sl_int % 8] != null && (_d2.d_int != GameMidlet.a_m6.Y || vo.v_int % 10 != 5)) {
            qs qs2 = k9.I((short)(vo.T > 250 ? 878 : 879));
            if (qs2.T != -1) {
                graphics2.drawRegion(qs2.g_Image, 0, (_d2.sO != -1 && vo.v_int % 6 < 3 ? 1 : 0) * _d2.sh_int, _d2.sh_int, _d2.sh_int, 0, _d2.sW[_d2.sl_int / 8][_d2.sl_int % 8].H, _d2.sW[_d2.sl_int / 8][_d2.sl_int % 8].G, 0);
            }
        }
        qs qs3 = k9.I((short)(vo.T > 250 ? 875 : 876));
        if (qs3.T != -1) {
            for (int i3 = 0; i3 < 8; ++i3) {
                for (n2 = 0; n2 < 8; ++n2) {
                    if (_d2.sW[i3][n2] == null || _d2.sW[i3][n2].C < 0) continue;
                    graphics2.drawRegion(qs3.g_Image, 0, _d2.sW[i3][n2].C * _d2.sd_byte, _d2.sd_byte, _d2.sd_byte, 0, _d2.sW[i3][n2].H, _d2.sW[i3][n2].G, 0);
                }
            }
        }
        vo.U(graphics);
        if (vo.N > 160) {
            this.R(graphics);
        }
        this.l(graphics);
        vo.U(graphics);
        String string = "";
        if (_u.W != 0L) {
            long l10 = (_u.r_long - _u.W) / 1000L;
            string = string + -l10;
        }
        if (!s2_boolean) {
            vo.GA.R(graphics, "KCX: " + sE + " - NHB: " + s4_int, this.st_int + (this.sh_int << 3) / 2, this.s__int + (this.sh_int << 3) + vo.h_mr.n() - 15, 2);
        } else {
            vo.GA.R(graphics, "R\u01b0\u01a1ng \u0111\u00e3 \u0111\u1ea7y", this.st_int + (this.sh_int << 3) / 2, this.s__int + (this.sh_int << 3) + vo.h_mr.n() - 15, 2);
        }
        vo.h_mr.R(graphics, string, this.st_int + (this.sh_int << 3) / 2, this.s__int + (this.sh_int << 3) + vo.h_mr.n() + 2, 2);
        this.S(graphics);
        tr.S(graphics);
    }

    public final void B(Graphics var1) {
        var1.setClip(this.st_int - this.sh_int / 2, this.s__int - this.sh_int / 2, (this.sh_int << 3) + this.sh_int + 1, (this.sh_int << 3) + this.sh_int + 1);

        for (int var2 = 0; var2 < 10; var2++) {
            for (int var3 = 0; var3 < 10; var3++) {
                if (var3 % 2 == var2 % 2) {
                    var1.setColor(5197647);
                } else {
                    var1.setColor(2697513);
                }

                var1.fillRect(this.st_int - this.sh_int + var2 * this.sh_int, this.s__int + var3 * this.sh_int - this.sh_int, this.sh_int, this.sh_int);
            }
        }

        var1.setColor(0);
        var1.drawRect(this.st_int - this.sh_int / 2, this.s__int - this.sh_int / 2, (this.sh_int << 3) + this.sh_int, (this.sh_int << 3) + this.sh_int);
        var1.drawRect(
            this.st_int - this.sh_int / 2 + 1, this.s__int - this.sh_int / 2 + 1, (this.sh_int << 3) + this.sh_int - 2, (this.sh_int << 3) + this.sh_int - 2
        );
    }

    private void l(Graphics graphics) {
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < 2; ++i2) {
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            m6 m62 = (m6)_u.QS.elementAt(i2);
            if (this.sH != -1 && m62.M == -1 && m62.w_byte == 0) {
                qs qs2 = k9.I((short)(this.sb_boolean ? 882 : 881));
                if (qs2.T != -1) {
                    graphics.drawRegion(qs2.g_Image, 0, 48 * _9.j_int * (vo.v_int % 6 < 3 ? 0 : 1), 48 * _9.j_int, 48 * _9.j_int, 0, m62.H, m62.G - m62.p_short / 2, 3);
                }
            }
            if (m62.Y == GameMidlet.a_m6.Y) {
                n10 = this.sX - (10 + 10 * _9.j_int + this.si_int);
                n2 = 0;
                n9 = 0;
                n8 = 0;
                n3 = 0;
                n7 = -2;
                n6 = 1;
                n5 = this.si_int - 7;
                n4 = this.si_int - 16 * _9.j_int;
                if (vo.N > 160) {
                    vo.p_mr.R(graphics, m62.R() + " " + cx.C(), n10 + this.si_int, m62.G, 1);
                }
            } else {
                n10 = this.sz_int + 10 + 10 * _9.j_int;
                n2 += this.si_int - m62.k9_short * this.si_int / m62.j_short;
                n3 += this.si_int - m62.c_short * this.si_int / m62.u_short;
                n8 = this.si_int - (m62.k9_short + m62.kR) * this.si_int / m62.j_short;
                n9 = this.si_int - (m62.c_short + m62.kN) * this.si_int / m62.u_short;
                n7 = this.si_int + 2;
                n5 = 8;
                n6 = 0;
                n4 = 16 * _9.j_int;
                if (vo.N > 160) {
                    vo.p_mr.R(graphics, m62.R() + " " + cx.C(), n10, m62.G, 0);
                }
            }
            vo.p_mr.R(graphics, String.valueOf(m62.k9_short), n10 + n7, m62.G - (_9.N << 1) + 3 * _9.j_int - _9.N / 2, n6);
            vo.p_mr.R(graphics, String.valueOf(m62.c_short), n10 + n7, m62.G - _9.N + 3 * _9.j_int - _9.N / 2, n6);
            if (m62.kx_short > 0 && m62.ky_byte <= 0 || m62.ky_byte > 0 && vo.v_int % 6 < 3) {
                k9.J(graphics, 880, n10 + n5, m62.G - _9.N * 3, 3);
                vo.p_mr.R(graphics, String.valueOf(m62.kx_short), n10 + n4, m62.G - _9.N * 3 - _9.N / 2, n6);
                if (m62.ky_byte > 0) {
                    m62.ky_byte = (byte)(m62.ky_byte - 1);
                }
            }
            if (m62.kR != 0 && vo.v_int % 6 >= 3) {
                graphics.setColor(0x1D1E1E);
            } else {
                graphics.setColor(0);
            }
            graphics.fillRect(n10, m62.G - (_9.N << 1), this.si_int, 6 * _9.j_int);
            graphics.fillRect(n10, m62.G - _9.N, this.si_int, 6 * _9.j_int);
            if (m62.kR > 0) {
                graphics.setColor(16583178);
                graphics.fillRect(n10 + n8, m62.G - 4 - 10 * _9.j_int, (m62.k9_short + m62.kR) * this.si_int / m62.j_short, 6 * _9.j_int);
            }
            if (m62.kR != 0 && vo.v_int % 6 >= 3) {
                graphics.setColor(0xFF5959);
            } else {
                graphics.setColor(0xFF0000);
            }
            graphics.fillRect(n10 + n2, m62.G - (_9.N << 1), m62.k9_short * this.si_int / m62.j_short, 6 * _9.j_int);
            graphics.setColor(14137273);
            graphics.drawRect(n10, m62.G - (_9.N << 1), this.si_int, 6 * _9.j_int);
            graphics.drawRect(n10, m62.G - _9.N, this.si_int, 6 * _9.j_int);
            if (m62.kN > 0) {
                graphics.setColor(3771903);
                graphics.fillRect(n10 + n9, m62.G - _9.N + 1, (m62.c_short + m62.kN) * this.si_int / m62.u_short, 6 * _9.j_int - 1);
            }
            if ((m62.kN != 0 || m62.L) && vo.v_int % 6 >= 3) {
                graphics.setColor(6799871);
            } else {
                graphics.setColor(299247);
            }
            graphics.fillRect(n10 + n3, m62.G - _9.N + 1, m62.c_short * this.si_int / m62.u_short, 6 * _9.j_int - 1);
        }
    }

    private void S(Graphics var1) {
        for (int var2 = 0; var2 < this.sK.size(); var2++) {
            mg var3;
            if ((var3 = (mg)this.sK.elementAt(var2)).J > 0) {
                k9.J(var1, 877, var3.H, var3.G, 3);
            } else if (var3.Z) {
                this.sr_t.H(var3.f_int / 5, var3.H, var3.G, 0, 3, var1);
            } else if (var3.o_byte >= 0) {
                this.sr_t.H(var3.f_int / 2 + 1, var3.H, var3.G, 0, 3, var1);
            }
        }
    }

    public final void V(byte[] var1, ta[] var2, byte var3, Vector var4) {
        for (int var5 = 0; var5 < var1.length; var5++) {
            this.sW[var1[var5] / 8][var1[var5] % 8].j_boolean = true;
            if (vo.m_int > 300) {
                boolean var6 = false;

                for (int var7 = 0; var7 < this.sp_Vector.size(); var7++) {
                    mg[] var8 = this.sW[var1[var5] / 8];
                    mg var9;
                    if ((var9 = (mg)this.sp_Vector.elementAt(var7)).C == var8[var1[var5] % 8].C) {
                        var9.J += 20;
                        var6 = true;
                        var9.o_byte++;
                        break;
                    }
                }

                if (!var6) {
                    mg var15;
                    (var15 = new mg()).C = this.sW[var1[var5] / 8][var1[var5] % 8].C;
                    var15.J = 40;
                    var15.o_byte = 1;
                    var15.f_int = super.d_int;
                    this.sp_Vector.addElement(var15);
                }
            }
        }

        _d var10 = this;

        for (int var11 = 0; var11 < 8; var11++) {
            for (int var16 = 0; var16 < 8; var16++) {
                if (var10.sW[var11][var16].j_boolean) {
                    var10.sW[var11][var16].j_boolean = false;
                    var10.o(var10.sW[var11][var16].H + 12, var10.sW[var11][var16].G + 12, var10.sW[var11][var16].C);
                    var10.sW[var11][var16].C = -1;
                }
            }
        }

        var10.H();

        for (int var12 = 0; var12 < var2.length; var12++) {
            int var17 = var2[var12].A;
            this.sW[var17 / 8][var17 % 8].C = var2[var12].k_short;
        }

        if (var3 > 1) {
            vo.V("Combo x" + var3, vo.f_int, vo.V, 1, 20);
        }

        if (var4.size() > 0) {
            for (int var13 = 0; var13 < var4.size(); var13++) {
                vo.V((String)var4.elementAt(var13), vo.f_int, vo.V + 40, 1, var13 * 30);
            }
        }

        for (int var14 = 0; var14 < 2; var14++) {
            m6 var18;
            (var18 = (m6)_u.QS.elementAt(var14)).U(4);
            if (var18.Y != super.d_int && var18.kP > 0) {
                m6 var19;
                if ((var19 = _u.j(super.d_int)).M != -1) {
                    var19.a(var18.H, var18.G);
                }

                var19.M = -1;
                if (var18.kx_short > 0) {
                    var18.ky_byte = 20;
                }
            }
        }

        vo.p();
    }

    public final void k(int var1, int var2, int var3) {
        if (!this.sv_boolean) {
            m6 var4;
            if ((var4 = _u.j(var1)) != null && var4.w_byte == 4) {
                var4.w_byte = 0;
            }

            if (var1 == GameMidlet.a_m6.Y) {
                this.sx_boolean = true;
                this.T();
                this.ss_boolean = true;
                return;
            }

            super.g_li = _u.x_li;
            super.J = null;
            this.sO = var2;
            this.sl_int = var3;
            this.B();
            if (var1 == -1) {
                this.sU = false;
                this.sO = -1;
            }
        }
    }

    public final void D(int var1) {
        if (!this.sv_boolean) {
            this.sO = -1;
            _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
            super.d_int = var1;
            this.ss_boolean = false;
            if (var1 == GameMidlet.a_m6.Y) {
                if (!this.V_boolean()) {
                    sx.D().E();
                    return;
                }

                super.J = this.sC;
                super.g_li = this.s0_li;
                if (e_.w_boolean) {
                    this.sG = new e_(this.sW);
                    if (this.sG.N() != -1) {
                        this.sl_int = this.sG.K();
                        this.sO = this.sG.N();
                        this.so_boolean = false;
                        this.B();
                        return;
                    }

                    this.y();
                    return;
                }
            } else {
                this.sx_boolean = false;
                super.g_li = null;
                super.J = null;
            }
        }
    }

    public final void X(int var1, byte[][] var2) {
        super.d_int = var1;
        if (var1 == GameMidlet.a_m6.Y) {
            this.se_boolean = true;
        }

        this.W(var2);
    }

    public final void L() {
        super.L();
        _u.a_boolean = false;
        this.sv_boolean = false;
        dm.m().x();
        this.sJ = -1;

        for (int var1 = 0; var1 < _u.QS.size(); var1++) {
            m6 var2;
            (var2 = (m6)_u.QS.elementAt(var1)).E();
            var2.U(4);
        }
    }

    public final void l(Vector var1) {
        dm var2 = dm.m();
        String var3 = "";
        dm var4 = var2;
        var2.A = var3;
        var2.S = vo.S.Q(var2.A) + 20 * _9.j_int;
        if (var2.S < 50 + 20 * _9.j_int) {
            var2.S = 50 + 20 * _9.j_int;
        }

        var2.L = var1;
        var2.d_int = var2.L.size() * _9.z_byte + (_9.M << 1) + 10 + w1.o_byte;
        var2.k_int = 0;

        for (int var5 = 0; var5 < var4.L.size(); var5++) {
            var3 = (String)var4.L.elementAt(var5);
            if (vo.S.Q(var3) + 20 > var4.k_int) {
                var4.k_int = vo.S.Q(var3) + 20;
            }
        }

        if (var4.k_int < 176) {
            var4.k_int = 176;
        }

        if (vo.N >= 240 && var4.k_int < 240 * _9.j_int) {
            var4.k_int = 240 * _9.j_int;
        }

        var4.p_int = (vo.N - var4.k_int) / 2;
        var4.c_int = vo.m_int - vo.y_int - var4.d_int - 10;
        dm.m().g_li = new li(cx.Jr, -1, this);
        super.g_li = _u.O;
        super.J = null;
        super.d_int = -1;
        _u.a();
        super.X = null;
        this.sv_boolean = true;
        if (e_.w_boolean) {
            _6.H(2000);
            e_.O = 0L;
            this.L();
        }
    }

    public final void t(byte[][] var1) {
        for (int var2 = 7; var2 >= 0; var2--) {
            for (int var3 = 7; var3 >= 0; var3--) {
                this.sW[var2][var3].C = (short)var1[var2][var3];
            }
        }
    }
}
