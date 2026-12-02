package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class d7 extends d1 {
    private short[] c_shortArr;
    private String[] r_StringArr;
    private int S;
    private int t_int;
    private int n_int;
    private int a_int;
    private int v_int;
    private int W;
    private int e_int;
    private int i_int;
    private int h_int = 0;
    private boolean G = false;
    private int y_int;
    private int P;
    private int K;
    private int b_int;

    public d7(short[] var1, String[] var2) {
        this.c_shortArr = var1;
        this.r_StringArr = var2;
        super.g_li = new li(cx.Jr, null);
        this.t_int = 150 * _9.j_int;
        this.S = 200 * _9.j_int;
        this.S = 0;

        for (int var3 = 0; var3 < var2.length; var3++) {
            int var4;
            if ((var4 = vo.S.Q(var2[var3]) + 40 * _9.j_int) > this.S) {
                this.S = var4;
            }
        }

        this.n_int = _9.C + 5 * _9.j_int;
        this.i_int = var1.length * this.n_int - (this.t_int - 10 * _9.j_int);
        if (this.i_int < 0) {
            this.i_int = 0;
        }
    }

    public final void l() {
        this.P++;
        boolean var2 = false;
        boolean var1 = true;
        if (vo.r_boolean && vo.S((vo.N - this.S) / 2, (vo.m_int - this.t_int) / 2, this.S, this.t_int) && !this.G) {
            this.h_int = this.v_int;
            this.G = true;
            this.y_int = 0;
        }

        if (this.G) {
            int var3 = vo.Z();
            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.b_int = vo.D;
                    this.K = this.P;
                }

                this.a_int = this.h_int + var3;
                this.y_int = 0;
                if (this.a_int < 0 || this.a_int > this.i_int) {
                    this.a_int = this.h_int + var3 / 2;
                }

                this.v_int = this.a_int;
            }

            if (vo.G8) {
                this.G = false;
                int var4 = this.P - this.K;
                int var5;
                if (tn.h(var5 = this.b_int - vo.D) > 40 && var4 < 10 && this.a_int > 0 && this.a_int < this.i_int) {
                    this.y_int = var5 / var4 * 10;
                }

                this.K = -1;
                if (Math.abs(var3) < 10) {
                    this.a_int = this.h_int + var3;
                }
            }
        }

        if (vo.GS[2]) {
            this.a_int = this.a_int - _9.C;
            var2 = true;
        } else if (vo.GS[8]) {
            var2 = true;
            this.a_int = this.a_int + _9.C;
        }

        if (var2) {
            if (this.a_int < 0) {
                this.a_int = 0;
            }

            if (this.a_int > this.i_int) {
                this.a_int = this.i_int;
            }
        }

        if (this.y_int != 0) {
            if (this.v_int < 0 || this.v_int > this.i_int) {
                this.y_int = this.y_int - this.y_int / 4;
                this.v_int = this.v_int + this.y_int / 20;
                if (this.y_int / 10 <= 1) {
                    this.y_int = 0;
                }
            }

            if (this.v_int < 0) {
                if (this.v_int < -this.t_int / 2) {
                    this.v_int = -this.t_int / 2;
                    this.a_int = 0;
                    this.y_int = 0;
                }
            } else if (this.v_int > this.i_int) {
                if (this.v_int < this.i_int + this.t_int / 2) {
                    this.v_int = this.i_int + this.t_int / 2;
                    this.a_int = this.i_int;
                    this.y_int = 0;
                }
            } else {
                this.v_int = this.v_int + this.y_int / 10;
            }

            this.a_int = this.v_int;
            this.y_int = this.y_int - this.y_int / 10;
            if (this.y_int / 10 == 0) {
                this.y_int = 0;
            }
        } else if (this.v_int < 0) {
            this.a_int = 0;
        } else if (this.v_int > this.i_int) {
            this.a_int = this.i_int;
        }

        if (this.v_int != this.a_int) {
            this.e_int = this.a_int - this.v_int << 2;
            this.W = this.W + this.e_int;
            this.v_int = this.v_int + (this.W >> 4);
            this.W &= 15;
        }

        super.l();
    }

    public final void y(Graphics var1) {
        vo.GU
            .q(
                var1,
                (vo.N - this.S) / 2,
                (vo.T - this.t_int) / 2 - (w1.o_byte + 3 * _9.j_int),
                this.t_int + w1.o_byte + 3 * _9.j_int,
                this.S,
                0,
                0,
                w1.W().G,
                w1.W().t_int,
                w1.o_byte,
                1,
                1,
                w1.W().A,
                w1.W().z_intArr,
                "Lịch sử"
            );
        vo.U(var1);
        var1.translate((vo.N - this.S) / 2, (vo.T - this.t_int) / 2);
        var1.setClip(0, 5 * _9.j_int, this.S, this.t_int - 10 * _9.j_int);
        var1.translate(0, -this.v_int);

        for (int var2 = 0; var2 < this.c_shortArr.length; var2++) {
            k9.J(var1, this.c_shortArr[var2], 15 * _9.j_int, 15 * _9.j_int + var2 * this.n_int, 3);
            vo.S.R(var1, this.r_StringArr[var2], 35 * _9.j_int, 15 * _9.j_int + var2 * this.n_int - _9.C / 2, 0);
        }

        super.y(var1);
    }
}
