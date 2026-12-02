package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class mo extends ms {
    private ta C;
    private byte s_byte = 0;

    public mo(int var1, byte var2) {
        super(var1, var2);
        super.g_int = 0;
        super.v_byte = 1;
        super.b_byte = 7;
        this.C = new ta(-10, 0, tn.W(8));
    }

    public final void S() {
        if (this.C.A == 6 || this.C.e_int == -10) {
            this.C.e_int = super.H + (super.M == 2 && super.r_byte == 0 ? 3 : -3);
            this.C.X = super.G + 2;
        }

        this.C.A++;
        if (this.C.A > 17 * (3 - super.M) || this.s_byte > 0) {
            this.C.A = 0;
        }

        ul var2 = t1.L(super.A);
        super.U = var2.K[super.w_byte][super.a_int];
        if (tn.W(100) == 2 && this.s_byte <= 0 && super.w_byte == 0) {
            this.s_byte = 8;
        }

        if (this.s_byte > 0) {
            super.U = (byte)(2 - this.s_byte / 3 + 2);
            this.s_byte--;
            super.L = this.s_byte;
            if (super.L >= 4) {
                super.L = (byte)(4 - this.s_byte % 4);
            }

            super.L = (byte)(super.L + 5);
            super.L = (byte)(-super.L);
        } else {
            super.L = 0;
        }

        super.S();
    }

    public final void V(Graphics var1) {
        super.V(var1);
        if (this.C.A < 16) {
            var1.setColor(lq.Q[m9.s_byte]);
            var1.drawRoundRect(
                (this.C.e_int - this.C.A / 2) * mb.P, (this.C.X - this.C.A / 4) * mb.P, this.C.A * mb.P, this.C.A / 2 * mb.P, this.C.A * mb.P, this.C.A * mb.P
            );
        }
    }

    public final void q() {
        super.u_ta = new ta();
        super.H = super.V = super.u_ta.e_int = _6._A.e_int + tn.W(_6.l_int - 1) * 24;
        super.G = super.h_int = super.u_ta.X = _6._A.X + 12 + tn.W(2) * 24;
        new StringBuffer("777777777777777777777: ").append(super.H).append("   ").append(super.G).toString();
    }

    public final void t() {
        super.u_ta = new ta(_6._A.e_int + 30 + tn.W(_6.l_int - 2) * 24, _6._A.X + 12 + tn.W(2) * 24);
    }

    public final void i(ta var1) {
        super.u_ta = new ta(var1.e_int - 10 + tn.W(20), var1.X - 10 + tn.W(20));
    }
}
