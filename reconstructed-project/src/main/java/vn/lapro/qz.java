package vn.lapro;

public class qz implements hm {
    private short u_short;

    public qz(short var1) {
        this.u_short = var1;
    }

    public final void l() {
        _z.C().h();
        _h.W().Z(vo.GB, this.u_short);
    }

    private qz() {
    }

    public static boolean Z(int var0, long var1) throws InterruptedException {
        long var4 = System.currentTimeMillis();

        while (m9.r_int != var0) {
            Thread.sleep(500L);
            if (System.currentTimeMillis() - var4 > var1) {
                return false;
            }
        }

        return true;
    }

    public static void D(int var0, long var1) throws InterruptedException {
        if (!Z(var0, 60000L)) {
            N();
        }
    }

    public static void J(int var0, long var1) throws InterruptedException {
        if (!Z(var0, var1)) {
            throw new InterruptedException();
        }
    }

    public static void N() {
        s9.j().X();
        throw new RuntimeException(">>>>>>>>>>> DISCONNECTED");
    }

    private static RuntimeException a(RuntimeException var0) {
        return var0;
    }
}
