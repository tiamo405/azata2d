package vn.lapro;

final class lg implements hm {
    private _6 p__6;
    private mq I;

    lg(_6 var1, mq var2) {
        this.p__6 = var1;
        this.I = var2;
    }

    public final void l() {
        boolean var2 = false;
        ul var3 = t1.L(this.I.A);
        int var4 = 0;

        for (boolean var1 = false; var4 < _6._2_Vector.size(); var4++) {
            y var5;
            e6 var6;
            if ((var6 = _6.i((var5 = (y)_6._2_Vector.elementAt(var4)).B)).Y == var3.Q && var6.l_byte == 5 && var5.c_int > 0) {
                var2 = true;
                this.I.R = false;
                _6.w();
                _6.y(var6.J, this.I.Y);
                this.p__6.j(10, -1);
            }
        }

        if (!var2) {
            vo.I(cx.GA);
            this.p__6.K(8, -1);
        }
    }
}
