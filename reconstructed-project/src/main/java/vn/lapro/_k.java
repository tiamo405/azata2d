package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _k extends _j {
    public static _k c__k;
    private int b_int;
    private int e_int;
    private int q_int;
    private int o_int;
    private int r_int;
    private int A;
    private boolean Z = false;
    private Vector d_Vector;
    private short[] f_shortArr;
    private _j l__j;
    private li I;
    public boolean Q = false;
    private boolean x_boolean;
    private long L = 0L;
    private static Vector m_Vector = new Vector();
    private static long s_long;

    public static _k D() {
        return c__k == null ? (c__k = new _k()) : c__k;
    }

    public final void P() {
        if (vo.GB != this) {
            this.l__j = vo.GB;
        }

        this.F();
        super.P();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.Z();
                return;
            case 1:
                this.Z();
                li var3;
                if ((var3 = (li)this.d_Vector.elementAt(this.b_int)).s_hm != null) {
                    var3.s_hm.l();
                    return;
                } else {
                    this.j(var3.I, var3.v_short);
                }
        }
    }

    public final void F() {
        if (vo.O == 0) {
            super.J = new li(cx.dp_String, 0);
        } else {
            this.Z = true;
        }

        this.I = new li(cx.dZ, 1);
    }

    private void Z() {
        this.l__j.P();
        if (d9.TM != null) {
            d9.TM.Z = false;
        }

        super.g_li = null;
        this.x_boolean = false;
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 1:
                d9.P_d9().t();
                return;
            case 2:
                byte[] var14 = new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12};
                Vector var18 = new Vector();

                for (int var20 = 0; var20 < var14.length; var20++) {
                    var18.addElement(new ug("", var20, var14, var20));
                }

                this.c(var18);
                return;
            case 3:
                this.q();
                return;
            case 4:
                d9.w_boolean = true;
                sr.S().a(GameMidlet.a_m6.Y);
                return;
            case 5:
                _c.R__c().A(false);
                return;
            case 6:
                this.Q = false;
                sa.r().Y(GameMidlet.a_m6.Y);
                return;
            case 7:
                d9.G(d9.TM);
                return;
            case 8:
                sa.r().k(26);
                vo.e();
                return;
            case 9:
                d9.P_d9();
                d9.Y();
                return;
            case 10:
                d9.S();
                return;
            case 11:
                d9.w_boolean = true;
                d9.g();
                return;
            case 12:
                d9.P_d9().d();
                return;
            case 13:
                d9.c_void();
                return;
            case 14:
            default:
                return;
            case 15:
                d9.P_d9().z(GameMidlet.a_cv);
                return;
            case 16:
                mh var19;
                if ((var19 = (mh)d9.I.elementAt(var2)).u_int == 1) {
                    if (var19.T != 33 && var19.T != 34) {
                        sa var10 = sa.r();
                        int var17 = var19.T;
                        if (d9.TM != null) {
                            var2 = d9.TM.Y;
                        } else {
                            var2 = -1;
                        }

                        var10.R(var17, var2);
                        return;
                    }

                    vo.J.c("Số lượng: ", new ql(this, var19), 1);
                    vo.J.v_q5.F(true);
                    vo.J.v_q5.M(String.valueOf("1"));
                    return;
                }
                break;
            case 17:
                sa.r().C(var2);
                return;
            case 18:
                mh var8;
                if ((var8 = (mh)d9.I.elementAt(var2)).u_int == 0) {
                    sa var16 = sa.r();
                    var2 = var8.T;
                    if (d9.TM != null) {
                        var1 = d9.TM.Y;
                    } else {
                        var1 = -1;
                    }

                    var16.R(var2, var1);
                    return;
                }
                break;
            case 19:
                byte[] var15 = new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12};
                if (var2 == 0) {
                    d9.U(4);
                    return;
                }

                d9.U(var15[var2]);
                return;
            case 20:
                if ((GameMidlet.a_m6.M == 0 || GameMidlet.a_m6.M == -5) && !th.i_boolean) {
                    if (m9.u_mb != null && m9.u_mb.b_byte == 5) {
                        sr.S().A(((m0)m9.u_mb).z_int);
                        return;
                    }

                    Vector var11 = new Vector();
                    li var7 = this.w(cx.J1, 4, 17);
                    li var4 = this.w(cx.Gy, 6, 14);
                    li var5 = this.w(cx.Gm, 21, 14);
                    li var6 = this.w(cx.Jn, 15, 17);
                    var11.addElement(var7);
                    var11.addElement(var6);
                    var11.addElement(var5);
                    var11.addElement(var4);
                    if (vo.GB != _z.C()) {
                        D().c(var11);
                    }

                    return;
                }

                return;
            case 21:
                sa.r().Y(GameMidlet.a_m6.Y);
                this.Q = true;
                return;
            case 22:
                if (A(d9.TM.S)) {
                    N(d9.TM.S);
                    vo.I("Đã bỏ chặn chat " + d9.TM.H);
                    return;
                }

                m_Vector.addElement(d9.TM.S);
                vo.I("Đã chặn chat " + d9.TM.H);
                return;
            case 23:
                d9.P_d9().T("ptwlock");
                return;
            case 24:
                d9.P_d9().T("ptwban");
                return;
            case 25:
                d9.P_d9().T("ptwlktreo");
                return;
        }
    }

    private static void N(String var0) {
        for (int var1 = 0; var1 < m_Vector.size(); var1++) {
            if (((String)m_Vector.elementAt(var1)).equalsIgnoreCase(var0)) {
                m_Vector.removeElementAt(var1);
            }
        }
    }

    public static boolean A(String var0) {
        for (int var1 = 0; var1 < m_Vector.size(); var1++) {
            if (((String)m_Vector.elementAt(var1)).equalsIgnoreCase(var0)) {
                return true;
            }
        }

        return false;
    }

    public final void q() {
        if (d9.TM != null) {
            Vector var1;
            (var1 = new Vector()).addElement(this.w(cx.Bk, 9, 13));
            var1.addElement(this.w(cx.Bh, 12, 2));
            var1.addElement(this.w(cx.Bu, 10, 21));
            var1.addElement(this.w(cx.BX, 7, 11));
            var1.addElement(this.w(cx.BR, 8, 12));
            var1.addElement(this.w(cx.Gj, 11, 19));
            var1.addElement(this.w(cx.a_String, 13, 22));
            if (d9.I.size() > 0) {
                for (int var2 = 0; var2 < d9.I.size(); var2++) {
                    mh var3;
                    if ((var3 = (mh)d9.I.elementAt(var2)).u_int == 1) {
                        var1.addElement(new lh(var3.i_String, var2, var3));
                    }
                }
            }

            this.c(var1);
        }
    }

    public final void r() {
        if ((GameMidlet.a_m6.M == 0 || GameMidlet.a_m6.M == -5) && !th.i_boolean) {
            if (m9.u_mb != null && m9.u_mb.b_byte == 5) {
                sr.S().A(((m0)m9.u_mb).z_int);
                return;
            }

            if (m9.u_mb != null && m9.u_mb.b_byte == 0 && ((m6)m9.u_mb).Y == -100) {
                vo.U(cx.Bq, new v8());
                return;
            }

            Vector var1 = new Vector();
            li var2 = this.w(cx.Ba, 1, 1);
            li var3 = this.w(cx.Jz, 2, 0);
            li var4 = this.w(cx.dg_String, 3, 20);
            li var5 = this.w(cx.BA, 20, 17);
            li var6 = this.w(cx.Jw, 5, 18);
            if (vo.O == 0) {
                var1.addElement(var4);
            }

            var1.addElement(var5);
            var1.addElement(var3);
            if (vo.O == 0) {
                var1.addElement(d9.P_d9().TV);
            }

            if (GameMidlet.a_m6.w_byte != 14) {
                var1.addElement(var2);
            }

            var1.addElement(var6);
            if (vo.O > 0 && d9.L != null && d9.L.size() > 0) {
                for (int var7 = 0; var7 < d9.L.size(); var7++) {
                    mh var9 = (mh)d9.L.elementAt(var7);
                    var1.addElement(new ut(var9.i_String, var7, var9));
                }
            }

            if (d9.I.size() > 0) {
                for (int var8 = 0; var8 < d9.I.size(); var8++) {
                    mh var10;
                    if ((var10 = (mh)d9.I.elementAt(var8)).u_int == 0) {
                        var1.addElement(new l3(var10.i_String, var8, var10));
                    }
                }
            }

            if (vo.GB != _z.C()) {
                D().c(var1);
            }
        }
    }

    public static void b() {
        m6 var0 = GameMidlet.a_m6;
        if (vo.GB != c__k) {
            _z.C().a7 = false;
            _z.C().Q(new String[]{cx.Gm, cx.D}, new Vector[]{d9.P_d9().x(var0), d9.P_d9().g(GameMidlet.a_Vector, var0.Y, 1)}, null);
            _z.C().U(d9.P_d9().y(var0.kS, 0, 0, false), 0);
            _z.C().U(d9.P_d9().y(GameMidlet.a_Vector, 1, 0, true), 1);
            if (vo.GB != _z.C()) {
                _z.C().P();
            }
        }
    }

    private li w(String var1, int var2, int var3) {
        return new uj(var1, var2, var3);
    }

    public final li i(String var1, hm var2, int var3) {
        return new u9(var1, new kf(var2), var3);
    }

    public final void c(Vector var1) {
        this.d_Vector = var1;
        if (vo.K) {
            this.o_int = 40 * _9.j_int + (_9.j_int - 1) * 20;
            if (vo.O == 1 && vo.N > 300) {
                this.o_int += 20;
            }
        } else {
            this.o_int = (int)s_long;
        }

        this.r_int = this.o_int + 2 * _9.j_int;
        this.q_int = _9.C << 1;
        this.e_int = 0;
        this.A = vo.N / this.r_int;
        if (var1.size() * this.r_int < vo.N) {
            this.e_int = (vo.N - var1.size() * this.r_int) / 2;
        } else {
            this.e_int = (vo.N - this.A * this.r_int) / 2;
        }

        this.f_shortArr = new short[var1.size()];

        for (int var2 = 0; var2 < this.f_shortArr.length; var2++) {
            this.f_shortArr[var2] = -40;
        }

        if (this.b_int >= var1.size()) {
            this.b_int = 0;
        }

        if (d9.TM != null && vo.O > 0) {
            d9.TM.Z = true;
        }

        if (vo.O > 0) {
            this.q_int = vo.V - (var1.size() / this.A + 1) * this.o_int / 2;
        }

        this.P();
        if (vo.O == 0) {
            super.g_li = this.I;
        }
    }

    public final void i() {
        this.l__j.i();

        for (int var1 = 0; var1 < this.f_shortArr.length; var1++) {
            if (this.f_shortArr[var1] != var1 % this.A * this.r_int) {
                short[] var2 = this.f_shortArr;
                this.f_shortArr[var1] = (short)(var2[var1] + (var1 % this.A * this.r_int - this.f_shortArr[var1]) / 3);
            }
        }
    }

    public final void l() {
        if (vo.r_boolean) {
            boolean var1 = false;

            for (int var2 = this.d_Vector.size() - 1; var2 >= 0; var2--) {
                if (vo.S(this.f_shortArr[var2] + this.e_int, this.q_int + var2 / this.A * this.r_int, this.o_int, this.o_int)) {
                    this.b_int = var2;
                    this.x_boolean = true;
                    this.Z = false;
                    var1 = true;
                    this.L = System.currentTimeMillis() / 100L;
                    break;
                }
            }

            if (!var1) {
                this.Z();
            }
        }

        if (this.x_boolean) {
            if (System.currentTimeMillis() / 100L - this.L > 10L) {
                this.Z = false;
            }

            if (vo.G8) {
                this.x_boolean = false;
                this.Z = true;

                for (int var3 = this.d_Vector.size() - 1; var3 >= 0; var3--) {
                    if (vo.S(this.f_shortArr[var3] + this.e_int, this.q_int + var3 / this.A * this.r_int, this.o_int, this.o_int)) {
                        if (var3 == this.b_int) {
                            this.Z();
                            this.K(1, -1);
                        }
                        break;
                    }
                }

                vo.G8 = false;
            }
        }

        if (vo.g(4)) {
            this.b_int--;
            if (this.b_int < 0) {
                this.b_int = this.d_Vector.size() - 1;
            }
        } else if (vo.g(6)) {
            this.b_int++;
            if (this.b_int >= this.d_Vector.size()) {
                this.b_int = 0;
            }
        } else if (vo.g(2)) {
            int var4;
            if ((var4 = this.b_int - this.A) >= 0 || (var4 += this.d_Vector.size() / this.A * this.A + this.A) < this.d_Vector.size()) {
                this.b_int = var4;
            }
        } else if (vo.g(8)) {
            this.b_int = this.b_int + this.A;
            if (this.b_int >= this.d_Vector.size()) {
                this.b_int = this.b_int % this.A;
            }
        }

        super.l();
    }

    public final void y(Graphics var1) {
        this.l__j.v(var1);
        vo.U(var1);
        _k var2 = this;
        if (GameMidlet.a_m6.w_byte != 14) {
            GameMidlet.a_m6.B(var1, GameMidlet.a_m6.H * _9.j_int - qq.W().u_int, GameMidlet.a_m6.G * _9.j_int - qq.W().g_int, false);
        }

        li var3 = (li)this.d_Vector.elementAt(this.b_int);
        vo.GA.R(var1, var3.R, vo.f_int, this.q_int - 20, 2);
        var1.translate(this.e_int, this.q_int);

        for (int var6 = this.d_Vector.size() - 1; var6 >= 0; var6--) {
            byte var4 = 0;
            li var5 = (li)var2.d_Vector.elementAt(var6);
            if (var6 == var2.b_int && !var2.Z) {
                var4 = 4;
            }

            vo.GU.b(var1, var2.f_shortArr[var6], var6 / var2.A * var2.r_int, var2.o_int, var2.o_int, var4);
            var5.O(var1, var2.r_int / 2 + var2.f_shortArr[var6], var2.r_int / 2 + var6 / var2.A * var2.r_int);
        }

        super.y(var1);
    }

    static {
        long var8 = 9129600708716283628L;
        long var10002 = 6786974281024685810L ^ var8;
        byte var10001 = -1;
        s_long = var10002;
    }
}
