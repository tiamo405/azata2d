package vn.lapro;

public final class e1 {
    private static String[] n_StringArr = new String[]{"sfrxj", "12345"};
    private static String[] K = new String[]{"waeowwdWAEOWWD", "86667798666779"};
    private static String[] L = new String[]{
        "", "b", "c", "ch", "d", "đ", "g", "gh", "gi", "h", "k", "kh", "l", "m", "n", "ng", "ngh", "nh", "p", "ph", "qu", "r", "s", "t", "th", "tr", "v", "x"
    };
    private static String[] T = new String[]{"", "c", "ch", "m", "n", "ng", "nh", "p", "t"};
    public static int X;

    public static String i(String var0) {
        if (X != 1 && X != 2) {
            return var0;
        } else {
            var0.length();
            if (var0.length() < 2) {
                return var0;
            } else {
                String var24;
                label156: {
                    String var2 = var0;
                    int var3 = X - 1;
                    int var4 = var0.length();
                    char var5 = var0.charAt(var4 - 1);
                    if (var4 >= 3) {
                        char var6 = var0.charAt(var4 - 3);
                        char var7 = var0.charAt(var4 - 2);
                        char var8 = K[var3].charAt("aaeooudAAEOOUD".indexOf(117));
                        if ((var6 == 'u' || var6 == 'U')
                            && (var5 == var8 || var3 == 0 && var5 == 'W')
                            && (var7 == 'o' || var7 == 'O' || var7 == 417 || var7 == 416)) {
                            var2 = var0.substring(0, var4 - 3);
                            var3 = var6 == 'u' ? 432 : 431;
                            var4 = var7 != 'o' && var7 != 417 ? 416 : 417;
                            var24 = var2 + var3 + var4;
                            break label156;
                        }
                    }

                    int var17;
                    boolean var10000;
                    for (var17 = var4 - 2; var17 >= 0; var17--) {
                        label110: {
                            char var19;
                            if (M(var19 = var2.charAt(var17))) {
                                if ("aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var19) >= 0
                                    || "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ"
                                            .indexOf(var19)
                                        >= 0
                                    || "ăâêôơưđĂÂÊÔƠƯĐ".indexOf(var19) >= 0
                                    || "aaeooudAAEOOUD".indexOf(var19) >= 0) {
                                    var10000 = false;
                                    break label110;
                                }

                                if (n_StringArr[var3].indexOf(var19) < 0 && K[var3].indexOf(var19) < 0) {
                                    var10000 = true;
                                    break label110;
                                }
                            }

                            var10000 = false;
                        }

                        if (!var10000) {
                            break;
                        }
                    }

                    if (var17 >= 0) {
                        char var20 = var2.charAt(var17);

                        for (int var22 = 0; var22 < "aaeooudAAEOOUD".length(); var22++) {
                            if ("aaeooudAAEOOUD".charAt(var22) == var20 && var5 == K[var3].charAt(var22)) {
                                if (y(var2, var17)) {
                                    var24 = var2.substring(0, var17) + "ăâêôơưđĂÂÊÔƠƯĐ".charAt(var22) + var2.substring(var17 + 1, var4 - 1);
                                    break label156;
                                }
                                break;
                            }
                        }
                    }

                    var24 = null;
                }

                String var10 = var24;
                if (var24 != null) {
                    return var10;
                } else {
                    int var13 = X - 1;
                    int var15 = var0.length();
                    char var16 = var0.charAt(var15 - 1);
                    int var18;
                    int var21;
                    int var23;
                    if ((
                            var10 = (var18 = n_StringArr[var13].indexOf(Character.toLowerCase(var16))) < 0
                                ? null
                                : (
                                    (var21 = o(var0)) < 0
                                        ? null
                                        : (
                                            (var23 = "aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var0.charAt(var21))) < 0
                                                ? null
                                                : (
                                                    !y(var0, var21)
                                                        ? null
                                                        : var0.substring(0, var21)
                                                            + "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ"
                                                                .charAt(var23 * 5 + var18)
                                                            + var0.substring(var21 + 1, var15 - 1)
                                                )
                                        )
                                )
                        )
                        != null) {
                        return var10;
                    } else {
                        return !x(var0.charAt(var0.length() - 1)) ? x(var0) : var0;
                    }
                }
            }
        }
    }

    private static String x(String var0) {
        int var1 = var0.length();

        while (var1 > 0 && !x(var0.charAt(var1 - 1))) {
            var1--;
        }

        int var2 = var1;

        while (var2 > 0 && x(var0.charAt(var2 - 1))) {
            var2--;
        }

        String var3;
        if ((var3 = var0.substring(var2, var1)).length() != 0) {
            String var4 = var3;
            int var5 = 0;

            boolean var10000;
            while (true) {
                if (var5 >= var4.length()) {
                    var10000 = false;
                    break;
                }

                if ("áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ"
                        .indexOf(var4.charAt(var5))
                    >= 0) {
                    var10000 = true;
                    break;
                }

                var5++;
            }

            if (var10000) {
                var4 = var3;
                if (var3.length() == 0) {
                    var10000 = true;
                } else {
                    var5 = var3.length();

                    while (var5 > 0 && !V(var4.charAt(var5 - 1))) {
                        var5--;
                    }

                    if (var5 == 0) {
                        var10000 = false;
                    } else {
                        int var6 = var5;

                        while (var6 > 0 && V(var4.charAt(var6 - 1))) {
                            var6--;
                        }

                        int var7 = var6;

                        while (
                            var7 > 0
                                && x(var4.charAt(var7 - 1))
                                && !V(var4.charAt(var7 - 1))
                                && "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ"
                                        .indexOf(var4.charAt(var7 - 1))
                                    < 0
                        ) {
                            var7--;
                        }

                        String var8;
                        if ((var8 = var4.substring(var7, var6).toLowerCase()).equals("q")
                            && var6 < var5
                            && (var4.charAt(var6) == 'u' || var4.charAt(var6) == 'U')) {
                            var8 = "qu";
                        }

                        var10000 = !z(var8) ? false : s(var4.substring(var5).toLowerCase());
                    }
                }

                if (!var10000) {
                    wd.z();
                    if (wd.J != null && var3 != null && var3.length() != 0) {
                        String var12 = var3.toLowerCase();
                        int var13 = 0;
                        int var14 = wd.J.length - 1;

                        while (true) {
                            if (var13 > var14) {
                                var10000 = false;
                                break;
                            }

                            int var15 = var13 + var14 >>> 1;
                            int var10;
                            if ((var10 = wd.J[var15].compareTo(var12)) < 0) {
                                var13 = var15 + 1;
                            } else {
                                if (var10 <= 0) {
                                    var10000 = true;
                                    break;
                                }

                                var14 = var15 - 1;
                            }
                        }
                    } else {
                        var10000 = false;
                    }

                    if (!var10000) {
                        return var0.substring(0, var2) + M(var3) + var0.substring(var1);
                    }
                }
            }
        }

        return var0;
    }

    private static String M(String var0) {
        StringBuffer var1 = new StringBuffer(var0.length());

        for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            int var4 = "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ".indexOf(var3);
            var1.append(var4 >= 0 ? "aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".charAt(var4 / 5) : var3);
        }

        return var1.toString();
    }

