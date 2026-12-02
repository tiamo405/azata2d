package vn.lapro;

final class cp implements Runnable {
    private int Q;
    private int O;
    private int d_int;

    cp(int var1, int var2, int var3) {
        this.Q = var1;
        this.O = var2;
        this.d_int = var3;
    }

    public final void run() {
        try {
            cp var2 = this;

            while (we.Q && d9.Td == 23) {
                int var3 = we.K;
                if (we.H()) {
                    sr.S().n(8, 0, 0);
                }

                sr.S().n(var2.Q, var2.O, var2.d_int);

                for (int var4 = 0; var4 < 30 && we.Q; var4++) {
                    Thread.sleep(100L);
                    if (we.A) {
                        we.Q = false;
                        vo.I("Chúc mừng bạn đã nâng cấp thành công\nSố lần đã nâng: " + we.K);
                        return;
                    }

                    if (we.K != var3) {
                        vo.H("Auto nâng cấp vật phẩm đang chạy! Bấm OK để tắt auto\nSố lần đã nâng: " + we.K);
                        Thread.sleep((long)we.d() + (long)tn.W(5) * 100L);
                        break;
                    }
                }
            }

            return;
        } catch (InterruptedException var7) {
        } finally {
            we.Q = false;
        }
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }
}
