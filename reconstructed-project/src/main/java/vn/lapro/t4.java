package vn.lapro;

public final class t4 implements Runnable {
    public static boolean l_boolean;
    private int r_int;
    private int c_int;

    public t4(int var1, int var2) {
        this.c_int = var2;
        this.r_int = var1;
    }

    public final void run() {
        l_boolean = true;
        vo.s(mp.p_StringArr[2], new c7(this));
        boolean var1 = false;

        while (l_boolean) {
            sr.S().n(this.c_int, 0, this.r_int);
            _6.H(100);
        }
    }
}
