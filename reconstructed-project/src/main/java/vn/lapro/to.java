package vn.lapro;

public final class to {
    public static t6 i_t6;
    public static qk e_qk = new qk();

    private to() {
    }

    public static void m() {
        dh var0 = new dh("k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb");

        try {
            new Thread(new ka("get", AppConfig.upxu("getDefaultData"), "getDefaultData", new sy(var0))).start();
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    static void X(t6 var0) throws kd {
        i_t6 = var0;
        vo.B(var0.Q("headNoti"));
        boolean var1 = false;
        if (var0.Q("version").equals(GameMidlet.a_GameMidlet.getAppProperty("Mod-Version"))) {
            vo.s(var0.Q("mainNoti"), new tv(var0));
        } else {
            vo.I(var0.Q("updateNoti"));
        }

        if (var0.G("isEventSupport")) {
            wx.i_boolean = true;
            String[] var2 = qu.E(wx.Z = var0.Q("listNPC").toLowerCase(), ";");

            for (int var3 = 0; var3 < var2.length; var3++) {
                wx.h_Vector.addElement(var2[var3]);
            }

            var0.Q("isDraw");
            var0.Q("fishMatchingNoti");
            wx.L = qu.E(var0.Q("listMenu"), "|");
            wx.K = var0.O("roamingTime");
            wx.T = var0.Q("eventChat");
            wx.I = var0.G("isAutoLogin");
            String[] var7;
            hx.d_intArr = new int[(var7 = qu.E(var0.Q("listMap"), ",")).length];

            for (int var5 = 0; var5 < var7.length; var5++) {
                hx.d_intArr[var5] = Integer.parseInt(var7[var5]);
            }

            var2 = qu.E(var0.Q("listBlockUsers"), ",");

            for (int var8 = 0; var8 < var2.length; var8++) {
                s9.I.addElement(var2[var8]);
            }

            wx.x_String = var0.Q("rotateName");
            wx.d_int = var0.O("rotateCode");
            hx.I = var0.O("maxArea");
            r.I = var0.D("farmCodeData");
            _h.Q = var0.O("delayWheel");
            e_qk = var0.V("eventMatchingNoti");
        }
    }

    static void h() {
        vo.I("Không thể lấy dữ liệu!");
        GameMidlet.a_void("Không thể lấy dữ liệu, auto không thể dùng được!");
    }
}
