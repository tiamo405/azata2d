package vn.lapro;

import javax.microedition.lcdui.Graphics;

public class mq extends m8 {
    public int N;
    public int Q;
    public int q_int;
    public int M = 0;
    public int f_int;
    public boolean T = false;
    public int E;
    public int K;
    public boolean R;
    public boolean[] n_booleanArr = new boolean[2];
    public byte A;
    public byte L;
    public byte U;
    public ta u_ta;
    public int I = 0;
    public boolean o_boolean = false;
    public int B = 0;

    public mq() {
        super.b_byte = 2;
    }

    public void q() {
    }

    public mq(int var1, int var2, int var3, byte var4) {
        ul var5 = t1.L(var4);
        super.S = var5.V;
        super.b_byte = 2;
        this.f(0, 0);
        super.r_byte = 0;
        super.w_byte = 0;
        super.Y = var3;
        this.M = 0;
        super.d_byte = 4;
        super.J = super.d_byte;
        super.O = 1;
        this.A = var4;
        super.a_int = tn.W(12);
    }

    public void V(Graphics var1) {
        ul var2;
        qs var3;
        if (super.H * mb.P + 30 >= qq.W().u_int
            && super.H * mb.P - 30 <= qq.W().u_int + vo.N
            && vo.GB != _k.D()
            && (var3 = k9.I((var2 = t1.L(this.A)).A[this.M])).T != -1) {
            if (super.p_short == 0) {
                super.p_short = (short)(var3.s_short / var2.X);
            }

            if (super.b_byte != 7) {
                this.U = var2.K[super.w_byte][super.a_int];
            }

            var1.drawRegion(
                var3.g_Image,
                0,
                this.U * super.p_short,
                var3.p_short,
                super.p_short,
                super.r_byte,
                super.H * mb.P,
                super.G * mb.P + this.L - (var2.Q == 4 ? super.p_short / 3 << 1 : 0),
                var2.Q != 4 ? 33 : 17
            );
            super.V(var1);
            this.F(var1, super.p_short + 2, super.H * mb.P, super.G * mb.P);
        }
    }

    public final void B(Graphics var1, int var2, int var3, boolean var4) {
        ul var5;
        qs var6;
        if ((var6 = k9.I((var5 = t1.L(this.A)).A[this.M])).T != -1) {
            if (super.p_short == 0) {
                super.p_short = (short)(var6.s_short / var5.X);
            }

            if (super.b_byte != 7) {
                this.U = var5.K[super.w_byte][super.a_int];
            }

            var1.drawRegion(var6.g_Image, 0, this.U * super.p_short, var6.p_short, super.p_short, super.r_byte, var2, var3 + this.L, var5.Q != 4 ? 33 : 17);
            this.F(var1, super.p_short + 2, var2, var3);
        }
    }

    private void F(Graphics var1, int var2, int var3, int var4) {
        int var5 = t1.L(this.A).Y * 60 - this.E;
        int var6 = this.M * 5;
        if (this.E > t1.L(this.A).Y * 60) {
            w1.f(var3 - (var6 + 22) * mb.P / 2, var4 - (18 + this.L) * mb.P - var2, (var6 + 22) * mb.P, 4 * mb.P, 1, var1);
            w1.f(var3 - (var6 + 20) * mb.P / 2, var4 - (17 + this.L) * mb.P - var2, this.K * (var6 + 20) / 100 * mb.P, 2 * mb.P, 65280, var1);

            try {
                _6.w();
                String var9;
                if ((var5 = _6.Q(this.A) * 24 * 60 - this.E) > 1440) {
                    var9 = "còn " + (var5 / 1440 + 1) + " ngày";
                } else {
                    var9 = var5 / 60 + ":" + var5 % 60;
                }

                vo.GA.R(var1, var9, var3, var4 - (13 + this.L) * mb.P - var2, 2);
            } catch (Exception var7) {
                var7.printStackTrace();
            }
        } else {
            w1.f(var3 - (var6 + 22) * mb.P / 2, var4 - (18 + this.L) * mb.P - var2, (var6 + 22) * mb.P, 4 * mb.P, 1, var1);
            w1.f(var3 - (var6 + 20) * mb.P / 2, var4 - (17 + this.L) * mb.P - var2, this.K * (var6 + 20) / 100 * mb.P, 2 * mb.P, 65280, var1);
            vo.GA.R(var1, var5 / 60 + ":" + var5 % 60, var3, var4 - (13 + this.L) * mb.P - var2, 2);
        }

        if (super.b_byte == 7) {
            var2 = 10;
        }

        if (this.n_booleanArr[0]) {
            _6.G.H(0, var3 - 10 * mb.P, var4 - (22 + this.L) * mb.P - var2, 0, 3, var1);
        }

        if (this.n_booleanArr[1]) {
            _6.G.H(1, var3 + 10 * mb.P, var4 - (22 + this.L) * mb.P - var2, 0, 3, var1);
        }
    }

    public void S() {
        if (this.o_boolean) {
            if (vo.I() - this.B > 10) {
                this.o_boolean = false;
                return;
            }
        } else {
            super.a_int++;
            if (super.a_int >= 12) {
                super.a_int = 0;
            }

            this.z();
            if (super.w_byte != 1) {
                if (super.a_int == 0) {
                    super.w_byte = (byte)tn.W(5 + (this.A - 50) * 5);
                    if (super.w_byte != 2) {
                        super.w_byte = 0;
                    } else {
                        super.r_byte = (byte)tn.p(0, 2);
                    }
                }

                if (this.f_int > 0) {
                    this.f_int--;
                    return;
                }

                this.U();
                if (this.u_ta.e_int > super.H) {
                    super.r_byte = 0;
                } else {
                    super.r_byte = 2;
                }

                this.h();
                super.w_byte = 1;
            } else {
                this.H();
            }

            super.S();
        }
    }

    public void U() {
    }

    public void z() {
    }

    public void H() {
        int var1 = super.O * (this.N * tn.L(tn.G(this.Q)) >> 10);
        int var2 = -super.O * this.N * tn.V(tn.G(this.Q)) >> 10;
        if (this.U(var1, var2)) {
            if (this.T(var1, var2)) {
                super.H = super.H + super.l_int;
                super.G = super.G + super.J;
            }

            this.P();
        } else {
            super.H = super.V + var1;
            super.G = super.h_int + var2;
            var1 = tn.W(super.V, super.h_int, super.H, super.G);
            this.N++;
            if (var1 > this.q_int) {
                this.P();
            }
        }
    }

    public void h() {
        this.q_int = tn.W(super.H, super.G, this.u_ta.e_int, this.u_ta.X);
        this.Q = tn.q(this.u_ta.e_int - super.H, -(this.u_ta.X - super.G));
    }

    public void t() {
        int var1 = tn.W(m9.h_short * 6) << 2;
        ta var2 = new ta(var1, tn.W(m9.Q * 6) << 2);
        this.u_ta = var2;
    }

    public void P() {
        super.w_byte = 0;
        super.V = super.H;
        super.h_int = super.G;
        super.l_int = 0;
        super.J = 0;
        this.N = 0;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
