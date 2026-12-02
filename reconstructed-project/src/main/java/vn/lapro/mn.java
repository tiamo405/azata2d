package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class mn extends m8 {
    public byte B;
    public byte N;
    private byte Q = 10;
    private byte F = -1;
    private byte q_byte = -1;
    private byte K;
    private byte s_byte = 6;
    public short j_short;
    public short x_short;
    public short[] A;
    public short[] v_shortArr;
    public int g_int;
    private int T = 0;

    public final void S() {
        this.K++;
        if (this.K >= 10) {
            this.K = 0;
        }

        if (this.s_byte < 9) {
            this.s_byte++;
        }

        this.T++;
        if (this.T >= 6) {
            this.T = 0;
        }

        super.a_int++;
        if (super.a_int == 12) {
            super.a_int = 0;
        }

        if (super.H < (m9.h_short + 1) * m9.z_int) {
            if (this.A != null && this.N < this.A.length && _q.x().II <= 0) {
                super.H = super.H + this.v_shortArr[this.N];
                if (this.v_shortArr[this.N] == 0) {
                    super.w_byte = 2;
                } else {
                    super.w_byte = 1;
                }

                this.A[this.N]--;
                if (this.A[this.N] <= 0) {
                    this.N++;
                    if (this.N < this.v_shortArr.length) {
                        if (this.s_byte == 9 && this.v_shortArr[this.N] == 0) {
                            this.s_byte = 0;
                        } else if (this.F == -1 && this.v_shortArr[this.N] == 2) {
                            this.F = 20;
                        } else if (this.q_byte == -1 && this.v_shortArr[this.N] == 5) {
                            this.q_byte = 20;
                        }
                    }
                }
            } else {
                super.w_byte = 0;
                if (this.v_shortArr != null && _q.x().II <= 0) {
                    super.H = super.H + this.v_shortArr[this.v_shortArr.length - 1];
                }

                if (this.Q == 10 && this.A != null && this.N >= this.A.length) {
                    this.Q = _q.x().m_byte++;
                }
            }

            if (this.F >= 0) {
                this.F--;
            }

            if (this.q_byte >= 0) {
                this.q_byte--;
            }
        }
    }

    public final void V(Graphics var1) {
        qs var2;
        if ((var2 = k9.I(this.j_short)).T != -1) {
            int var3 = var2.s_short / 5;
            var1.drawRegion(var2.g_Image, 0, _q.r_byteArr2[super.w_byte][super.a_int] * var3, var2.p_short, var3, 0, super.H * mb.P, super.G * mb.P, 33);
            if (_q.x().I0 && this.g_int > 0) {
                vo.a_mr.R(var1, "" + this.g_int, super.H * mb.P - var2.p_short / 2 - 8 * mb.P, super.G * mb.P - _9.z_byte / 2 - 3 * mb.P, 1);
            }

            if (this.F >= 0) {
                var1.drawImage(_q.Ih, super.H * mb.P + var2.p_short / 2, super.G * mb.P - var3, 33);
            }

            if (this.s_byte < 9) {
                var1.drawImage(_q.IY[this.s_byte / 3], super.H * mb.P, super.G * mb.P, 3);
            }

            if (this.q_byte >= 0) {
                var1.drawImage(_q.I2, super.H * mb.P + var2.p_short / 2, super.G * mb.P - var3, 33);
                var1.drawImage(_q.L[this.K / 2], super.H * mb.P - var2.p_short / 2, super.G * mb.P, 3);
            }

            if (super.Y == qq.W().l_m8.Y) {
                var1.drawImage(d9.l_Image, super.H * mb.P, super.G * mb.P - var3 - this.T / 2 - 10 * mb.P, 3);
            }
        }
    }
}
