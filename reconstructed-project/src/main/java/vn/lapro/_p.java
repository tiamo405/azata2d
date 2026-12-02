package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _p extends _j {
    private static _p d__p;
    private li Q;
    private li I;
    private li e_li;
    public Image l_Image;
    public t G;
    private lq r_lq = new lq();
    private int x_int;
    private int Z;
    private Image[] W;
    private int t_int = 0;
    private byte[] z3;
    private long zH;
    private short w_short;
    private int P;
    private int L;
    private int s_int;
    public static int zD;
    public static int A;
    private static boolean O;
    public static int q_int;
    private static long c_long;
    private static String[] b_StringArr = new String[]{"mồi cơm", "mồi trùng", "trứng kiến"};
    private static String[] f_StringArr = new String[]{"không", "cá chép vàng"};
    static int S = 0;
    private static int m_int = 2;
    private static boolean u_boolean = true;
    static int[] o_intArr = new int[]{444, 449};

    public static _p K() {
        return d__p == null ? (d__p = new _p()) : d__p;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                if (GameMidlet.a_m6.w_byte != 2 && GameMidlet.a_m6.w_byte != 13) {
                    d9.P_d9().P();
                }

                sr var5;
                (var5 = sr.S()).W((byte)82);
                var5.U();
                vo.e();
                super.g_li = null;
                return;
            case 1:
                sr.S().j();
                vo.e();
                return;
            case 2:
                this.e();
                sr.S().j();
                return;
            case 3:
                Vector var4;
                (var4 = new Vector()).addElement(new li("Tự bán cá: " + qu.v(u_boolean), 5));
                var4.addElement(new li(qu.U[6] + qu.v(!O), 4));
                var4.addElement(new li("Mồi: " + b_StringArr[m_int], 6));
                var4.addElement(new li("Lọc cá: " + f_StringArr[S], 7));
                __.G().b(var4, 0);
                return;
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 4:
                O = !O;
                this.K(3, -1);
                __.G().E = 1;
                __.G().B = false;
                __.G().g();
                return;
            case 5:
                u_boolean = !u_boolean;
                this.K(3, -1);
                __.G().E = 0;
                __.G().B = false;
                __.G().g();
                return;
            case 6:
                m_int = ++m_int % b_StringArr.length;
                this.K(3, -1);
                __.G().E = 2;
                __.G().B = false;
                __.G().g();
                return;
            case 7:
                if (u_boolean) {
                    vo.I("Để dùng chức năng này, bạn vui lòng tắt tự bán cá!");
                    return;
                }

                S = ++S % f_StringArr.length;
                this.K(3, -1);
                __.G().E = 3;
                __.G().B = false;
                __.G().g();
                return;
        }
    }

    public _p() {
        this.Q = new li(cx.GK, 0);
        this.e_li = new li(cx.J8, 1);
        this.I = new li(cx.dp_String, 2);
        super.g_li = this.Q;
        cs.F("/effect.av");
        this.l_Image = cs.r("cucphao");
        this.G = t.j("ca", 14 * _9.j_int, 14 * _9.j_int);
        cs.V();
    }

    private void e() {
        GameMidlet.a_m6.B();
        if (GameMidlet.a_m6.r_byte == 0) {
            GameMidlet.a_m6.H -= 18;
        } else {
            GameMidlet.a_m6.H += 18;
        }

        GameMidlet.a_m6.G -= 10;
        qq.G(vo.N / 10);
        d9.S.removeElement(this.r_lq);
        d9.P_d9().P();
    }

    public final boolean i(int var1, int var2) {
        this.s_int = vo.m_int - vo.m_int / 4;
        if (this.s_int > vo.m_int - 70 * _9.j_int) {
            this.s_int = vo.m_int - 70 * _9.j_int;
        }

        this.L = 60;
        if (this.L < (vo.N - m9.h_short * 24) / 2 + 50 * _9.j_int) {
            this.L = (vo.N - m9.h_short * 24) / 2 + 50 * _9.j_int;
        }

        this.t_int = 0;
        int var3 = m9.d(var1, var2);
        if (m9.d_shortArr[var3 + 1] != 100 && m9.d_shortArr[var3 + 1] != 16 && m9.d_shortArr[var3 + 1] != 13) {
            GameMidlet.a_m6.r_byte = 2;
        } else {
            GameMidlet.a_m6.r_byte = 0;
            this.L = vo.N - this.L;
        }

        GameMidlet.a_m6.o(var1, var2);
        sr var4;
        (var4 = sr.S()).W((byte)86);
        var4.U();
        vo.e();
        super.J = this.I;
        vo.l();
        return true;
    }

    public final void i() {
        d9.P_d9().i();
        if (this.r_lq.K && !this.r_lq.J) {
            if (this.t_int < this.z3.length) {
                System.currentTimeMillis();
            }

            if (GameMidlet.a_m6.w_byte == 2) {
                this.P--;
                if (this.P < 0) {
                    this.P = 0;
                    this.r_lq.M(1);
                }
            }
        }
    }

    public final void A(int var1) {
        if (this.r_lq.K && !this.r_lq.J) {
            switch (var1) {
                case 50:
                case 52:
                case 54:
                case 56:
                    vo.Gw[var1 - 48] = true;
                case 51:
                case 53:
                case 55:
            }
        } else {
            d9.P_d9().A(var1);
        }
    }

    public final void l() {
        if (this.r_lq.K && !this.r_lq.J) {
            if (vo.g(2)) {
                this.t(2);
            } else if (vo.g(4)) {
                this.t(1);
            } else if (vo.g(6)) {
                this.t(3);
            } else if (vo.g(8)) {
                this.t(4);
            }
        }

        super.l();
    }

    private void t(int var1) {
        this.zH = System.currentTimeMillis();
        if (this.t_int < this.z3.length) {
            this.z3[this.t_int] = (byte)var1;
        }

        this.t_int++;
        if (GameMidlet.a_m6.w_byte != 2) {
            this.r_lq.M(0);
            this.P = 2;
        }

        if (this.t_int >= this.z3.length) {
            this.r_lq.M(0);
            this.r_lq.J = true;
            sr.S().E(true, this.z3);
            vo.e();
        }
    }

    private static boolean Z(int var0, int var1) throws kd {
        return var0 == var1
            ? true
            : Math.abs((var0 & 0xFF0000) - (var1 & 0xFF0000)) < (GameMidlet.a_m6.B[0] ^ r.I.O("nokia"))
                && Math.abs((var0 & 0xFF00) - (var1 & 0xFF00)) < (GameMidlet.a_m6.B[1] ^ r.I.O("nokia"))
                && Math.abs((var0 & 0xFF) - (var1 & 0xFF)) < (GameMidlet.a_m6.B[2] ^ r.I.O("nokia"));
    }

    private int[] n(int[] var1, int var2, int var3) throws kd {
        int[] var4 = new int[2];
        if (var2 >= 10 && var3 >= 10 && var2 <= 64 && var3 <= 64) {
            int var5;
            if (((var5 = var1[var3 / 2 * var2 + var2 / 2]) & 16777215) != 0 && !Z(var5, var1[0])) {
                boolean[] var6 = new boolean[var2 * var3];
                int[] var7 = new int[var3];
                int[] var8 = new int[var2];
                int[] var9 = new int[var2 * var3];
                int var10 = 0;
                var10++;
                var9[0] = var3 / 2 * var2 + var2 / 2;
                var6[var3 / 2 * var2 + var2 / 2] = true;
                int[] var11 = new int[]{1, -1, 0, 0};
                int[] var12 = new int[]{0, 0, 1, -1};

                while (var10 > 0) {
                    int var13;
                    int var14 = (var13 = var9[--var10]) % var2;
                    var13 /= var2;
                    var7[var13]++;
                    var8[var14]++;

                    for (int var15 = 0; var15 < 4; var15++) {
                        int var16 = var14 + var11[var15];
                        int var17 = var13 + var12[var15];
                        if (var16 >= 0 && var16 < var2 && var17 >= 0 && var17 < var3 && !var6[var17 * var2 + var16] && Z(var1[var17 * var2 + var16], var5)) {
                            var6[var17 * var2 + var16] = true;
                            var9[var10++] = var17 * var2 + var16;
                        }
                    }
                }

                var4[0] = this.O(var7, true);
                var4[1] = this.O(var8, false);
                return var4;
            } else {
                return var4;
            }
        } else {
            return var4;
        }
    }

    private int O(int[] var1, boolean var2) {
        int var3 = var1.length;
        int var4 = -1;
        int var5 = 0;

        for (int var6 = 0; var6 < var3; var6++) {
            if (var1[var6] > var5) {
                var5 = var1[var6];
                var4 = var6;
            }
        }

        if (var4 >= 0 && var5 >= 4) {
            int var10 = var4;
            var4 = var4;

            while (var10 - 1 >= 0 && var1[var10 - 1] << 1 > var5) {
                var10--;
            }

            while (var4 + 1 < var3 && var1[var4 + 1] << 1 > var5) {
                var4++;
            }

            boolean var8 = x(var1, var4 + 1, 1, var5);
            boolean var7 = x(var1, var10 - 1, -1, var5);
            if (var8 == var7) {
                return 0;
            } else if (var2) {
                return var8 ? 2 : 4;
            } else {
                return var8 ? 1 : 3;
            }
        } else {
            return 0;
        }
    }

    private static boolean x(int[] var0, int var1, int var2, int var3) {
        int var4 = var0.length;
        int var5 = -1;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var1 = var1;

        int var9;
        while (var1 >= 0 && var1 < var4 && (var9 = var0[var1]) != 0 && var9 << 1 <= var3) {
            if (var5 < 0 || var9 < var5) {
                var5 = var9;
            }

            if (var9 > var6) {
                var6 = var9;
            }

            var8 = var9;
            var7++;
            var1 += var2;
        }

        return var7 >= 2 && var6 - var5 <= 2 && var8 >= 3;
    }

    private void G(Image[] var1) throws kd {
        for (int var3 = 0; var3 < var1.length; var3++) {
            Image var4;
            int var5 = (var4 = var1[var3]).getWidth();
            int var6 = var4.getHeight();
            int[] var7 = new int[var5 * var6];
            var4.getRGB(var7, 0, var5, 0, 0, var5, var6);
            int var8 = var6;
            int var26 = var5;
            int[] var23 = var7;
            int[] var9 = new int[var7.length];
            System.arraycopy(var7, 0, var9, 0, var7.length);

            for (int var10 = 0; var10 < var8; var10++) {
                for (int var11 = 0; var11 < var26; var11++) {
                    if ((var23[var10 * var26 + var11] & 16777215) != 0) {
                        boolean var12 = true;

                        for (int var13 = -1; var13 <= 1 && var12; var13++) {
                            for (int var14 = -1; var14 <= 1; var14++) {
                                if (var14 != 0 || var13 != 0) {
                                    int var15 = var11 + var14;
                                    int var16 = var10 + var13;
                                    if (var15 >= 0 && var15 < var26 && var16 >= 0 && var16 < var8 && (var23[var16 * var26 + var15] & 16777215) != 0) {
                                        var12 = false;
                                        break;
                                    }
                                }
                            }
                        }

                        if (var12) {
                            var9[var10 * var26 + var11] = 0;
                        }
                    }
                }
            }

            var7 = var9;
            int var24 = -1;
            var8 = -1;
            int var29 = -1;
            int var30 = -1;
            int var31 = -1;
            int var32 = -1;
            int var33 = -1;
            int var34 = -1;

            for (int var35 = 0; var35 < 10; var35++) {
                for (int var40 = var5 / 2; var40 >= var5 / 2 - 10; var40--) {
                    var31 = 0;
                    int var17 = 0;
                    int var18 = var40;

                    for (int var19 = var35 + 1; var19 < var6; var19++) {
                        int var20 = -1;

                        for (int var21 = 0; var21 < var5 / 2; var21++) {
                            if (Z(var7[var19 * var5 + var21], var7[var35 * var5 + var40]) && (var7[var19 * var5 + var21 + 1] & 16777215) != 0) {
                                var20 = var21;
                                break;
                            }
                        }

                        if (var20 == -1 || var20 > var18 + 3 || var20 < var18 - 3) {
                            break;
                        }

                        if (var20 < var18) {
                            var31++;
                            var17 = 0;
                            var18 = var20;
                        }

                        if (++var17 > 3) {
                            break;
                        }
                    }

                    if (var31 > 3) {
                        var24 = var40;
                        break;
                    }
                }

                if (var24 > 0) {
                    break;
                }
            }

            for (int var36 = 0; var36 < 10; var36++) {
                for (int var41 = var5 / 2; var41 < var5 / 2 + 10; var41++) {
                    var32 = 0;
                    int var45 = 0;
                    int var49 = var41;

                    for (int var53 = var36 + 1; var53 < var6; var53++) {
                        int var57 = -1;

                        for (int var61 = var5 - 1; var61 >= var5 / 2; var61--) {
                            if (Z(var7[var53 * var5 + var61], var7[var36 * var5 + var41]) && (var7[var53 * var5 + var61 - 1] & 16777215) != 0) {
                                var57 = var61;
                                break;
                            }
                        }

                        if (var57 == -1 || var57 < var49 - 3 || var57 > var49 + 3) {
                            break;
                        }

                        if (var57 > var49) {
                            var32++;
                            var45 = 0;
                            var49 = var57;
                        }

                        if (++var45 > 3) {
                            break;
                        }
                    }

                    if (var32 > 3) {
                        var8 = var41;
                        break;
                    }
                }

                if (var8 > 0) {
                    break;
                }
            }

            for (int var37 = var6 - 1; var37 >= var6 - 10; var37--) {
                for (int var42 = var5 / 2; var42 >= var5 / 2 - 10; var42--) {
                    var33 = 0;
                    int var46 = 0;
                    int var50 = var42;

                    for (int var54 = var37 - 1; var54 >= 0; var54--) {
                        int var58 = -1;

                        for (int var62 = 0; var62 < var5 / 2; var62++) {
                            if (Z(var7[var54 * var5 + var62], var7[var37 * var5 + var42]) && (var7[var54 * var5 + var62 + 1] & 16777215) != 0) {
                                var58 = var62;
                                break;
                            }
                        }

                        if (var58 == -1 || var58 > var50 + 3 || var58 < var50 - 3) {
                            break;
                        }

                        if (var58 < var50) {
                            var33++;
                            var46 = 0;
                            var50 = var58;
                        }

                        if (++var46 > 3) {
                            break;
                        }
                    }

                    if (var33 > 3) {
                        var29 = var42;
                        break;
                    }
                }

                if (var29 > 0) {
                    break;
                }
            }

            for (int var38 = var6 - 1; var38 >= var6 - 10; var38--) {
                for (int var43 = var5 / 2; var43 < var5 / 2 + 10; var43++) {
                    var34 = 0;
                    int var47 = 0;
                    int var51 = var43;

                    for (int var55 = var38 - 1; var55 >= 0; var55--) {
                        int var59 = -1;

                        for (int var63 = var5 - 1; var63 >= var5 / 2; var63--) {
                            if (Z(var7[var55 * var5 + var63], var7[var38 * var5 + var43]) && (var7[var55 * var5 + var63 - 1] & 16777215) != 0) {
                                var59 = var63;
                                break;
                            }
                        }

                        if (var59 == -1 || var59 < var51 - 3 || var59 > var51 + 3) {
                            break;
                        }

                        if (var59 > var51) {
                            var34++;
                            var47 = 0;
                            var51 = var59;
                        }

                        if (++var47 > 3) {
                            break;
                        }
                    }

                    if (var34 > 3) {
                        var30 = var43;
                        break;
                    }
                }

                if (var30 > 0) {
                    break;
                }
            }

            if (var24 > 0 && var8 > 0 && var29 > 0) {
                if (var31 < var32 && var31 < var33) {
                    var24 = -1;
                } else if (var32 < var31 && var32 < var33) {
                    var8 = -1;
                } else {
                    var29 = -1;
                }
            }

            if (var24 > 0 && var8 > 0 && var30 > 0) {
                if (var31 < var32 && var31 < var34) {
                    var24 = -1;
                } else if (var32 < var31 && var32 < var34) {
                    var8 = -1;
                } else {
                    var30 = -1;
                }
            }

            if (var24 > 0 && var29 > 0 && var30 > 0) {
                if (var31 < var33 && var31 < var34) {
                    var24 = -1;
                } else if (var33 < var31 && var33 < var34) {
                    var29 = -1;
                } else {
                    var30 = -1;
                }
            }

            if (var8 > 0 && var29 > 0 && var30 > 0) {
                if (var32 < var33 && var32 < var34) {
                    var8 = -1;
                } else if (var33 < var32 && var33 < var34) {
                    var29 = -1;
                } else {
                    var30 = -1;
                }
            }

            byte var39 = 0;
            if (var24 > 0 && var8 > 0) {
                var39 = 2;
            } else if (var29 > 0 && var30 > 0) {
                var39 = 4;
            } else if (var24 > 0 && var29 > 0) {
                var39 = 1;
            } else if (var8 > 0 && var30 > 0) {
                var39 = 3;
            }

            int[] var44;
            int var48 = (var44 = this.n(var7, var5, var6))[0];
            int var52 = var44[1];
            int var56 = var39;
            if (var48 != 0 || var52 != 0) {
                if (var39 == 0) {
                    var56 = var48 != 0 ? var48 : var52;
                } else if (var39 == 2 && var48 == 4) {
                    var56 = 4;
                } else if (var39 == 4 && var48 == 2) {
                    var56 = 2;
                } else if (var39 == 1 && var52 == 3) {
                    var56 = 3;
                } else if (var39 == 3 && var52 == 1) {
                    var56 = 1;
                }
            }

            byte var64 = (byte)(GameMidlet.a_m6.kK ? var56 : 0);
            byte var60 = (byte)(GameMidlet.a_m6.kK ? var56 : 0);
            if (var64 == 0) {
                new StringBuffer()
                    .append("[fish] solver FAIL frame=")
                    .append(var3)
                    .append(" pair=")
                    .append((int)var39)
                    .append(" shape=")
                    .append(var48)
                    .append(",")
                    .append(var52)
                    .toString();
                break;
            }

            this.z3[var3] = var60;
        }

        if (this.w_short > 0) {
            this.r_lq.M(0);
            this.r_lq.J = true;
            StringBuffer var22 = new StringBuffer();

            for (int var25 = 0; var25 < this.z3.length; var25++) {
                if (var25 > 0) {
                    var22.append(',');
                }

                var22.append(this.z3[var25]);
            }

            new StringBuffer().append("[fish] solver OK ans=").append(var22.toString()).toString();
            sr.S().E(true, this.z3);
            vo.e();
        } else {
            this.t(0);
        }
    }

    public final void y(Graphics var1) {
        d9.P_d9().v(var1);
        if (this.r_lq.K && !this.r_lq.J && this.w_short != -1) {
            vo.U(var1);
            var1.translate(-qq.W().u_int, -qq.W().g_int);
            var1.setColor(8575990);
            if (this.W != null && this.t_int < this.W.length) {
                if (System.currentTimeMillis() - this.zH > 50L) {
                    var1.setColor(1423411);
                } else {
                    var1.setColor(15612731);
                }

                var1.fillRoundRect(this.x_int - 1, this.Z * _9.j_int - 1, this.W[this.t_int].getWidth() + 2, this.W[this.t_int].getHeight() + 2, 5, 5);
                var1.drawImage(this.W[this.t_int], this.x_int, this.Z * _9.j_int, 0);
            }
        }

        super.y(var1);
    }

    public final void F(int var1) {
        m6 var3;
        if ((var3 = m9.E(var1)) != null) {
            lq var2;
            if ((var2 = E(var3.Y)) != null) {
                d9.S.removeElement(var2);
            }

            var2 = new lq();
            if (var3.Y == GameMidlet.a_m6.Y) {
                vo.p();
                this.r_lq = var2;
            } else {
                var2 = new lq();
            }

            d9.S.addElement(var2);
            if (var3.w_byte != 2) {
                if (var3.Y != GameMidlet.a_m6.Y) {
                    var2.s_m6 = var3;
                    var2.H = true;
                }

                return;
            }

            var2.A(var3);
        }
    }

    public final void E(int var1, int var2, short var3, byte[][] var4) {
        lq var5;
        if ((var5 = E(var1)) != null && var5.q_int != 0) {
            if (var5.s_m6.w_byte != 13 && var5.s_m6.w_byte != 2 || var5.K) {
                d9.S.removeElement(var5);
                return;
            }

            if (var3 == -1) {
                var5.A = var2;
                var5.J = true;
                var5.M(0);
                if (var5.s_m6.Y == GameMidlet.a_m6.Y) {
                    h_.I("Không trúng cá!");
                    new StringBuffer().append("[fish] server MISS (hut) idFish=").append(var2).toString();
                    this.K(1, -1);
                }

                return;
            }

            var5.K = true;
            var5.M(0);
            var5.s_m6.w_byte = 2;
            var5.A = var2;
            if (var3 != -1) {
                vo.V(cx.Q, var5.s_m6.H, var5.s_m6.G - 60, 1, -1);
            }

            if (var1 == GameMidlet.a_m6.Y) {
                this.zH = System.currentTimeMillis();
                this.t_int = 0;
                this.P = 2;
                this.W = new Image[var4.length];
                this.z3 = new byte[var4.length];

                for (int var7 = 0; var7 < this.W.length; var7++) {
                    this.W[var7] = tn.N(var4[var7]);
                }

                this.w_short = var3;
                this.x_int = this.r_lq.z_taArr[this.r_lq.t_byte - 2].e_int;
                this.Z = this.r_lq.z_taArr[this.r_lq.t_byte - 2].X - 30;
                if (GameMidlet.a_m6.kK) {
                    try {
                        this.G(this.W);
                        return;
                    } catch (kd var6) {
                        return;
                    }
                }

                vo.I("Bạn không thể dùng chức năng câu cá. Vui lòng thoát game rồi vào khu sinh thái trước.");
            }
        }
    }

    public final void R(int var1, int var2) {
        lq var3;
        if ((var3 = E(var1)) != null) {
            if (var3.s_m6.w_byte != 2 && var3.s_m6.w_byte != 13) {
                d9.S.removeElement(var3);
                return;
            }

            if (var2 < 0) {
                vo.V(cx.G7, var3.s_m6.H, var3.s_m6.G - 60, 1, -1);
            }

            if (var1 == GameMidlet.a_m6.Y && var2 > 0) {
                _1.Z().K(0, -1);
                if (u_boolean) {
                    sa.r().F(9, (byte)0, 1);
                }
            }

            var3.A = var2;
            var3.J = true;
            var3.M(0);
            if (var3.s_m6.Y == GameMidlet.a_m6.Y) {
                super.J = this.e_li;
                vo.p();
                this.K(1, -1);
            }
        }
    }

    public static lq E(int var0) {
        for (int var1 = 0; var1 < d9.S.size(); var1++) {
            lq var2;
            if ((var2 = (lq)d9.S.elementAt(var1)).s_m6.Y == var0) {
                return var2;
            }
        }

        return null;
    }

    public final void H(int var1) {
        lq var2 = E(var1);
        if (var1 == GameMidlet.a_m6.Y) {
            super.g_li = this.Q;
            super.J = this.I;
            vo.p();
            if (vo.GB == this) {
                this.K(0, -1);
            }
        }

        if (var2 != null) {
            w0 var3;
            if (var2.A > 0 && (var3 = (w0)k9.J((short)var2.A)) != null) {
                kt var4 = k9.E[var3.S];
                int var10002 = var2.s_m6.G + var2.s_m6.k0_byte - 50;
                int var10004 = var4.w_short * _9.j_int;
                int var10005 = var4.Z * _9.j_int;
                int var10006 = var4.p_short * _9.j_int;
                int var10007 = var4.U * _9.j_int;
                vo.y(1, var2.s_m6.H, var10002, Image.createImage(k9.j(var4.V).Z, var10004, var10005, var10006, var10007, 0), -1);
            }

            d9.S.removeElement(var2);
        }
    }

    public final void v(boolean var1, String var2) {
        if (var1) {
            this.r_lq.x();
            super.g_li = this.Q;
            this.P();
            qq.G(vo.N / 3);
            vo.p();
            this.K(0, -1);
        } else if (var2.indexOf(qu.U[4]) != -1 && System.currentTimeMillis() - c_long > 3000L) {
            sa.r().f(dr.u().u_int, 1);
            c_long = System.currentTimeMillis();
            this.i(GameMidlet.a_m6.H, GameMidlet.a_m6.G);
        } else {
            vo.U(var2, 0, this);
            if (var2.indexOf(qu.U[1]) != -1) {
                wa.Y().X = true;
            }

            if (var2.indexOf("cần sử dụng cần câu để câu cá") != -1) {
                wa.Y().w_boolean = true;
            }

            if (var2.indexOf("cần vé câu") != -1 && var2.indexOf("để câu cá khu vực này") != -1) {
                wa.Y().U = true;
            }
        }
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                this.e();
        }
    }

    public static void b(int var0, int var1) {
        m6 var3;
        if ((var3 = m9.E(var0)) != null && (var3.w_byte == 2 || var3.w_byte == 13)) {
            lq var2 = new lq();
            d9.S.addElement(var2);
            var2.A(var3);
            var2.e();
            var2.r_taArr[var2.t_byte - 1].e_int = var3.H + 70 + (_9.j_int - 1) * 35 + tn.W(25);
            var2.r_taArr[var2.t_byte - 1].X = var3.G;
            var2.q_int = 1;
            var2.B = -1;
            var2.M(1);
            if (var1 == 2) {
                var2.K = true;
                return;
            }

            if (var1 == 3) {
                var2.K = true;
                var2.J = true;
                var2.o_int = 2;
            }
        }
    }

    public final void j(int var1, byte var2, byte var3, int var4, short var5) {
        m6 var6;
        if ((var6 = m9.E(var1)) == null && _c.w_Vector != null) {
            for (int var7 = 0; var7 < _c.w_Vector.size(); var7++) {
                m6 var8;
                if ((var8 = (m6)_c.w_Vector.elementAt(var7)).Y == var1) {
                    var6 = var8;
                }
            }

            if (var6 != null) {
                Vector var9;
                (var9 = new Vector()).addElement(new uw(var6, var2, var3, var4, var5));
                _z.C().Q(new String[]{cx.J1}, new Vector[1], var9);
                _z.C().P();
            }

            vo.p();
        }
    }

    private static kd a(kd var0) {
        return var0;
    }
}
