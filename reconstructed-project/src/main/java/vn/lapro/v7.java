package vn.lapro;

final class v7 implements hm {
    private int r_int;
    private int D;
    private e f_e;

    v7(int var1, int var2, e var3) {
        this.r_int = var1;
        this.D = var2;
        this.f_e = var3;
    }

    public final void l() {
        if (this.r_int == 2) {
            sa.r().c(1, this.D, this.f_e.X);
        } else if (this.r_int == 3) {
            sa.r().c(0, this.D, this.f_e.X);
        } else {
            sa.r().U(this.f_e.X, (byte)this.r_int);
        }

        vo.e();
    }
}
