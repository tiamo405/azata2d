package vn.lapro;

final class lx implements hm {
    private _6 t__6;
    private mq R;

    lx(_6 var1, mq var2) {
        this.t__6 = var1;
        this.R = var2;
    }

    public final void l() {
        boolean var2 = false;
        int var3 = 0;

        for (boolean var1 = true; var3 < _6._2_Vector.size(); var3++) {
            y var4;
            if ((var4 = (y)_6._2_Vector.elementAt(var3)).B == 121) {
                e6 var5 = _6.i(var4.B);
                _6.i(this.t__6, var5, var4.B, this.R);
                var2 = true;
                break;
            }
        }

        if (!var2) {
            vo.I(cx.dj_String);
            _6.w().K(8, -1);
        }
    }
}
