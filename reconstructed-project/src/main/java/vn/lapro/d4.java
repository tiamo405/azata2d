package vn.lapro;

public final class d4 extends _9 {
    private int p_int;
    private int D;
    private int S;
    private String[][] t_StringArr2;
    public byte A = 0;
    private static _j Q;
    public static int T = 0;
    private String[][] k_StringArr2;
    private static int y_int = 0;
    private String[][] o_StringArr2;
    public static boolean u_boolean = false;
    private static int b_int = 0;
    private String[][] E;
    public static int i_int = 0;
    private static short[] n_shortArr;
    private static short[] w_shortArr;
    private String[][] d_StringArr2;
    private String[][] L;
    private static int f_int = 0;
    public static int P = 0;
    private static int c_int = 0;
    private String[][] I;
    private String[][] H;
    private static byte[] e_byteArr;
    private static int W = 0;
    private String[][] l_StringArr2;
    public static boolean x_boolean = false;
    private static byte[] r_byteArr = new byte[]{3, 7, 4, 1, 5};
    private static long a_long;

    public d4() {
        x_boolean = false;
        u_boolean = true;
        this.p_int = (int)a_long;
        this.S = 0;
        super.g_li = new li("", new w_(this));
        super.X = new li(cx.W, new tp());
    }

    public final void i() {
    }

    public final void l() {
        if (u_boolean) {
            super.l();
        }

        if (u_boolean && Q == vo.GB && vo.j__m == null && vo.Gs == null) {
            if (this.t_StringArr2 != null) {
                vo.GS[2] = vo.GS[4] = vo.GS[6] = vo.GS[8] = false;
            }

            if (this.t_StringArr2 != null && this.S < this.t_StringArr2.length - 1 && vo.GB != _z.C()) {
                vo.G8 = false;
                vo.W = false;
                vo.r_boolean = false;
            }
        }
    }

    private void K() {
        this.D = this.t_StringArr2[this.S].length * _9.z_byte + (_9.M << 1);
        if (this.D < (_9.z_byte << 1) + (_9.M << 1)) {
            this.D = (_9.z_byte << 1) + (_9.M << 1);
        }
    }

    public final void m() {
        if (b_int == r_byteArr.length + 1) {
            vo.Gx = null;
            vo.Gh = false;
        } else {
            if (this.E == null) {
                this.E = cx.r();
            }

            Q = _w.wc__w;
            u_boolean = true;
            if (b_int < r_byteArr.length) {
                _w.S().o_int = r_byteArr[b_int];
            }

            vo.Gx.r(this.E[b_int]);
            b_int++;
        }
    }

    private void r(String[] var1) {
        this.t_StringArr2 = new String[var1.length][];

        for (int var2 = 0; var2 < this.t_StringArr2.length; var2++) {
            this.t_StringArr2[var2] = vo.GO.K(var1[var2], vo.N - (this.p_int << 1) - 35 * _9.j_int);
        }

        this.K();
        u_boolean = true;
    }

    public final void C() {
        if (this.d_StringArr2 == null) {
            this.d_StringArr2 = cx.z();
        }

        Q = d9.q_d9;
        (n_shortArr = new short[3])[0] = 180;
        n_shortArr[1] = 312;
        n_shortArr[2] = 720;
        e_byteArr = new byte[]{108, 100, 107};
        if (i_int != 0) {
            if (i_int == n_shortArr.length) {
                this.M(288, 150);
                return;
            }

            qq.W().X(n_shortArr[i_int] * _9.j_int, 20 * _9.j_int);
            qq.T = true;
        }

        if (i_int != 0) {
            mf var1 = new mf(-9, n_shortArr[i_int], 50, 20);
            m9.i_Vector.addElement(var1);
            m9.c(m9.i_Vector);
        }

        vo.Gx.r(this.d_StringArr2[i_int]);
        i_int++;
    }

