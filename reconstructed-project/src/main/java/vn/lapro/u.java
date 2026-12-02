package vn.lapro;

final class u extends Thread {
    private final int E;
    private final wt S;
    private static long a_long;

    u(wt var1, int var2) {
        this.S = var1;
        this.E = var2;
    }

    public final void run() {
        try {
            for (int var2 = 0; var2 < this.E; var2++) {
                _6.w();
                wt var3 = this.S;
                sv var5 = this.S.k_sv;
                new vk(this.S.k_sv.O).l();
                Thread.sleep(a_long);
            }
        } catch (InterruptedException var4) {
        }
    }

    static {
        long var0 = 3055680197290003774L;
        long var10002 = 3055680197290002474L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
