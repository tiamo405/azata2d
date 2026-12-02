package vn.lapro;

import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class tn {
    public static Random v_Random = new Random();
    private static short[] b_shortArr = new short[]{
        0,
        18,
        36,
        54,
        71,
        89,
        107,
        125,
        143,
        160,
        178,
        195,
        213,
        230,
        248,
        265,
        282,
        299,
        316,
        333,
        350,
        367,
        384,
        400,
        416,
        433,
        449,
        465,
        481,
        496,
        512,
        527,
        543,
        558,
        573,
        587,
        602,
        616,
        630,
        644,
        658,
        672,
        685,
        698,
        711,
        724,
        737,
        749,
        761,
        773,
        784,
        796,
        807,
        818,
        828,
        839,
        849,
        859,
        868,
        878,
        887,
        896,
        904,
        912,
        920,
        928,
        935,
        943,
        949,
        956,
        962,
        968,
        974,
        979,
        984,
        989,
        994,
        998,
        1002,
        1005,
        1008,
        1011,
        1014,
        1016,
        1018,
        1020,
        1022,
        1023,
        1023,
        1024,
        1024
    };
    private static short[] g_shortArr;
    private static int[] C;
    public static String S;

    public static void k() {
        g_shortArr = new short[91];
        C = new int[91];

        for (int var0 = 0; var0 <= 90; var0++) {
            g_shortArr[var0] = b_shortArr[90 - var0];
            if (g_shortArr[var0] == 0) {
                C[var0] = Integer.MAX_VALUE;
            } else {
                C[var0] = (b_shortArr[var0] << 10) / g_shortArr[var0];
            }
        }
    }

    public static int V(int var0) {
        if ((var0 = G(var0)) >= 0 && var0 < 90) {
            return b_shortArr[var0];
        } else if (var0 >= 90 && var0 < 180) {
            return b_shortArr[180 - var0];
        } else {
            return var0 >= 180 && var0 < 270 ? -b_shortArr[var0 - 180] : -b_shortArr[360 - var0];
        }
    }

    public static int L(int var0) {
        if ((var0 = G(var0)) >= 0 && var0 < 90) {
            return g_shortArr[var0];
        } else if (var0 >= 90 && var0 < 180) {
            return -g_shortArr[180 - var0];
        } else {
            return var0 >= 180 && var0 < 270 ? -g_shortArr[var0 - 180] : g_shortArr[360 - var0];
        }
    }

    public static int q(int var0, int var1) {
        int var6;
        if (var0 == 0) {
            var6 = var1 > 0 ? 90 : 270;
        } else {
            int var4 = Math.abs((var1 << 10) / var0);
            var6 = 0;

            while (true) {
                if (var6 > 90) {
                    var6 = 0;
                } else {
                    if (C[var6] < var4) {
                        var6++;
                        continue;
                    }

                    var6 = var6;
                }

                var4 = var6;
                if (var1 >= 0 && var0 < 0) {
                    var4 = 180 - var6;
                }

                if (var1 < 0 && var0 < 0) {
                    var4 += 180;
                }

                if (var1 >= 0 || var0 < 0) {
                    return var4;
                }

                var6 = 360 - var4;
                break;
            }
        }

        return var6;
    }

    public static int G(int var0) {
        if (var0 >= 360) {
            var0 -= 360;
        }

        if (var0 < 0) {
            var0 += 360;
        }

        return var0;
    }

    public static int e() {
        return v_Random.nextInt() % 2;
    }

    public static int W(int var0) {
        return v_Random.nextInt(var0);
    }

    public static int p(int var0, int var1) {
        return v_Random.nextInt(2) == 0 ? var0 : var1;
    }

    public static int h(int var0) {
        return var0 >= 0 ? var0 : -var0;
    }

    public static void A() {
        GameMidlet.c_String = R(w1.U);
        _z.Q = R(GameMidlet.b_String);
        d9.t_String = R(S);
    }

    public static int W(int var0, int var1, int var2, int var3) {
        if ((var0 = (var0 - var2) * (var0 - var2) + (var1 - var3) * (var1 - var3)) <= 0) {
            return 0;
        } else {
            var1 = (var0 + 1) / 2;

            do {
                var2 = var1;
                var1 = var1 / 2 + var0 / (var1 << 1);
            } while (Math.abs(var2 - var1) > 1);

            return var1;
        }
    }

    private static byte[] i(byte[] var0) {
        if (var0 != null) {
            for (int var1 = 0; var1 < var0.length; var1++) {
                var0[var1] = (byte)(~var0[var1]);
            }
        }

        return var0;
    }

    public static void v(String var0, byte[] var1) {
        try {
            var1 = i(var1);
            RecordStore var3;
            if ((var3 = RecordStore.openRecordStore("LAPRO" + var0, true)).getNumRecords() > 0) {
                var3.setRecord(1, var1, 0, var1.length);
            } else {
                var3.addRecord(var1, 0, var1.length);
            }

            var3.closeRecordStore();
        } catch (Exception var2) {
            var2.getMessage();
        }
    }

    public static byte[] X(String var0) {
        byte[] var3;
        try {
            RecordStore var1;
            var3 = (var1 = RecordStore.openRecordStore("LAPRO" + var0, false)).getRecord(1);
            var1.closeRecordStore();
        } catch (Exception var2) {
            return null;
        }

        return i(var3);
    }

    public static void b(String var0, String var1) {
        try {
            v(var0, var1.getBytes("UTF-8"));
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public static String R(String var0) {
        byte[] var2;
        if ((var2 = X(var0)) == null) {
            return null;
        } else {
            try {
                return new String(var2, "UTF-8");
            } catch (Exception var1) {
                return new String(var2);
            }
        }
    }

    public static Image M(int var0, int var1, int var2, int var3, Image var4) {
        int[] var5 = new int[var2 * var3];
        var4.getRGB(var5, 0, var2, var0, var1, var2, var3);
        return Image.createRGBImage(var5, var2, var3, true);
    }

    public static Image N(byte[] var0) {
        return Image.createImage(var0, 0, var0.length);
    }

    public static void h() {
        _t.w_int = 1;

        for (int var0 = 0; var0 < _6.w()._Y.size(); var0++) {
            li var1 = (li)_6.w()._Y.elementAt(var0);
            _t.w_int = _t.w_int + var1.R.hashCode();
        }

        _t.o().O();
    }

    public static InputStream J(String var0) {
        return "".getClass().getResourceAsStream(var0);
    }

    public static Image D(Image var0, int var1) {
        int var2 = var0.getWidth();
        int var3 = var0.getHeight();
        int[] var4 = new int[var2 * var3];
        var0.getRGB(var4, 0, var2, 0, 0, var2, var3);

        for (int var5 = 0; var5 < var4.length; var5++) {
            if (var4[var5] == var1) {
                var4[var5] = 16777215;
            }
        }

        return Image.createRGBImage(var4, var2, var3, true);
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
