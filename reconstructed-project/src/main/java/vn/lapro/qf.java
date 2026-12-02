package vn.lapro;

import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

final class qf implements Runnable {
    private String i_String;
    w9 c_w9;
    private static long a_long;

    qf(w9 var1, String var2) {
        this.c_w9 = var1;
        this.i_String = var2;
    }

    public final void run() {
        w9.h_boolean = false;
        new Thread(new u0(this)).start();
        this.c_w9.t_boolean = true;
        this.c_w9.r_boolean = true;

        try {
            String var1 = this.i_String;
            w9.o(this.c_w9, (SocketConnection)Connector.open(var1));
            w9.u(this.c_w9, w9.o(this.c_w9).openDataOutputStream());
            this.c_w9.O = w9.o(this.c_w9).openDataInputStream();
            new Thread(w9.u(this.c_w9)).start();
            this.c_w9.k_Thread = new Thread(new w5(this.c_w9));
            this.c_w9.k_Thread.start();
            this.c_w9.J = System.currentTimeMillis();
            w9.D(this.c_w9, new hj((byte)-27));
            this.c_w9.t_boolean = false;
        } catch (Exception var3) {
            try {
                Thread.sleep(a_long);
            } catch (InterruptedException var2) {
            }

            if (!w9.h_boolean && this.c_w9.n_vz != null) {
                this.c_w9.O();
                this.c_w9.n_vz.W();
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }

    static {
        long var0 = 1446886761343873087L;
        long var10002 = 1446886761343873483L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
