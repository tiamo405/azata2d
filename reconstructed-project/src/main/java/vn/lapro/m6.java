package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class m6 extends m8 {
    private byte kF;
    public int[] kQ = new int[]{0, -1, 0, 0};
    public int k5_int;
    public String F = "";
    public byte n_byte;
    public Vector kS;
    public Vector q_Vector;
    public Vector f_Vector = new Vector();
    public byte k0_byte;
    public int kr_int;
    public int kd_int;
    public int kk_int;
    public String e_String;
    public String kC;
    public int kU;
    public boolean g_boolean;
    public boolean v_boolean = false;
    public byte kn_byte = -1;
    private byte ki_byte;
    public byte Q;
    public byte o_byte;
    public byte T;
    public short k3_short;
    public short kW;
    private boolean kJ = false;
    private boolean k8_boolean = false;
    public int M = 0;
    public int k__int = -1;
    private int kA = 0;
    public short ks_short = 4;
    public short kG = 0;
    public short kb_short;
    private short kw_short;
    private short X;
    public short kL = -1;
    public short R;
    public short s_short = -1;
    public short ke_short;
    public short kV = 0;
    public short k4_short = -1;
    public short ku_short = -1;
    private int A = 0;
    public byte kl_byte = -1;
    public boolean L;
    public static t E;
    public byte kP = 0;
    public byte ky_byte = -1;
    public short k9_short = 1000;
    public short c_short = 300;
    public short kR = 0;
    public short kN = 0;
    public short j_short = 1000;
    public short u_short = 1000;
    public short kx_short;
    private short kh_short;
    public m6 kc_m6;
    public static t N;
    public static t ko_t;
    private byte U = 0;
    private st kv_st;
    public String[] kj_StringArr;
    private int ka_int;
    private static byte[][] K = new byte[][]{
        {0, 0, 0, 0, 0, 1, 1, 1, 1, 1},
        {0, 0, 0, 0, 0, 2, 2, 2, 2, 2},
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3},
        {4, 4, 4, 4, 4, 4, 4, 4, 4, 4},
        {5, 5, 5, 5, 5, 5, 5, 5, 5, 5},
        {6, 6, 6, 6, 6, 6, 6, 6, 6, 6},
        {7, 7, 7, 7, 7, 7, 7, 7, 7, 7},
        {8, 8, 8, 8, 8, 8, 8, 8, 8, 8},
        {9, 9, 9, 9, 9, 9, 9, 9, 9, 9},
        {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
        {11, 11, 11, 11, 11, 11, 11, 11, 11, 11},
        {12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
        {13, 13, 13, 13, 13, 13, 13, 13, -2, 13},
        {14, 14, 14, 14, 14, 14, 14, 14, 14, 14},
        {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}
    };
    private static byte[] z_byteArr = new byte[]{-3, 0, 1};
    public short k1_short = 0;
    public boolean[][] kO;
    private short[] kT;
    private short[] kp_shortArr;
    private short[] I;
    public int y_int = 0;
    public ta x_ta;
    public boolean C;
    public boolean kz_boolean = true; // manual-captcha mode: deCaptcha (upxu.net) removed, was set only on solver failure
    public boolean kK;
    public int[] B;

    public m6() {
        super.b_byte = 0;
        super.p_short = 42;
        this.kF = (byte)tn.W(9);
        this.ki_byte = (byte)(tn.W(30) + 10);
    }

    public final int d() {
        return this.kQ[0];
    }

    public final void g(int var1) {
        this.kQ[0] = var1;
        this.F = vo.b(this.kQ[0]) + cx.Jd;
        if (this == GameMidlet.a_m6) {
            c4.T(var1);
        }
    }

    public final int R() {
        return d9.x_boolean ? this.kQ[3] : this.kQ[0];
    }

    public final void L(int var1) {
        if (d9.x_boolean) {
            this.kQ[3] = var1;
        } else {
            this.kQ[0] = var1;
        }
    }

    public final void b(int var1) {
        this.kQ[2] = var1;
    }

    public final void V(Graphics var1) {
        if ((super.H + 15) * mb.P >= qq.W().u_int && (super.H - 15) * mb.P <= qq.W().u_int + vo.N && !super.Z && (vo.O <= 0 || vo.GB != _k.D())) {
            if (super.w_byte != 14) {
                var1.drawImage(m9.v_Image, (super.H + (super.r_byte == 2 ? 2 : -2)) * mb.P, (super.G - 1) * mb.P, 3);
            }

            int var2 = this.kS.size();
            boolean var3 = false;

            for (int var4 = 0; var4 < var2; var4++) {
                wn var5;
                if ((var5 = k9.J(((e)this.kS.elementAt(var4)).X)) != null && (super.w_byte != 14 || var5.A == 30 || var5.A == 40 || var5.A == 50)) {
                    if (var5.A == 40) {
                        if (this.ks_short != 4) {
                            var5 = k9.J(this.ks_short);
                        } else if ((this.ks_short == 4 || this.ks_short == 6) && this.X < 1 + this.n_byte) {
                            var3 = true;
                        }
                    }

                    if (m9.r_int != 24 && m9.r_int != 53 || k9.Y(var5.A) || var5.A == 52) {
                        var5.s(var1, super.a_int, super.H * mb.P, (super.G + super.W + this.k0_byte + super.t_short) * mb.P, super.r_byte);
                        if (var3) {
                            var3 = false;
                            var5 = k9.J((short)606);
                            if (m9.r_int != 24 && m9.r_int != 53 || k9.Y(var5.A) || var5.A == 52) {
                                var5.s(var1, super.a_int, super.H * mb.P, (super.G + super.W + this.k0_byte + super.t_short) * mb.P, super.r_byte);
                            }
                        }
                    }
                }
            }

            if ((_v.i__v().O[0] == 0 || this == m9.u_mb) && m9.r_int != 24) {
                this.d(var1, super.H * mb.P, (super.G + super.t_short) * mb.P - _9.N);
            }

            if (this.kv_st != null) {
                Graphics var7 = var1;
                st var9 = this.kv_st;

                for (int var6 = 0; var6 < 3; var6++) {
                    ko_t.H(var9.y_byteArr[var6] / 3, (var9.x_int + var9.S[var6]) * _9.j_int, (var9.R + var9.P[var6]) * _9.j_int, 0, 3, var7);
                }
            }

            if (this.U > 0 && this.M == -2) {
                N.H(vo.v_int % 6 >= 3 ? 0 : 1, super.H * mb.P, super.G * mb.P - super.p_short / 2, 0, 3, var1);
            }

            super.V(var1);
        }
    }

    public final void B(Graphics var1, int var2, int var3, boolean var4) {
        var1.drawImage(m9.v_Image, var2 + (super.r_byte == 2 ? 2 : -2), var3 - 1, 3);
        if (this.kS != null) {
            int var5 = this.kS.size();

            for (int var6 = 0; var6 < var5; var6++) {
                wn var7;
                if ((var7 = k9.J(((e)this.kS.elementAt(var6)).X)) != null) {
                    if (var7.A == 40 && this.ks_short != 4) {
                        var7 = k9.J(this.ks_short);
                    }

                    var7.s(var1, super.a_int, var2, var3, super.r_byte);
                }
            }
        }

        if (var4) {
            this.d(var1, var2, var3 - _9.N);
        }

        super.V(var1);
    }

    public final void d(Graphics var1, int var2, int var3) {
        byte var4 = 0;
        var3 = var3 - super.p_short * mb.P + (super.W + this.k0_byte) * mb.P;
        if (this.s_short != -1) {
            var4 = 7;
            k9.J(var1, this.s_short, var2 + z_byteArr[super.r_byte] * mb.P - this.kw_short / 2, var3 + _9.N / 2, 3);
        }

        var2 += (z_byteArr[super.r_byte] + var4) * mb.P;
        if (this.k4_short != -1) {
            k9.J(var1, this.k4_short, var2 + this.kw_short / 2 + 6 * mb.P, var3 + _9.N / 2, 3);
        }

        if (this.kl_byte != -1) {
            E.H(this.kl_byte, var2 + this.kw_short / 2 + 7 * mb.P, var3 + 3, 0, 3, var1);
        }

        if (super.Y == GameMidlet.a_m6.Y) {
            vo.Ga.R(var1, super.S, var2, var3, 2);
        } else {
            vo.p_mr.R(var1, super.S, var2, var3, 2);
        }
    }

    public final void G(int var1) {
        this.kU = var1;
        int var2 = 1;

        while (true) {
            int var3 = var2 * 100;
            if ((var1 -= var3) < 0) {
                this.kW = (byte)var2;
                this.Q = (byte)(var1 * 100 / (var2 * 100));
                return;
            }

            var2++;
        }
    }

    public final void Q(e var1) {
        if (this.kS == null) {
            this.kS = new Vector();
        }

        this.kS.addElement(var1);
    }

    public final void Z(String var1) {
        super.S = var1;
        if (var1.length() > 7) {
            this.e_String = var1.substring(0, 6) + "..";
        } else {
            this.e_String = var1;
        }

        this.kw_short = (short)vo.Ga.Q(var1);
    }

    public final void U(int var1) {
        this.ks_short = (short)var1;
    }

    public final void S() {
        if (this.kv_st != null) {
            st var1 = this.kv_st;

            for (int var2 = 0; var2 < 3; var2++) {
                var1.P[var2]--;
                if (var1.P[var2] < -60) {
                    var1.P[var2] = 0;
                    var1.g_byteArr[var2] = 6;
                }

                var1.y_byteArr[var2]++;
                if (var1.y_byteArr[var2] == 6) {
                    var1.y_byteArr[var2] = 0;
                }

                int[] var3 = var1.S;
                var1.S[var2] = var1.S[var2] + (var1.B[var2] << 1);
                if (var1.B[var2] == 1) {
                    int var10;
                    if ((var10 = var1.S[var2]) > 10 - tn.h(var1.P[var2] / 10)) {
                        var1.B[var2] = -1;
                        if (var1.g_byteArr[var2] > 0) {
                            var1.g_byteArr[var2]--;
                        }
                    }
                } else {
                    int var11;
                    if ((var11 = var1.S[var2]) < -(10 - tn.h(var1.P[var2] / 10))) {
                        var1.B[var2] = 1;
                    }

                    if (var1.g_byteArr[var2] > 0) {
                        var1.g_byteArr[var2]--;
                    }
                }
            }
        }

        if (this.kJ && vo.v_int % 20 == 10) {
            this.G();
        }

        label105:
        if (this.v_boolean) {
            if (d9.T5) {
                int var4 = super.Y;
                if (super.Y == d9.P) {
                    break label105;
                }

                var4 = super.Y;
                if (super.Y == d9.Tq) {
                    break label105;
                }
            }

            if (this.f_Vector.size() == 0 && super.H == super.V && super.G == super.h_int) {
                m9.e(this);
                if (d9.TM != null && d9.TM.Y == super.Y) {
                    d9.TM = null;
                    m9.u_mb = null;
                }
            }
        }

        if (super.V == super.H && super.h_int == super.G && this.y_int >= 0) {
            this.y_int--;
            if (this.y_int < 0) {
                this.y_int = -1;
                this.k8_boolean = false;
                this.M = 0;
                if (this == GameMidlet.a_m6) {
                    m9.B = -1;
                }
            } else {
                int var6 = (this.I[this.y_int] & 255) * m9.z_int + m9.z_int / 2;
                int var8 = (this.I[this.y_int] >> 8) * m9.z_int + m9.z_int / 2;
                if (this.y_int == 1) {
                    GameMidlet.a_m6.k8_boolean = true;
                    var6 = this.x_ta.e_int / _9.j_int;
                    var8 = this.x_ta.X / _9.j_int;
                    this.y_int = 0;
                }

                if (this != GameMidlet.a_m6) {
                    super.w_byte = 1;
                    this.a(var6, var8);
                } else if (this.z(var6 - super.H, var8 - super.G) || this.j(var6 - super.H, var8 - super.G)) {
                    this.y_int = 0;
                    this.D();
                    this.k8_boolean = false;
                } else if (!m9.M(m9.u(var6, var8))) {
                    super.w_byte = 1;
                    this.a(var6, var8);
                }
            }
        }

        this.J();
        if (this.q_Vector != null) {
            for (int var7 = 0; var7 < this.q_Vector.size(); var7++) {
                en var9;
                if ((var9 = (en)this.q_Vector.elementAt(var7)).T == this.k1_short) {
                    this.k1_short = 0;
                    this.ks_short = var9.M;
                    this.q_Vector.removeElement(var9);
                    break;
                }
            }

            this.k1_short++;
        }
    }

    public final void H(int var1) {
        if (var1 < 0) {
            super.a_int = K[0][this.kF];
        } else {
            super.a_int = K[var1][this.kF];
        }
    }

    public final void J() {
        if (this.X <= 0) {
            this.X = (short)(10 + tn.W(70) / (this.n_byte + 1));
        }

        this.X--;
        this.kF++;
        if (this.kF >= 10) {
            this.kF = 0;
        }

        if (super.w_byte < 0) {
            super.a_int = K[0][this.kF];
        } else if (super.w_byte < K.length) {
            super.a_int = K[super.w_byte][this.kF];
        }

        if (this.kG != 0 || this.ks_short == 11 || this.ks_short == 7 || this.ks_short == 9) {
            if (this.kG == 0) {
                this.kb_short = this.ks_short;
            }

            this.kG++;
            if (this.kG % 10 > 5) {
                if (this.kG > 45) {
                    this.kG = 0;
                }

                this.ks_short = 4;
            } else {
                short var2 = this.kb_short;
                this.ks_short = var2;
            }
        }

        if ((this != GameMidlet.a_m6 || this.M != 0 || vo.GB == _u.G) && super.w_byte != 10) {
            if (tn.W(super.H, super.G + super.t_short, super.V, super.h_int) <= super.O) {
                if (super.D && this.kh_short == 0) {
                    this.kh_short = 0;
                    super.D = false;
                    super.t_short = 0;
                }

                if (this.kc_m6 != null && this.U == 0) {
                    if (this.M == -2) {
                        this.U = 20;
                    } else if (this.M == 11) {
                        this.U = 30;
                        this.ks_short = 107;
                        this.kc_m6.ks_short = 107;
                        this.kv_st = new st(super.H, super.G);
                    }
                }

                if (this.M == -5) {
                    this.T = super.r_byte;
                    super.H = super.V;
                    super.G = super.h_int;
                    if (this.y_int <= 0) {
                        this.M = 0;
                    }

                    if (vo.Gs == null) {
                        d9.b(super.H, super.G, super.r_byte, super.t_short);
                    }

                    if (d9.T5 && GameMidlet.a_m6.Y == super.Y) {
                        super.r_byte = 0;
                    }
                } else {
                    if (super.Y != GameMidlet.a_m6.Y) {
                        super.V = super.H;
                        super.h_int = super.G + super.t_short;
                    }

                    if (this.f_Vector.size() == 0) {
                        if (super.w_byte == 1) {
                            super.w_byte = 0;
                        }

                        super.r_byte = this.T;
                    } else {
                        ta var4 = (ta)this.f_Vector.elementAt(0);
                        this.a(var4.e_int, var4.X + var4.k_short);
                        this.kh_short = var4.k_short;
                        if (var4.k_short != 0) {
                            super.D = true;
                        }

                        if (super.V == -1 && super.h_int == -1) {
                            super.V = super.H;
                            super.h_int = super.G + super.t_short;
                            if (super.w_byte == 14) {
                                m9.A[super.G / m9.z_int * m9.h_short + super.H / m9.z_int] = 112;
                            }

                            super.w_byte = (byte)var4.A;
                            if (super.w_byte == 14) {
                                super.G = super.h_int;
                                super.H = super.V;
                                m9.A[super.G / m9.z_int * m9.h_short + super.H / m9.z_int] = 90;
                            }

                            int var3;
                            if ((super.w_byte == 2 || super.w_byte == 13 || super.w_byte == 4)
                                && (var3 = (super.G - m9.z_int) / m9.z_int * m9.h_short + super.H / m9.z_int) >= 0
                                && var3 < m9.A.length) {
                                if (super.w_byte == 4 && m9.A[var3] == 67) {
                                    this.k0_byte = -10;
                                }

                                int var5 = m9.d(super.H, super.G - 10);
                                super.h_int = super.G;
                                if (var5 != -1) {
                                    short var11;
                                    if ((var11 = m9.A[var5]) == 92) {
                                        this.k0_byte = -10;
                                    }

                                    if (var11 == 79 || var11 == 92 || var11 == 90 || var11 == 54) {
                                        m9.A[var5] = 90;
                                    }
                                }
                            }
                        } else {
                            this.T = (byte)var4.A;
                            super.r_byte = this.T;
                        }

                        this.f_Vector.removeElementAt(0);
                    }
                }

                if (this.M != 0 && this.M != -5) {
                    if (super.Y == this.kd_int && m9.E(this.kr_int) == null) {
                        this.M = 0;
                        this.kr_int = -1;
                    } else if (this.kr_int != -1 && this.kd_int != -1) {
                        m6 var6 = m9.E(this.kr_int);
                        m6 var12;
                        if ((var12 = m9.E(this.kd_int)) != null && var6 != null) {
                            if (var12.H > var6.H) {
                                var12.r_byte = var12.T = 2;
                                var6.r_byte = var6.T = 0;
                            } else {
                                var12.r_byte = var12.T = 0;
                                var6.r_byte = var6.T = 2;
                            }

                            if (super.Y == this.kr_int) {
                                if (this.ke_short > 0) {
                                    this.ke_short--;
                                } else {
                                    switch (this.M) {
                                        case -3:
                                            if (m9.O == -1) {
                                                ky var7 = new ky(2, 0);
                                                vo.k_Vector.addElement(var7);
                                            }

                                            this.M = 0;
                                            var12.M = 0;
                                            break;
                                        case 9:
                                            if (this == GameMidlet.a_m6) {
                                                d9.x((byte)9);
                                            } else if (GameMidlet.a_m6.M == 8 && super.Y == GameMidlet.a_m6.kr_int) {
                                                d9.x((byte)8);
                                                GameMidlet.a_m6.M = 0;
                                            }

                                            d9.f(var12);
                                            this.M = 0;
                                            var12.M = 0;
                                            break;
                                        case 12:
                                            var12.M = 0;
                                            this.M = 0;
                                    }

                                    this.kk_int = -1;
                                    this.kr_int = -1;
                                    this.kd_int = -1;
                                }
                            }
                        } else {
                            if (var6 != null) {
                                var6.M = 0;
                                var6.Z = false;
                            }

                            if (var12 != null) {
                                var12.M = 0;
                                var12.Z = false;
                            }
                        }
                    }
                }
            } else {
                this.A = tn.q(super.V - super.H, -(super.h_int - (super.G + super.t_short)));
                int var8;
                int var13 = (var8 = super.O) * tn.L(this.A) >> 10;
                var8 = -((var8 = super.O) * tn.V(this.A)) >> 10;
                if (this.k8_boolean && this.M == -5 && GameMidlet.a_m6.o(super.H + var13, super.G + super.t_short + var8)) {
                    this.D();
                    super.l_int = super.J = 0;
                } else {
                    super.l_int = var13;
                    super.J = var8;
                    super.k_byte = 0;
                    super.W = 0;
                    this.k0_byte = 0;
                    this.O(super.H + var13);
                    if (super.H != super.V) {
                        this.B();
                    }

                    if (super.G + super.t_short != super.h_int) {
                        this.B();
                    }

                    super.w_byte = 1;
                }
            }
        }

        if (super.D) {
            super.H = super.H + super.l_int;
            super.t_short = (short)(super.t_short + super.J);
            if (super.Y == GameMidlet.a_m6.Y && super.t_short < -this.kV) {
                super.t_short = (short)(-this.kV);
            }
        } else {
            super.H = super.H + super.l_int;
            super.G = super.G + super.J;
        }

        super.W = (byte)(super.W + super.k_byte);
        if (super.w_byte == 10) {
            super.k_byte++;
        }

        if (Math.abs(super.k_byte) >= super.d_byte || Math.abs(super.W) > 28) {
            super.w_byte = 0;
            super.k_byte = 0;
            super.W = 0;
        }

        if (this.k__int != -1 && super.w_byte == 0) {
            this.k__int++;
            if (this.k__int > this.ki_byte) {
                this.k__int = -1;
            } else if (this.k__int % 6 == 0) {
                this.h();
            }
        }

        if (super.w_byte == 0) {
            this.k0_byte = 0;
        }

        if (super.w_byte == 1 && super.l_int == 0 && super.J == 0) {
            super.w_byte = 0;
        }

        super.l_int = 0;
        super.J = 0;
        if (this.U > 0) {
            this.U--;
            if (this.U == 0) {
                if (this.M == -2) {
                    this.kc_m6.w_byte = 4;
                    this.kc_m6.ks_short = 20;
                    super.w_byte = 4;
                    this.ks_short = 20;
                } else if (this.M == 11) {
                    this.ks_short = 12;
                    this.kc_m6.ks_short = 12;
                }

                this.M = 0;
                this.kc_m6.M = 0;
                this.kc_m6 = null;
                this.kv_st = null;
            }
        }

        if (this.kj_StringArr != null) {
            super.m_qe = new qe(100, this.kj_StringArr[this.ka_int / 40], (byte)(this.kr_int >= 2000000000 ? 1 : 0));
            this.ka_int++;
            if (this.ka_int >= this.kj_StringArr.length * 40) {
                if (super.Y >= 2000000000) {
                    this.ka_int = 0;
                } else {
                    this.kj_StringArr = null;
                }
            }
        }

        super.S();
    }

    public final void g() {
        if (super.w_byte != -1 && !super.Z && this.M == 0 && !d9.T5) {
            super.l_int = 0;
            super.J = 0;
            if (vo.GS[2]) {
                qq.W().A = 0L;
                this.k__int = -1;
                this.q();
                if (super.D) {
                    super.J = -super.O;
                } else if (this.j(super.l_int, -(super.O - 1))) {
                    if (!this.z(super.l_int, -(super.O - 1))) {
                        this.o(super.H + super.l_int, super.G - (super.O - 1));
                    } else {
                        super.l_int = 0;
                        super.J = 0;
                    }
                }
            } else if (vo.GS[8]) {
                qq.W().A = 0L;
                this.k__int = -1;
                this.B();
                this.V(0, 1);
                if (super.D) {
                    super.J = super.O;
                    if (super.t_short + super.O >= 0) {
                        super.t_short = 0;
                        if (m9.u(super.H, super.G + m9.z_int / 2) == 80) {
                            super.D = false;
                        } else {
                            super.J = 0;
                        }
                    }
                } else if (!this.z(super.l_int, super.O - 1)) {
                    this.j(super.l_int, super.O - 1);
                } else {
                    super.l_int = 0;
                    super.J = 0;
                }
            }

            if (vo.GS[4]) {
                qq.W().A = 0L;
                this.k__int = -1;
                if (this.kA == 0 && super.r_byte == 2) {
                    this.kA = 3;
                }

                super.r_byte = 2;
                if (this.kA > 2) {
                    if (super.D) {
                        super.l_int = -super.O;
                    } else if (!this.z(-(super.O + 8), super.J)) {
                        this.j(-(super.O + 8), super.J);
                        this.V(-1, 0);
                    } else {
                        super.l_int = 0;
                        super.J = 0;
                    }
                }

                this.kA++;
            } else if (vo.GS[6]) {
                qq.W().A = 0L;
                this.k__int = -1;
                if (this.kA == 0 && super.r_byte == 0) {
                    this.kA = 3;
                }

                super.r_byte = 0;
                if (this.kA > 2) {
                    if (super.D) {
                        super.l_int = super.O;
                    } else if (!this.z(super.O + 6, super.J)) {
                        this.j(super.O + 6, super.J);
                        this.V(1, 0);
                    } else {
                        super.l_int = 0;
                        super.J = 0;
                    }
                }

                this.kA++;
            } else {
                this.kA = 0;
            }

            boolean var1 = false;
            if (vo.Gw[2]) {
                if (vo.GS[4] || vo.GS[6] || vo.GS[8]) {
                    var1 = true;
                }
            } else if (vo.Gw[4]) {
                if (vo.GS[2] || vo.GS[6] || vo.GS[8]) {
                    var1 = true;
                }
            } else if (vo.Gw[6]) {
                if (vo.GS[4] || vo.GS[2] || vo.GS[8]) {
                    var1 = true;
                }
            } else if (vo.Gw[8] && (vo.GS[4] || vo.GS[6] || vo.GS[2])) {
                var1 = true;
            }

            if (vo.P[2] || vo.P[4] || vo.P[6] || vo.P[8]) {
                var1 = true;
                vo.r();
            }

            if (var1 && super.w_byte != 2 && super.w_byte != 13 && super.w_byte != 4 && !vo.P[2]) {
                d9.b(super.H, super.G, super.r_byte, super.t_short);
            }

            if (super.l_int == 0 && super.J == 0 && super.w_byte == 1) {
                super.w_byte = 0;
            }

            if (super.D && (super.l_int != 0 || super.J != 0)) {
                super.w_byte = 1;
            }

            vo.Gw[2] = vo.Gw[4] = vo.Gw[6] = vo.Gw[8] = false;
        }
    }

    public final void Z(byte var1) {
        if (super.w_byte != 10) {
            if (var1 == 2 || var1 == 13 || var1 == 4) {
                short var2;
                if ((var2 = m9.A[(super.G - 15) / m9.z_int * m9.h_short + super.H / m9.z_int]) == 79 || var2 == 81 || var2 == 54) {
                    this.k0_byte = -6;
                    if (var2 == 81) {
                        this.k0_byte = (byte)(-6 * mb.P);
                    }
                } else if (var2 == 92 || var2 == 67) {
                    this.k0_byte = -10;
                }

                super.w_byte = var1;
            } else if (super.w_byte != 14) {
                super.w_byte = 0;
            }

            if (var1 == 10) {
                this.h();
                return;
            }

            if (super.Y != GameMidlet.a_m6.Y) {
                this.f_Vector.addElement(new ta(-1, -1, var1));
                return;
            }

            super.w_byte = var1;
        }
    }

    public final void a(int var1, int var2) {
        super.V = var1;
        super.h_int = var2;
        this.O(var1);
    }

    private void O(int var1) {
        if (var1 > super.H) {
            super.r_byte = 0;
        } else {
            if (var1 < super.H) {
                super.r_byte = 2;
            }
        }
    }

    public final void B() {
        if (super.w_byte != 2 && super.w_byte != 13) {
            this.q();
        } else {
            int var1;
            if ((var1 = m9.d(super.H, super.G - 18)) != -1) {
                super.w_byte = 0;
                this.k0_byte = 0;
                if (m9.A[var1] == 90) {
                    if (m9.d_shortArr[var1] == 80) {
                        m9.A[var1] = 92;
                    } else if (m9.d_shortArr[var1] == 97) {
                        m9.A[var1] = 54;
                    } else {
                        m9.A[var1] = 79;
                    }
                }
            }
        }
    }

    private void q() {
        if (super.w_byte == 14) {
            super.w_byte = 0;
            this.f(_o.d().w_int, _o.d().d_int);
            sj.V().N(0);
            d9.b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.kV);
            vo.GS[8] = false;
        }
    }

    private void V(int var1, int var2) {
        if (super.w_byte == 4) {
            if (m9.d(super.H, super.G - 18) == -1) {
                return;
            }

            if (m9.u(super.H + var1 * 12, super.G + var2 * 12 - 10) == 80) {
                super.w_byte = 0;
                this.k0_byte = 0;
            }
        }
    }

    private boolean z(int var1, int var2) {
        if (this != GameMidlet.a_m6) {
            return false;
        } else if (super.w_byte != -1 && vo.Gs == null) {
            boolean var3;
            if ((var3 = vo.q_m9.H(super.H + var1, super.G + var2)) && super.w_byte == 1) {
                super.w_byte = 0;
            }

            return var3;
        } else {
            return false;
        }
    }

    private boolean j(int var1, int var2) {
        boolean var3;
        if (var3 = this.U(var1, var2)) {
            this.T(var1, var2);
        }

        return var3;
    }

    public final boolean o(int var1, int var2) {
        if ((super.w_byte == 0 || super.w_byte == 1) && (this.M == 0 || this.M == -5)) {
            short var3;
            if ((var3 = m9.A[var2 / m9.z_int * m9.h_short + var1 / m9.z_int]) == 79 || var3 == 81 || var3 == 54) {
                this.k0_byte = -6;
                super.H = var1 / m9.z_int * m9.z_int + m9.z_int / 2;
                super.G = var2 / m9.z_int * m9.z_int + m9.z_int - 1;
                d9.b(super.H, super.G, super.r_byte, super.t_short);
                this.V((byte)2);
                return true;
            } else if (var3 == 92) {
                this.k0_byte = -10;
                super.H = var1 / m9.z_int * m9.z_int + m9.z_int / 2;
                super.G = var2 / m9.z_int * m9.z_int + m9.z_int - 1;
                d9.b(super.H, var2, super.r_byte, super.t_short);
                this.V((byte)2);
                return true;
            } else if (var3 == 67) {
                this.k0_byte = -10;
                super.H = var1 / m9.z_int * m9.z_int + m9.z_int / 2;
                d9.b(super.H, var2, super.r_byte, super.t_short);
                this.V((byte)4);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private void V(byte var1) {
        super.w_byte = var1;
        d9.x(var1);
    }

    public final void h() {
        if (super.w_byte == 0 || super.w_byte == 1) {
            super.w_byte = 10;
            if (this.k__int == -1) {
                this.k__int = 0;
            }

            super.k_byte = (byte)(-super.d_byte);
        }
    }

    public final void G() {
        this.kJ = false;

        try {
            for (int var1 = 0; var1 < this.kS.size() - 1; var1++) {
                e var2;
                if (k9.J((var2 = (e)this.kS.elementAt(var1)).X) != null) {
                    for (int var3 = var1 + 1; var3 < this.kS.size(); var3++) {
                        e var4;
                        if (k9.J((var4 = (e)this.kS.elementAt(var3)).X).n_short == -1) {
                            this.kJ = true;
                        }

                        if (k9.J(var4.X) != null && k9.J(var2.X).A > k9.J(var4.X).A) {
                            this.kS.setElementAt(var2, var3);
                            this.kS.setElementAt(var4, var1);
                            var2 = var4;
                        }
                    }
                }
            }
        } catch (Exception var5) {
            this.kJ = true;
        }
    }

    public final void x(int var1, int var2) {
        for (int var3 = 0; var3 < this.kS.size() - 1; var3++) {
            e var4;
            wn var5 = k9.J((var4 = (e)this.kS.elementAt(var3)).X);
            if (var2 == var5.A) {
                this.kS.removeElement(var4);
                break;
            }
        }

        this.Q(new e((short)var1));
    }

    public final void B(byte var1) {
        super.w_byte = var1;
    }

    public final void H(e var1) {
        wn var2;
        if ((var2 = k9.J(var1.X)) != null && var2.Y != -2) {
            e var3;
            if ((var3 = k9.g(var2.A, this.kS)) != null) {
                this.kS.removeElement(var3);
            }

            this.kS.addElement(var1);
        }
    }

    public final void p() {
        for (int var1 = 0; var1 < this.kS.size(); var1++) {
            e var2;
            if (k9.J((var2 = (e)this.kS.elementAt(var1)).X).A == -1) {
                this.kS.removeElement(var2);
                this.kL = var2.X;
            }
        }
    }

    public final void Y() {
        this.p();
        m9.n(this);
    }

    public final void v(short var1) {
        this.kL = var1;
        mi var2;
        if ((var2 = m9.k(super.Y)) != null) {
            m9.d(var2);
            this.kL = var1;
        }

        this.Y();
    }

    public final void E() {
        super.k_byte = 0;
        super.W = 0;
        super.w_byte = 0;
    }

    private void D() {
        this.y_int = 0;
        this.k8_boolean = false;
        this.M = 0;
        if (this == GameMidlet.a_m6) {
            m9.B = -1;
        } else {
            this.x_ta = null;
            this.kT = null;
            this.kp_shortArr = null;
            this.I = null;
            this.kO = null;
        }
    }

    public final void K() {
        if (this.kO == null) {
            this.w();
        }

        short var1 = 88;
        int var2 = m9.z_int * _9.j_int;
        if (this.x_ta.X / var2 * m9.h_short + this.x_ta.e_int / var2 > 0 && this.x_ta.X / var2 * m9.h_short + this.x_ta.e_int / var2 < m9.A.length) {
            var1 = m9.A[this.x_ta.X / var2 * m9.h_short + this.x_ta.e_int / var2];
        }

        if (this != GameMidlet.a_m6 || var1 == 80 || m9.r_int == 24 || m9.u_boolean(var1) || m9.w(var1)) {
            this.x_ta.A = 0;
            if (this.M == 0 || this.M == -5) {
                this.M = -5;
                this.k__int = -1;
                super.V = super.H;
                super.h_int = super.G;
                if (this == GameMidlet.a_m6) {
                    if (super.H > this.x_ta.e_int / _9.j_int) {
                        m9.B = 2;
                    } else {
                        m9.B = 0;
                    }
                }

                this.W();
            }
        }
    }

    public final void W() {
        int var1 = m9.z_int * _9.j_int;
        if (super.H / m9.z_int == this.x_ta.e_int / var1 && super.G / m9.z_int == this.x_ta.X / var1) {
            this.a(this.x_ta.e_int / var1 * m9.z_int + this.x_ta.e_int % var1 / 2, this.x_ta.X / var1 * m9.z_int + this.x_ta.X % var1 / 2);
        } else {
            int var2 = super.H / m9.z_int;
            int var3 = super.G / m9.z_int;
            int var4 = this.x_ta.e_int / var1;
            var1 = this.x_ta.X / var1;
            m6 var5 = this;
            int var6 = 1;
            int var7 = 0;
            int[] var8 = new int[]{0, -1, 1, 0};
            int[] var9 = new int[]{-1, 0, 0, 1};
            boolean var10 = false;

            for (int var11 = 0; var11 < var5.kO.length * var5.kO[0].length; var11++) {
                var5.kT[var11] = 0;
                var5.kp_shortArr[var11] = 0;
                var5.I[var11] = 0;
                if (m9.A[var11] != 80 && !m9.u_boolean(m9.A[var11])) {
                    var5.kO[var11 % m9.h_short][var11 / m9.h_short] = true;
                } else {
                    var5.kO[var11 % m9.h_short][var11 / m9.h_short] = false;
                }
            }

            if (m9.w(m9.u(var4 * m9.z_int, var1 * m9.z_int))) {
                var5.kO[var4][var1] = false;
            }

            for (var5.kT[0] = (short)((var3 << 8) + var2); !var10 && var7 < var6; var7++) {
                int var18 = var5.kT[var7] & 255;
                var2 = var5.kT[var7] >> 8;

                for (int var17 = 0; var17 < 4 && !var10; var17++) {
                    int var12 = var18 + var8[var17];
                    int var13 = var2 + var9[var17];
                    if (var12 >= 0 && var12 < var5.kO.length && var13 >= 0 && var13 < var5.kO[0].length && !var5.kO[var12][var13]) {
                        var5.kp_shortArr[var6] = var5.kT[var7];
                        var5.kT[var6++] = (short)((var13 << 8) + var12);
                        var5.kO[var12][var13] = true;
                        if (var4 == var12 && var1 == var13) {
                            var10 = true;
                        }
                    }

                    if (var6 >= var5.kO.length * var5.kO[0].length) {
                        var10 = true;
                        break;
                    }
                }
            }

            var5.y_int = 0;
            if (var10) {
                GameMidlet.a_m6.E();
                int var19 = var6 - 1;
                var5.I[var5.y_int++] = var5.kT[var19];

                while (var19 > 0) {
                    for (int var16 = 0; var16 < var6; var16++) {
                        if (var5.kT[var16] == var5.kp_shortArr[var19]) {
                            var19 = var16;
                            var5.I[var5.y_int++] = var5.kT[var16];
                            break;
                        }
                    }
                }
            }

            var5.y_int--;
            if (!var10) {
                this.y_int = 0;
                if (this == GameMidlet.a_m6) {
                    m9.B = -1;
                }
            }
        }
    }

    public final void w() {
        short var1 = m9.h_short;
        short var2 = m9.Q;
        this.kO = new boolean[var1][var2];
        this.kT = new short[var1 * var2];
        this.kp_shortArr = new short[var1 * var2];
        this.I = new short[var1 * var2];
    }

    public final void Q(int var1, int var2, int var3) {
        new StringBuffer().append("updateMoney: ").append(var1).append("    ").append(var2).append("   ").append(var3).toString();
        if (this.kQ[0] != var1) {
            new StringBuffer().append(var1 - this.kQ[0]).append("xu").toString();
            int var4 = super.H;
            int var5 = super.G;
            vo.j(var1 - this.kQ[0], var4, var5 - tn.W(20), -1);
            this.kQ[0] = var1;
        }

        if (this == GameMidlet.a_m6) {
            c4.T(var1);
        }

        if (this.kQ[2] != var2) {
            new StringBuffer().append(var2 - this.kQ[2]).append("luong").toString();
            int var7 = super.H;
            int var9 = super.G;
            vo.j(var2 - this.kQ[2], var7, var9 - tn.W(20), -1);
            this.kQ[2] = var2;
        }

        if (this.k5_int != var3) {
            new StringBuffer().append(var3 - this.k5_int).append("luong").toString();
            int var8 = super.H;
            int var10 = super.G;
            vo.j(var3 - this.k5_int, var8, var10 - tn.W(20), -1);
            this.k5_int = var3;
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
