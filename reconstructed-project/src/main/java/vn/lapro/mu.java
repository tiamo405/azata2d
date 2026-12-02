package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class mu extends mf {
    public int x_int;
    public int W;
    public int V;
    public short B;
    public short k_short = -1;
    public long X;
    public boolean T;
    public boolean A;
    public boolean y_boolean;
    public boolean O = false;
    public byte m_byte;
    public byte C;
    public short f_short;
    public byte j_byte;
    public int Z;
    public int I;

    public final void V(Graphics var1) {
        int var2;
        if ((var2 = super.H * mb.P) >= qq.W().u_int - 10 && (var2 = this.x_int * mb.P) <= qq.W().u_int + vo.N + 10) {
            if (this.O) {
                var1.drawImage(_6.d_Image, (super.H - 13) * mb.P, (super.G - 18) * mb.P, 0);
            }

            var2 = _6._L.e_int;
            int var3 = _6._L.X;
            if (this.x_int == var2 && this.W == var3) {
                vo.p_mr.R(var1, "lv" + this.j_byte, super.H * mb.P, (super.G - 44) * mb.P, 2);
            }

            if (this.V != -1) {
                k7 var4;
                (var4 = t1.q(this.V)).r(var1, this.Z, super.H * mb.P, super.G * mb.P, 33);
                int var5 = var4.i_short * 60 + var4.v_short * 60;
                if ((this.B <= var5 || var4.v_short == -1) && this.m_byte != 100 && this.B >= 0) {
                    if (this.y_boolean) {
                        var1.drawImage(_6._N[1], (super.H + 5) * mb.P, (super.G - 12) * mb.P, 3);
                    }

                    if (this.A) {
                        var1.drawImage(_6._N[0], (super.H - 7) * mb.P, super.G * mb.P, 3);
                    }

                    if (this.x_int == var2 && this.W == var3 || this.k_short != -1 && this.k_short == _6.___int) {
                        var2 = var2 * 24 * mb.P;
                        var3 = var3 * 24 * mb.P;
                        if (this.k_short != -1 && this.k_short == _6.___int) {
                            var2 = this.x_int * 24 * mb.P;
                            var3 = this.W * 24 * mb.P;
                        }

                        var4.r(var1, 7, var2 - 3, var3 - 40 * mb.P, 33);
                        var1.setColor(1);
                        var1.fillRect(var2 - 4 * mb.P, var3 - 38 * mb.P, 31 * mb.P, 5 * mb.P);
                        var1.setColor(65280);
                        var1.fillRect(var2 - 3 * mb.P, var3 - 37 * mb.P, this.C * 30 / 100 * mb.P, 3 * mb.P);
                        var1.setColor(2512938);
                        var1.drawRect(var2 - 4 * mb.P, var3 - 38 * mb.P, 31 * mb.P, 4 * mb.P);
                        long var9 = (long)(var4.i_short * 60 * 60) - this.X;
                        long var11 = (long)(var4.i_short * 60 - this.B);
                        String var25 = "";
                        if (var9 < 0L) {
                            var9 = 0L;
                        }

                        long var14 = var9 / 60L / 60L;
                        long var16 = var9 / 60L % 60L;
                        long var18 = var9 % 60L;
                        String var26 = var25 + var14 + ":" + var16 + ":" + var18;
                        if (var11 <= 0L || var9 <= 0L) {
                            var26 = cx.Jg;
                        }

                        vo.p_mr.R(var1, var26, var2 + 5 * mb.P, var3 - 49 * mb.P, 0);
                        if ((var5 = this.B * 100 / (var4.i_short * 60) * 30 / 100) == 0) {
                            var5 = 1;
                        }

                        if (var5 >= 30) {
                            var5 = 29;
                        }

                        if (var4.i_short * 60 - this.B < 0) {
                            var5 = 30;
                        }

                        var1.setColor(1);
                        var1.fillRect(var2 - 4 * mb.P, var3 - 32 * mb.P, 31 * mb.P, 5 * mb.P);
                        var1.setColor(255, 255, 0);
                        var1.fillRect(var2 - 3 * mb.P, var3 - 31 * mb.P, var5 * mb.P, 3 * mb.P);
                        var1.setColor(2512938);
                        var1.drawRect(var2 - 4 * mb.P, var3 - 32 * mb.P, 31 * mb.P, 4 * mb.P);
                        byte var24 = 0;
                        if (this.y_boolean) {
                            var24 = 1;
                            _6.r_t.L(1, var2 + (5 + (this.A ? 6 : 0)) * mb.P, var3 - 22 * mb.P, 0, var1);
                        }

                        if (this.A) {
                            _6.r_t.L(0, var2 + (4 - var24 * 6) * mb.P, var3 - 22 * mb.P, 0, var1);
                        }
                    }
                }
            }

            if (!eu.v().K()) {
                vo.Ga.R(var1, "" + (this.I + 1), super.H * mb.P, (super.G - 15) * mb.P, 2);
            }
        }
    }
}
