package vn.lapro;

import javax.microedition.lcdui.Image;

public class u3 implements hm {
    private _o P;
    private static long b_long;
    // captcha-ocr-service endpoint, set by decaptcha.url in /config.properties (src/main/resources)
    static final String DECAPTCHA_URL = AppConfig.url("decaptcha.url", "http://127.0.0.1:8800/api/v1/decaptcha");

    u3(_o var1) {
        this.P = var1;
    }

    public final void l() {
        _o.C(this.P);
        _o var1 = this.P;
        _o.O(this.P, -1);
        _o.q(var1, -1);
        vo.p();
    }

    public u3() {
    }

    public static boolean m(Image var0, hm var1) {
        if (GameMidlet.a_int == 3 && !GameMidlet.a_m6.kz_boolean) {
            cf var3;
            cf var13;
            int var4 = (var3 = var13 = new cf(var0)).f_Image.getWidth();
            int var5 = var3.f_Image.getHeight();
            int[] var6 = new int[var4 * var5];
            var3.f_Image.getRGB(var6, 0, var4, 0, 0, var4, var5);
            int[][] var7 = new int[var5][var4];

            for (int var8 = 0; var8 < var5; var8++) {
                for (int var9 = 0; var9 < var4; var9++) {
                    int var10;
                    var10 = (var10 = var6[var8 * var4 + var9]) != -1 && var10 != 0 ? 0 : 1;
                    var7[var8][var9] = var10;
                }
            }

            StringBuffer var17 = new StringBuffer(var5 * var4);

            for (int var18 = 0; var18 < var5; var18++) {
                for (int var20 = 0; var20 < var4; var20++) {
                    var17.append(var7[var18][var20]);
                }
            }

            var3.l_String = var17.toString();
            String var14 = var13.l_String;
            t6 var15 = new t6();

            try {
                Runtime var16 = Runtime.getRuntime();
                var15.g("captchaText", var14);
                var15.g("userName", _t.o().HD.L().trim());
                var15.t("memory", var16.totalMemory() / b_long);
                var15.g("providerAndClientType", _z.Q + ":" + _w.c_String + ":" + d9.t_String);
                var15.g("platform", System.getProperty("microedition.platform") == null ? "null" : System.getProperty("microedition.platform"));
            } catch (kd var12) {
                var12.printStackTrace();
            }

            try {
                // local captcha-ocr-service, same encrypted protocol as upxu.net deCaptcha
                new Thread(new ka(new dh("k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb").G(var15.toString()), DECAPTCHA_URL, "deCaptcha", new vh(var1, var0))).start();
                return true;
            } catch (Exception var11) {
                var11.printStackTrace();
                return false;
            }
        } else {
            return false;
        }
    }

    private static kd a(kd var0) {
        return var0;
    }

    static {
        long var0 = 2326726933580378027L;
        long var10002 = 2326726933580377003L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
