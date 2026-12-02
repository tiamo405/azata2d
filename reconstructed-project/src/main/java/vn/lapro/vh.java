package vn.lapro;

public final class vh implements q4 {
    private final hm O;

    public vh(hm var1) {
        this.O = var1;
    }

    public final void T(String var1) {
        try {
            t6 var3;
            if ((var3 = new t6(new dh("k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb").H(var1))).O("status") != 1) {
                GameMidlet.a_m6.kz_boolean = true;
                Thread.sleep(3000L);
                vo.I(var3.Q("message"));
                return;
            }

            vo.J.v_q5.M(var3.Q("captcha"));
            Thread.sleep(3000L);
            this.O.l();
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void J() {
        vo.I("Không thể lấy dữ liệu captcha");
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
