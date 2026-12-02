package vn.lapro;

final class q2 implements hm {
    private _y Y;
    private String V;
    private q5[] m_q5Arr;

    q2(_y var1, String var2, q5[] var3) {
        this.Y = var1;
        this.V = var2;
        this.m_q5Arr = var3;
    }

    public final void l() {
        String var1 = this.m_q5Arr[0].L();
        String var2 = this.m_q5Arr[1].L();
        if (var1.equals("")) {
            vo.I(cx.Gp[0]);
        } else if (var2.equals("")) {
            vo.I(cx.Gp[1]);
        } else {
            sa.r().u(this.V, var1, var2);
            this.Y.K(this.Y.X.I, this.Y.X.v_short);
            vo.e();
        }
    }
}
