package vn.lapro;

import vn.lapro.dh;
import vn.lapro.q4;
import vn.lapro.t6;
import vn.lapro.to;

public class sy implements q4 {
    private dh w_dh;

    sy(dh dh2) {
        this.w_dh = dh2;
    }

    public final void T(String var1) {
        try {
            to.X(new t6(this.w_dh.H(var1)));
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void J() {
        to.h();
    }

    public sy() {
    }
}
