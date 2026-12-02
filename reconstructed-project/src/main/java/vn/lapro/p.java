package vn.lapro;

final class p implements hm {
    private q5[] A;

    p(q5[] var1) {
        this.A = var1;
    }

    public final void l() {
        if (this.A[0].L().equals("")) {
            vo.I("Bạn chưa nhập tên");
        } else if (this.A[1].L().equals("") || this.A[2].L().equals("")) {
            vo.I("Bạn chưa nhập mật khẩu");
        } else if (!this.A[1].L().equals(this.A[2].L())) {
            vo.I("Hai mật khẩu không giống nhau");
        } else {
            vo.E = null;
            sa.r().M(this.A[0].L().toLowerCase(), this.A[1].L().toLowerCase(), this.A[3].L());
        }
    }
}
