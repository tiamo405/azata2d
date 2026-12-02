package vn.lapro;

public final class c1 extends Thread {
    public static int d_int;
    public static int S;

    public final void run() {
        if (GameMidlet.a_m6.kQ[0] <= 3000) {
            vo.I(cx.JY + cx.Gu + " để mua vé vào ai cập.");
        } else {
            d_int = 0;
            sr.S().n(S, 0, 0);
            _6.H(1000);
            sr.S().B(34, -1);
            _6.H(200);
            sr.S().B(35, -1);
            _6.H(200);
            sr.S().B(36, -1);
            _6.H(200);
            sr.S().B(40, -1);
            _6.H(200);
            sr.S().B(41, -1);
            _6.H(200);
            sr.S().B(38, -1);
            _6.H(200);
            sr.S().B(43, -1);
            _6.H(200);
            sr.S().B(54, -1);
            _6.H(200);
            sr.S().B(47, -1);
            _6.H(200);
            sr.S().B(50, -1);
            _6.H(200);
            sr.S().B(44, -1);
            _6.H(200);

            for (int var2 = 0; var2 < 10; var2++) {
                if (d_int != 0) {
                    sa.r().C(d_int);
                    return;
                }

                _6.H(100);
            }
        }
    }
}
