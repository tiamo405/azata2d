package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class m0 extends m8 {
    public short R;
    short n_short;
    public int f_int;
    public int E;
    public int z_int;
    byte A;
    private byte e_byte;
    private byte Q;
    public byte C;
    byte K;

    public m0() {
        super.b_byte = 5;
    }

    public m0(byte var1, short var2, int var3) {
        this.z_int = var3;
        super.b_byte = 5;
        this.C = var1;
        this.R = var2;
        this.e_byte = 0;
        wn var4;
        if ((var4 = k9.J(this.R)).S < k9.E.length) {
            super.p_short = k9.E[var4.S].U;
        }

        this.Q = (byte)tn.W(10);
    }

    public final void S() {
        switch (this.K) {
            case 0:
            case 1:
                super.H = super.H + (short)(this.f_int - super.H >> 2);
                super.G = super.G + (short)(this.E - super.G >> 2);
                if (this.A >= -6) {
                    this.n_short = (short)(this.n_short + this.A);
                    this.A--;
                }

                if ((tn.h(super.H - this.f_int) < 4 || tn.h(super.G - this.E) < 4) && this.n_short <= 1) {
                    super.H = this.f_int;
                    super.G = this.E;
                    this.n_short = 0;
                    this.A = 0;
                    if (this.K == 1) {
                        m9.d(this);
                    }

                    this.K = 2;
                    return;
                }
            case 2:
            default:
                return;
            case 3:
                this.n_short = (short)(this.n_short + 3);
                if (this.n_short > 50) {
                    m9.d(this);
                    return;
                }
                break;
            case 4:
                if (this.n_short > 0) {
                    this.n_short = (short)(this.n_short - this.A);
                    this.A++;
                    return;
                }

                this.n_short = 0;
                this.K = 2;
        }
    }

    public final void V(Graphics var1) {
        var1.drawImage(m9.v_Image, super.H, super.G + 1, 33);
        if (this.C == 0) {
            k9.J(this.R).A(var1, super.H, super.G + this.Q / 10 - this.n_short, 33);
        } else {
            super.p_short = (short)(k9.I(this.R).s_short + 10);
            k9.J(var1, this.R, super.H, super.G + this.Q / 10 - this.n_short, 33);
        }

        this.Q++;
        if (tn.h(this.Q) >= 10) {
            this.e_byte = (byte)(-this.e_byte);
        }
    }
}
