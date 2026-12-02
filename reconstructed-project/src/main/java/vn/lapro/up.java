package vn.lapro;

final class up implements hm {
    _o S;
    private int P;
    private String M;

    up(_o var1, int var2, String var3) {
        this.S = var1;
        this.P = var2;
        this.M = var3;
    }

    public final void l() {
        _o.x(this.S);
        if (_o.Q(this.S) != -1) {
            _o.e(this.S, _o.Q(this.S));
            _o.f(this.S, _o.O(this.S));
            GameMidlet.a_m6.H = _o.Q(this.S) * 24;
            GameMidlet.a_m6.G = _o.O(this.S) * 24;
            qq.W().X(GameMidlet.a_m6.H * _9.j_int, GameMidlet.a_m6.G * _9.j_int);
        }

        _o.r_boolean = true;
        _o.u_boolean = true;
        _o.L(this.S, this.P);
        this.S.g_li = new li(cx.dX, new c3(this, this.P, this.M));
        this.S.X = null;
        this.S.J = null;
    }
}
