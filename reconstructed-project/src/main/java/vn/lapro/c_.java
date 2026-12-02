package vn.lapro;

final class c_ extends Thread {
    private final int v_int;
    private final t0 T;
    private static long a_long;

    c_(t0 var1, int var2) {
        this.T = var1;
        this.v_int = var2;
    }

    public final void run() {
        try {
            for (int var2 = 0; var2 < this.v_int; var2++) {
                _6.w();
                t0 var3 = this.T;
                dp var5 = this.T.w_dp;
                new ci(this.T.w_dp.O).l();
                Thread.sleep(a_long);
            }
        } catch (InterruptedException var4) {
        }
    }

    static {
        long var0 = 8644129244545418139L;
        long var10002 = 8644129244545418895L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
