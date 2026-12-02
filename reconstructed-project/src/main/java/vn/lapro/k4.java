package vn.lapro;

import java.util.Vector;

final class k4 implements Runnable {
    Vector l_Vector;
    private w9 w_w9;
    private static long a_long;

    public k4(w9 var1) {
        this.w_w9 = var1;
        this.l_Vector = new Vector();
    }

    public final void run() {
        try {
            while (this.w_w9.r_boolean) {
                if (this.w_w9.W) {
                    while (this.l_Vector.size() > 0) {
                        hj var2 = (hj)this.l_Vector.elementAt(0);
                        this.l_Vector.removeElementAt(0);
                        w9.D(this.w_w9, var2);
                    }
                }

                try {
                    Thread.sleep(a_long);
                } catch (InterruptedException var3) {
                }
            }
        } catch (Exception var4) {
            var4.printStackTrace();
        }
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }

    static {
        long var0 = 5205046993164050425L;
        long var10002 = 5205046993164050419L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
