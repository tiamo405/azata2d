package vn.lapro;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _8 extends _j {
    public static _8 W;
    public int m_int = 0;
    public static Image c_Image;

    public static _8 k() {
        return W == null ? (W = new _8()) : W;
    }

    public final void P() {
        vo.d_Vector.removeAllElements();
        vo.n_vo.f();
        _l.l_boolean = true;

        try {
            c_Image = Image.createImage(cx.s() + "/on/logo.on");
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        super.P();
    }

    public final void i() {
        if (this.m_int > 21) {
            m9.T = GameMidlet.a_m6.H;
            m9.m_int = GameMidlet.a_m6.G;
            _l.X().P();
        } else if (this.m_int == 0) {
            vo.GU.F();
        }

        this.m_int++;
    }

    public final void y(Graphics var1) {
        vo.GU.y(var1);
        if (this.m_int > 1) {
            var1.drawImage(c_Image, vo.f_int, vo.T / 2, 3);
        }

        vo.M(var1);
    }
}
