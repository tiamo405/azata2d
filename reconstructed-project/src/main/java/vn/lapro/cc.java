package vn.lapro;

final class cc implements hm {
    private final cn P;
    private final _b n__b;

    cc(cn var1, _b var2) {
        this.P = var1;
        this.n__b = var2;
    }

    public final void l() {
        this.P.Z(this.n__b.p("zone", 0));
        this.P.U(this.n__b.p("rod", 0));
        this.P.i(this.n__b.p("bait", 0));
        this.P.A = this.n__b.p("diamond", 0) == 1;
        this.P.S = this.n__b.c("ticket", true);
        this.P.H = this.n__b.c("keepYellow", false);
        this.P.r();
    }
}
