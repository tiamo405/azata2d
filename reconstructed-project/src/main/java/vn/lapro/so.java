package vn.lapro;

final class so implements hm {
    private final d9 f_d9;
    private final int B;
    private final int L;
    private final int t_int;
    private final String R;
    private final String[] H;

    so(d9 var1, d9 var2, int var3, int var4, int var5, String var6, String[] var7) {
        this.f_d9 = var2;
        this.B = var3;
        this.L = var4;
        this.t_int = var5;
        this.R = var6;
        this.H = var7;
    }

    public final void l() {
        new c6(this.B, this.L, this.t_int).l();
        if (!l9.V()) {
            l9.W = new kr(this.B, this.L, this.R, this.H);
        }
    }
}
