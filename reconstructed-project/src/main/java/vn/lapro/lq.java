package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class lq {
    private int V = 1;
    public byte t_byte = 9;
    public m6 s_m6;
    ta[] r_taArr;
    ta[] z_taArr;
    private ta[] y_taArr;
    private int j_int = 0;
    int o_int = 10;
    private int h_int = -8;
    int q_int = 0;
    int B = -1;
    int A = -1;
    private int v_int;
    boolean K = false;
    boolean J = false;
    boolean H = false;
    private boolean C = false;
    private ta[] Z;
    private ta S;
    private ta N;
    private ta e_ta;
    public static int[] Q = new int[]{12577266, 10341591};
    private int O = 0;
    private int W = 0;
    private int u_int = 0;

    public lq() {
        this.t_byte = (byte)(7 + tn.W(4));
        this.Z = new ta[2];

        for (int var1 = 0; var1 < 2; var1++) {
            this.Z[var1] = new ta(-10, 0, var1 * 15);
        }

        this.y_taArr = new ta[2];
        this.y_taArr[0] = new ta();
        this.y_taArr[1] = new ta();
        this.r_taArr = new ta[this.t_byte];
        this.z_taArr = new ta[this.t_byte];

        for (int var2 = 0; var2 < this.t_byte; var2++) {
            this.r_taArr[var2] = new ta();
            this.z_taArr[var2] = new ta();
        }

        this.S = new ta(0, 0, -1);
        this.N = new ta(0, 0, -1);
        this.e_ta = new ta();
    }

    public final void x() {
        this.j_int = 0;
        this.q_int = 0;
        this.h_int = -(10 + tn.W(4));
        this.B = -1;
        this.K = false;
        this.J = false;
        this.C = false;
    }

    public final void A(m6 var1) {
        this.s_m6 = var1;
        if (var1.r_byte == 0) {
            this.V = 1;
        } else {
            this.V = -1;
        }

        this.x();
        this.B = 0;
        this.A = 0;
        wy var2;
        if ((var2 = k9.I(var1.kS, 70)).Y >= 0) {
            var2 = (wy)k9.J(var2.Y);
        }

        kt var3 = k9.E[var2.d_shortArr[3]];
        kt var4 = k9.E[var2.d_shortArr[14]];
        int var5 = var1.H;
        int var6 = var1.G + var1.k0_byte;
        this.y_taArr[0].e_int = var5 + var2.t_byteArr[3] * _9.j_int + var3.p_short * _9.j_int;
        this.y_taArr[0].X = var6 + var2.y_byteArr[3] * _9.j_int - 5 * (_9.j_int - 1);
        this.y_taArr[1].e_int = var5 + var2.t_byteArr[14] * _9.j_int + var4.p_short * _9.j_int;
        this.y_taArr[1].X = var6 + var2.y_byteArr[14] * _9.j_int - 5 * (_9.j_int - 1);
        this.S.A = -1;
        if (var1.Y == GameMidlet.a_m6.Y) {
            d9.P_d9();
            d9.x((byte)13);
        }
    }

    public final void e() {
        this.j_int++;
        this.o_int = 10;

        for (int var1 = 0; var1 < this.t_byte; var1++) {
            this.r_taArr[var1].e_int = this.y_taArr[1].e_int;
            this.r_taArr[var1].X = this.y_taArr[1].X;
        }
    }

    public final void M(int var1) {
        this.r_taArr[0].e_int = this.y_taArr[var1].e_int;
        this.r_taArr[0].X = this.y_taArr[var1].X;
        if (var1 == 1) {
            this.s_m6.w_byte = 13;
        } else {
            this.s_m6.w_byte = 2;
        }
    }

    public final void y() {
        if (this.s_m6 != null) {
            this.u_int++;
            if (this.u_int >= 6) {
                this.u_int = 0;
            }

            if (this.j_int != 0) {
                if (this.q_int == 1) {
                    for (int var2 = 1; var2 < this.t_byte - 2; var2++) {
                        this.r_taArr[var2].X += 6;
                    }

                    label267: {
                        if (this.C && this.A > 0) {
                            this.O++;
                            if (this.O < 2) {
                                int var10 = 1;

                                while (true) {
                                    if (var10 >= this.t_byte) {
                                        break label267;
                                    }

                                    this.r_taArr[var10].e_int -= 6;
                                    var10++;
                                }
                            }

                            if (this.O > 4 && this.O < 8) {
                                int var9 = 1;

                                while (true) {
                                    if (var9 >= this.t_byte) {
                                        break label267;
                                    }

                                    this.r_taArr[var9].e_int += 6;
                                    var9++;
                                }
                            }

                            if (this.O <= 14) {
                                break label267;
                            }

                            this.W--;
                            if (this.W >= 0) {
                                break label267;
                            }

                            this.O = 0;
                        }

                        this.W = tn.W(20);
                    }

                    if (this.o_int == 10) {
                        this.o_int = 7;
                    }
                }

                boolean var11 = false;
                int var3 = this.t_byte - 1;
                byte var4 = 1;
                if (this.J) {
                    var4 = 0;
                }

                for (int var5 = 1; var5 < this.t_byte - this.q_int * var4; var5++) {
                    int var6;
                    if ((var6 = tn.W(this.r_taArr[var5].e_int, this.r_taArr[var5].X, this.r_taArr[var5 - 1].e_int, this.r_taArr[var5 - 1].X)) > this.o_int + 1) {
                        var11 = true;
                        int var7 = var6 - this.o_int;
                        var6 = tn.q(this.r_taArr[var5 - 1].e_int - this.r_taArr[var5].e_int, -(this.r_taArr[var5 - 1].X - this.r_taArr[var5].X));
                        int var8 = var7 * tn.L(tn.G(var6)) >> 10;
                        var6 = -(var7 * tn.V(tn.G(var6))) >> 10;
                        this.r_taArr[var5].e_int += var8;
                        this.r_taArr[var5].X += var6;
                    }
                }

                if (this.r_taArr[var3].X < this.s_m6.G + this.s_m6.k0_byte + 5) {
                    this.r_taArr[var3].e_int += 10;
                    this.r_taArr[var3].X = this.r_taArr[var3].X + this.h_int;
                    this.h_int++;
                }

                if (!this.J) {
                    for (int var20 = var3 - 1; var20 > 0; var20--) {
                        int var23;
                        if ((var23 = tn.W(this.r_taArr[var20].e_int, this.r_taArr[var20].X, this.r_taArr[var20 + 1].e_int, this.r_taArr[var20 + 1].X))
                            > this.o_int + 1) {
                            var11 = true;
                            int var26 = tn.q(this.r_taArr[var20 + 1].e_int - this.r_taArr[var20].e_int, -(this.r_taArr[var20 + 1].X - this.r_taArr[var20].X));
                            int var24;
                            int var27 = (var24 = var23 - this.o_int) * tn.L(tn.G(var26)) >> 10;
                            var23 = -(var24 * tn.V(tn.G(var26))) >> 10;
                            this.r_taArr[var20].e_int += var27;
                            this.r_taArr[var20].X += var23;
                        }
                    }
                }

                if (!var11) {
                    this.q_int = 1;
                }
            }

            if (this.B != -1) {
                this.B++;
                if (vo.v_int % 4 == 2) {
                    if (this.s_m6.w_byte == 2) {
                        this.s_m6.w_byte = 13;
                        if (this.B > 16) {
                            this.e();
                            this.B = -1;
                        }
                    } else {
                        this.s_m6.w_byte = 2;
                    }
                }
            }

            if (this.K) {
                if (this.o_int > 4 && vo.v_int % 6 == 3) {
                    this.o_int--;
                }

                if (!this.J && vo.v_int % 6 == 3 && this.s_m6 != GameMidlet.a_m6) {
                    if (this.s_m6.w_byte == 2) {
                        this.M(1);
                    } else {
                        this.M(0);
                    }
                }

                if (this.J && this.o_int <= 4) {
                    this.o_int = 2;
                    int var12 = 0;
                    if (!this.C) {
                        for (int var16 = 0; var16 < this.t_byte - 1; var16++) {
                            int var19 = this.r_taArr[var16 + 1].e_int;
                            if (tn.h(this.r_taArr[var16 + 1].e_int - this.r_taArr[var16].e_int) > 1) {
                                var12++;
                            }
                        }
                    }

                    if (var12 == 0 && !this.C) {
                        this.S.A = -2;
                        this.C = true;
                    }
                }
            }

            if (this.H && (this.s_m6.w_byte == 2 || this.s_m6.w_byte == 13)) {
                this.A(this.s_m6);
                this.H = false;
            }

            if (this.q_int != 0) {
                for (int var13 = 0; var13 < 2; var13++) {
                    if (this.Z[var13].A == 0 || this.Z[var13].e_int == -10) {
                        this.Z[var13].e_int = this.z_taArr[this.t_byte - 2].e_int;
                        this.Z[var13].X = this.z_taArr[this.t_byte - 2].X;
                    }

                    if (this.K) {
                        this.Z[var13].A += 2;
                    } else {
                        this.Z[var13].A++;
                    }

                    if (this.Z[var13].A > 25 + (this.K ? 10 : 0)) {
                        this.Z[var13].A = 0;
                    }
                }
            }

            if (!this.J && this.q_int == 1) {
                if (this.S.A == -1) {
                    this.S.e_int = this.N.e_int = this.e_ta.e_int = this.r_taArr[this.t_byte - 1].e_int;
                    this.S.X = this.N.X = this.e_ta.X = this.r_taArr[this.t_byte - 1].X;
                    this.S.A = 0;
                    this.v_int = -1;
                }

                int var14 = this.e_ta.e_int - this.N.e_int;
                int var17 = this.e_ta.X - this.N.X;
                if (this.v_int > 0) {
                    this.v_int--;
                }

                if ((this.v_int <= 0 || this.K) && vo.v_int % 2 == 1) {
                    if (tn.h(var14) > 0) {
                        if (var14 > 0) {
                            this.e_ta.e_int--;
                        } else {
                            this.e_ta.e_int++;
                        }

                        this.r_taArr[this.t_byte - 1].e_int = this.e_ta.e_int;
                    }

                    if (tn.h(var17) > 0) {
                        if (var17 > 0) {
                            this.e_ta.X--;
                        } else {
                            this.e_ta.X++;
                        }

                        this.r_taArr[this.t_byte - 1].X = this.e_ta.X;
                    }
                }

                if (tn.h(var14) <= 0 && tn.h(var17) <= 0) {
                    this.v_int = 50 + tn.W(100);
                    this.N.e_int = this.S.e_int + 10 - tn.W(20);
                    this.N.X = this.S.X + tn.W(6);
                }
            }

            if (this.s_m6.r_byte == 0) {
                this.V = 1;
            } else {
                this.V = -1;
            }

            for (int var15 = 0; var15 < this.t_byte; var15++) {
                int var18 = this.r_taArr[var15].e_int - this.s_m6.H;
                if (var15 != this.t_byte - 2 || tn.h(this.z_taArr[var15].e_int - (this.s_m6.H + this.V * var18)) > 1) {
                    this.z_taArr[var15].e_int = this.s_m6.H * _9.j_int + this.V * var18;
                }

                this.z_taArr[var15].X = this.r_taArr[var15].X;
            }
        }
    }

    public final void m(Graphics var1) {
        if (!this.H && this.B == -1) {
            if (_9.j_int > 1) {
                var1.translate(0, this.s_m6.G);
            }

            if (this.q_int != 0 && !this.J && this.Z[0].e_int > 0 && this.Z[0].e_int > qq.W().u_int && this.Z[0].e_int < qq.W().u_int + vo.N) {
                var1.setColor(Q[m9.s_byte]);

                for (int var2 = 0; var2 < 2; var2++) {
                    var1.drawRoundRect(
                        this.Z[var2].e_int - this.Z[var2].A / 2,
                        this.Z[var2].X - this.Z[var2].A / 4,
                        this.Z[var2].A,
                        this.Z[var2].A / 2,
                        this.Z[var2].A,
                        this.Z[var2].A
                    );
                }
            }

            var1.setColor(8685448);
            if (this.z_taArr[0].e_int > qq.W().u_int && this.z_taArr[0].e_int < qq.W().u_int + vo.N
                || this.z_taArr[this.t_byte - 1].e_int > qq.W().u_int && this.z_taArr[this.t_byte - 1].e_int < qq.W().u_int + vo.N) {
                for (int var3 = 0; var3 < this.t_byte - 1 - this.q_int; var3++) {
                    if (this.z_taArr[var3 + 1].X < this.s_m6.G + this.s_m6.k0_byte + 20) {
                        var1.drawLine(this.z_taArr[var3].e_int, this.z_taArr[var3].X, this.z_taArr[var3 + 1].e_int, this.z_taArr[var3 + 1].X);
                    }
                }

                if (this.q_int == 0 && this.z_taArr[this.t_byte - 1].X < this.s_m6.G + this.s_m6.k0_byte + 10) {
                    w1.f(this.z_taArr[this.t_byte - 1].e_int, this.z_taArr[this.t_byte - 1].X, 2, 2, 0, var1);
                }

                var1.drawImage(_p.K().l_Image, this.z_taArr[this.t_byte - 2].e_int, this.z_taArr[this.t_byte - 2].X, 3);
                if (this.J && this.A > 0) {
                    int var10001 = 0 + this.u_int / 3;
                    int var10002 = this.z_taArr[this.t_byte - 2].e_int + 2;
                    int var10003 = this.z_taArr[this.t_byte - 2].X + 4;
                    _p.K().G.H(var10001, var10002, var10003, 0, 24, var1);
                    w0 var4;
                    if (vo.v_int % 10 > 5 && (var4 = (w0)k9.J((short)this.A)) != null) {
                        var4.K(var1, this.s_m6.H * _9.j_int, this.s_m6.G - 55 * _9.j_int, 3);
                    }
                }
            }

            if (_9.j_int > 1) {
                var1.translate(0, -this.s_m6.G);
            }
        }
    }
}
