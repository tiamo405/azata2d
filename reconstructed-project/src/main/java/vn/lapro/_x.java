package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _x extends _m {
    private int H;
    private int c_int;
    private int I;
    private int v_int;
    private int L;
    private int R;
    private int G;
    private int k_int;
    private int d_int;
    private int h_int;
    public static t r_t;
    private Vector E = new Vector();
    private int Q = 0;
    private int s_int;
    private int T;
    private int n_int;
    private boolean q_boolean = false;
    private boolean K = false;
    private long t_long;
    private long a_long;
    private long y_long;
    private int x_int;
    private int l_int;
    private int e_int;
    private int m_int;
    private int D;

    public _x() {
        this.I = 200 * _9.j_int;
        this.v_int = 190 * _9.j_int;
        this.H = (vo.N - this.I) / 2;
        this.c_int = (vo.m_int - this.v_int) / 2;
        this.R = 70 * _9.j_int;
        this.G = 120 * _9.j_int;
        this.L = this.I - this.G - 12 * _9.j_int;
        this.d_int = 30 * _9.j_int;
        this.k_int = this.d_int * 3 + 20 * _9.j_int;
        super.g_li = new li(cx.dZ, 0, this);
        super.J = new li(cx.dp_String, 1, this);
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                this.W();
                return;
            case 1:
                vo.j__m = null;
        }
    }

    public final void i() {
        if (this.T > 0) {
            this.T--;
            if (this.T == 0) {
                this.W();
            }
        }

        if (this.x_int != 0) {
            if (this.e_int < 0 || this.e_int > 0) {
                this.x_int = this.x_int - this.x_int / 4;
                this.e_int = this.e_int + this.x_int / 20;
                if (this.x_int / 10 <= 1) {
                    this.x_int = 0;
                }
            }

            if (this.e_int < 0) {
                if (this.e_int < -this.k_int / 2) {
                    this.e_int = -this.k_int / 2;
                    this.l_int = 0;
                    this.x_int = 0;
                }
            } else if (this.e_int > 0) {
                if (this.e_int < 0 + this.k_int / 2) {
                    this.e_int = 0 + this.k_int / 2;
                    this.l_int = 0;
                    this.x_int = 0;
                }
            } else {
                this.e_int = this.e_int + this.x_int / 10;
            }

            this.l_int = this.e_int;
            this.x_int = this.x_int - this.x_int / 10;
            if (this.x_int / 10 == 0) {
                this.x_int = 0;
            }
        } else if (this.e_int < 0) {
            this.l_int = 0;
        } else if (this.e_int > 0) {
            this.l_int = 0;
        }

        if (this.e_int != this.l_int) {
            this.D = this.l_int - this.e_int << 2;
            this.m_int = this.m_int + this.D;
            this.e_int = this.e_int + (this.m_int >> 4);
            this.m_int &= 15;
        }
    }

    public final void l() {
        super.l();
        this.a_long++;
        boolean var1 = false;
        if (vo.g(2)) {
            this.h_int--;
            if (this.h_int < 0) {
                this.h_int = this.E.size() - 1;
            }

            var1 = true;
        } else if (vo.g(8)) {
            this.h_int++;
            if (this.h_int >= this.E.size()) {
                this.h_int = 0;
            }

            var1 = true;
        }

        if (vo.r_boolean) {
            this.n_int = vo.GR;
            this.K = false;
            if (vo.g(this.H + this.L, this.c_int + this.R, this.G, this.k_int)) {
                if (this.x_int != 0) {
                    this.K = true;
                }

                vo.r_boolean = false;
                this.Q = this.l_int;
                this.t_long = this.a_long;
                this.q_boolean = true;
            }
        }

        if (this.q_boolean) {
            int var2 = this.n_int - vo.D;
            this.n_int = vo.D;
            long var3 = this.a_long - this.t_long;
            if (vo.W) {
                if (this.a_long % 2L == 0L) {
                    this.s_int = vo.D;
                    this.y_long = this.a_long;
                }

                this.x_int = 0;
                if (Math.abs(var2) < 10 * _9.j_int) {
                    int var5 = this.c_int + this.R + 10 * _9.j_int;
                    int var6;
                    if ((var6 = (this.l_int + vo.D - var5) / this.d_int) >= 0 && var6 < this.E.size()) {
                        this.h_int = var6;
                    }
                }

                if (tn.h(vo.Z()) >= 10 * _9.j_int) {
                    super.B = true;
                } else if (var3 > 3L && var3 < 8L) {
                    int var7 = this.c_int + this.R + 10 * _9.j_int;
                    int var9;
                    if ((var9 = (this.l_int + vo.D - var7) / this.d_int) >= 0 && var9 < this.E.size() && !this.K) {
                        super.B = false;
                    }
                }

                if (this.l_int < 0 || this.l_int > 0) {
                    this.l_int = this.Q + var2 / 2;
                    this.Q = this.l_int;
                }

                this.e_int = this.l_int;
            }

            if (vo.G8 && vo.g(this.H, this.c_int, this.I, this.v_int)) {
                this.K = false;
                int var8 = (int)(this.a_long - this.y_long);
                int var10;
                if (tn.h(var10 = this.s_int - vo.D) > 40 && var8 < 10 && this.l_int > 0 && this.l_int < 0) {
                    this.x_int = var10 / var8 * 10;
                }

                this.y_long = -1L;
                if (Math.abs(var2) < 10 * _9.j_int) {
                    if (var3 <= 4L) {
                        super.B = false;
                        this.T = 5;
                    } else if (!super.B) {
                        this.W();
                    }
                }

                this.q_boolean = false;
                vo.G8 = false;
            }
        } else if (vo.G8 && !vo.g(this.H, this.c_int, this.I, this.v_int)) {
            vo.G8 = false;
            vo.j__m = null;
        }

        if (var1) {
            this.l_int = this.h_int * this.d_int - this.k_int / 2 + this.d_int / 2;
            if (this.l_int > 0) {
                this.l_int = 0;
                return;
            }

            if (this.l_int < 0) {
                this.l_int = 0;
            }
        }
    }

    private void W() {
        // bytecode: aconst_null; baload -- always NullPointerException (array field removed by the obfuscator)
        if (!((boolean[])null)[this.h_int]) {
            vo.j__m = null;
        } else {
            vo.e();
        }

        ((li)this.E.elementAt(this.h_int)).r();
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        vo.GU.b(var1, this.H, this.c_int, this.I, this.v_int, 0);
        boolean var2 = false;
        var1.translate(this.H, this.c_int);
        var1.setColor(695195);
        var1.fillRect(12 * _9.j_int, 12 * _9.j_int, this.I - 24 * _9.j_int, 50 * _9.j_int);
        var1.setColor(12648440);
        var1.fillRect(15 * _9.j_int, 15 * _9.j_int, this.I - 30 * _9.j_int, 44 * _9.j_int);

        for (int var3 = 0; var3 < ((Object[])null).length; var3++) {
            vo.GO.R(var1, null, 20 * _9.j_int, 12 * _9.j_int + 25 * _9.j_int - ((Object[])null).length * _9.z_byte / 2 + var3 * _9.z_byte, 0);
        }

        m6 var9 = m9.E(0);
        vo.S.R(var1, null, this.L / 2, this.R + this.k_int / 2 - _9.U - 20 * _9.j_int, 2);
        var9.B(var1, this.L / 2, this.R + this.k_int / 2 + var9.p_short, true);
        t var10 = r_t;
        int var4 = this.k_int;
        int var5 = this.G;
        int var6 = this.R;
        int var7 = this.L;
        var10.L(0, var7, var6, 0, var1);
        var10.L(2, var7 + var5 - var10.G, var6, 0, var1);
        var10.L(5, var7, var6 + var4 - var10.R, 0, var1);
        var10.L(7, var7 + var5 - var10.G, var6 + var4 - var10.R, 0, var1);

        for (int var8 = 0; var8 < (var5 - (var10.G << 1)) / var10.G; var8++) {
            var10.L(1, var7 + (var8 + 1) * var10.G, var6, 0, var1);
            var10.L(6, var7 + (var8 + 1) * var10.G, var6 + var4 - var10.R, 0, var1);
        }

        var10.L(1, var7 + var5 - (var10.G << 1), var6, 0, var1);
        var10.L(6, var7 + var5 - (var10.G << 1), var6 + var4 - var10.R, 0, var1);

        for (int var12 = 0; var12 < (var4 - (var10.R << 1)) / var10.R; var12++) {
            var10.L(3, var7, var6 + (var12 + 1) * var10.R, 0, var1);
            var10.L(4, var7 + var5 - var10.G, var6 + (var12 + 1) * var10.R, 0, var1);
        }

        var10.L(3, var7, var6 + var4 - (var10.R << 1), 0, var1);
        var10.L(4, var7 + var5 - var10.G, var6 + var4 - (var10.R << 1), 0, var1);
        var1.setColor(4441283);
        var1.fillRect(var7 + var10.G, var6 + var10.R, var5 - (var10.G << 1), var4 - (var10.R << 1));
        var1.translate(this.L, this.R);
        var1.setClip(0, 0, this.G, this.k_int);
        var1.translate(0, -this.e_int);

        for (int var13 = 0; var13 < this.E.size(); var13++) {
            li var11 = (li)this.E.elementAt(var13);
            if (var13 == this.h_int && !super.B) {
                var1.setColor(10543802);
                var1.fillRect(4 * _9.j_int, 10 * _9.j_int + var13 * this.d_int, this.G - 8 * _9.j_int, this.d_int);
            }

            vo.S.R(var1, var11.R, 10 * _9.j_int, 10 * _9.j_int + var13 * this.d_int + this.d_int / 2 - _9.U / 2, 0);
        }

        super.y(var1);
    }

    static {
        clinit_();
    }

    private static void clinit_() {
        try {
            r_t = new t(Image.createImage(cx.s() + "/race/popup/tile0.png"), 20 * _9.j_int, 20 * _9.j_int);
        } catch (IOException var19) {
            var19.printStackTrace();
        }
    }
}
