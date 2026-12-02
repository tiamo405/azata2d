package vn.lapro;

import java.util.Hashtable;

public final class c4 {
    private static Hashtable R = new Hashtable();
    private static String i_String = "";
    private static int D;
    private static boolean G;

    public static void R(int var0) {
        String var1 = "";

        try {
            if (_t.o() != null && _t.o().HD != null) {
                var1 = _t.o().HD.L();
            }
        } catch (Exception var2) {
        }

        if (var1 == null) {
            var1 = "";
        }

        i_String = var1;
        if (!R.containsKey(i_String)) {
            R.put(i_String, new Integer(0));
        }

        D = var0;
        G = true;
    }

    public static void T(int var0) {
        if (!G) {
            D = var0;
            G = true;
        } else {
            int var1;
            if ((var1 = var0 - D) != 0) {
                D = var0;
                Integer var2;
                int var3 = (var2 = (Integer)R.get(i_String)) != null ? var2.intValue() : 0;
                R.put(i_String, new Integer(var3 + var1));
            }
        }
    }

    public static int T() {
        Integer var0;
        return (var0 = (Integer)R.get(i_String)) != null ? var0.intValue() : 0;
    }

    public static String V(int var0) {
        if (var0 == 0) {
            return "0";
        } else {
            boolean var2 = var0 < 0;
            long var3 = (long)var0;
            if (var2) {
                var3 = -var3;
            }

            String var8 = "";

            while (var3 > 0L) {
                long var6 = var3 % 1000L;
                var3 /= 1000L;
                String var5 = String.valueOf(var6);
                if (var3 > 0L) {
                    while (var5.length() < 3) {
                        var5 = "0" + var5;
                    }

                    var8 = "." + var5 + var8;
                } else {
                    var8 = var5 + var8;
                }
            }

            return var2 ? "-" + var8 : "+" + var8;
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