    public final void S() {
        if (this.L == null) {
            this.L = cx.G();
        }

        Q = d9.q_d9;
        (n_shortArr = new short[3])[0] = 865;
        n_shortArr[1] = 445;
        n_shortArr[2] = 95;
        e_byteArr = new byte[]{57, 104, 58, 100, 107};
        if (f_int != 0) {
            if (f_int == n_shortArr.length) {
                this.M(640, 150);
                return;
            }

            qq.W().X(n_shortArr[f_int] * _9.j_int, 20 * _9.j_int);
            qq.T = true;
            mf var1 = new mf(-9, n_shortArr[f_int], 50, 20);
            m9.i_Vector.addElement(var1);
            m9.c(m9.i_Vector);
        }

        vo.Gx.r(this.L[f_int]);
        f_int++;
    }

    public static boolean t(int var0) {
        if (x_boolean) {
            return true;
        } else {
            switch (m9.r_int) {
                case 9:
                    if (i_int - 1 < e_byteArr.length && var0 == e_byteArr[i_int - 1]) {
                        return true;
                    }
                    break;
                case 23:
                    if (f_int - 1 < e_byteArr.length && var0 == e_byteArr[f_int - 1]) {
                        return true;
                    }
                    break;
                case 25:
                    if (P <= e_byteArr.length && var0 == e_byteArr[P - 1]) {
                        return true;
                    }
                    break;
                case 57:
                    if (y_int <= e_byteArr.length && var0 == e_byteArr[y_int - 1]) {
                        return true;
                    }
            }

            return false;
        }
    }

    public final void U(_j var1) {
        if (this.I == null) {
            this.I = cx.Y();
        }

        Q = var1;
        if (P == 0) {
            n_shortArr = new short[]{372, -1, -1, 220};
            w_shortArr = new short[]{25, -1, -1, 25};
            e_byteArr = new byte[]{52, -1, -1, 24};
        } else if (P == this.I.length) {
            this.M(170, 150);
            return;
        }

        if (P == 1) {
            o();
        }

        mf var2 = new mf(-9, n_shortArr[P], w_shortArr[P], 20);
        m9.i_Vector.addElement(var2);
        m9.c(m9.i_Vector);
        qq.W().X(n_shortArr[P] * _9.j_int, 20 * _9.j_int);
        qq.T = true;
        vo.Gx.r(this.I[P]);
        P++;
    }

    public final void w() {
        if (this.H == null) {
            this.H = cx.K();
        }

        vo.Gx.r(this.H[c_int]);
        c_int++;
    }

    private void D() {
        if (this.l_StringArr2 == null) {
            this.l_StringArr2 = cx.q();
        }

        Q = _6._s__6;
        if (W == 0) {
            n_shortArr = new short[]{
                (short)(_6.w()._C[0].e_int * m9.z_int + 12), (short)(_6._J.e_int + 12), (short)_6._I, (short)_6.m_md.H, (short)(_6._A.e_int + 12)
            };
            w_shortArr = new short[]{36, 36, (short)(_6._5_int + 15), 36, 36};
        }

        int var2 = W;
        if (W < 3) {
            var2 = 0;
        } else if (var2 == 3) {
            var2 = 1;
        } else if (var2 == 4) {
            var2 = 2;
        } else if (var2 == 5) {
            var2 = 3;
        } else if (var2 == 6) {
            var2 = 4;
        }

        if (W < 3 || W == 4 || W == 5) {
            mf var3 = new mf(-9, n_shortArr[var2], w_shortArr[var2], 20);
            m9.i_Vector.addElement(var3);
            m9.c(m9.i_Vector);
        }

        qq.W().X(n_shortArr[var2] * _9.j_int, 36 * _9.j_int);
        qq.T = true;
        vo.Gx.r(this.l_StringArr2[W]);
        W++;
        _6.w().X = null;
    }

    public final void W(_j var1) {
        if (this.o_StringArr2 == null) {
            this.o_StringArr2 = cx.p();
        }

        Q = var1;
        if (y_int == 0) {
            n_shortArr = new short[]{192};
            e_byteArr = new byte[]{56};
            mf var2 = new mf(-9, n_shortArr[y_int] + 12, 135, 20);
            m9.i_Vector.addElement(var2);
            m9.c(m9.i_Vector);
            qq.W().X(n_shortArr[y_int] + 12, 130 * _9.j_int);
        } else {
            if (y_int == this.o_StringArr2.length) {
                this.M(180, 240);
                return;
            }

            qq.T = true;
        }

        vo.Gx.r(this.o_StringArr2[y_int]);
        y_int++;
    }

