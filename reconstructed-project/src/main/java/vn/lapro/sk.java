package vn.lapro;

final class sk extends Thread {
    private final int V;
    private static long b_long;

    sk(int var1) {
        this.V = var1;
    }

    public final void run() {
        for (int var2 = this.V; var2 > 0; var2--) {
            vo.s("Vui lòng đăng nhập lại sau " + var2 + " giây", new tm(this));

            try {
                Thread.sleep(b_long);
            } catch (InterruptedException var3) {
                break;
            }
        }

        GameMidlet.a_GameMidlet.a_Thread = null;
        vo.d_Vector.removeAllElements();
        vo.p();
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }

    static {
        long var0 = 5758671855131558849L;
        long var10002 = 5758671855131557929L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
