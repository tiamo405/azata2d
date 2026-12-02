package vn.lapro;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _0 extends _j {
    public static _0 x__0;
    private static int W;
    private static Image d_Image;

    public static _0 c__0() {
        return x__0 == null ? (x__0 = new _0()) : x__0;
    }

    public final void P() {
        _l.l_boolean = false;
        W = 0;
        if (_l.Z != 0) {
            d_Image = _j.p_Image;
        }

        super.P();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 50:
                I(0);
                return;
            case 51:
                I(1);
        }
    }

    public final void i() {
        if (W > 51) {
            if (_l.Z != 0) {
                if (_l.Z == 2) {
                    d9.P_d9().P();
                    d_Image = null;
                    _l.Z = 0;
                    vo.GU.w();
                }
            } else if (W == 52) {
                _t.o().H();
                _v.i__v().e();
                if (!_t.HI) {
                    _t.HI = true;
                    k9.t("avatarSV");
                    k9.J();
                    I(0);
                } else {
                    k9.J();
                    _t.o().L();
                    if (_r.E() != vo.GB) {
                        _t.o().P();
                    }

                    d_Image = null;
                }
            }

            vo.a("Đang chờ lấy dữ liệu hệ thống");
            to.m();
        } else if (_l.Z != 0 && W == 0) {
            d9.P_d9().P();
            d_Image = null;
            _l.Z = 0;
            vo.GU.w();
        }

        W++;
    }

    private static void I(int var0) {
        vo.e();
        _v.i__v().O[4] = var0;
        _v.i__v().E(0);
        _t.o().L();
        _t.o().P();
        d_Image = null;
    }

    public final void y(Graphics var1) {
        w1.f(0, 0, vo.N, vo.n_vo.getHeight(), 0, var1);
        if (W > 1 && d_Image != null) {
            var1.drawImage(d_Image, vo.N >> 1, vo.m_int >> 1, 3);
        }

        vo.M(var1);
    }

    static {
        clinit_();
    }

    private static void clinit_() {
        long var2 = 4968714058404782120L;
        long var10002 = 5759842150950166588L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        W = (int)var0;

        try {
            d_Image = Image.createImage(cx.s() + "/lg.png");
        } catch (IOException var12) {
            var12.printStackTrace();
        }
    }
}
