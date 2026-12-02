package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class m3 extends mf {
    private String Q;
    private byte f_byte;
    private static long a_long;

    public m3(String var1, int var2, int var3) {
        super.b_byte = (byte)((int)a_long);
        super.H = var2;
        super.G = var3;
        this.Q = var1;
        this.f_byte = (byte)tn.W(8);
    }

    public final void S() {
        this.f_byte++;
        if (this.f_byte >= 8) {
            this.f_byte = 0;
        }
    }

    public final void V(Graphics var1) {
        if (_v.i__v().O[1] != 1
            && vo.Gx == null
            && super.H * mb.P >= qq.W().u_int
            && super.H * mb.P <= qq.W().u_int + vo.N
            && super.G * mb.P >= qq.W().g_int
            && super.G * mb.P <= qq.W().g_int + vo.m_int + 10
            && vo.GB != _k.D()) {
            var1.drawImage(m9.v_Image, super.H * mb.P, super.G * mb.P, 3);
            if (_w.S().wt_t != null) {
                int var2 = super.H * mb.P;
                int var3 = (super.G - 10 + this.f_byte / 2) * mb.P;
                _w.S().wt_t.H(0, var2, var3, 0, 33, var1);
            }

            vo.p_mr.R(var1, this.Q, super.H * mb.P, (super.G - 32 + this.f_byte / 2) * mb.P, 2);
        }
    }

    static {
        long var0 = 6032731861976387910L;
        long var10002 = -8868708943031398066L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
