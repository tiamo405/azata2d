package vn.lapro;

public final class ti implements Runnable {
    public static boolean I;
    private static boolean[] j_booleanArr = new boolean[2];
    public static Thread f_Thread;
    public static hx w_hx;

    public final void run() {
        try {
            t4.l_boolean = false;
            System.currentTimeMillis();
            Thread.sleep(1000L);

            try {
                vo.O = 0;
                d9.X();
                _v.i__v().e();
            } catch (Exception var4) {
            }

            wx.D = false;
            de.A = false;
            I = true;
            Thread.sleep(1000L);
            vo.I("Tự động đăng nhập lại sau 16 giây");
            Thread.sleep(16000L);
            vo.k(cx.dN);
            _t.o().Hu = System.currentTimeMillis();
            _t.o().N();
            long var2 = System.currentTimeMillis();

            while (System.currentTimeMillis() - var2 <= 20000L) {
                Thread.sleep(1000L);
                if (vo.GB instanceof _w) {
                    I = false;
                    Thread.sleep(1000L);
                    if (j_booleanArr[0]) {
                        r.c().A(true);
                    } else if (j_booleanArr[1]) {
                        wx.D = true;
                        (w_hx = new hx()).setPriority(4);
                        w_hx.start();
                    }

                    I = false;
                    return;
                }
            }

            s9.j().X();
        } catch (InterruptedException var5) {
        }
    }

    public static void Q() {
        try {
            f_Thread.interrupt();
        } catch (Exception var1) {
        }

        try {
            w_hx.interrupt();
        } catch (Exception var0) {
        }

        I = false;
        if (r.V) {
            r.c().n();
            j_booleanArr[0] = true;
            (f_Thread = new Thread(new ti())).start();
        } else {
            if (wx.I && wx.D) {
                j_booleanArr[1] = true;
                wx.D = false;
                (f_Thread = new Thread(new ti())).start();
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
