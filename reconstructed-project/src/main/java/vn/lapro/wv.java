package vn.lapro;

final class wv implements hm {
    private uv q_uv;

    wv(uv var1) {
        this.q_uv = var1;
    }

    public final void l() {
        if (this.q_uv.N != -1) {
            sa.r().k(this.q_uv.N);
            vo.e();
        } else if (this.q_uv.q_String != null && !this.q_uv.q_String.equals("")) {
            GameMidlet.a_void(this.q_uv.q_String);
        } else {
            GameMidlet.a(this.q_uv.O, this.q_uv.u_String);
        }
    }
}
