package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class mi extends mq {
    public m6 g_m6;
    private Vector v_Vector = new Vector();
    private int j_int;
    private int X;
    private int F;
    private int e_int;
    private int z_int;
    private boolean C;
    public static Image[] x_ImageArr = new Image[2];
    private static byte[][] c_byteArr2 = new byte[][]{
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, {0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1}, {2, 2, 2, 3, 3, 3, 2, 2, 2, 3, 3, 3}
    };

    public mi(m6 var1) {
        super.b_byte = 4;
        this.g_m6 = var1;
        super.u_ta = new ta();
        super.u_ta.e_int = this.g_m6.H - 40 + tn.W(80);
        super.u_ta.X = this.g_m6.G - 20 + tn.W(40);
        super.V = super.H = super.u_ta.e_int;
        super.h_int = super.G = super.u_ta.X;
        wy var2 = (wy)k9.J(this.g_m6.kL);
        this.F = var2.l_byte;
    }

    public final void t() {
        if (this.v_Vector.size() > 0) {
            ta var1 = (ta)this.v_Vector.elementAt(0);
            super.u_ta.e_int = var1.e_int;
            super.u_ta.X = var1.X;
            this.v_Vector.removeElementAt(0);
        } else {
            int var2 = tn.W(20) - 10;
            if (tn.h(super.u_ta.e_int + var2 - GameMidlet.a_m6.H) >= 35) {
                var2 = 0;
            }

            super.u_ta.e_int += var2;
            super.u_ta.X = super.G;
        }

        if (super.u_ta.e_int < 0) {
            super.u_ta.e_int = 5;
        } else if (super.u_ta.e_int > m9.h_short * 24) {
            super.u_ta.e_int = m9.h_short * 24 - 5;
        } else if (super.u_ta.X < 0) {
            super.u_ta.X = 5;
        } else {
            if (super.u_ta.X > m9.Q * 24 - 24) {
                super.u_ta.X = m9.Q * 24 - 30;
            }
        }
    }

    public final void U() {
        this.t();
    }

    public final void S() {
        if (vo.v_int % (3 - this.F) == 0) {
            super.a_int++;
        }

        if (super.w_byte == 1 && super.G == super.h_int && this.C) {
            if (this.z_int == 1) {
                this.e_int++;
                if (this.e_int > 3) {
                    this.z_int = -1;
                }
            } else {
                this.e_int--;
                if (this.e_int < -3) {
                    this.z_int = 1;
                }
            }
        }

        if (super.a_int >= 12) {
            super.a_int = 0;
        }

        if ((this.j_int != this.g_m6.H || this.X != this.g_m6.G) && tn.W(this.j_int, this.X, this.g_m6.H, this.g_m6.G) > 40) {
            int var2 = 10 + tn.W(20);
            if (this.g_m6.r_byte == 0) {
                var2 = -(10 + tn.W(20));
            }

            if (m9.u(this.g_m6.H + var2, this.g_m6.G) != 80) {
                var2 = 0;
            }

            this.v_Vector.addElement(new ta(this.g_m6.H + var2, this.g_m6.G));
            this.j_int = this.g_m6.H + var2;
            this.X = this.g_m6.G;
        }

        if (super.w_byte != 1) {
            if (super.f_int <= 0) {
                this.t();
                if (super.u_ta.e_int > super.H) {
                    super.r_byte = 0;
                } else {
                    super.r_byte = 2;
                }

                this.h();
                super.w_byte = 1;
                return;
            }

            if (super.a_int == 0) {
                super.w_byte = (byte)tn.W(3 + (this.F << 1));
                if (super.w_byte != 2) {
                    super.w_byte = 0;
                } else {
                    super.r_byte = (byte)tn.p(0, 2);
                }

                if (this.C) {
                    super.w_byte = 2;
                }
            }

            super.f_int--;
            if (tn.W(super.H, super.G, this.g_m6.H, this.g_m6.G) > 35) {
                super.P();
                super.f_int = 0;
                super.O = 4;
                return;
            }
        } else {
            this.H();
        }
    }

    public final void P() {
        super.P();
        super.f_int = 50 + tn.W(100);
        if (this.v_Vector.size() > 0) {
            this.t();
            if (super.u_ta.e_int > super.H) {
                super.r_byte = 0;
            } else {
                super.r_byte = 2;
            }

            this.h();
            super.w_byte = 1;
            super.f_int = 0;
            super.N = 1;
            super.O = 2 + this.F;
        } else {
            super.O = 1 + tn.W(this.F);
        }
    }

    public final void V(Graphics var1) {
        wy var2;
        if ((super.H + 15) * mb.P >= qq.W().u_int
            && (super.H - 15) * mb.P <= qq.W().u_int + vo.N
            && !this.g_m6.Z
            && (vo.O <= 0 || vo.GB != _k.D())
            && (var2 = (wy)k9.J(this.g_m6.kL)).n_short != -1) {
            if (var2.n_short >= 2000) {
                qs var10;
                if ((var10 = k9.m(var2.d_shortArr[c_byteArr2[super.w_byte][super.a_int]])).T != -1) {
                    if (!this.C && var2.y_byteArr[0] + var10.s_short < -10 && var10.s_short > 0) {
                        this.C = true;
                        this.z_int = 1;
                    }

                    var1.drawImage(x_ImageArr[this.C ? 0 : 1], super.H * mb.P, (super.G - 1) * mb.P, 3);
                    var1.drawRegion(
                        var10.g_Image,
                        0,
                        0,
                        var10.p_short,
                        var10.s_short,
                        super.r_byte,
                        super.H * mb.P
                            + var2.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P
                            - (super.r_byte == 2 ? (var2.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * _9.j_int << 1) + var10.p_short * _9.j_int : 0),
                        (super.G + this.e_int) * mb.P + var2.y_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P,
                        0
                    );
                    return;
                }

                return;
            }

            kt var3 = k9.E[var2.d_shortArr[c_byteArr2[super.w_byte][super.a_int]]];
            if (!this.C && var2.y_byteArr[0] + var3.U < -10 && var3.U > 0) {
                this.C = true;
                this.z_int = 1;
            }

            var1.drawImage(x_ImageArr[this.C ? 0 : 1], super.H * mb.P, (super.G - 1) * mb.P, 3);
            int var4 = var3.w_short * mb.P;
            int var5 = var3.Z * mb.P;
            int var6 = var3.p_short * mb.P;
            int var7 = var3.U * mb.P;
            int var8 = super.H * mb.P
                + var2.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P
                - (super.r_byte == 2 ? (var2.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * _9.j_int << 1) + var3.p_short * _9.j_int : 0);
            int var9 = (super.G + this.e_int) * mb.P + var2.y_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P;
            var1.drawRegion(k9.j(var3.V).Z, var4, var5, var6, var7, super.r_byte, var8, var9, 0);
        }
    }

    public final void N(Graphics var1, int var2, int var3, int var4) {
        wy var5;
        if ((var5 = (wy)k9.J(this.g_m6.kL)).n_short != -1) {
            int var6 = var3 + var5.y_byteArr[c_byteArr2[super.w_byte][super.a_int]];
            w1.f(var2 - 10, var6 - 10, 20, 3, 11381824, var1);
            var1.setColor(11072024);
            var1.drawRect(var2 - 10, var6 - 10, 20, 3);
            w1.f(var2 - 9, var6 - 9, var4 * 20 / 100, 2, 16644608, var1);
            if (var5.n_short >= 2000) {
                qs var13;
                if ((var13 = k9.m(var5.d_shortArr[c_byteArr2[super.w_byte][super.a_int]])).T != -1) {
                    var1.drawImage(x_ImageArr[this.C ? 0 : 1], var2, var3 - 1, 3);
                    var1.drawRegion(
                        var13.g_Image,
                        0,
                        0,
                        var13.p_short,
                        var13.s_short,
                        super.r_byte,
                        var2
                            + var5.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P
                            - (super.r_byte == 2 ? (var5.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * _9.j_int << 1) + var13.p_short * _9.j_int : 0),
                        var6 + this.e_int,
                        0
                    );
                    return;
                }

                return;
            }

            kt var12 = k9.E[var5.d_shortArr[c_byteArr2[super.w_byte][super.a_int]]];
            var1.drawImage(x_ImageArr[this.C ? 0 : 1], var2, var3 - 1, 3);
            var3 = var12.w_short * mb.P;
            int var7 = var12.Z * mb.P;
            int var8 = var12.p_short * mb.P;
            int var9 = var12.U * mb.P;
            var2 = var2
                + var5.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * mb.P
                - (super.r_byte == 2 ? (var5.t_byteArr[c_byteArr2[super.w_byte][super.a_int]] * _9.j_int << 1) + var12.p_short * _9.j_int : 0);
            int var14 = var6 + this.e_int;
            var1.drawRegion(k9.j(var12.V).Z, var3, var7, var8, var9, super.r_byte, var2, var14, 0);
        }
    }

    public final void H() {
        int var1 = super.O * this.g_m6.R / 100;
        if (this.g_m6.R >= 70) {
            var1 = super.O;
        }

        if (var1 <= 0) {
            var1 = 1;
        }

        int var2 = var1 * (super.N * tn.L(tn.G(super.Q)) >> 10);
        var1 = -var1 * super.N * tn.V(tn.G(super.Q)) >> 10;
        super.H = super.V + var2;
        super.G = super.h_int + var1;
        var1 = tn.W(super.V, super.h_int, super.H, super.G);
        super.N++;
        if (var1 > super.q_int) {
            this.P();
        }
    }
}
