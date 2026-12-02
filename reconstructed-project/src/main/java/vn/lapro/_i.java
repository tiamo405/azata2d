package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _i extends _j {
    public static _i Z;
    public static t w_t;
    private Vector u_Vector;
    public static String t_String;
    private int A;
    private int f_int;
    private li b_li;
    private li l_li;
    private int m_int = 0;

    public static _i d() {
        if (Z == null) {
            Z = new _i();
        }

        return Z;
    }

    public final void P() {
        vo.GU.d();
        super.P();
        super.J = this.l_li;
        if (vo.O == 0) {
            super.g_li = new li(cx.dZ, 3);
        } else {
            super.g_li = new li(cx.G6, 1);
        }

        super.B = true;
        this.H();
        _l.z();
        this.A = this.m_int;
        vo.G0.G(this.A);
    }

    public _i() {
        this.H();
        this.F();
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 1:
                vo.e();
                sx.D().Y();
                return;
            case 2:
                vo.e();
                sx.D().L();
                return;
            case 3:
                vo.e();
                sa.r().G(GameMidlet.a_m6.Y);
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                Vector var3;
                (var3 = new Vector()).addElement(new li(cx.G6, 1));
                var3.addElement(new li(cx.Bn, 2));
                if (vo.O == 0) {
                    var3.addElement(d9.P_d9().TV);
                }

                var3.addElement(new li(cx.GN, 3));
                __.G().b(var3, 0);
                return;
            case 1:
                this.z();
                return;
            case 2:
                sa.r().D(9);
                vo.e();
                return;
            case 3:
                this.z();
        }
    }

    public final void F() {
        this.b_li = new li(cx.Gi, 0);
        new li(cx.dZ, 1);
        this.l_li = new li(cx.dp_String, 2);
        super.X = this.b_li;
        super.J = this.l_li;
    }

    public static void C(int var0, _u var1) {
        if (!_l.l_boolean) {
            t_String = cx.G8[var0];
        } else {
            t_String = cx.BP[var0];
        }

        s7.m__u = var1;
    }

    public final void H() {
        if (vo.O == 0) {
            this.f_int = 50;
            this.m_int = 1;
        } else {
            if (vo.O == 1) {
                this.f_int = 80;
            } else if (vo.O == 2) {
                this.f_int = 150;
            }

            this.m_int = vo.N / this.f_int;
        }

        if (this.u_Vector != null && this.f_int != 0) {
            if (vo.O == 0) {
                vo.G0
                    .C(
                        0,
                        vo.N < 200 ? this.f_int / 2 : 50,
                        vo.N,
                        this.f_int,
                        vo.N,
                        this.u_Vector.size() * this.f_int,
                        vo.N,
                        vo.m_int - (vo.N < 200 ? this.f_int / 2 : 50) - 4,
                        this.u_Vector.size()
                    );
            } else {
                vo.G0
                    .C(
                        (vo.N - this.f_int * this.m_int) / 2,
                        50 * _9.j_int,
                        this.f_int,
                        this.f_int,
                        vo.N,
                        (this.u_Vector.size() / this.m_int + 2) * this.f_int,
                        vo.N,
                        vo.m_int - 50 * _9.j_int - 4,
                        this.u_Vector.size()
                    );
            }

            vo.G0.G(this.A);
        }
    }

    private void z() {
        byte var1;
        if ((var1 = ((cu)this.u_Vector.elementAt(this.A)).M) != -1) {
            sx.D().A(var1);
            vo.e();
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        _l.R(var1, super.X, super.g_li, super.J);
        vo.k(var1);
    }

    public final void v(Graphics var1) {
        vo.GU.y(var1);
        b(var1, "Phòng " + t_String);
        vo.GU.y(var1, this.u_Vector, this.f_int, this.A);
    }

    public static void b(Graphics var0, String var1) {
        vo.GU.y(var0);
        if (vo.N > 200) {
            vo.GU.P(var0, vo.f_int - 100 * _9.j_int, 5 * _9.j_int - uc.I, 200 * _9.j_int, 44 * _9.j_int);
            mr var2 = vo.h_mr;
            if (vo.O == 0) {
                var2 = vo.GA;
            }

            var2.R(var0, var1, vo.f_int, 5 * _9.j_int - uc.I + 22 * _9.j_int - var2.n() / 2, 2);
        }
    }

    public final void d(Vector var1) {
        for (int var2 = 0; var2 < var1.size(); var2++) {
            cu var3 = (cu)var1.elementAt(var2);

            for (int var4 = var2; var4 < var1.size(); var4++) {
                cu var5;
                if ((var5 = (cu)var1.elementAt(var4)).b_byte < var3.b_byte) {
                    var1.setElementAt(var3, var4);
                    var1.setElementAt(var5, var2);
                    var3 = var5;
                }
            }
        }

        this.u_Vector = new Vector();
        byte var6 = -1;

        for (int var7 = 0; var7 < var1.size(); var7++) {
            cu var8 = (cu)var1.elementAt(var7);
            if (var6 == -1 || var8.b_byte != var6) {
                this.u_Vector.addElement(new cu((byte)-1, var8.b_byte));
            }

            this.u_Vector.addElement(var8);
            var6 = var8.b_byte;
        }

        if (vo.O != 0) {
            this.Q();
        }

        this.A = 1;
        this.H();
    }

    private boolean Q() {
        for (int var1 = 0; var1 < this.u_Vector.size(); var1++) {
            cu var2;
            if ((var2 = (cu)this.u_Vector.elementAt(var1)).M == -1) {
                int var3;
                if ((var3 = this.m_int - var1 % this.m_int) != this.m_int) {
                    for (int var4 = 0; var4 < var3; var4++) {
                        this.u_Vector.insertElementAt(new cu((byte)-2, var2.b_byte), var1);
                    }

                    var1 += var3;
                }

                for (int var5 = 0; var5 < this.m_int - 1; var5++) {
                    this.u_Vector.insertElementAt(new cu((byte)-2, var2.b_byte), var1 + 1);
                }

                var1 += this.m_int;
            }
        }

        return false;
    }

    public final void Z(int var1, boolean var2) {
        if (var2 && this.A == var1) {
            this.z();
        }

        if (vo.O == 0) {
            if (this.A > 0 && this.A < this.u_Vector.size()) {
                cu var3;
                if ((var3 = (cu)this.u_Vector.elementAt(var1)).M != -1 && var3.M != -1) {
                    if (var1 >= 0 && var1 < this.u_Vector.size()) {
                        this.A = var1;
                    }
                } else if (var1 > this.A) {
                    this.A = var1 + this.m_int;
                } else {
                    this.A = var1 - this.m_int;
                }

                vo.G0.G(this.A);
                if (this.A <= 0) {
                    this.A = this.u_Vector.size() - 1;
                    vo.G0.G(this.A);
                    return;
                }

                return;
            }
        } else {
            this.A = var1;
        }
    }

    public final void l() {
        if (vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public final void i() {
    }
}
