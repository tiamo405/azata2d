package vn.lapro;

import javax.microedition.lcdui.Image;

public final class vh implements q4 {
    private final hm O;
    private final Image img;

    public vh(hm var1, Image var2) {
        this.O = var1;
        this.img = var2;
    }

    /** u3.m() skipped drawing the captcha; show it so the player can type the answer. */
    private void manual() {
        GameMidlet.a_m6.kz_boolean = true;
        if (this.img != null) {
            vo.J.U(this.img);
        }
    }

    public final void T(String var1) {
        try {
            t6 var3 = new t6(new dh("k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb").H(var1));
            if (var3.O("status") == 2) {
                // local OCR service in collect mode: leave the captcha unanswered, the auto loop asks for a new one
                System.out.println("[OCR] collected");
                return;
            }
            if (var3.O("status") != 1) {
                this.manual();
                Thread.sleep(3000L);
                vo.I(var3.Q("message"));
                return;
            }

            System.out.println("[OCR] answer=" + var3.Q("captcha"));
            vo.J.v_q5.M(var3.Q("captcha"));
            Thread.sleep(3000L);
            this.O.l();
        } catch (Exception var2) {
            var2.printStackTrace();
            this.manual();  // undecodable reply: fall back to typing instead of leaving an empty dialog
        }
    }

    public final void J() {
        this.manual();
        vo.I("Không thể lấy dữ liệu captcha");
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
