package vn.lapro;

final class wr implements hm {
    private l t_l;

    wr(l var1) {
        this.t_l = var1;
    }

    public final void l() {
        for (int var2 = 0; var2 < this.t_l.z_shortArr.length; var2++) {
            String var3 = "";
            y var4;
            if (this.t_l.z_shortArr[var2] < 100) {
                var4 = _6.Z(this.t_l.z_shortArr[var2]);
                if (this.t_l.z_shortArr[var2] < 50) {
                    var3 = t1.q(this.t_l.z_shortArr[var2]).H;
                } else if (t1.L(this.t_l.z_shortArr[var2]).Q == 1) {
                    var3 = cx.d8_String + " " + t1.L(this.t_l.z_shortArr[var2]).V;
                } else if (t1.L(this.t_l.z_shortArr[var2]).Q == 2) {
                    var3 = cx.o_String + " " + t1.L(this.t_l.z_shortArr[var2]).V;
                }
            } else {
                var4 = _6.x(this.t_l.z_shortArr[var2]);
                var3 = _6.i(this.t_l.z_shortArr[var2]).w_String;
            }

            if (var4 == null || var4.c_int < this.t_l.B[var2]) {
                vo.I(cx.JY + var3);
                return;
            }
        }

        ep.u().G(this.t_l.X);
        _z.C().h();
    }
}
