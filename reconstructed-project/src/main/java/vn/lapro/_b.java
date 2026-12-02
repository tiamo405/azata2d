package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _b extends _j {
    private String x_String;
    private Vector O = new Vector();
    private Vector P = new Vector();
    private int b_int;
    private int q_int;
    private _j Q;
    public String W;
    public hm l_hm;
    public String c_String;
    public hm u_hm;
    private int[] s_intArr = new int[0];
    private int G;
    private int f_int;
    private int o_int;
    private int m_int;
    private int A;
    private int I;
    private boolean S;
    private int L;

    public static _b v(String var0) {
        _b var1;
        (var1 = new _b()).x_String = var0;
        var1.X = new li(cx.JS, 0);
        var1.J = new li(cx.dp_String, 1);
        return var1;
    }

    public final _b A(String var1) {
        this.O.addElement(new wi(var1));
        return this;
    }

    public final _b o(String var1, String var2, boolean var3, hm var4) {
        wk var5;
        (var5 = new wk(var1, var3)).F(var2);
        var5.G(var4);
        this.O.addElement(var5);
        return this;
    }

    public final _b v(String var1, String var2, boolean var3) {
        return this.o(var1, var2, var3, null);
    }

    public final _b r(String var1, String var2, String[] var3, int var4, hm var5) {
        w8 var6;
        (var6 = new w8(var1, var3, var4)).F(var2);
        var6.G(var5);
        this.O.addElement(var6);
        return this;
    }

    public final _b y(String var1, String var2, int var3, int var4, int var5, int var6, String var7, hm var8) {
        ws var9;
        (var9 = new ws(var1, var3, var4, var5, var6, var7)).F(var2);
        var9.G(null);
        this.O.addElement(var9);
        return this;
    }

    public final _b f(String var1, String var2, int var3, int var4, int var5, int var6, String var7) {
        return this.y(var1, var2, var3, var4, var5, var6, var7, null);
    }

    public final _b Y(String var1, String var2, int var3, hm var4) {
        wq var5;
        wq var10000 = var5 = new wq(var1, String.valueOf(var3), false);
        boolean var6 = true;
        var10000.S = true;
        var5.F(var2);
        var5.G(null);
        this.O.addElement(var5);
        return this;
    }

    public final _b e(String var1, String var2, String var3, boolean var4, hm var5) {
        wq var6;
        (var6 = new wq(var1, var3, var4)).F(var2);
        var6.G(null);
        this.O.addElement(var6);
        return this;
    }

    public final _b o(String var1, String var2, String var3, boolean var4) {
        return this.e(var1, var2, var3, false, null);
    }

    public final _b i(String var1, hm var2) {
        wo var3 = new wo(var1, var2);
        this.O.addElement(var3);
        return this;
    }

    public final _b m(String var1, String var2) {
        boolean var4 = true;
        this.P.addElement(new qj(var1, var2, true));
        return this;
    }

    private void T() {
        for (int var1 = 0; var1 < this.P.size(); var1++) {
            qj var2 = (qj)this.P.elementAt(var1);
            wg var3 = this.C(var2.m_String);
            wg var4 = this.C(var2.q_String);
            if (var3 != null && var4 instanceof wk) {
                wk var5;
                var3.s((var5 = (wk)var4).v_boolean == var2.j_boolean);
            }
        }
    }

    public final wg C(String var1) {
        if (var1 == null) {
            return null;
        } else {
            for (int var2 = 0; var2 < this.O.size(); var2++) {
                wg var3 = (wg)this.O.elementAt(var2);
                if (var1.equals(var3.y())) {
                    return var3;
                }
            }

            return null;
        }
    }

    public final boolean c(String var1, boolean var2) {
        wg var3;
        wk var4;
        return (var3 = this.C(var1)) instanceof wk ? (var4 = (wk)var3).v_boolean : var2;
    }

    public final int p(String var1, int var2) {
        wg var5;
        if ((var5 = this.C(var1)) instanceof ws) {
            ws var8;
            return (var8 = (ws)var5).G;
        } else if (var5 instanceof w8) {
            w8 var7;
            return (var7 = (w8)var5).i_int;
        } else {
            wq var3;
            if (var5 instanceof wq && (var3 = (wq)var5).S) {
                try {
                    wq var6;
                    return Integer.parseInt((var6 = (wq)var5).P.L().trim());
                } catch (Exception var4) {
                    return var2;
                }
            } else {
                return var2;
            }
        }
    }

    public final String p(String var1) {
        wg var2;
        wq var3;
        return (var2 = this.C(var1)) instanceof wq ? (var3 = (wq)var2).P.L() : "";
    }

    public final void y() {
        this.Q = vo.GB;
        _b var1 = this;
        String var2;
        if (this.W != null && (var2 = qm.P(this.W)) != null) {
            try {
                t6 var5 = new t6(var2);

                for (int var3 = 0; var3 < var1.O.size(); var3++) {
                    ((wg)var1.O.elementAt(var3)).j(var5);
                }
            } catch (Exception var4) {
                var4.printStackTrace();
            }
        }

        this.T();
        this.Z_void();
        this.q_int = 0;
        this.I();
        this.U();
        super.P();
    }

    public final void K(int var1, int var2) {
        if (var1 == 0) {
            _b var7 = this;
            if (this.W != null) {
                try {
                    t6 var3 = new t6();

                    for (int var4 = 0; var4 < var7.O.size(); var4++) {
                        ((wg)var7.O.elementAt(var4)).w(var3);
                    }

                    qm.N(var7.W, var3.toString());
                } catch (Exception var5) {
                    var5.printStackTrace();
                }

                for (int var8 = 0; var8 < var7.O.size(); var8++) {
                    wg var9;
                    if ((var9 = (wg)var7.O.elementAt(var8)) instanceof wq) {
                        var9.F();
                    }
                }
            }

            if (this.l_hm != null) {
                this.l_hm.l();
            }

            if (this.c_String != null) {
                vo.I(this.c_String);
            }
        }

        if (this.Q != null) {
            if (this.Q instanceof _z) {
                ((_z)this.Q).c_void();
            } else {
                this.Q.P();
            }
        } else {
            d9.P_d9().P();
        }

        if (var1 == 0 && this.u_hm != null) {
            hm var6 = this.u_hm;
            this.u_hm = null;
            var6.l();
        }
    }

    private wg Z() {
        return this.b_int >= 0 && this.b_int < this.O.size() ? (wg)this.O.elementAt(this.b_int) : null;
    }

    private void Z_void() {
        for (int var1 = 0; var1 < this.O.size(); var1++) {
            wg var2;
            if ((var2 = (wg)this.O.elementAt(var1)).N() && var2.e()) {
                this.b_int = var1;
                return;
            }
        }

        this.b_int = 0;
    }

    private void G(int var1) {
        int var2;
        if ((var2 = this.O.size()) > 0) {
            for (int var3 = 0; var3 < var2; var3++) {
                this.b_int += var1;
                if (this.b_int < 0) {
                    this.b_int = var2 - 1;
                }

                if (this.b_int >= var2) {
                    this.b_int = 0;
                }

                wg var4;
                if ((var4 = (wg)this.O.elementAt(this.b_int)).N() && var4.e()) {
                    this.U();
                    return;
                }
            }
        }
    }

    private void U() {
        wg var1 = this.Z();

        for (int var2 = 0; var2 < this.O.size(); var2++) {
            wg var3;
            if ((var3 = (wg)this.O.elementAt(var2)) instanceof wq) {
                wq var10000 = (wq)var3;
                boolean var4 = var3 == var1 && var3.N();
                var10000.P.F(var4);
            }
        }
    }

    public final void l() {
        boolean var1 = vo.g(5);
        super.l();
        if (vo.g(2)) {
            this.G(-1);
        } else if (vo.g(8)) {
            this.G(1);
        }

        wg var2;
        if ((var2 = this.Z()) != null) {
            if (var2 instanceof wq) {
                if (var1 && this.g_li == null) {
                    ((wq)var2).q();
                }
            } else if (vo.g(4)) {
                var2.k();
            } else if (vo.g(6)) {
                var2.L();
            } else if (var1 && this.g_li == null) {
                var2.U();
            }

            if (!(var2 instanceof wq)) {
                if (vo.g(1)) {
                    this.V(-this.C());
                } else if (vo.g(3)) {
                    this.V(this.C());
                }
            }
        }

        if (!vo.S(this.f_int, this.o_int, this.m_int, this.A)) {
            this.S = false;
        } else {
            if (vo.W) {
                if (!this.S) {
                    this.S = true;
                    this.L = vo.D;
                } else {
                    int var7 = vo.D - this.L;
                    this.L = vo.D;
                    if (var7 < -2 || var7 > 2) {
                        vo.r_boolean = false;
                    }

                    this.V(-var7);
                }
            }

            if (vo.G8) {
                this.S = false;
            }
        }

        if (vo.r_boolean) {
            _b var6 = this;
            if (vo.S(this.f_int, this.o_int, this.m_int, this.A)) {
                vo.r_boolean = false;
                int var8 = vo.D - this.o_int + this.q_int;

                for (int var3 = 0; var3 < var6.O.size(); var3++) {
                    wg var4;
                    if ((var4 = (wg)var6.O.elementAt(var3)).N()) {
                        int var5 = var6.s_intArr[var3];
                        if (var8 >= var5 && var8 < var5 + var4.j()) {
                            if (var4.e()) {
                                if (var6.b_int != var3) {
                                    var6.b_int = var3;
                                    var6.U();
                                } else {
                                    if (!(var4 instanceof wq)) {
                                        var4.o();
                                        return;
                                    }

                                    ((wq)var4).q();
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
    }

    public final void A(int var1) {
        for (int var2 = 0; var2 < this.O.size(); var2++) {
            wg var3;
            wq var5;
            if ((var3 = (wg)this.O.elementAt(var2)) instanceof wq && var3.N() && (var5 = (wq)var3).P.m()) {
                var5.P.f(var1);
            }
        }

        super.A(var1);
    }

    public final void i() {
        if (this.Q != null) {
            this.Q.i();
        }

        for (int var1 = 0; var1 < this.O.size(); var1++) {
            wg var2;
            if ((var2 = (wg)this.O.elementAt(var1)) instanceof wq && var2.N()) {
                wq var3;
                (var3 = (wq)var2).P.j();
            }
        }
    }

    private int C() {
        int var1;
        return (var1 = this.A * 3 / 4) > 0 ? var1 : this.A;
    }

    private int S() {
        int var1;
        return (var1 = this.G - this.A) < 0 ? 0 : var1;
    }

    private void V(int var1) {
        if (var1 != 0) {
            this.q_int += var1;
            this.W();
        }
    }

    private void W() {
        int var1 = this.S();
        if (this.q_int < 0) {
            this.q_int = 0;
        }

        if (this.q_int > var1) {
            this.q_int = var1;
        }
    }

    private static int F_int() {
        int var0;
        if ((var0 = 3 * _9.j_int) < 2) {
            var0 = 2;
        }

        return var0;
    }

    private void I() {
        this.T();
        wg var2;
        if ((var2 = this.Z()) == null || !var2.N() || !var2.e()) {
            this.Z_void();
        }

        int var13 = this.O.size();
        this.s_intArr = new int[var13];
        int var9;
        int var3 = (var9 = 2 * _9.j_int) < 2 ? 2 : var9;
        int var4 = 0;

        for (int var5 = 0; var5 < var13; var5++) {
            wg var6 = (wg)this.O.elementAt(var5);
            this.s_intArr[var5] = var4;
            if (var6.N()) {
                var4 += var6.j();
                _b var27 = this;
                int var11 = var5 + 1;

                boolean var10000;
                while (true) {
                    if (var11 >= var27.O.size()) {
                        var10000 = false;
                        break;
                    }

                    if (((wg)var27.O.elementAt(var11)).N()) {
                        var10000 = true;
                        break;
                    }

                    var11++;
                }

                if (var10000) {
                    var4 += var3;
                }
            }
        }

        this.G = var4;
        int var21 = 8 * _9.j_int;
        if (vo.N > 300 * _9.j_int) {
            var21 = 20 * _9.j_int;
        }

        int var24 = 400 * _9.j_int;
        if ((var3 = 176 * _9.j_int) > vo.N - 8) {
            var3 = vo.N - 8;
        }

        if (var3 < 20) {
            var3 = 20;
        }

        if ((var4 = vo.N - (var21 << 1)) > var24) {
            var4 = var24;
        }

        if (var4 < var3) {
            var4 = var3;
        }

        if (var4 > vo.N - 4) {
            var4 = vo.N - 4;
        }

        byte var16 = w1.o_byte;
        var21 = _9.M;
        if ((var24 = vo.T - vo.y_int - 8) < 40) {
            var24 = 40;
        }

        int var7 = var21 + 6 * _9.j_int;
        int var8;
        if ((var8 = var16 + var21 + this.G + var7) > var24) {
            var7 = var21;
            if (var21 < 4) {
                var7 = 4;
            }

            if ((var8 = var16 + var21 + this.G + var7) > var24) {
                var8 = var24;
            }
        }

        int var32 = var16 + var21;
        _b var28 = this;
        int var10 = 0;

        for (int var30 = 0; var30 < var28.O.size(); var30++) {
            wg var12;
            int var31;
            if ((var12 = (wg)var28.O.elementAt(var30)).N() && (var31 = var12.j()) > var10) {
                var10 = var31;
            }
        }

        var9 = var32 + var10 + var7;
        if (var8 < var9) {
            var8 = var9;
        }

        if (var8 > var24) {
            var8 = var24;
        }

        w1.W().e(this.x_String, var4, var8, 1);
        w1 var19;
        if ((var19 = w1.W()).T < 4) {
            var19.T = 4;
        }

        if (var19.R < 4) {
            var19.R = 4;
        }

        if (var19.T + var19.e_int > vo.N - 4) {
            var19.T = vo.N - 4 - var19.e_int;
        }

        var24 = vo.T - vo.y_int - 4;
        if (var19.R + var19.V > var24) {
            var19.R = var24 - var19.V;
        }

        if (var19.R < 4) {
            var19.R = 4;
        }

        this.f_int = w1.W().T + 6 * _9.j_int;
        this.m_int = w1.W().e_int - 12 * _9.j_int;
        if (this.m_int < 20) {
            this.m_int = 20;
        }

        this.o_int = w1.W().R + var16 + var21;
        this.A = var19.V - var16 - var21 - var7;
        if (this.A < 0) {
            this.A = 0;
        }

        this.W();
        this.I = 0;
        if (this.S() > 0 && this.A > 0) {
            this.I = F_int() + 2;
            if (this.I >= this.m_int) {
                this.I = 0;
            }
        }

        wg var17;
        if ((var17 = this.Z()) != null && var13 > 0) {
            int var14;
            if ((var14 = this.s_intArr[this.b_int]) < this.q_int) {
                var4 = var14;
                if (this.b_int > 0) {
                    var21 = this.s_intArr[this.b_int - 1];
                    if (var14 + var17.j() - var21 <= this.A) {
                        var4 = var21;
                    }
                }

                this.q_int = var4;
                return;
            }

            if (var14 + var17.j() > this.q_int + this.A) {
                this.q_int = var14 + var17.j() - this.A;
            }
        }
    }

    public final void y(Graphics var1) {
        if (ts.G(this.Q)) {
            var1.setClip(0, 0, vo.N, vo.m_int);
            var1.setColor(1514276);
            var1.fillRect(0, 0, vo.N, vo.m_int);
        }

        if (this.Q != null) {
            this.Q.v(var1);
        }

        this.I();
        w1.W().F(var1);
        var1.setClip(this.f_int, this.o_int, this.m_int, this.A);
        int var2;
        if ((var2 = this.m_int - this.I) < 20) {
            var2 = this.m_int;
        }

        for (int var3 = 0; var3 < this.O.size(); var3++) {
            wg var4;
            int var5;
            if ((var4 = (wg)this.O.elementAt(var3)).N()
                && (var5 = this.o_int + this.s_intArr[var3] - this.q_int) + var4.j() >= this.o_int
                && var5 <= this.o_int + this.A) {
                if (var3 == this.b_int && var4.e()) {
                    var1.setColor(2860423);
                    var1.fillRect(this.f_int, var5, var2, var4.j());
                }

                var4.t(var1, this.f_int, var5, var2, var3 == this.b_int);
                var1.setClip(this.f_int, this.o_int, this.m_int, this.A);
            }
        }

        int var8;
        if ((var8 = this.S()) > 0 && this.A > 0) {
            int var9 = F_int();
            int var10 = this.f_int + this.m_int - var9;
            var1.setColor(741189);
            var1.fillRect(var10, this.o_int, var9, this.A);
            if ((var2 = this.A * this.A / this.G) < 8) {
                var2 = 8;
            }

            if (var2 > this.A) {
                var2 = this.A;
            }

            int var6 = this.o_int;
            if (this.A > var2) {
                var6 += (this.A - var2) * this.q_int / var8;
            }

            var1.setColor(2860423);
            var1.fillRect(var10, var6, var9, var2);
        }

        var1.setClip(0, 0, vo.N + 20, vo.m_int);
        super.y(var1);
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
