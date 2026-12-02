package vn.lapro;

import javax.microedition.lcdui.Graphics;

public class li {
    public String R;
    public hm s_hm;
    public byte I;
    public _9 j__9;
    public short v_short = -1;

    public li(String var1, hm var2) {
        this.R = var1;
        this.s_hm = var2;
    }

    public li(String var1, int var2) {
        this.R = var1;
        this.I = (byte)var2;
    }

    public li(String var1, int var2, _9 var3) {
        this.R = var1;
        this.I = (byte)var2;
        this.j__9 = var3;
    }

    public li(String var1, int var2, int var3) {
        this.R = var1;
        this.I = (byte)var2;
        this.v_short = (byte)var3;
    }

    public final void r() {
        if (this.s_hm != null) {
            this.s_hm.l();
        } else if (this.j__9 != null) {
            this.j__9.d(this.I);
        } else if (dj.k_boolean) {
            dj.n().K(this.I, this.v_short);
        } else {
            vo.GB.K(this.I, this.v_short);
        }
    }

    public void Z() {
    }

    public void O(Graphics var1, int var2, int var3) {
        vo.GA.R(var1, this.R, var2, var3, 2);
    }
}
