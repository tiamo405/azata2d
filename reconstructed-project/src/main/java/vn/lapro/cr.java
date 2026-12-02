package vn.lapro;

final class cr implements hm {
    int j_int;

    public cr(int var1) {
        this.j_int = var1;
    }

    public final void l() {
        new Thread(new qn(this)).start();
    }

    static void Z() {
        _w.S().o_int = 2;
        sa.r().D(9);
        sa.r().M((byte)-1);
    }

    static void A(int var0, int var1) {
        _w.S().o_int = 100;
        sa.r().D(9);
        sr.S().B(var0, var1);
    }

    void E() throws InterruptedException {
        Z();
        sa.r().F(5, (byte)0, 2);
        qz.J(55, 10000L);
        Thread.sleep(1000L);
    }
}
