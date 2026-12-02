package vn.lapro;

public final class mk extends ms {
    public static int X = 0;
    public static ta s_ta;

    public mk(int var1, byte var2) {
        super(var1, var2);
        super.g_int = 0;
        super.v_byte = 0;
        X++;
    }

    public final void q() {
        super.u_ta = new ta();
        if (super.g_int == super.Y) {
            super.H = super.V = super.u_ta.e_int = (_6._K + 3) * 24 + l();
            super.G = super.h_int = super.u_ta.X = 72 + (tn.W(24) << 2);
        } else {
            this.U();
            if (!m9.R(super.H, super.G)) {
                super.u_ta = new ta((_6._K + 3) * 24 + l(), 72 + (tn.W(24) << 2));
            }

            super.H = super.V = super.u_ta.e_int;
            super.G = super.h_int = super.u_ta.X;
        }
    }

    private static int l() {
        return tn.W((m9.h_short - _6.l_int - _6._K - 5) * 6) << 2;
    }

    public final void i(ta var1) {
        super.u_ta = new ta(var1.e_int - 48 + l(), var1.X - 48 + (tn.W(24) << 2));
    }

    public final void t() {
        super.t();
    }
}
