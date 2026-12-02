package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class mg extends mb {
    public t_ K;
    public int Y;
    public int I;
    public int n_int;
    public int v_int;
    public int f_int = 0;
    public int J;
    public int M;
    public byte o_byte = 0;
    public short C;
    public boolean Z;
    public boolean j_boolean;
    public short X;
    public short q_short;
    public short u_short;

    public mg() {
    }

    public mg(int var1, int var2) {
        super.H = var1;
        super.G = var2;
    }

    public mg(int var1, int var2, int var3) {
        super.H = var1;
        super.G = var2;
        this.q_short = (short)var1;
        this.X = (short)var2;
        this.C = (short)var3;
    }

    public final void S() {
        this.K.Q();
    }

    public final void V(Graphics var1) {
        this.K.u(var1);
    }
}
