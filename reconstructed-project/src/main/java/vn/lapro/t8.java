package vn.lapro;

public class t8 implements hm {
    private wn w_wn;

    t8(wn var1) {
        this.w_wn = var1;
    }

    public final void l() {
        new StringBuffer().append("cmd -24: ").append(this.w_wn.n_short).append(", ").append(1).toString();
        sj.V().i(this.w_wn.n_short, 1);
    }

    private t8() {
    }

    public static boolean F(String var0) {
        return var0 == null ? false : var0.startsWith("Kết Quả") || var0.startsWith("Kết quả");
    }

    public static boolean x(String var0) {
        if (var0 == null) {
            return false;
        } else if (var0.startsWith("Trạng thái ván chơi")) {
            return true;
        } else {
            return var0.indexOf("Trạng thái ván chơi") >= 0 ? true : var0.startsWith("Phiên #") && var0.indexOf("Trạng thái") >= 0;
        }
    }

    public static int T(String var0, int var1) {
        var1 = var1;
        int var2 = var0.length();

        while (var1 < var2 && var0.charAt(var1) == ' ') {
            var1++;
        }

        int var3 = 0;

        int var4;
        for (var4 = 0; var1 < var2 && Character.isDigit(var0.charAt(var1)) && var4 < 3; var4++) {
            var3 = var3 * 10 + (var0.charAt(var1) - '0');
            var1++;
        }

        return var4 == 0 ? -1 : var3;
    }

    public static int[] t(String var0) {
        if (var0 == null) {
            return null;
        } else {
            int[] var1 = new int[40];
            int var2 = 0;
            int var3 = 0;
            int var4 = var0.length();

            while (var3 < var4 && var2 + 2 <= var1.length) {
                int var5;
                if ((var5 = var0.indexOf(10, var3)) < 0) {
                    var5 = var4;
                }

                String var6 = var0.substring(var3, var5);
                var3 = var5 + 1;
                if (var6.indexOf("Ván") >= 0) {
                    byte var12;
                    if (var6.indexOf("Tài") >= 0) {
                        var12 = 1;
                    } else {
                        if (var6.indexOf("Xỉu") < 0) {
                            continue;
                        }

                        var12 = 2;
                    }

                    int var7 = -1;
                    int var8;
                    if ((var8 = var6.indexOf(" điểm")) > 0) {
                        int var9 = var8;

                        while (var9 > 0 && Character.isDigit(var6.charAt(var9 - 1))) {
                            var9--;
                        }

                        if (var9 < var8) {
                            var7 = Integer.parseInt(var6.substring(var9, var8));
                        }
                    }

                    var1[var2++] = var12;
                    var1[var2++] = var7;
                }
            }

            if (var2 == 0) {
                return null;
            } else {
                int[] var13 = new int[var2];
                System.arraycopy(var1, 0, var13, 0, var2);
                return var13;
            }
        }
    }

    public static String f(int var0) {
        if (var0 == 1) {
            return "Tài";
        } else {
            return var0 == 2 ? "Xỉu" : "?";
        }
    }

    public static int[] H(int var0, int var1, int var2, int var3, float var4) {
        if (var1 != 0 && var1 == var0) {
            var3 = 0;
        } else {
            var3++;
            double var5;
            var2 = (var5 = Math.ceil((double)var2 * (double)var4)) > 3.0E7 ? 30000000 : (int)var5;
        }

        return new int[]{var0, var2, var3};
    }

