package vn.lapro;

public final class mt extends mq {
    public static ta X;
    public static ta x_ta;
    public static byte z_byte = 0;
    public static short c_short = -1;

    public mt() {
    }

    public mt(int var1, byte var2) {
        super(0, 0, var1, var2);
        z_byte++;
    }

    public final void q() {
        this.f(_6._J.e_int + 48 + (tn.W((_6._K - 2) * 6) << 2), _6._J.X + 24 + (tn.W(12) << 2));
    }

    public final void U() {
        super.u_ta = new ta();
        if (!super.T) {
            super.u_ta = new ta(_6._J.e_int + 12 + (tn.W(_6._K * 6) << 2), _6._J.X + 12 + (tn.W(18) << 2));
        } else {
            super.u_ta = X;
        }
    }

    public final void z() {
        if (super.R && !super.T && c_short != -1) {
            super.T = true;
        }
    }

    public final void P() {
        super.P();
        if (super.T && tn.h(X.e_int - super.H) < 20 && tn.h(X.X - super.G) < 15) {
            super.T = false;
            super.R = false;
            _6.w();
            _6.y(c_short, super.Y);
        }

        super.f_int = 100 + 50 * (super.A - 50);
    }
}
