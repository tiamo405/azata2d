package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _g extends _j {
    public static _g x__g;
    public static byte P = 1;
    public static t f_t;
    private static Image t_Image;
    private static Image d_Image;
    private static Image S;
    private static Image r_Image;
    private int Q;
    Vector Z;
    private int I;
    private int l_int;
    public byte q_byte;
    private short A;
    private li W = new li(cx.dZ, 1);
    public static Image m_Image;
    int o_int;

    public static _g c__g() {
        return x__g == null ? (x__g = new _g()) : x__g;
    }

    public final void P() {
        _l.G();
        _j.V();
        super.K = 0;
        vo.GU.i(P);
        if (t_Image == null) {
            try {
                t_Image = Image.createImage(cx.s() + "/on/imgkhungsoban.on");
                d_Image = Image.createImage(cx.s() + "/on/imgNumPlayer.on");
                S = Image.createImage(cx.s() + "/on/imgPlay.on");
                r_Image = Image.createImage(cx.s() + "/on/imgLock.on");
            } catch (IOException var2) {
                var2.printStackTrace();
            }
        }

        vo.GL = 1;
        super.B = true;
        GameMidlet.a_m6.Z = false;
        super.P();
    }

    public _g() {
        super.J = new li(cx.dp_String, 2);
        boolean var1 = true;
        if (vo.O != 0) {
            super.g_li = new li(cx.G6, 5);
        } else {
            super.g_li = this.W;
        }

        super.X = new li(cx.Gi, 6);
        this.A = (short)(110 * _9.j_int);
        if (vo.O == 1) {
            this.A = 95;
        } else if (vo.O == 0) {
            this.A = (short)(vo.N / 4);
            if (this.A < 70) {
                this.A = (short)(vo.N / 3);
            }

            if (vo.N < 180) {
                this.A = (short)(vo.N / 2);
            }
        }

        this.Q = vo.N / this.A + 1;
        if (this.Q * this.A > vo.N - this.A / 2) {
            this.Q--;
        }

        this.I = this.A / 2;
        this.l_int = this.A / 2;
        this.l_int += 10;
        if (vo.N > this.Q * this.A) {
            this.I = (vo.N - this.Q * this.A) / 2 + this.A / 2;
        }
    }

    public final void h() {
        vo.e();
        G();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 1:
                m var4 = (m)this.Z.elementAt(super.K);
                if (d9.x_boolean && var4.k_int > GameMidlet.a_m6.kQ[3]) {
                    c__g().w();
                    return;
                } else {
                    if (!var4.L) {
                        sx.D().J(this.q_byte, var4.h_byte, "");
                        vo.e();
                        return;
                    }

                    vo.J.c(cx.G9, new ef(this), 2);
                    return;
                }
            case 2:
                G();
                return;
            case 3:
                this.j(1, -1);
                return;
            case 4:
                this.k();
                return;
            case 5:
                vo.e();
                sx.D().Y();
                return;
            case 6:
                Vector var3;
                (var3 = new Vector()).addElement(new li(cx.G6, 5));
                var3.addElement(new li("Đến bàn", 6));
                var3.addElement(d9.P_d9().TV);
                var3.addElement(new li(cx.GN, 7));
                __.G().b(var3, 0);
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 1:
                vo.a(cx.p_String);
                sx.D().A(this.q_byte);
                return;
            case 3:
                vo.e();
                sa.r().G(GameMidlet.a_m6.Y);
                return;
            case 4:
                G();
                return;
            case 5:
                vo.e();
                sx.D().Y();
                return;
            case 6:
                this.k();
                return;
            case 7:
                vo.e();
                sa.r().G(GameMidlet.a_m6.Y);
            case 2:
        }
    }

    private void k() {
        vo.J.c(cx.dS, new qd(this), 3);
    }

    protected final void r() {
        vo.J.c(cx.b_String, new e9(this), 0);
    }

    public final void w() {
        vo.U("Hiện tại bạn không đủ Xèng để tham gia màn chơi, bạn có muốn nạp thêm Xèng không?", new d6());
    }

    private static void G() {
        vo.G0.k_boolean = false;
        sx.D().L();
        vo.e();
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        _i.b(var1, "Phòng " + _i.t_String + " " + this.q_byte);
        this.F(var1);
        _l.R(var1, super.X, super.g_li, super.J);
        vo.k(var1);
    }

    private void F(Graphics var1) {
        var1.translate(this.I, this.l_int);
        var1.translate(0, -uc.I);
        boolean var2 = false;
        int var3;
        if ((var3 = uc.I / this.A * this.Q - this.Q) < 0) {
            var3 = 0;
        }

        int var4;
        if ((var4 = var3 + vo.m_int / this.A * this.Q + (this.Q << 1) + this.Q) > this.Z.size()) {
            var4 = this.Z.size();
        }

        for (int var8 = var3; var8 < var4; var8++) {
            int var5 = var8 % this.Q * this.A;
            int var6 = var8 / this.Q * this.A;
            m var7 = (m)this.Z.elementAt(var8);
            if ((!vo.K || !super.B) && var8 == super.K) {
                var1.drawImage(m_Image, var5, var6, 3);
            }

            f_t.H(var7.W, var5, var6, 0, 3, var1);
            var1.drawImage(t_Image, var5 - this.A / 4, var6 - 30 * _9.j_int, 3);
            vo.p_mr.R(var1, "" + var7.h_byte, var5 - this.A / 4, var6 - 30 * _9.j_int - _9.N / 2, 2);
            if (var7.k_int > 0) {
                vo.p_mr.R(var1, var7.J, var5, var6 - 30 * _9.j_int - _9.N / 2, 2);
            }

            if (P == 1 && var7.Y < 4) {
                var1.drawImage(d_Image, var5 + this.A / 4, var6 - 30 * _9.j_int, 3);
                vo.Ga.R(var1, "" + var7.Y, var5 + this.A / 4, var6 - 30 * _9.j_int - _9.N / 2, 2);
            }

            if (var7.y_boolean) {
                var1.drawImage(d_Image, var5 - this.A / 4, var6 + this.A / 3, 3);
                var1.drawImage(S, var5 - this.A / 4, var6 + this.A / 3, 3);
            }

            if (var7.L) {
                var1.drawImage(d_Image, var5 + this.A / 4, var6 + this.A / 3, 3);
                var1.drawImage(r_Image, var5 + this.A / 4, var6 + this.A / 3, 3);
            }
        }
    }

    public final void l() {
        if (_l.l_boolean && vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public final void K(Vector var1) {
        this.Z = var1;
    }

    public final void Q() {
        int var1 = this.Z.size() / this.Q;
        if (this.Z.size() % this.Q != 0) {
            var1++;
        }

        this.l_int = 100 * _9.j_int;
        if (vo.N < 200) {
            this.l_int = 50;
        }

        vo.G0
            .C(
                this.I - this.A / 2,
                this.l_int - this.A / 2,
                this.A,
                this.A,
                this.Q * this.A,
                var1 * this.A + 10,
                this.Q * this.A,
                vo.m_int - (this.l_int - this.A / 2) - 4,
                this.Z.size()
            );
    }

    public final void Z(int var1, boolean var2) {
        if (var2 && super.K == var1 && this.W != null) {
            this.W.r();
        }

        if (var1 >= 0 && var1 < this.Z.size()) {
            super.Z(var1, var2);
        }
    }

    public final void i() {
    }
}