    public static int[] Y(int[] var0, int var1) {
        int[] var3 = new int[6];
        if (var0 != null && var1 > 0) {
            int[] var4 = new int[var1];
            int var5 = 0;
            int var6 = 0;

            for (int var7 = 0; var7 < var1; var7++) {
                int var8;
                if ((var8 = var0[var7]) != 1 && var8 != 2) {
                    var5 = 0;
                    var6 = 0;
                } else {
                    if (var6 > 0 && var0[var7] != var0[var7 - 1]) {
                        var4[var5++] = var6;
                        var6 = 0;
                    }

                    var6++;
                }
            }

            if (var6 == 0) {
                return var3;
            } else {
                int var11 = var0[var1 - 1];
                var3[3] = var6;
                var3[4] = var11;
                int var12 = var5 > 0 ? var4[var5 - 1] : 0;
                int var9 = var5 >= 2 ? var4[var5 - 2] : 0;
                var1 = var5 >= 3 ? var4[var5 - 3] : 0;
                if (var12 > 0 && var12 <= 3 && (var9 == var12 || var12 >= 2 && var9 > var12) && var6 <= var12) {
                    var3[0] = 2;
                    var3[1] = var12;
                    var3[2] = var12;
                    var3[5] = var6 >= var12 ? var11 : K(var11);
                    return var3;
                } else if (var1 > 0 && var1 >= var12 && var9 == var12 && var12 <= 3 && var9 <= 3 && var6 <= var9) {
                    var3[0] = 3;
                    var3[1] = var12;
                    var3[2] = var9;
                    var3[5] = var6 >= var9 ? var11 : K(var11);
                    return var3;
                } else {
                    if (var6 >= 3) {
                        var3[0] = 1;
                        var3[5] = var11;
                    }

                    return var3;
                }
            }
        } else {
            return var3;
        }
    }

    public static int K(int var0) {
        if (var0 == 1) {
            return 2;
        } else {
            return var0 == 2 ? 1 : 0;
        }
    }

    public static int[] o(String var0) {
        if (var0 == null) {
            return null;
        } else {
            int var1;
            if ((var1 = var0.indexOf("Bạn đã đặt")) < 0) {
                return null;
            } else {
                String var12;
                var1 = (var12 = var0.substring(var1)).indexOf("Tài:");
                int var2 = var12.indexOf("Xỉu:");
                byte var3 = 0;
                int var4 = 0;
                if (var1 < 0 || var2 >= 0 && var1 >= var2) {
                    if (var2 >= 0) {
                        var3 = 2;
                        var4 = var2 + 4;
                    }
                } else {
                    var3 = 1;
                    var4 = var1 + 4;
                }

                if (var3 == 0) {
                    return null;
                } else {
                    var1 = var4;

                    for (var2 = var12.length(); var1 < var2 && (var12.charAt(var1) < '0' || var12.charAt(var1) > '9'); var1++) {
                        if (var12.charAt(var1) == '\n') {
                            return null;
                        }
                    }

                    long var9 = 0L;

                    for (var4 = 0; var1 < var2; var1++) {
                        char var5;
                        if ((var5 = var12.charAt(var1)) >= '0' && var5 <= '9') {
                            if (var4 < 13) {
                                var9 = var9 * 10L + (long)(var5 - '0');
                                var4++;
                            }
                        } else if (var5 != '.' && var5 != ',' && var5 != ' ') {
                            break;
                        }
                    }

                    if (var4 == 0) {
                        return null;
                    } else {
                        int[] var17;
                        (var17 = new int[2])[0] = var3;
                        var17[1] = var9 > 2147483647L ? Integer.MAX_VALUE : (int)var9;
                        return var17;
                    }
                }
            }
        }
    }

    public static long[] P(String var0) {
        if (var0 == null) {
            return null;
        } else {
            int var1;
            if ((var1 = var0.lastIndexOf(58)) < 0) {
                return null;
            } else if ((var1 = (var0 = var0.substring(var1 + 1)).indexOf(47)) < 0) {
                return null;
            } else {
                try {
                    long[] var2;
                    (var2 = new long[2])[0] = Long.parseLong(G(var0.substring(0, var1)));
                    var2[1] = Long.parseLong(G(var0.substring(var1 + 1)));
                    return var2;
                } catch (NumberFormatException var3) {
                    return null;
                } catch (NullPointerException var4) {
                    return null;
                }
            }
        }
    }

    public static String G(String var0) {
        StringBuffer var1 = new StringBuffer();

        for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3;
            if ((var3 = var0.charAt(var2)) >= '0' && var3 <= '9') {
                var1.append(var3);
            }
        }

        return var1.toString();
    }

    private static RuntimeException a(RuntimeException var0) {
        return var0;
    }
}
