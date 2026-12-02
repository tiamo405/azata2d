package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dx extends d1 {
    private Vector u_Vector;
    public String y_String = "";
    private Vector m_Vector = new Vector();
    private int Z = 0;
    private int q_int;
    private int i_int;
    private int t_int;
    private int P;
    public boolean r_boolean = false;
    private int D = 0;
    private int b_int = 0;
    private int T;
    private int O;
    private int e_int = 0;
    private int o_int = 0;
    private int I;
    public static t v_t;
    private long k_long = -1L;
    public long h_long;
    private long S;
    private int Q = 0;
    private static long K;

    public dx() {
        this.T = _9.z_byte;
    }

    public final void k(String var1, li var2, Vector var3) {
        if (dj.k_boolean) {
            dj.n().V();
        }

        if (var1.indexOf("ỗi đọc dữ liệu") != -1) {
            s9.j().X();
        }

        if (!var1.equals(cx.Bw) || System.currentTimeMillis() - K >= 3000L) {
            if (var1.indexOf("bạn đăng nhập vào thành phố") != -1) {
                K = System.currentTimeMillis();
            }

            if (var1.indexOf("Để nâng cấp lên rương cấp") != -1) {
                for (int var4 = 0; var4 < 40; var4++) {
                    if (var1.indexOf("cấp " + var4) != -1) {
                        eu.v().F(var4);
                    }
                }
            }

            if (var1.indexOf("Bạn có muốn nâng cấp rương nhà từ") != -1) {
                for (int var8 = 1; var8 < 40; var8 += 5) {
                    if (var1.indexOf("từ cấp " + var8) != -1) {
                        eu.v().s(var8);
                    }
                }
            }

            this.I = _j.i_int;
            this.r_boolean = false;
            this.y_String = var1;
            super.g_li = var2;
            this.Z = 0;
            this.m_Vector = var3;
            if (var3 != null) {
                li var9 = (li)var3.elementAt(this.Z);
                super.g_li = var9;
                if (var9 != null) {
                    super.g_li.s_hm = var9.s_hm;
                    super.g_li.I = var9.I;
                    super.g_li.j__9 = var9.j__9;
                }

                this.Q = 0;

                for (int var6 = 0; var6 < var3.size(); var6++) {
                    var2 = (li)var3.elementAt(var6);
                    if (vo.S.Q(var2.R) > this.Q) {
                        this.Q = vo.S.Q(var2.R) + (vo.K ? this.q_int / 3 : 0);
                    }
                }
            } else {
                this.S = System.currentTimeMillis() / 100L;
            }

            this.b_int = 0;
            if (this.m_Vector != null) {
                this.b_int = this.m_Vector.size();
            }

            this.D = 0;
            this.k_long = -1L;
            this.P();
            vo.Gs = vo.Gv;
        }
    }

    public final void P() {
        this.q_int = vo.N - 80;
        if (vo.N < 200) {
            this.q_int = vo.N - 40;
            if (vo.N <= 128) {
                this.q_int = vo.N - 10;
            }
        }

        if (this.y_String.equals(cx.p_String)) {
            this.q_int = vo.f_int;
        }

        this.u_Vector = vo.a_mr.z(this.y_String, this.q_int - 16);
        this.i_int = this.u_Vector.size() * this.T + 20;
        this.O = 0;
        if (super.g_li != null) {
            this.i_int = this.i_int + this.I + 15 * _9.j_int;
            this.O = this.O + this.I + 15 * _9.j_int;
        }

        if (this.i_int < this.I * 3 + (_9.j_int - 1) * 15) {
            this.i_int = this.I * 3 + (_9.j_int - 1) * 15;
        }

        this.t_int = vo.f_int - this.q_int / 2;
        this.P = vo.T - vo.y_int - this.i_int - 10;
    }

    public final void i(boolean var1) {
        this.r_boolean = var1;
        this.U();
        this.h_long = (long)vo.I();
    }

    public void U() {
        this.i_int = this.u_Vector.size() * this.T + 20;
        this.O = 0;
        if (super.g_li != null) {
            this.i_int = this.i_int + this.I + 15 * _9.j_int;
            this.O = this.O + this.I + 15 * _9.j_int;
        }

        if (this.r_boolean) {
            this.i_int = this.i_int + 25 * _9.j_int + 4;
            this.O = this.O + 25 * _9.j_int + 4;
        }

        int var1 = this.I * 3 + (_9.j_int - 1) * 15;
        if (this.i_int < var1) {
            this.i_int = var1;
        }

        this.P = vo.T - vo.y_int - this.i_int - 10;
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        if (System.currentTimeMillis() / 100L - this.S >= 5L) {
            vo.GU.M(var1, this.t_int, this.P, this.q_int, this.i_int, w1.H[0], w1.H[1], 0);
            if (super.g_li != null) {
                w1.f(this.t_int + 1, this.P + this.i_int - (this.I + 15 * _9.j_int - 4), this.q_int - 2, this.I, 15530985, var1);
            }

            if (this.r_boolean) {
                v_t.H(
                    this.D,
                    this.t_int + this.q_int / 2,
                    this.P
                        + 4
                        + (this.i_int - this.O) / 2
                        + this.u_Vector.size() * _9.z_byte / 2
                        + (this.i_int - (4 + (this.i_int - this.O) / 2 + this.u_Vector.size() * _9.z_byte / 2)) / 2,
                    0,
                    3,
                    var1
                );
            }

            if (this.b_int > 0) {
                li var3 = (li)this.m_Vector.elementAt(this.Z);
                vo.S.R(var1, var3.R, vo.f_int, this.P + this.i_int - (this.I + 15 * _9.j_int - 4) + this.I / 2 - _9.U / 2, 2);
                if (this.b_int > 1) {
                    vo.GU
                        .i(
                            var1,
                            vo.f_int - this.Q / 2 - 11,
                            (vo.O != 2 ? _9.U / 2 : 0)
                                + this.P
                                + this.i_int
                                - (this.I + 15 * _9.j_int - 4)
                                + _j.i_int / 2
                                + 1
                                + (vo.O == 1 ? -7 : 0)
                                + (vo.O == 0 ? -3 : 0),
                            17 + this.Q,
                            this.e_int / 3,
                            this.o_int / 3
                        );
                }
            } else if (super.g_li != null) {
                vo.S.R(var1, super.g_li.R, vo.f_int, this.P + this.i_int - (this.I + 15 * _9.j_int - 4) + this.I / 2 - _9.U / 2, 2);
            }

            for (int var4 = 0; var4 < this.u_Vector.size(); var4++) {
                vo.a_mr
                    .R(
                        var1,
                        (String)this.u_Vector.elementAt(var4),
                        vo.f_int,
                        this.P + 4 + (this.i_int - this.O) / 2 - this.u_Vector.size() * _9.z_byte / 2 + var4 * _9.z_byte,
                        2
                    );
            }
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case -2:
                d9.P_d9().W();
                return;
            case -1:
                this.r_boolean = false;
                vo.Gs = null;
                return;
            default:
                vo.GB.K(var1, var2);
        }
    }

    private void Y(int var1) {
        if (this.b_int > 0) {
            this.Z += var1;
            if (this.Z < 0) {
                this.Z = this.b_int - 1;
            }

            if (this.Z >= this.b_int) {
                this.Z = 0;
            }

            li var2 = (li)this.m_Vector.elementAt(this.Z);
            super.g_li = var2;
        }
    }

    public final void l() {
        if (this.r_boolean) {
            this.D++;
            if (this.D >= 8) {
                this.D = 0;
            }

            if ((long)vo.I() - this.h_long > 30L) {
                String var2 = "";

                for (int var3 = 0; var3 < this.u_Vector.size(); var3++) {
                    var2 = var2 + (String)this.u_Vector.elementAt(var3) + " ";
                }

                vo.U(var2, -2, null);
            }
        }

        if (this.k_long != -1L && System.currentTimeMillis() / 100L - this.k_long > 0L) {
            vo.Gw[5] = true;
        }

        if (this.e_int > 0) {
            this.e_int--;
        }

        if (this.o_int > 0) {
            this.o_int--;
        }

        if (vo.g(4)) {
            this.Y(-1);
            this.e_int = 5;
        } else if (vo.g(6)) {
            this.Y(1);
            this.o_int = 5;
        }

        label60:
        if (vo.G8) {
            int var4 = 0;
            if (this.m_Vector != null && this.m_Vector.size() > 0) {
                li var6 = (li)this.m_Vector.elementAt(this.Z);
                var4 = vo.S.Q(var6.R) + 20;
            } else if (super.g_li != null) {
                var4 = vo.S.Q(super.g_li.R) + 20;
            }

            var4 *= _9.j_int;
            if (super.g_li != null && vo.S(vo.f_int - var4 / 2, this.P + this.i_int - (this.I + 18 * _9.j_int - 4), var4, this.I)) {
                vo.p();
                this.A(super.g_li);
            } else {
                if (!vo.S(this.t_int + 1, this.P + this.i_int - (this.I + 18 * _9.j_int - 4), this.q_int - 2, this.I)) {
                    break label60;
                }

                int var7;
                if ((var7 = vo.f_int - vo.u_int) > var4 / 2) {
                    this.Y(-1);
                    this.e_int = 5;
                } else if (var7 < -var4 / 2) {
                    this.Y(1);
                    this.o_int = 5;
                }
            }

            vo.G8 = false;
        }

        super.l();
    }
}
