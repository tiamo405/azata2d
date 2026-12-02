package vn.lapro;

final class v9 implements hm {
    private kj C;
    private byte N;

    v9(kj var1, byte var2) {
        this.C = var1;
        this.N = var2;
    }

    public final void l() {
        int var2;
        if ((var2 = kj.f_kj.Q("" + this.N)) == -1) {
            sa.r().x(this.N);
        } else {
            kj.f_kj.e((byte[])kj.P(this.C).elementAt(var2));
        }

        this.C.q_int = 1;
    }
}
