package vn.lapro;

import java.util.Hashtable;

public final class eg {
    private static String l_String = "avatarAV";
    public static int L;
    public static int n_int;
    public static Hashtable w_Hashtable = new Hashtable();
    public static Hashtable K = new Hashtable();
    public static boolean d_boolean = true;
    public static boolean c_boolean;
    private static boolean B;
    private static long b_long;

    public static void N(String var0, String var1) {
        if (d_boolean && var0.indexOf("co.giao") != -1) {
            try {
                boolean var3 = var0.indexOf("tieng.anh") != -1;
                boolean var9 = var0.indexOf("tieng.viet") != -1;
                if (var1.toLowerCase().indexOf(GameMidlet.a_m6.S.toLowerCase()) != -1) {
                    if (var3) {
                        L++;
                    } else if (var9) {
                        n_int++;
                    }
                }

                if (var3) {
                    if (var1.indexOf("-") != -1) {
                        B = false;
                        vo.p();
                        l_String = var0 = var1.substring(0, var1.indexOf("-")).trim();
                        if (w_Hashtable.containsKey(var0)) {
                            sr.S().d((String)w_Hashtable.get(var0));
                        } else {
                            B = true;
                        }
                    }
                } else if (var9 && var1.indexOf("...") != -1) {
                    B = false;
                    vo.p();
                    l_String = var1;
                    if (K.containsKey(var1)) {
                        sr.S().d((String)K.get(var1));
                    } else {
                        B = true;
                    }
                }

                if (var1.indexOf("Đáp án") != -1) {
                    String var6 = var1.substring(var1.lastIndexOf(32) + 1).trim();
                    Hashtable var11 = var3 ? w_Hashtable : K;
                    if (B) {
                        vo.I("Đã thêm (" + var6 + ") vào từ điển tiếng " + (var3 ? "Anh" : "Việt"));
                        x(l_String, var6, var3 ? "english" : "vietnam");
                        var11.put(l_String, var6);
                        return;
                    }

                    if (var11.containsKey(var1) && !((String)var11.get(var1)).equals(var6)) {
                        vo.I("Đã cập nhật (" + var6 + ") vào từ điển tiếng " + (var3 ? "Anh" : "Việt"));
                        var11.put(l_String, var6);
                        x(l_String, var6, var3 ? "english" : "vietnam");
                    }
                }
            } catch (Exception var8) {
            }
        }
    }

    private static void x(String var0, String var1, String var2) {
        t6 var3 = new t6();
        long var4 = System.currentTimeMillis();

        try {
            var3.t("time", var4);
            var3.g("question", var0);
            var3.g("answer", var1);
            var3.g("type", var2);
        } catch (kd var7) {
            var7.printStackTrace();
        }

        try {
            new Thread(new ka(new dh(tv.j("_saveAvData")).G(var3.toString()), AppConfig.upxu("saveAvData"), "saveAvData", new l7())).start();
        } catch (Exception var6) {
        }
    }

    public static void b() {
        B = false;
        if (!c_boolean) {
            vo.a("Đang lấy dữ liệu từ điển..");
            t6 var0 = new t6();
            long var1 = System.currentTimeMillis();

            try {
                Runtime var3 = Runtime.getRuntime();
                var0.t("time", var1);
                var0.t("memory", var3.totalMemory() / b_long);
                var0.g("providerAndClientType", _z.Q + ":" + _w.c_String);
                var0.g("platform", System.getProperty("microedition.platform") == null ? "null" : System.getProperty("microedition.platform"));
            } catch (kd var4) {
                var4.printStackTrace();
            }

            try {
                new Thread(new ka(new dh(tv.j("_getAvData")).G(var0.toString()), AppConfig.upxu("getAvData"), "getAvData", new vl(var1))).start();
                return;
            } catch (Exception var5) {
                vo.I("Có lỗi xảy ra!");
            }
        }
    }

    static {
        long var0 = 7464896547888194380L;
        long var10002 = 7464896547888195404L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
