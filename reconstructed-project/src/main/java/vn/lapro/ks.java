package vn.lapro;

import java.util.Vector;

public final class ks {
    private static int[] p_intArr = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144};
    private static int[] J = new int[]{1, 3, 2, 6};
    private static boolean h_boolean;
    private static int D;
    private static int E;
    private static int s_int;
    private static int C;
    private static Vector l_Vector;
    private static int N;
    private static int A;
    private static int n_int;
    private static int d_int;
    private static int T;
    private static int M;
    private static int[] P;
    private static long e_long;
    private static long r_long;

    private ks() {
    }

    public static void F() {
        h_boolean = false;
        D = 0;
        E = 0;
        s_int = 0;
        C = 0;
        l_Vector = null;
        N = 0;
        A = 0;
        n_int = 0;
        d_int = 0;
        T = c4.T();
        M = 0;
    }

    public static void p() {
        r_long = System.currentTimeMillis();
        sa.r().F(27, (byte)0, 1);
    }

    public static void T() {
        e_long = System.currentTimeMillis();
        sa.r().F(27, (byte)0, 3);
    }

    public static boolean b(String var0, String var1) {
        if (var1 == null) {
            return false;
        } else if ((var0 == null || !var0.equals("Lịch sử")) && var1.indexOf("ván gần nhất") == -1) {
            if (t8.x(var1)) {
                _s.q(var1);
                e(var1);
                long var5 = System.currentTimeMillis();
                if (r_long > 0L && var5 - r_long < 30000L) {
                    r_long = 0L;
                    return true;
                }
            }

            return false;
        } else {
            R(var1);
            long var3 = System.currentTimeMillis();
            if (e_long > 0L && var3 - e_long < 30000L) {
                e_long = 0L;
                return true;
            } else {
                return false;
            }
        }
    }

    public static void R(String var0) {
        int[] var1;
        if ((var1 = t8.t(var0)) != null && !t8.F(var0) && !t8.x(var0)) {
            if (P == null || var1.length >= P.length) {
                P = var1;
                _s.b();
            }
        }
    }

    public static boolean p(String var0) {
        long var1 = System.currentTimeMillis();
        if (t8.x(var0)) {
            if (r_long > 0L && var1 - r_long < 30000L) {
                r_long = 0L;
                return true;
            } else {
                return false;
            }
        } else if (t8.t(var0) != null && e_long > 0L && var1 - e_long < 30000L) {
            e_long = 0L;
            return true;
        } else {
            return false;
        }
    }

    public static int[] Z() {
        if (P == null) {
            return null;
        } else {
            int var0;
            int[] var1 = new int[var0 = P.length / 2];

            for (int var2 = 0; var2 < var0; var2++) {
                var1[var2] = P[var2 << 1];
            }

            return var1;
        }
    }

    public static void e(String var0) {
        if (d5.t_boolean && var0 != null) {
            if (t8.x(var0)) {
                if (!t8.x(var0) || var0.indexOf("Đang cho đặt") < 0 && var0.indexOf("Đang mở cược") < 0) {
                    h_boolean = false;
                } else {
                    int var73;
                    if (var0 == null) {
                        var73 = -1;
                    } else {
                        label419: {
                            String var42 = "Thời gian còn lại";
                            int var63;
                            if ((var63 = var0.indexOf(var42)) < 0) {
                                if (!t8.x(var0)) {
                                    var73 = -1;
                                    break label419;
                                }

                                var42 = "(Còn";
                                var63 = var0.indexOf(var42);
                            }

                            var73 = var63 < 0 ? -1 : t8.T(var0, var63 + var42.length());
                        }
                    }

                    int var29 = var73;
                    if (var73 < 0 || var29 >= 2) {
                        int[] var43;
                        if ((var43 = t8.o(var0)) != null) {
                            h_boolean = true;
                            D = var43[0];
                            E = var43[1];
                        } else if (!h_boolean) {
                            long[] var30 = t8.P(var0);
                            int var44 = d5.K;
                            if (d5.K == 2) {
                                var73 = 1;
                            } else if (var44 == 3) {
                                var73 = 2;
                            } else {
                                label640: {
                                    if (var44 != 0 && var44 != 1) {
                                        int[] var65;
                                        if ((var65 = Z()) == null || var65.length == 0) {
                                            var73 = 0;
                                            break label640;
                                        }

                                        int var70 = var65[var65.length - 1];
                                        if (var44 == 7) {
                                            var73 = var70;
                                            break label640;
                                        }

                                        int var49 = 1;

                                        for (int var56 = var65.length - 2; var56 >= 0 && var65[var56] == var70; var56--) {
                                            var49++;
                                        }

                                        int var57 = d5.G;
                                        if (d5.G < 2) {
                                            var57 = 2;
                                        }

                                        if (var44 == 4) {
                                            var73 = var49 >= var57 ? var70 : 0;
                                            break label640;
                                        }

                                        if (var44 == 5) {
                                            var73 = var49 >= var57 ? t8.K(var70) : 0;
                                            break label640;
                                        }

                                        if (var44 == 8) {
                                            var73 = var49 >= var57 ? 0 : var70;
                                            break label640;
                                        }

                                        if (var44 == 9) {
                                            var73 = t8.K(var70);
                                            break label640;
                                        }

                                        if (var65.length >= 2 && var65[var65.length - 2] != var70) {
                                            var73 = t8.K(var70);
                                            break label640;
                                        }
                                    } else if (var30 != null) {
                                        boolean var64 = var30[0] >= var30[1];
                                        var73 = var44 == 0 ? (var64 ? 1 : 2) : (var64 ? 2 : 1);
                                        break label640;
                                    }

                                    var73 = 0;
                                }
                            }

                            int var22 = var73;
                            if (var73 != 0) {
                                var29 = d5.E;
                                if (d5.E <= 0) {
                                    var73 = 0;
                                } else {
                                    long var66;
                                    label369: {
                                        int var45 = d5.p_int;
                                        long var76;
                                        if (d5.p_int == 6) {
                                            if (l_Vector == null || l_Vector.size() == 0) {
                                                t();
                                            }

                                            int var58 = ((Integer)l_Vector.elementAt(0)).intValue();
                                            var76 = (long)(l_Vector.size() == 1 ? var58 : var58 + ((Integer)l_Vector.elementAt(l_Vector.size() - 1)).intValue())
                                                * (long)var29;
                                        } else {
                                            if (var45 == 7) {
                                                var66 = N > 0 ? (long)N : (long)var29;
                                                break label369;
                                            }

                                            if (var45 == 2) {
                                                int var50 = C < p_intArr.length ? C : p_intArr.length - 1;
                                                var76 = (long)var29 * (long)p_intArr[var50];
                                            } else {
                                                var76 = var45 == 3 ? (long)var29 * (long)(C + 1) : (E > 0 ? (long)E : (long)var29);
                                            }
                                        }

                                        var66 = var76;
                                    }

                                    if (var66 < 1000L) {
                                        var66 = (long)var29;
                                    }

                                    if (var66 > 30000000L) {
                                        var66 = 30000000L;
                                    }

                                    var73 = (int)var66;
                                }

                                var29 = var73;
                                if (var73 > 0) {
                                    int var46 = GameMidlet.a_m6.kQ[0];
                                    if (var29 <= var46) {
                                        var29 = var29;
                                        int var67 = var46 - 50000;
                                        if (var29 > var67) {
                                            var29 = var67;
                                        }

                                        if (var29 > 30000000) {
                                            var29 = 30000000;
                                        }

                                        if ((var29 = var29 < 1000 ? 0 : var29) > 0) {
                                            sa.r().U(20, (byte)var22, String.valueOf(var29));
                                            h_boolean = true;
                                            D = var22;
                                            E = var29;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (var0 != null && (var0.startsWith("Chúc mừng bạn đã đặt cược") || var0.startsWith("Bạn đã đặt cược"))) {
                byte var72;
                label439: {
                    int var41;
                    if (var0 != null && (var41 = var0.indexOf("vào")) >= 0) {
                        String var62;
                        if ((var62 = var0.substring(var41 + 4)).startsWith("Tài")) {
                            var72 = 1;
                            break label439;
                        }

                        if (var62.startsWith("Xỉu")) {
                            var72 = 2;
                            break label439;
                        }
                    }

                    var72 = 0;
                }

                byte var28 = var72;
                if (var72 != 0) {
                    D = var28;
                }
            } else if (var0 != null && var0.indexOf("hoàn trả") >= 0 && var0.indexOf("cân bằng") >= 0) {
                h_boolean = false;
            } else {
                if (t8.F(var0)) {
                    if (!h_boolean) {
                        return;
                    }

                    h_boolean = false;
                    String var2 = var0;
                    byte var10000;
                    if (var0 == null) {
                        var10000 = 0;
                    } else {
                        label641: {
                            int var3;
                            if ((var3 = var0.indexOf("Thắng cuộc:")) >= 0) {
                                String var59;
                                if ((var59 = var0.substring(var3 + "Thắng cuộc:".length()).trim()).startsWith("Tài")) {
                                    var10000 = 1;
                                    break label641;
                                }

                                if (!var59.startsWith("Xỉu")) {
                                    var10000 = 0;
                                    break label641;
                                }
                            } else {
                                int var9;
                                if ((var9 = var0.indexOf("Tổng:")) < 0) {
                                    var10000 = 0;
                                    break label641;
                                }

                                int var10 = var9 + "Tổng:".length();

                                while (var10 < var2.length() && var2.charAt(var10) == ' ') {
                                    var10++;
                                }

                                int var4 = 0;

                                int var5;
                                for (var5 = 0; var10 < var2.length() && Character.isDigit(var2.charAt(var10)) && var5 < 3; var5++) {
                                    var4 = var4 * 10 + (var2.charAt(var10) - '0');
                                    var10++;
                                }

                                if (var5 == 0 || var4 < 3 || var4 > 18) {
                                    var10000 = 0;
                                    break label641;
                                }

                                if (var4 >= 11) {
                                    var10000 = 1;
                                    break label641;
                                }
                            }

                            var10000 = 2;
                        }
                    }

                    byte var23 = var10000;
                    if (var10000 == 0) {
                        return;
                    }

                    int var35 = var23 == D ? 1 : 0; // one int slot: flag here, index later
                    d_int = var23;
                    int var68 = E;
                    int var60 = D;
                    int var78;
                    if (var23 == 0) {
                        var78 = 0;
                    } else {
                        boolean var47 = var23 == var60;
                        var2 = var47 ? "chiến thắng được" : "thua";
                        var0 = var0;
                        if (var0 == null) {
                            var78 = -1;
                        } else {
                            var35 = -1;

                            for (int var51 = var0.indexOf(var2); var51 >= 0; var51 = var0.indexOf(var2, var51 + 1)) {
                                var35 = var51;
                            }

                            if (var35 < 0) {
                                var78 = -1;
                            } else {
                                var35 += var2.length();

                                while (var35 < var0.length() && var0.charAt(var35) == ' ') {
                                    var35++;
                                }

                                long var18 = 0L;
                                int var25 = 0;

                                while (var35 < var0.length() && var25 < 13) {
                                    char var52;
                                    if ((var52 = var0.charAt(var35)) == '.'
                                        && var25 > 0
                                        && var35 + 1 < var0.length()
                                        && Character.isDigit(var0.charAt(var35 + 1))) {
                                        var35++;
                                    } else {
                                        if (!Character.isDigit(var52)) {
                                            break;
                                        }

                                        var18 = var18 * 10L + (long)(var52 - '0');
                                        var35++;
                                        var25++;
                                    }
                                }

                                var78 = var25 == 0 ? -1 : (var18 > 2147483647L ? Integer.MAX_VALUE : (int)var18);
                            }
                        }

                        int var53 = var78;
                        if (var78 < 0) {
                            var53 = var47 ? (int)((long)var68 * 95L / 100L) : var68;
                        }

                        var78 = var47 ? var53 : -var53;
                    }

                    var35 = var78;
                    var60 = d5.p_int;
                    var68 = d5.E;
                    if (var60 != 6 && var60 != 7) {
                        if (var60 == 1) {
                            float var48;
                            if ((var48 = (float)d5.M / 100.0F) < 1.0F) {
                                var48 = 2.0F;
                            }

                            int[] var55;
                            s_int = (var55 = t8.H(d_int, D, E, s_int, var48))[2];
                            E = var35 != 0 ? var68 : var55[1];
                            if (var35 != 0) {
                                s_int = 0;
                            }
                        } else {
                            label453:
                            if (var35 != 0) {
                                s_int = 0;
                                if (var60 == 4) {
                                    if (++n_int < 3) {
                                        E = var68 * (1 << n_int);
                                        break label453;
                                    }

                                    n_int = 0;
                                } else if (var60 == 5) {
                                    if (++C < J.length) {
                                        E = var68 * J[C];
                                        break label453;
                                    }

                                    C = 0;
                                } else {
                                    if (var60 == 2) {
                                        if ((C -= 2) < 0) {
                                            C = 0;
                                        }
                                        break label453;
                                    }

                                    if (var60 == 3) {
                                        if (C > 0) {
                                            C--;
                                        }
                                        break label453;
                                    }
                                }

                                E = var68;
                            } else {
                                s_int++;
                                n_int = 0;
                                if (var60 == 2) {
                                    if (C < p_intArr.length - 1) {
                                        C++;
                                    }
                                } else if (var60 == 3) {
                                    C++;
                                } else {
                                    E = var68;
                                }
                            }
                        }
                    } else if (var35 != 0) {
                        s_int = 0;
                        if (var60 == 6) {
                            q(true);
                        } else {
                            int var27 = d5.E;
                            if ((A += var35) >= var27) {
                                N = var27;
                                A = 0;
                            } else {
                                var35 = N > 0 ? N : var27;
                                int var54 = var27 - A;
                                if ((var35 = var35 + var27) > var54) {
                                    var35 = var54;
                                }

                                if (var35 < var27) {
                                    var35 = var27;
                                }

                                N = var35;
                            }
                        }
                    } else {
                        s_int++;
                        n_int = 0;
                        if (var60 == 6) {
                            q(false);
                        } else {
                            A += var35;
                            if (N <= 0) {
                                N = d5.E;
                            }
                        }
                    }

                    M++;
                    V();
                    if (!d5.t_boolean) {
                        return;
                    }

                    if (d5.o_int > 0 && M >= d5.o_int) {
                        d5.t_boolean = false;
                        vo.I("Auto Tài Xỉu: đủ " + M + " ván, đã dừng.");
                    }
                }
            }
        }
    }

    private static void t() {
        (l_Vector = new Vector()).addElement(new Integer(1));
        l_Vector.addElement(new Integer(2));
        l_Vector.addElement(new Integer(3));
    }

    private static void q(boolean var0) {
        if (l_Vector == null || l_Vector.size() == 0) {
            t();
        }

        if (var0) {
            if (l_Vector.size() <= 2) {
                t();
            } else {
                l_Vector.removeElementAt(0);
                l_Vector.removeElementAt(l_Vector.size() - 1);
            }
        } else {
            int var1 = d5.E; // bytecode reuses the boolean parameter slot as an int
            if ((var1 = d5.E > 0 ? E / var1 : 1) <= 0) {
                var1 = 1;
            }

            if (var1 > 99) {
                var1 = 99;
            }

            l_Vector.addElement(new Integer(var1));
        }
    }

    private static void V() {
        if (d5.t_boolean) {
            if (d5.Q > 0 && s_int >= d5.Q) {
                d5.t_boolean = false;
                vo.I("Auto Tài Xỉu: thua " + s_int + " ván liên tiếp, đã dừng.");
            } else {
                if (d5.w_int > 0 && c4.T() - T >= d5.w_int) {
                    d5.t_boolean = false;
                    vo.I("Auto Tài Xỉu: đạt mục tiêu lãi, đã dừng.");
                }
            }
        }
    }
}
