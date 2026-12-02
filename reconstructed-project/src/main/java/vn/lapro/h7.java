package vn.lapro;

final class h7 implements hm {
    private _6 O;
    private mq J;

    h7(_6 var1, mq var2) {
        this.O = var1;
        this.J = var2;
    }

    public final void l() {
        boolean var2 = false;
        int var3 = 0;

        for (boolean var1 = false; var3 < _6._2_Vector.size(); var3++) {
            y var4;
            e6 var5 = _6.i((var4 = (y)_6._2_Vector.elementAt(var3)).B);
            if (var4.B == 120) {
                _6.i(this.O, var5, var4.B, this.J);
                var2 = true;
                break;
            }
        }

        if (!var2) {
            vo.I(cx.dG);
            _6.w().K(8, -1);
        }
    }
}
