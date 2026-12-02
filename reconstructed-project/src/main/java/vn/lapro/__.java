package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class __ extends _m {
    private static __ w___;
    private Vector s_Vector;
    public int E;
    public int d_int;
    public int u_int;
    public int P;
    public int T;
    private int r_int;
    public int i_int;
    public static t t_t;
    private boolean W = false;
    private int e_int;
    private int p_int;
    private int h_int;
    private int n_int;
    private int a_int;
    private int b_int;
    private int I = 0;
    public static hm S;
    public static short[] Z;
    private int f_int;
    private int Q;
    private int o_int = 0;
    private int k_int;
    private boolean y_boolean = false;
    private long A;
    private long H;
    private long l_long;
    private static long m_long;

    public static __ G() {
        return w___ == null ? (w___ = new __()) : w___;
    }

    public __() {
        if (vo.O == 0) {
            super.X = new li(cx.dZ, 0);
        }

        super.J = new li(cx.dp_String, 1);
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.v();
                return;
            case 1:
                this.W = false;
                vo.j__m = null;
                if (S != null) {
                    S.l();
                }
        }
    }

    public final void p(Vector var1, int var2, int var3, int var4) {
        if (var1.size() != 0) {
            if (vo.O > 0) {
                super.B = true;
            }

            this.I = var1.size();
            this.b_int = vo.m_int;
            this.W = true;
            this.P = this.I * var3 + (_9.M << 1) + 4;
            if (this.P > vo.N) {
                this.P = vo.N;
            }

            this.d_int = var2 - this.P / 2;
            this.T = var4 + (_9.M << 1) + 4;
            if (this.d_int < 0) {
                this.d_int = 0;
            }

            this.u_int = vo.T - vo.y_int - this.T - (_9.M << 1);
            this.r_int = this.u_int;
            this.i_int = var4;
            this.s_Vector = var1;
            this.L();
            this.a_int = this.I * this.i_int - (this.P - (_9.M << 1) - 4);
            if (this.a_int < 0) {
                this.a_int = 0;
            }

            this.Q = this.P;
            S = null;
            Z = null;
            vo.j__m = this;
        }
    }

    private void L() {
        if (this.E < 0) {
            this.E = 0;
        }

        if (this.E >= this.I) {
            this.E = 0;
        }
    }

    public final void b(Vector var1, int var2) {
        if (var1.size() != 0) {
            if (vo.O > 0) {
                super.B = true;
            }

            this.i_int = _j.i_int;
            Z = null;
            this.b_int = vo.m_int;
            this.s_Vector = var1;
            this.I = this.s_Vector.size();
            this.P = this.T = 0;

            for (int var4 = 0; var4 < this.I; var4++) {
                li var3 = (li)this.s_Vector.elementAt(var4);
                int var5;
                if ((var5 = vo.S.Q(var3.R) + 20) > this.P) {
                    this.P = var5;
                }

                this.T = this.T + this.i_int;
            }

            if (this.P < vo.N / 3) {
                this.P = vo.N / 3;
            }

            if (this.P > vo.N - 4) {
                this.P = vo.N - 4;
            }

            this.T += 4;
            if (var2 == 0) {
                this.d_int = 2 * (vo.O != 0 ? 2 : 1);
            } else if (var2 == 1) {
                this.d_int = vo.N - this.P - 2;
            } else {
                this.d_int = (vo.N >> 1) - (this.P >> 1);
            }

            if (this.I > 5) {
                this.T = _j.i_int * 5 + 4;
            }

            this.u_int = vo.m_int - this.T - _9.M - vo.y_int;
            if (_l.l_boolean) {
                this.u_int = vo.T - vo.y_int - this.T - 5;
            }

            if (vo.m_int < 200) {
                this.u_int += 10;
            }

            this.r_int = vo.m_int - this.i_int;
            if (vo.O > 0) {
                this.u_int = vo.T - this.T - _9.M - 3;
                if (vo.O == 1) {
                    this.u_int -= 7;
                }

                super.X = null;
            }

            this.W = false;
            this.E = 0;
            this.a_int = (this.I - 5) * this.i_int;
            if (this.a_int < 0) {
                this.a_int = 0;
            }

            this.e_int = 0;
            this.p_int = 0;
            if (vo.F) {
                vo.r();
            }

            S = null;
            this.Q = this.T;
            vo.j__m = this;
        }
    }

    private void v() {
        this.W = false;
        vo.j__m = null;
        li var1;
        if ((var1 = (li)this.s_Vector.elementAt(this.E)).j__9 != null) {
            var1.j__9.d(var1.I);
        } else if (var1.s_hm != null) {
            var1.s_hm.l();
        } else {
            vo.GB.j(var1.I, var1.v_short);
        }
    }

    public final void l() {
        super.l();
        this.H++;
        boolean var1 = false;
        if (vo.g(2) || vo.g(4)) {
            var1 = true;
            this.E--;
            if (this.E < 0) {
                this.E = this.I - 1;
            }

            super.B = false;
        } else if (vo.g(8) || vo.g(6)) {
            var1 = true;
            this.E++;
            if (this.E > this.I - 1) {
                this.E = 0;
            }

            super.B = false;
        }

        if (vo.r_boolean && vo.g(this.d_int - 2, this.r_int - 7, this.P + 4, this.T + 15)) {
            vo.r_boolean = false;
            this.o_int = this.p_int;
            this.A = System.currentTimeMillis() / 10L;
            this.y_boolean = true;
        }

        if (this.y_boolean) {
            int var2 = vo.Z();
            if (this.W) {
                var2 = vo.u();
            }

            long var3 = System.currentTimeMillis() / 10L - this.A;
            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.k_int = vo.D;
                    this.l_long = this.H;
                }

                this.f_int = 0;
                if (Math.abs(var2) < 20 * _9.j_int) {
                    int var5 = this.r_int;
                    int var6 = (this.e_int + vo.D - var5) / this.i_int;
                    if (this.W) {
                        var5 = this.d_int;
                        var6 = (this.e_int + vo.u_int - var5) / this.i_int;
                    }

                    this.E = var6;
                    this.L();
                }

                if (tn.h(var2) >= 20 * _9.j_int) {
                    super.B = true;
                } else if (var3 > 10L && var3 < 20L) {
                    super.B = false;
                }

                this.e_int = this.o_int + var2;
                if (this.e_int < 0 || this.e_int > this.a_int) {
                    this.e_int = this.o_int + var2 / 3;
                }

                this.p_int = this.e_int;
            }

            if (vo.G8 && vo.g(this.d_int - 2, this.r_int - 7, this.P + 4, this.T + 15)) {
                int var11 = (int)(this.H - this.l_long);
                int var12;
                if (tn.h(var12 = this.k_int - vo.D) > 40 && var11 < 10 && this.e_int > 0 && this.e_int < this.a_int) {
                    this.f_int = var12 / var11 * 10;
                }

                this.l_long = -1L;
                if (Math.abs(var2) < 20 * _9.j_int) {
                    if (var3 <= 10L) {
                        super.B = false;
                    }

                    if (!super.B) {
                        var2 = this.r_int;
                        var2 = (this.e_int + vo.D - var2) / this.i_int;
                        if (this.W) {
                            var2 = this.d_int;
                            var2 = (this.e_int + vo.u_int - var2) / this.i_int;
                        }

                        this.E = var2;
                        this.L();
                        this.v();
                    }
                }

                vo.G8 = false;
            }
        }

        if (vo.G8) {
            if (!this.y_boolean) {
                this.W = false;
                vo.j__m = null;
                if (S != null) {
                    S.l();
                }
            }

            this.y_boolean = false;
            vo.G8 = false;
        }

        if (var1) {
            this.e_int = this.E * this.i_int - this.P / 2 + this.i_int / 2;
            if (this.e_int > this.a_int) {
                this.e_int = this.a_int;
                return;
            }

            if (this.e_int < 0) {
                this.e_int = 0;
            }
        }
    }

    public final void g() {
        this.e_int = this.E * this.i_int - this.P / 2 + this.i_int / 2;
        if (this.e_int > this.a_int) {
            this.e_int = this.a_int;
        } else {
            if (this.e_int < 0) {
                this.e_int = 0;
            }
        }
    }

    public final void y(Graphics var1) {
        var1.translate(0, this.b_int);
        if (this.W) {
            vo.U(var1);
            vo.GU.f(var1, this.d_int, this.u_int, this.P, this.T);
            var1.translate(this.d_int + _9.M + 2, this.u_int + _9.M + 2);
            var1.setClip(0, 0, this.P - (_9.M << 1) - 4, this.i_int);
            var1.translate(-this.p_int, 0);
            int var3;
            if ((var3 = this.p_int / this.i_int) < 0) {
                var3 = 0;
            }

            int var4;
            if ((var4 = var3 + this.P / this.i_int + 2) > this.I) {
                var4 = this.I;
            }

            if (!super.B) {
                w1.K(var1, this.E * this.i_int, 0, this.i_int, this.i_int);
            }

            for (int var5 = var3; var5 < var4; var5++) {
                ((li)this.s_Vector.elementAt(var5)).O(var1, var5 * this.i_int + this.i_int / 2, this.i_int / 2);
            }

            if (this.E >= 0 && this.E < this.s_Vector.size()) {
                li var10 = (li)this.s_Vector.elementAt(this.E);
                var1.setClip(this.p_int - 50, -100, this.p_int + vo.N + 100, this.T + 200);
                var3 = this.E * this.i_int + this.i_int / 2;
                if (this.I * this.i_int + (_9.M << 1) + 10 > vo.N) {
                    var4 = vo.GA.Q(var10.R) / 2;
                    if (var3 - var4 < this.p_int) {
                        var3 = this.p_int + var4;
                    } else if (var3 + var4 > vo.N + this.p_int - 15) {
                        var3 = vo.N + this.p_int - var4 - 15;
                    }
                }

                vo.GA.R(var1, var10.R, var3, -_9.C - _9.M - 6 - (_9.j_int == 2 ? 15 : 0), 2);
            }

            vo.U(var1);
        } else if (this.I != 0) {
            var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
            vo.U(var1);
            if (_l.l_boolean) {
                vo.GU.P(var1, this.d_int - 2, this.r_int - 7, this.P + 4, this.T + 15);
            } else {
                vo.GU.f(var1, this.d_int - 2, this.r_int - 7, this.P + 4, this.T + 15);
            }

            var1.setClip(this.d_int, this.r_int, this.P, this.T);
            var1.translate(this.d_int + 3, this.r_int + 1);
            var1.translate(0, -this.p_int);
            int var7 = (this.i_int - _9.U) / 2;

            for (int var9 = 0; var9 < this.I; var9++) {
                var1.setColor(0);
                if (!this.B && var9 == this.E) {
                    if (_l.l_boolean) {
                        var1.setColor((int)m_long);
                        var1.fillRect(0, var9 * this.i_int, this.P - 6, this.i_int);
                    } else {
                        vo.GU.C(var1, var9 * this.i_int, this.P - 6, this.i_int);
                    }
                }

                short var11 = 0;
                if (Z != null && var9 < Z.length && Z[var9] != -1 && k9.I(Z[var9]) != null) {
                    var11 = k9.I(Z[var9]).p_short;
                    k9.J(var1, Z[var9], 3, var9 * this.i_int + var7 + 1, 0);
                }

                if (_l.l_boolean) {
                    vo.GA.R(var1, ((li)this.s_Vector.elementAt(var9)).R, var11 + 5, var9 * this.i_int + var7, 0);
                } else {
                    vo.GU.y(var1, ((li)this.s_Vector.elementAt(var9)).R, var11 + 5, var9 * this.i_int + var7, 0);
                }
            }
        }

        super.y(var1);
    }

    public final void i() {
        if (this.b_int != 0) {
            this.b_int = this.b_int + (-this.b_int >> 1);
        }

        if (this.b_int == -1) {
            this.b_int = 0;
        }

        if (this.f_int != 0) {
            if (this.p_int < 0 || this.p_int > this.a_int) {
                this.f_int = this.f_int - this.f_int / 4;
                this.p_int = this.p_int + this.f_int / 20;
                if (this.f_int / 10 <= 1) {
                    this.f_int = 0;
                }
            }

            if (this.p_int < 0) {
                if (this.p_int < -this.Q / 2) {
                    this.p_int = -this.Q / 2;
                    this.e_int = 0;
                    this.f_int = 0;
                }
            } else if (this.p_int > this.a_int) {
                if (this.p_int < this.a_int + this.Q / 2) {
                    this.p_int = this.a_int + this.Q / 2;
                    this.e_int = this.a_int;
                    this.f_int = 0;
                }
            } else {
                this.p_int = this.p_int + this.f_int / 10;
            }

            this.e_int = this.p_int;
            this.f_int = this.f_int - this.f_int / 10;
            if (this.f_int / 10 == 0) {
                this.f_int = 0;
            }
        } else if (this.p_int < 0) {
            this.e_int = 0;
        } else if (this.p_int > this.a_int) {
            this.e_int = this.a_int;
        }

        if (this.p_int != this.e_int) {
            this.n_int = this.e_int - this.p_int << 2;
            this.h_int = this.h_int + this.n_int;
            this.p_int = this.p_int + (this.h_int >> 4);
            this.h_int &= 15;
        }

        if (this.r_int > this.u_int) {
            int var1;
            if ((var1 = this.r_int - this.u_int >> 2) <= 0) {
                var1 = 1;
            }

            this.r_int -= var1;
        }

        this.r_int = this.u_int;
    }

    static {
        long var8 = 528424991947202493L;
        long var10002 = 9088235314693215788L ^ var8;
        byte var10001 = -1;
        m_long = var10002;
    }
}
