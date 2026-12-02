package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class my extends m8 {
    public short I;
    public short L;
    public short e_short;
    public int v_int;
    public byte n_byte;
    private byte T;
    private static long c_long;

    public my() {
        this.L = this.e_short = 0;
        super.b_byte = (byte)((int)c_long);
        this.T = 0;
    }

    public final void S() {
        ea var1;
        if ((var1 = k9.t(this.I)) != null) {
            this.T++;
            if (this.T < var1.N.length) {
                return;
            }
        }

        this.M();
    }

    public final void V(Graphics var1) {
        ea var2;
        if ((vo.O <= 0 || vo.GB != _k.D()) && (var2 = k9.t(this.I)) != null) {
            if (this.n_byte == 0) {
                m6 var3;
                if ((var3 = m9.E(this.v_int)) == null) {
                    this.M();
                    return;
                }

                super.H = var3.H + this.L;
                super.G = var3.G + this.e_short;
            }

            var2.G(var1, super.H, super.G, this.T);
        }
    }

    private void M() {
        switch (this.n_byte) {
            case 0:
                m9.K.removeElement(this);
                return;
            case 1:
                m9.i_Vector.removeElement(this);
                return;
            case 2:
                m9.c_Vector.removeElement(this);
                return;
            case 3:
                m9.a_Vector.removeElement(this);
        }
    }

    static {
        long var0 = 6690936999371497997L;
        long var10002 = 6860323053462512139L ^ var0;
        byte var10001 = -1;
        c_long = var10002;
    }
}
