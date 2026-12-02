package vn.lapro;

final class k implements hm {
    private _6 u__6;
    private e6 J;
    private short b_short;
    private mq V;

    k(_6 var1, e6 var2, short var3, mq var4) {
        this.u__6 = var1;
        this.J = var2;
        this.b_short = var3;
        this.V = var4;
    }

    public final void l() {
        if (this.J.l_byte == 4) {
            _6.f(this.u__6, (byte)4, this.b_short);
            m9.u_mb = this.V;
            this.u__6.s_mq = (mq)m9.u_mb;
            this.u__6.s_mq.o_boolean = true;
            this.u__6.s_mq.B = vo.I();
        }

        ep.u().U(_6._v_int, this.V.Y, this.b_short);
    }
}