    public final void H() {
        if (this.k_StringArr2 == null) {
            this.k_StringArr2 = cx.g();
        }

        Q = d9.q_d9;
        if (T == 0) {
            e_byteArr = new byte[]{56};
        } else {
            if (T == this.k_StringArr2.length) {
                this.M(170, 170);
                return;
            }

            if (T < 4) {
                n_shortArr = new short[]{12, 480, 230};
                w_shortArr = new short[]{110, 110, 12};
                qq.W().X(n_shortArr[T - 1] * _9.j_int, w_shortArr[T - 1] * _9.j_int);
                qq.T = true;
                mf var1 = new mf(-9, n_shortArr[T - 1], w_shortArr[T - 1], 20);
                m9.i_Vector.addElement(var1);
                m9.c(m9.i_Vector);
            } else {
                qq.T = false;
            }
        }

        vo.Gx.r(this.k_StringArr2[T]);
        T++;
    }

    private static void o() {
        for (int var0 = 0; var0 < m9.i_Vector.size(); var0++) {
            mb var1;
            if ((var1 = (mb)m9.i_Vector.elementAt(var0)).b_byte == 1 && ((mf)var1).u_int == -9) {
                m9.i_Vector.removeElement(var1);
                var0--;
            }
        }
    }

    private void M(int var1, int var2) {
        this.S = 0;
        x_boolean = true;
        o();
        mf var3 = new mf(-9, var1, var2, 20);
        m9.i_Vector.addElement(var3);
        m9.c(m9.i_Vector);
        qq.W().X(var1 * _9.j_int, var2 * _9.j_int);
        qq.T = true;
        String[] var4 = cx.i();
        vo.Gx.r(var4);
    }

    public static void L() {
        int var0 = W;
        if (W < 3) {
            var0 = 0;
        } else if (var0 == 3) {
            var0 = 1;
        } else if (var0 == 4) {
            var0 = 2;
        }

        if (var0 < n_shortArr.length) {
            (vo.Gx = new d4()).D();
        }
    }

    public static void O() {
        vo.Gh = true;
        W = 0;
        P = 0;
        T = 0;
        i_int = 0;
        b_int = 0;
        y_int = 0;
        x_boolean = false;
        u_boolean = false;
    }

    static void L(d4 var0) {
        if (var0.S < var0.t_StringArr2.length - 1) {
            var0.S++;
            u_boolean = true;
            var0.K();
            if (m9.r_int == 23) {
                if (f_int == 1 && var0.S == var0.t_StringArr2.length - 1) {
                    qq.W().X(n_shortArr[0], 20);
                    qq.T = true;
                    mf var2 = new mf(-9, n_shortArr[f_int - 1], 50, 20);
                    m9.i_Vector.addElement(var2);
                    m9.c(m9.i_Vector);
                    return;
                }
            } else if (m9.r_int == 9 && i_int == 1 && var0.S == var0.t_StringArr2.length - 1) {
                var0.C();
                return;
            }
        } else if (var0.S == var0.t_StringArr2.length - 1) {
            qq.T = false;
            if (100 == m9.r_int) {
                vo.Gx = null;
                return;
            }

            if (vo.GB == _w.wc__w && var0.E != null && b_int == var0.E.length) {
                var0.m();
                return;
            }

            if (m9.r_int == 24) {
                if (W == 3 || W == 4 || W == 5 || W == 6) {
                    o();
                    (vo.Gx = new d4()).D();
                    u_boolean = true;
                    return;
                }

                if (W == 7 && u_boolean && !x_boolean) {
                    var0.M(470, 168);
                    return;
                }
            } else if (m9.r_int == 25) {
                if (P == var0.I.length - 1) {
                    vo.Gx = null;
                }
            } else if (m9.r_int == 13) {
                var0.S = 0;
                if (!x_boolean) {
                    var0.H();
                    return;
                }
            }

            u_boolean = false;
        }
    }

    static {
        long var0 = 4416337817739532828L;
        long var10002 = 8526185782694451734L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
