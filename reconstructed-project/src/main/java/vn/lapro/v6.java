package vn.lapro;

final class v6 implements hm {
    private final _b O;

    v6(v var1, _b var2) {
        this.O = var2;
    }

    public final void l() {
        _h.mt_int = this.O.p("spinMode", 1);
        wg var1;
        if ((var1 = this.O.C("spinAngle")) != null) {
            var1.s(_h.mt_int == 0);
        }
    }
}
