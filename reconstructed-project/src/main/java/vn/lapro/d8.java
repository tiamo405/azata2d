package vn.lapro;

final class d8 implements Runnable {
    private final _h m__h;

    d8(_h var1) {
        this.m__h = var1;
    }

    public final void run() {
        if (!_h.mh_boolean) {
            _h.mB.l();
        }

        while (_h.L) {
            try {
                sa.r().i(_h.x_short, _h.f_int);
                Thread.sleep((long)_h.Q);
                _h.C(this.m__h);
                if (!w9.g().O_boolean()) {
                    _h.L = false;
                }
            } catch (InterruptedException var2) {
            }
        }

        if (!_h.mh_boolean) {
            _h.mB.l();
        }
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }
}
