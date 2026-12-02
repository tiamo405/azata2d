package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _n extends _j {
    private static _n Z;
    private byte G = 1;
    public int L = 0;
    private int W;
    public int r_int;
    public int o_int;
    private Vector t_Vector;
    private Vector w_Vector;
    private Vector d_Vector;
    private int l_int = 0;

    public static _n C() {
        if (Z == null) {
            Z = new _n();
        }

        return Z;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                Vector var3;
                (var3 = new Vector()).addElement(new li(cx.B7, 0, this));
                var3.addElement(new li(cx.dk_String, 1, this));
                vo.b(cx.ds_String, var3);
        }
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                s();
                return;
            case 1:
                s();
        }
    }

    public final void P() {
        GameMidlet.a_m6.r_byte = 0;
        GameMidlet.a_m6.kS = new Vector();
        this.z();
        super.g_li = new li(cx.dy_String, 0);
        e var1 = new e();
        int var2 = tn.v_Random.nextInt(this.d_Vector.size());
        var1.X = ((wy)this.d_Vector.elementAt(var2)).n_short;
        GameMidlet.a_m6.Q(var1);
        var1 = new e();
        var2 = tn.v_Random.nextInt(this.w_Vector.size());
        var1.X = ((wy)this.w_Vector.elementAt(var2)).n_short;
        GameMidlet.a_m6.Q(var1);
        (var1 = new e()).X = 4;
        GameMidlet.a_m6.Q(var1);
        var1 = new e();
        var2 = tn.v_Random.nextInt(this.t_Vector.size());
        var1.X = ((wy)this.t_Vector.elementAt(var2)).n_short;
        GameMidlet.a_m6.Q(var1);
        GameMidlet.a_m6.Q(new e((short)0));
        GameMidlet.a_m6.G();
        w1.W().e(cx.Gx, 150 * _9.j_int, 170 + (_9.j_int == 2 ? 120 : 0), 1);
        super.P();
    }

    private void z() {
        GameMidlet.a_m6.n_byte = this.G;
        if (this.t_Vector != null) {
            this.t_Vector.removeAllElements();
            this.w_Vector.removeAllElements();
            this.d_Vector.removeAllElements();
        }

        this.t_Vector = new Vector();
        this.w_Vector = new Vector();
        this.d_Vector = new Vector();

        for (int var2 = 0; var2 < k9.K.length; var2++) {
            wy var3;
            if (k9.K[var2] instanceof wy && (var3 = (wy)k9.K[var2]) != null && (var3.L == this.G || var3.L == 0) && var3.l_byte == 0) {
                if (var3.A == 50) {
                    this.t_Vector.addElement(var3);
                } else if (var3.A == 20) {
                    this.w_Vector.addElement(var3);
                } else if (var3.A == 10) {
                    this.d_Vector.addElement(var3);
                }
            }
        }

        this.W = 0;
        this.K();
        if (GameMidlet.a_m6.w_byte != 10) {
            GameMidlet.a_m6.B((byte)1);
        }

        GameMidlet.a_m6.G();
    }

    private static void s() {
        vo.Gh = true;
        vo.a(cx.Gx + "...");
        sa.r().H();
    }

    public final void i() {
        if (this.r_int > 0) {
            this.r_int--;
        }

        if (this.o_int > 0) {
            this.o_int--;
        }

        this.l_int++;
        if (this.l_int > 50) {
            this.l_int = 0;
            int var1 = tn.v_Random.nextInt(3);
            if (GameMidlet.a_m6.w_byte != 10) {
                if (var1 == 0) {
                    GameMidlet.a_m6.B((byte)1);
                } else {
                    GameMidlet.a_m6.B((byte)0);
                }
            }
        }

        GameMidlet.a_m6.J();
    }

    public final void j(int var1) {
        this.L = var1;
        if (this.L < 0) {
            this.L = 1;
        }

        if (this.L > 1) {
            this.L = 0;
        }
    }

    public final void I(int var1) {
        this.W += var1;
        if (this.W < 0) {
            this.W = 1;
        }

        if (this.W > 1) {
            this.W = 0;
        }

        if (this.L == 0) {
            if (this.G == 1) {
                this.G = 2;
            } else {
                this.G = 1;
            }

            this.z();
        } else {
            this.K();
        }
    }

    public final void l() {
        vo.GU.e();
        super.l();
    }

    private void K() {
        for (int var1 = 0; var1 < GameMidlet.a_m6.kS.size(); var1++) {
            e var2;
            wy var3;
            if ((var3 = (wy)k9.J((var2 = (e)GameMidlet.a_m6.kS.elementAt(var1)).X)).A == 50 && this.t_Vector.size() != 0 && this.W < this.t_Vector.size()) {
                var2.X = ((wy)this.t_Vector.elementAt(this.W)).n_short;
            }

            if (var3.A == 20 && this.w_Vector.size() != 0 && this.W < this.w_Vector.size()) {
                var2.X = ((wy)this.w_Vector.elementAt(this.W)).n_short;
            }

            if (var3.A == 10 && this.d_Vector.size() != 0 && this.W < this.d_Vector.size()) {
                var2.X = ((wy)this.d_Vector.elementAt(this.W)).n_short;
            }
        }

        GameMidlet.a_m6.G();
    }

    public final void y(Graphics var1) {
        vo.q_m9.U(var1);
        vo.q_m9.m(var1);
        vo.U(var1);
        w1.W().F(var1);
        var1.translate(w1.W().T, w1.W().R);
        vo.GU.W(var1, this.L, this.G, this.r_int, this.o_int);
        super.y(var1);
    }

    public static void W(boolean var0) {
        vo.p();
        if (var0) {
            d9.P_d9().K();
        } else {
            vo.I(cx.GL);
        }
    }
}
