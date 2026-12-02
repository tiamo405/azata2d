package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class th {
    private int o_int;
    private int D;
    private int K;
    private int T;
    private int B;
    private static byte k_byte;
    private static byte x_byte;
    public static ta t_ta;
    public static boolean i_boolean = false;
    private static boolean Q = false;
    private Image R;
    private static long b_long;

    public final void b(byte var1) {
        if (!i_boolean && GameMidlet.a_m6.w_byte != -1) {
            cs.F("/home.av");
            this.R = cs.r("839");
            cs.V();
            x_byte = var1;
            if (var1 == 1) {
                qq.W().u_int = qq.W().j_int = t_ta.e_int * _9.j_int - vo.f_int - 300;
            }

            this.D = m9.Q * m9.z_int + (vo.O != 0 ? vo.y_int : 0) / _9.j_int + 20 * _9.j_int;
            this.o_int = t_ta.e_int + 300;
            this.K = this.T = 15;
            this.B = 0;
            k_byte = 1;
            i_boolean = true;
            GameMidlet.a_m6.B((byte)-1);
            qq.n_boolean = true;
            Q = false;
            if (x_byte == 1) {
                GameMidlet.a_m6.Z = true;
            }
        }
    }

    public final void d() {
        if ((k_byte == 1 && x_byte == 1 || k_byte == -1 && x_byte == -1) && x_byte == -1 && !Q) {
            sa.r().D(8);
            GameMidlet.a_m6.Z = true;
            Q = true;
        }

        this.o_int = this.o_int - this.K;
        this.B = this.B + tn.h(this.T - this.K / 2);
        if (this.B >= 20) {
            this.B = 0;
            this.K = this.K - k_byte;
            if (this.K == 0) {
                k_byte = -1;
                this.T = (int)b_long;
                GameMidlet.a_m6.f(this.o_int, t_ta.X);
                GameMidlet.a_m6.B((byte)0);
                qq.n_boolean = false;
                GameMidlet.a_m6.Z = false;
                if (vo.Gh && w9.g().O_boolean()) {
                    if (m9.r_int == 9) {
                        (vo.Gx = new d4()).C();
                    } else if (x_byte == 1 && m9.r_int == 25) {
                        (vo.Gx = new d4()).U(d9.q_d9);
                    } else if (m9.r_int == 13 && d4.T < 8) {
                        (vo.Gx = new d4()).H();
                    } else if (x_byte == 1 && m9.r_int == 23) {
                        (vo.Gx = new d4()).S();
                    }
                }
            }
        }

        if ((this.o_int + 58) * _9.j_int < qq.W().u_int) {
            i_boolean = false;
            if (x_byte == -1) {
                vo.e();
            }
        }
    }

    public final void G(Graphics var1) {
        int var2 = 0;
        if (this.K > 1) {
            var2 = vo.v_int % 6 < 3 ? 1 : 0;
        }

        var1.drawImage(this.R, this.o_int * _9.j_int, (this.D + var2) * _9.j_int - this.R.getHeight(), 17);
    }

    static {
        long var0 = 6762255019372893500L;
        long var10002 = 842728842015724852L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
