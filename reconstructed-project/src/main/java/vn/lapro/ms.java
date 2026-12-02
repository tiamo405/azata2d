package vn.lapro;

public class ms extends mq {
    public int g_int = 0;
    public byte v_byte;

    public ms(int var1, byte var2) {
        super(0, 0, var1, var2);
    }

    public void S() {
        super.S();
    }

    public final void h() {
        super.h();
        if (!super.T && super.Y == this.g_int && super.q_int > 150) {
            super.q_int = 150;
        }
    }

    public void q() {
    }

    public final void U() {
        if (!super.T && this.g_int == super.Y) {
            this.t();
        } else {
            ta var2 = new ta();
            if (super.T && _6._E[this.v_byte].size() > 0) {
                mg var6;
                if ((var6 = (mg)_6._E[this.v_byte].elementAt(tn.W(_6._E[this.v_byte].size()))) == null) {
                    this.t();
                    return;
                }

                var2.e_int = var6.H;
                var2.X = var6.G;
                super.O = 2;
                super.u_ta = var2;
            } else {
                int var3 = m9.K.size();

                for (int var4 = 0; var4 < var3; var4++) {
                    m8 var5;
                    if ((var5 = (m8)m9.K.elementAt(var4)) instanceof ms && var5.Y == this.g_int) {
                        var2 = new ta(var5.H, var5.G);
                        break;
                    }
                }

                if (this.v_byte != 1 && !m9.R(super.H, super.G)) {
                    this.t();
                    return;
                }

                this.i(var2);
            }
        }
    }

    public void i(ta var1) {
    }

    public final void P() {
        int var1 = _6._E[this.v_byte].size();
        if (super.R && super.T && var1 > 0) {
            for (int var2 = 0; var2 < var1; var2++) {
                mg var3;
                if (tn.h((var3 = (mg)_6._E[this.v_byte].elementAt(var2)).H - super.H) <= 2 && tn.h(var3.G - super.G) <= 2) {
                    _6._E[this.v_byte].removeElement(var3);
                    m9.F.removeElement(var3);
                    super.R = false;
                    super.T = false;
                    super.O = 1;
                    _6.w();
                    _6.y(var3.C, super.Y);
                    break;
                }
            }
        }

        super.P();
        super.f_int = 100 - (this.g_int != super.Y ? this.v_byte * tn.W(70) : 0);
    }

    public final void z() {
        if (_6._E[this.v_byte].size() == 0) {
            super.T = false;
        } else {
            if (super.R && !super.T) {
                super.T = true;
            }
        }
    }
}
