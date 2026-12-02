package vn.lapro;

final class u0 implements Runnable {
    private qf T;
    private static long a_long;

    u0(qf var1) {
        this.T = var1;
    }

    public final void run() {
        try {
            Thread.sleep(a_long);
        } catch (InterruptedException var3) {
        }

        if (this.T.c_w9.t_boolean) {
            try {
                w9.o(this.T.c_w9).close();
                w9.u(this.T.c_w9).l_Vector.removeAllElements();
            } catch (Exception var2) {
            }

            w9.h_boolean = true;
            this.T.c_w9.t_boolean = false;
            this.T.c_w9.r_boolean = false;
            this.T.c_w9.n_vz.W();
        }
    }

    static {
        long var0 = 9079975577697271677L;
        long var10002 = 9079975577697284445L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
