package vn.lapro;

final class er implements hm {
    private final _b J;

    er(v var1, _b var2) {
        this.J = var2;
    }

    public final void l() {
        _h.Q = this.J.p("delayWheel", 400);
        _h.mt_int = this.J.p("spinMode", 1);
        int var1;
        if ((var1 = this.J.p("spinAngle", 0)) < 0) {
            var1 = 0;
        }

        if (var1 > 179) {
            var1 = 179;
        }

        _h.d_int = var1;
        _h.m_int = (var1 = this.J.p("maxSpins", 0)) < 0 ? 0 : var1;
    }
}
