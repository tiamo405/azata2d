package vn.lapro;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class da extends d1 {
    private t k_t;
    public static da d_da;
    private int E;
    private int i_int;
    private int L;
    private int n_int;
    private int x_int;
    private int h_int;
    private int W;
    private int[] r_intArr;

    public static da O() {
        return d_da == null ? (d_da = new da()) : d_da;
    }

    public final void M() {
        if (this.k_t == null) {
            try {
                this.k_t = new t(Image.createImage(cx.s() + "/button.png"), _9.j_int == 2 ? 112 : 52, 16 * _9.j_int);
            } catch (IOException var2) {
                var2.printStackTrace();
            }

            this.L = this.k_t.G * 3 + 30 * _9.j_int;
            this.n_int = this.k_t.R * 3 + 60 * _9.j_int;
            this.E = (vo.N - this.L) / 2;
            this.i_int = (vo.m_int - this.n_int) / 2;
            this.x_int = this.n_int / 3;
            this.h_int = this.L / 3;
            this.r_intArr = new int[]{100, 1000, 10000, 50000, 100000, 500000, 1000000, 5000000, 10000000};
            super.g_li = new li(cx.dZ, 0, this);
            super.J = new li(cx.dp_String, 1, this);
        }

        vo.Gs = this;
    }

    public final void i() {
    }

    public final void l() {
        super.l();
        if (vo.g(2)) {
            if (this.W / 3 > 0) {
                this.W -= 3;
            }
        } else if (vo.g(4)) {
            if (this.W % 3 > 0) {
                this.W--;
            }
        } else if (vo.g(6)) {
            if (this.W % 3 < 2) {
                this.W++;
            }
        } else if (vo.g(8) && this.W / 3 < 2) {
            this.W += 3;
        }

        if (vo.r_boolean) {
            for (int var2 = 0; var2 < this.r_intArr.length; var2++) {
                if (vo.g(this.E + var2 % 3 * this.h_int, this.i_int + var2 / 3 * this.x_int, this.h_int, this.x_int)) {
                    vo.r_boolean = false;
                    this.W = var2;
                    return;
                }
            }
        }
    }

    public final void y(Graphics var1) {
        vo.GB.v(var1);
        vo.U(var1);
        vo.GU.S(var1, this.E, this.i_int, this.L, this.n_int);
        var1.translate(this.E, this.i_int);

        for (int var2 = 0; var2 < this.r_intArr.length; var2++) {
            this.k_t.H(this.W == var2 ? 1 : 0, this.h_int / 2 + var2 % 3 * this.h_int, this.x_int / 2 + var2 / 3 * this.x_int, 0, 3, var1);
            vo.p_mr.R(var1, String.valueOf(this.r_intArr[var2]), this.h_int / 2 + var2 % 3 * this.h_int, this.x_int / 2 + var2 / 3 * this.x_int - _9.N / 2, 2);
        }

        vo.U(var1);
        _l.R(var1, super.X, super.g_li, super.J);
    }

    private static IOException a(IOException var0) {
        return var0;
    }
}
