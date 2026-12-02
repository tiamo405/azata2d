// RECONSTRUCTION INCOMPLETE: see docs/unresolved-issues.md. This file is not compiled; the build uses the
// deobfuscated bytecode in lib/bytecode-only/ for this class.
package vn.lapro;

import java.util.Calendar;
import java.util.Vector;

public final class e3 {
    private static long b_long;

    public final void L(t6 var1) throws InterruptedException, kd {
        h();
        if (m9.r_int == 24) {
            h_.I("Chăm farm nè!");
            v(var1);
            if (o.G) {
                k7[] var4 = t1.F;
                if (t1.F != null) {
                    int[] var5 = new int[var4.length];
                    int var6 = 0;

                    for (int var3 = 0; var3 < var4.length; var3++) {
                        k7 var7;
                        if ((var7 = var4[var3]) != null && var7.m_byte == 1) {
                            y var8;
                            if (var7.A) {
                                var8 = _6.x(var7.N);
                            } else {
                                var8 = _6.Z(var7.V);
                            }

                            int var9 = o.F;
                            if ((var8 != null ? var8.c_int : 0) < var9) {
                                var5[var6++] = var7.V;
                            }
                        }
                    }

                    if (var6 != 0) {
                        for (int var11 = 0; var11 < var6; var11++) {
                            _6.w();
                            _6.F((short)var5[var11], 1);
                        }

                        int var12 = 0;
                        int var29 = _6._h_Vector.size();

                        for (int var34 = 0; var34 < var29; var34++) {
                            mu var38;
                            (var38 = (mu)_6._h_Vector.elementAt(var34)).O = false;
                            if (var38.j_byte == 1) {
                                boolean var10;
                                if (var10 = var38.V != -1 && var38.Z == 5) {
                                    de.O = true;
                                    ep.u().n(_6._v_int, var34);
                                    e(0);
                                    _6.w().I(var38, 1);
                                    var38.Z = 0;
                                    m9.d_shortArr[var38.W * m9.h_short + var38.x_int] = var38.f_short;
                                }

                                int var17 = var5[var12 % var6];
                                var12++;
                                if ((var10 || var38.V != var17) && (var10 || var38.V == -1 || var38.Z >= 6)) {
                                    if (var38.V != -1) {
                                        ep.u().B(_6._v_int, var34, -1);
                                    }

                                    var38.V = -1;
                                    _6.w();
                                    if (_6.F((short)var17, 1)) {
                                        de.Q = true;
                                        ep.u().B(_6._v_int, var34, (short)var17);
                                        e(1);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (o.E) {
                int[][] var18 = J(o.g_String);
                int var23 = _6._h_Vector.size();
                if (var18.length == 0) {
                    this.c();
                } else {
                    int[] var26 = new int[var23];
                    int var13 = 0;

                    for (int var30 = 0; var30 < var18.length && var13 < var23; var30++) {
                        for (int var35 = 0; var35 < var18[var30][1] && var13 < var23; var35++) {
                            var26[var13] = var18[var30][0];
                            var13++;
                        }
                    }

                    while (var13 < var23) {
                        var26[var13] = -1;
                        var13++;
                    }

                    for (int var31 = 0; var31 < var18.length; var31++) {
                        _6.w();
                        _6.F((short)var18[var31][0], var18[var31][1]);
                    }

                    for (int var32 = 0; var32 < var23; var32++) {
                        mu var36;
                        (var36 = (mu)_6._h_Vector.elementAt(var32)).O = false;
                        boolean var39;
                        if (var39 = var36.V != -1 && var36.Z == 5) {
                            de.O = true;
                            ep.u().n(_6._v_int, var32);
                            e(0);
                            _6.w().I(var36, 1);
                            var36.Z = 0;
                            m9.d_shortArr[var36.W * m9.h_short + var36.x_int] = var36.f_short;
                        }

                        int var41;
                        if ((var41 = var26[var32]) >= 0 && (var39 || var36.V != var41)) {
                            if (var36.V != -1) {
                                ep.u().B(_6._v_int, var32, -1);
                            }

                            var36.V = -1;
                            _6.w();
                            if (_6.F((short)var41, 1)) {
                                de.Q = true;
                                ep.u().B(_6._v_int, var32, (short)var41);
                                e(1);
                            }
                        }
                    }
                }
            } else {
                this.c();
            }

            if (o.j_boolean) {
                if (_6.q_short != 0) {
                    _6.w().G();
                    if (_6._U == 0) {
                        _6.w().d(2);
                        Thread.sleep(1000L);
                    }

                    _z.C().h();
                } else {
                    int[][] var19 = J(o.b_String);

                    for (int var24 = 0; var24 < var19.length; var24++) {
                        l var27;
                        if ((var27 = t1.C((short)var19[var24][0])) != null) {
                            y var14 = _6.x(var27.T);
                            int var33 = o.F > 0 ? o.F : var19[var24][1];
                            if (var14 == null || var14.c_int < var33) {
                                boolean var37 = true;

                                for (int var40 = 0; var40 < var27.z_shortArr.length; var40++) {
                                    y var42;
                                    if (var27.z_shortArr[var40] < 100) {
                                        var42 = _6.Z(var27.z_shortArr[var40]);
                                    } else {
                                        var42 = _6.x(var27.z_shortArr[var40]);
                                    }

                                    if (var42 == null || var42.c_int < var27.B[var40]) {
                                        var37 = false;
                                        break;
                                    }
                                }

                                if (var37) {
                                    _6.w().G();
                                    ep.u().G((short)var19[var24][0]);
                                    _z.C().h();
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                a();
            }

            _6.w();
            _6.W();
            Vector var15 = new Vector();
            this.d(var15);
            Thread.sleep(1000L);
            _6.w().M();
            qz.D(25, 60000L);
            Thread.sleep(2000L);

            for (int var20 = 0; var20 < var15.size(); var20++) {
                s(((mq)var15.elementAt(var20)).A);
                Thread.sleep(300L);
            }

            if (o.k_boolean) {
                this.u();
            }

            if (o.M) {
                this.J();
            }

            if (ed.n_boolean) {
                int var25;
                if ((var25 = Calendar.getInstance().get(11)) < 5 && qv.S.size() > 0) {
                    qv.S.removeAllElements();
                }

                String var28 = _t.o().HD.L();
                if (!qv.S.contains(var28) && (var25 >= 5 || qv.I)) {
                    qv.I = false;
                    qk var16 = var1.V("daily-report");
                    sa.r().F(Integer.parseInt(var16.P(0)), (byte)Integer.parseInt(var16.P(1)), Integer.parseInt(var16.P(2)));
                    qv.S.addElement(var28);
                    Thread.sleep(2000L);
                }
            }

            if (System.currentTimeMillis() - qv.q_long > 14400000L) {
                if (ed.P) {
                    sa var21;
                    (var21 = sa.r()).F(28, (byte)0, 0);
                    var21.F(28, (byte)3, 0);
                    var21.F(28, (byte)3, 1);
                    var21.F(28, (byte)3, 2);
                    var21.F(28, (byte)4, 1);
                }

                if (ed.b_boolean) {
                    sa var22;
                    (var22 = sa.r()).F(28, (byte)0, 1);
                    var22.F(28, (byte)15, 0);
                    var22.F(28, (byte)15, 1);
                    var22.F(28, (byte)15, 2);
                    var22.F(28, (byte)16, 0);
                    var22.F(28, (byte)16, 1);
                    var22.F(28, (byte)16, 2);
                    var22.F(28, (byte)17, 0);
                    var22.F(28, (byte)17, 1);
                    var22.F(28, (byte)17, 2);
                    var22.F(28, (byte)0, 1);
                    var22.F(28, (byte)12, 1);
                    sr.S().C(25, 5, 0);
                }

                qv.q_long = System.currentTimeMillis();
            }
        }
    }

    public final void X(t6 var1) throws InterruptedException, kd {
        v(var1);
        this.c();
        a();
        _6.w();
        _6.W();
        Vector var4 = new Vector();
        this.d(var4);
        Thread.sleep(1000L);
        _6.w().M();
        qz.D(25, 60000L);
        Thread.sleep(500L);

        for (int var2 = 0; var2 < var4.size(); var2++) {
            s(((mq)var4.elementAt(var2)).A);
            Thread.sleep(300L);
        }

        vo.I("Mình chăm farm xong rồi nè");
    }

    public void d(Vector var1) throws InterruptedException {
        for (int var2 = 0; var2 < _6._S.size(); var2++) {
            mq var3;
            ul var4 = t1.L((var3 = (mq)_6._S.elementAt(var2)).A);
            if (var3.E > var4.Y * 60) {
                if (var4.H != 0) {
                    var4 = var4;
                    int var5 = 1;

                    int var10000;
                    while (true) {
                        if (var5 >= 60) {
                            var10000 = 0;
                            break;
                        }

                        if (var4.Z.indexOf("Thời gian sống: " + var5 + " ngày") != -1) {
                            var10000 = var5 * 24 * 60;
                            break;
                        }

                        var5++;
                    }

                    if (var10000 - var3.E >= 120) {
                        continue;
                    }
                }

                var1.addElement(var3);
            }
        }

        for (int var6 = 0; var6 < var1.size(); var6++) {
            w((mq)var1.elementAt(var6));
            Thread.sleep(300L);
        }
    }

    public static void v(t6 var0) throws InterruptedException, kd {
        qk var1 = var0.V("quick-buy-products");
        sa.r().F(Integer.parseInt(var1.P(0)), (byte)Integer.parseInt(var1.P(1)), Integer.parseInt(var1.P(2)));
        var1 = var0.V("quick-care");
        sr.S().C(Integer.parseInt(var1.P(0)), Integer.parseInt(var1.P(1)), Integer.parseInt(var1.P(2)));
        ep.u().U(_6._v_int, 0, 100);
        _6.w().j(12, -1);
        Thread.sleep(1000L);
    }

    public static void s(int var0) throws InterruptedException {
        de.T = true;
        vo.a("Đang mua " + t1.L(var0).V + "...");
        _6.w();
        _6.r(var0);
        long var1 = System.currentTimeMillis();

        while (de.T) {
            Thread.sleep(100L);
            if (System.currentTimeMillis() - var1 > 20000L) {
                de.T = false;
                qz.N();
            }
        }
    }

    public void c() throws InterruptedException {
        int var1;
        int[] var2 = new int[var1 = _6._h_Vector.size()];
        int var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            mu var5;
            (var5 = (mu)_6._h_Vector.elementAt(var4)).O = false;
            if (var5.Z == 5 && var5.V != -1) {
                var2[var4] = var5.V;
                var3++;
                de.O = true;
                de.U++;
                ep.u().n(_6._v_int, var4);
                _6.w().I(var5, 1);
                var5.Z = 0;
                m9.d_shortArr[var5.W * m9.h_short + var5.x_int] = var5.f_short;
                var5.V = -1;
            } else {
                var2[var4] = -1;
            }
        }

        if (var3 != 0) {
            r(0);

            for (int var6 = 0; var6 < var1; var6++) {
                if (var2[var6] != -1) {
                    ep.u().B(_6._v_int, var6, -1);
                    _6.w();
                    if (_6.F((short)var2[var6], var1)) {
                        de.Q = true;
                        de.c_int++;
                        ep.u().B(_6._v_int, var6, (short)var2[var6]);
                    }
                }
            }

            r(1);
        }
    }

    private static void r(int var0) throws InterruptedException {
        long var1 = System.currentTimeMillis();

        while (true) {
            if (var0 == 0) {
                if (de.U <= 0) {
                    break;
                }
            } else if (de.c_int <= 0) {
                break;
            }

            Thread.sleep(100L);
            if (System.currentTimeMillis() - var1 > 20000L) {
                if (var0 == 0) {
                    de.U = 0;
                } else {
                    de.c_int = 0;
                }

                qz.N();
            }
        }
    }

    public static void e(int var0) throws InterruptedException {
        long var1 = System.currentTimeMillis();

        while (true) {
            if (var0 == 0) {
                if (!de.O) {
                    break;
                }
            } else if (!de.Q) {
                break;
            }

            Thread.sleep(100L);
            if (System.currentTimeMillis() - var1 > 20000L) {
                if (var0 == 0) {
                    de.O = false;
                } else {
                    de.Q = false;
                }

                qz.N();
            }
        }
    }

    public static void a() throws InterruptedException {
        if (_6.q_short != 0) {
            _6.w().G();
            short var0 = _6.q_short;
            if (_6._U == 0) {
                _6.w().d(2);
                Thread.sleep(1000L);
                l var1 = t1.C(var0);

                for (int var2 = 0; var2 < var1.z_shortArr.length; var2++) {
                    y var3;
                    if ((var3 = var1.z_shortArr[var2] < 100 ? _6.Z(var1.z_shortArr[var2]) : _6.x(var1.z_shortArr[var2])) == null || var3.c_int < var1.B[var2]) {
                        return;
                    }
                }

                ep.u().G(var0);
            }

            _z.C().h();
        }
    }

    public static void h() throws InterruptedException {
        if (m9.r_int != -1 && m9.r_int != 24) {
            sa.r().D(8);
            qz.D(-1, 60000L);
            Thread.sleep(2000L);
        }

        if (m9.r_int == -1) {
            _w.S().o_int = (int)b_long;
            sa.r().D(10);
            vo.a("Đang vào nông trại..");
            qz.D(25, 60000L);
            Thread.sleep(3000L);
        }

        if (m9.r_int == 25) {
            try {
                if (_6._h_Vector != null && _6._v_int == GameMidlet.a_m6.Y) {
                    _6.w().K(_6._v_int, _6._h_Vector, _6._S, _6._x_byte, _6.S, _6.q_short, _6._U);
                } else {
                    vo.e();
                    _6.w().R(GameMidlet.a_m6.Y, true);
                }
            } catch (Exception var0) {
            }

            qz.D(24, 60000L);
            Thread.sleep(3000L);
        }
    }

    private static void w(mq var0) throws InterruptedException {
        vo.a("Đang bán vật nuôi..");
        de.i_boolean = true;
        ep.u().P(_6._v_int, (byte)var0.Y);
        long var1 = System.currentTimeMillis();

        while (de.i_boolean) {
            Thread.sleep(100L);
            if (System.currentTimeMillis() - var1 > 20000L) {
                de.i_boolean = false;
                qz.N();
            }
        }
    }

    public static int[][] J(String var0) {
        Vector var1 = new Vector();
        Vector var2 = new Vector();
        if (var0 != null) {
            int var3 = 0;
            int var4 = var0.length();

            while (var3 < var4) {
                int var5;
                String var6;
                if ((var5 = var0.indexOf(44, var3)) == -1) {
                    var6 = var0.substring(var3);
                    var3 = var4;
                } else {
                    var6 = var0.substring(var3, var5);
                    var3 = var5 + 1;
                }

                if ((var5 = (var6 = var6.trim()).indexOf(58)) <= 0) {
                    try {
                        int var7;
                        if ((var7 = Integer.parseInt(var6)) >= 0) {
                            var1.addElement(new Integer(var7));
                            var2.addElement(new Integer(-1));
                        }
                    } catch (NumberFormatException var9) {
                    }
                } else {
                    try {
                        int var15 = Integer.parseInt(var6.substring(0, var5).trim());
                        var5 = Integer.parseInt(var6.substring(var5 + 1).trim());
                        if (var15 >= 0 && var5 > 0) {
                            var1.addElement(new Integer(var15));
                            var2.addElement(new Integer(var5));
                        }
                    } catch (NumberFormatException var8) {
                    }
                }
            }
        }

        int[][] var10 = new int[var1.size()][2];

        for (int var11 = 0; var11 < var1.size(); var11++) {
            var10[var11][0] = ((Integer)var1.elementAt(var11)).intValue();
            var10[var11][1] = ((Integer)var2.elementAt(var11)).intValue();
        }

        return var10;
    }

    private static int X(int var0, boolean var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < _6._S.size(); var3++) {
            mq var4;
            if ((var4 = (mq)_6._S.elementAt(var3)) instanceof mo == var1 && var4.A == var0) {
                var2++;
            }
        }

        return var2;
    }

    private void u(int[][] var1, boolean var2) throws InterruptedException {
        for (int var3 = _6._S.size() - 1; var3 >= 0; var3--) {
            mq var4;
            if ((var4 = (mq)_6._S.elementAt(var3)) instanceof mo == var2) {
                boolean var5 = false;

                for (int var6 = 0; var6 < var1.length; var6++) {
                    if (var1[var6][0] == var4.A) {
                        var5 = true;
                        break;
                    }
                }

                if (!var5) {
                    w(var4);
                    Thread.sleep(300L);
                }
            }
        }
    }

    public void u() throws InterruptedException {
        int[][] var1 = J(o.Q);
        this.u(var1, false);

        for (int var2 = 0; var2 < var1.length; var2++) {
            _6.w();
            int var3;
            if ((var3 = _6.R(var1[var2][0])) > 0) {
                int var4 = 10 + _6._x_byte;
                int var5 = 0;
                int var6 = 0;

                for (int var7 = o.F > 0 ? o.F : var1[var2][1];
                    var6 < 30 && X(var1[var2][0], false) + var5 < var7 && var4 - _6.S() - var5 * var3 >= var3;
                    var6++
                ) {
                    s(var1[var2][0]);
                    Thread.sleep(300L);
                    var5++;
                }
            }
        }
    }

    public void J() throws InterruptedException {
        int[][] var1 = J(o.P);
        this.u(var1, true);

        for (int var2 = 0; var2 < var1.length; var2++) {
            _6.w();
            int var3;
            if ((var3 = _6.h(var1[var2][0])) > 0) {
                int var4 = 2 + _6.S;
                int var5 = 0;
                int var6 = 0;

                for (int var7 = o.F > 0 ? o.F : var1[var2][1]; var6 < 30 && X(var1[var2][0], true) + var5 < var7 && var4 - _6.t() - var5 * var3 >= var3; var6++) {
                    s(var1[var2][0]);
                    Thread.sleep(300L);
                    var5++;
                }
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }

    static {
        long var8 = 8060521389731403824L;
        long var10002 = 2545818918226810935L ^ var8;
        byte var10001 = -1;
        b_long = var10002;
    }
}
