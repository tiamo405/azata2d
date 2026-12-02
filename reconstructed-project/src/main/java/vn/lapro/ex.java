package vn.lapro;

final class ex implements hm {
    private _6 j__6;
    private mq Z;

    ex(_6 var1, mq var2) {
        this.j__6 = var1;
        this.Z = var2;
    }

    public final void l() {
        boolean var2 = false;
        int var3 = 0;

        for (boolean var1 = true; var3 < _6._2_Vector.size(); var3++) {
            y var4;
            if (_6.i((var4 = (y)_6._2_Vector.elementAt(var3)).B).l_byte == 6) {
                ep.u().U(_6._v_int, this.Z.Y, var4.B);
                var2 = true;
                this.j__6.j(10, -1);
                break;
            }
        }

        if (!var2) {
            _6.w().K(8, -1);
            vo.I(cx.Jp);
        }
    }
}
