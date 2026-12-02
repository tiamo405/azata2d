package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class di {
    public byte q_byte;
    public byte D;
    public int Y;
    public int k_int;
    public int a_int;
    public boolean l_boolean;
    public boolean Q;
    public int[] n_intArr;
    public int p_int;
    public int V;
    public int M;
    public int J;
    public int N;

    public di(byte var1, boolean var2) {
        this(var1);
        if (var2) {
            this.n_intArr = new int[]{11, 12, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        }
    }

    public di(byte var1) {
        this.D = var1;
        this.q_byte = 0;
        this.p_int = this.D % 4;
        this.V = this.D / 4;
        this.M = this.p_int < 2 ? 0 : 1;
        this.n_intArr = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
    }

    public final void c(Graphics var1) {
        vo.GU.J(var1, this);
    }

    public final void u(Graphics var1) {
        vo.GU.A(var1, this);
    }

    public final void C(Graphics var1) {
        vo.GU.W(var1, this);
    }

    public final void J(Graphics var1, boolean var2) {
        vo.GU.v(var1, this, var2);
    }

    public final int Y() {
        if (this.Y == this.N && this.k_int == this.J) {
            return -1;
        } else if (Math.abs((this.N - this.Y) / 2) <= 1 && Math.abs((this.J - this.k_int) / 2) <= 1) {
            this.Y = this.N;
            this.k_int = this.J;
            return 0;
        } else {
            if (this.Y != this.N) {
                this.Y = this.Y + (this.N - this.Y) / 2;
            }

            if (this.k_int != this.J) {
                this.k_int = this.k_int + (this.J - this.k_int) / 2;
            }

            return tn.W(this.Y, this.k_int, this.N, this.J) <= this.a_int / 5 ? 2 : 1;
        }
    }
}
