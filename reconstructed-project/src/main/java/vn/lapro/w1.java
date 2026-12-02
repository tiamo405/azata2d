package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class w1 {
    public static t M;
    public static t j_t;
    public static w1 i_w1;
    public static int[] H;
    public int V;
    public int e_int;
    public int T;
    public int R;
    private int W;
    public int t_int;
    public int G = 10;
    public static String U;
    public int Z;
    private int N = 0;
    private int r_int;
    public int[] z_intArr;
    public int[] A;
    private String O;
    public static byte o_byte;

    public static w1 W() {
        if (i_w1 == null) {
            i_w1 = new w1();
        }

        return i_w1;
    }

    public w1() {
        o_byte = (byte)(_9.U << 1);
        if (vo.n_vo != null && vo.K) {
            this.G = 17;
        } else {
            this.G = 10;
        }

        if (vo.O != 0) {
            this.G = this.G * (vo.O + 1);
        }
    }

    public final void e(String var1, int var2, int var3, int var4) {
        this.e_int = var2;
        this.V = var3;
        this.W = var4;
        if (var1 != null) {
            this.O = var1;
            if (vo.S.Q(this.O) > this.e_int / 2 && this.O.length() > 10) {
                this.O = this.O.substring(0, 10);
            }

            this.t_int = vo.S.Q(this.O) + 10 + (vo.O != 0 ? 35 * vo.O : 0);
        }

        if (this.t_int < 40) {
            this.t_int = 40;
        }

        this.P();
        this.Z = 0;
        this.z_intArr = new int[this.W];
        this.A = new int[this.W];
        this.r_int = (this.e_int - this.t_int) / this.G;
        this.N = 0;
    }

    public final void P() {
        this.T = vo.f_int - this.e_int / 2;
        this.R = (vo.T - vo.y_int) / 2 - this.V / 2;
    }

    public final void b(int var1, int var2) {
        if (var2 != this.Z) {
            this.z_intArr[var2] = var1;
            this.A[var2] = tn.W(20);
        }
    }

    public final void F(String var1, int var2) {
        if (this.z_intArr != null && var2 < this.z_intArr.length) {
            this.z_intArr[var2] = 0;
        }

        this.O = var1;
        int var3;
        if ((var3 = vo.S.Q(this.O) + 10) > this.t_int) {
            this.t_int = var3;
            this.r_int = (this.e_int - this.t_int) / this.G;
        }

        this.Z = var2;
        if (this.Z >= this.r_int && this.r_int > 0) {
            this.N = this.Z - (this.r_int - 1);
        }

        if (this.Z < this.N) {
            this.N = this.Z;
        }
    }

    public static void V() {
        GameMidlet.c_String = "ig_,";
        U = "plg";
        _w.c_String = vo.i(GameMidlet.c_String, 5);
    }

    public final void V(int var1) {
        this.z_intArr = new int[var1];
        this.A = new int[var1];
        this.W = var1;
    }

    public final int A() {
        if (vo.r_boolean) {
            for (int var2 = this.Z - 1; var2 >= this.N; var2--) {
                int var3 = var2 - this.N;
                if (vo.S(this.T + 3 + var3 * this.G, this.R + 3, this.G, o_byte)) {
                    return var2 - this.Z;
                }
            }

            int var5 = this.W;
            if (this.W >= this.r_int) {
                var5 = this.r_int + this.N;
            }

            for (int var6 = this.Z + 1; var6 < var5; var6++) {
                int var4 = var6 - this.N;
                if (vo.S(this.T + 3 + var4 * this.G + (this.t_int - this.G), this.R + 3, this.G, o_byte)) {
                    return var6 - this.Z;
                }
            }
        }

        return 0;
    }

    public final void F(Graphics var1) {
        vo.GU.q(var1, this.T, this.R, this.V, this.e_int, this.Z, this.N, this.G, this.t_int, o_byte, this.W, this.r_int, this.A, this.z_intArr, this.O);
        vo.U(var1);
    }

    public static void K(Graphics var0, int var1, int var2, int var3, int var4) {
        f(var1, var2, var3, var4, H[0], var0);
        var0.setColor(H[2]);
        var0.drawRect(var1, var2, var3, var4);
        var0.setColor(12450472);
        var0.drawRect(var1 + 1, var2 + 1, var3 - 2, var4 - 2);
        var0.setColor(5738823);
        var0.drawRect(var1 + 2, var2 + 2, var3 - 4, var4 - 4);
    }

    public static void f(int var0, int var1, int var2, int var3, int var4, Graphics var5) {
        var5.setColor(var4);
        var5.fillRect(var0, var1, var2, var3);
    }
}
