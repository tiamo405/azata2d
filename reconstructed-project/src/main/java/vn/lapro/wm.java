package vn.lapro;

final class wm extends Thread {
    private static long d_long;

    wm(w7 var1) {
    }

    public final void run() {
        kb var2 = new kb();

        try {
            _w.S().o_int = 6;
            sa.r().D(9);
            if (qz.Z(17, d_long)) {
                var2.d(40, 89);
                e7.e_int = 60;
                var2.P();
                return;
            }

            vo.I("Không vào được khu mua sắm");
        } catch (InterruptedException var3) {
        }
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }

    static {
        long var0 = 2628751887138778467L;
        long var10002 = 2628751887138776231L ^ var0;
        byte var10001 = -1;
        d_long = var10002;
    }
}