    private static boolean z(String var0) {
        for (int var1 = 0; var1 < L.length; var1++) {
            if (L[var1].equals(var0)) {
                return true;
            }
        }

        return false;
    }

    private static boolean s(String var0) {
        for (int var1 = 0; var1 < T.length; var1++) {
            if (T[var1].equals(var0)) {
                return true;
            }
        }

        return false;
    }

    private static int o(String var0) {
        int var1;
        int var2 = var1 = var0.length() - 1;

        while (var2 > 0 && x(var0.charAt(var2 - 1))) {
            var2--;
        }

        int var4 = var1;
        int var5 = var1;
        int var8 = var1;
        int var7 = var2;
        String var3 = var0;
        int var9 = 0;

        for (int var10 = 0; var10 < L.length; var10++) {
            String var11;
            if ((var11 = L[var10]).length() > var9 && var11.length() <= var8 - var7 && var3.substring(var7, var7 + var11.length()).toLowerCase().equals(var11)) {
                var9 = var11.length();
            }
        }

        for (int var6 = var9; var6 >= 0; var6--) {
            var9 = var6;
            var8 = var1;
            var7 = var2;
            var3 = var0;
            boolean var10000;
            if (var6 == 0) {
                var10000 = true;
            } else {
                int var26 = 0;

                while (true) {
                    if (var26 >= L.length) {
                        var10000 = false;
                        break;
                    }

                    String var27;
                    if ((var27 = L[var26]).length() == var9 && var9 <= var8 - var7 && var3.substring(var7, var7 + var9).toLowerCase().equals(var27)) {
                        var10000 = true;
                        break;
                    }

                    var26++;
                }
            }

            if (var10000) {
                int var15 = var2 + var6;
                var4 = var1;

                while (var4 > var15 && !V(var0.charAt(var4 - 1))) {
                    var4--;
                }

                var5 = var4;

                while (var5 > var15 && V(var0.charAt(var5 - 1))) {
                    var5--;
                }

                if (var5 < var4) {
                    break;
                }
            }
        }

        if (var5 >= var4) {
            return -1;
        } else {
            for (int var18 = var5; var18 < var4; var18++) {
                char var16 = var0.charAt(var18);
                if ((var7 = "ăâêôơưđĂÂÊÔƠƯĐ".indexOf(var16)) >= 0
                    ? var7 == 2 || var7 == 4 || var7 == 9 || var7 == 11
                    : (
                        (
                                    var8 = "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ"
                                        .indexOf(var16)
                                )
                                >= 0
                            ? (var9 = var8 / 5 % 12) == 8 || var9 == 10
                            : false
                    )) {
                    if ("aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var0.charAt(var18)) >= 0) {
                        return var18;
                    }
                    break;
                }
            }

            int var19 = var4 - 1;
            char var17;
            if (var4 - var5 >= 2
                && (
                    (var17 = var0.charAt(var19)) == 'o'
                        || var17 == 'u'
                        || var17 == 'i'
                        || var17 == 'y'
                        || var17 == 'O'
                        || var17 == 'U'
                        || var17 == 'I'
                        || var17 == 'Y'
                )) {
                var1 = var19 - 1;
                if ("aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var0.charAt(var1)) >= 0) {
                    return var1;
                }
            }

            return "aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var0.charAt(var19)) >= 0 ? var19 : -1;
        }
    }

    private static boolean y(String var0, int var1) {
        int var2 = var0.length();
        int var3 = var1;

        while (var3 > 0 && V(var0.charAt(var3 - 1))) {
            var3--;
        }

        int var4 = var1 + 1;

        while (var4 < var2 - 1 && V(var0.charAt(var4))) {
            var4++;
        }

        int var5 = var3;

        while (var5 > 0 && x(var0.charAt(var5 - 1)) && !V(var0.charAt(var5 - 1))) {
            var5--;
        }

        String var6;
        if ((var6 = var0.substring(var5, var3).toLowerCase()).equals("q") && var3 <= var1 && (var0.charAt(var3) == 'u' || var0.charAt(var3) == 'U')) {
            var6 = "qu";
        }

        return !z(var6) ? false : s(var0.substring(var4, var2 - 1).toLowerCase());
    }

    private static boolean V(char var0) {
        return "aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(var0) >= 0
            || "ăâêôơưđĂÂÊÔƠƯĐ".indexOf(var0) >= 0
            || "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ".indexOf(var0) >= 0;
    }

    private static boolean x(char var0) {
        return M(var0) || var0 >= 128;
    }

    private static boolean M(char var0) {
        return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z';
    }
}
