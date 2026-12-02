package vn.lapro;

public final class mw extends mq {
    public static ta z_ta;
    public static byte g_byte = 0;
    public static short C = -1;

    public mw() {
    }

    public mw(int var1, byte var2) {
        super(0, 0, var1, var2);
        g_byte++;
    }

    public final void q() {
        this.f((_6._K + 3) * 24 + (tn.W((m9.h_short - _6.l_int - _6._K - 5) * 6) << 2), 48 + (tn.W(30) << 2));
    }

    public final void z() {
        if (C == -1) {
            super.T = false;
        } else {
            if (super.R && !super.T) {
                super.T = true;
            }
        }
    }

    public final void U() {
        super.u_ta = new ta();
        this.t();
    }

    public final void t() {
        if (super.T) {
            super.O = 2;
            super.u_ta = z_ta;
        } else {
            super.u_ta = new ta(288 + (tn.W(126) << 2), 24 + (tn.W(36) << 2));
        }
    }

    public final void P() {
        if (!super.T && tn.e() == 0) {
            super.f_int = 200;
        }

        if (super.T && tn.W(z_ta.e_int, z_ta.X, super.H, super.G) < 18) {
            super.T = false;
            super.R = false;
            super.f_int = 200;
            _6.w();
            _6.y(C, super.Y);
        }

        super.P();
    }
}
