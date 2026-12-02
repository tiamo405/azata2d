package vn.lapro;

import java.util.Vector;

final class n implements hm {
    private wn q_wn;
    private short v_short;
    int I;
    String D;
    int p_int;
    int O;
    private d9 k_d9;

    public n(d9 var1, wn var2, short var3, int var4, String var5, int var6, int var7) {
        this.k_d9 = var1;
        this.q_wn = var2;
        this.v_short = var3;
        this.p_int = var4;
        this.D = var5;
        this.I = var6;
        this.O = var7;
    }

    public final void l() {
        if (this.p_int == 100) {
            vo.U(cx.JW, new qz(this.v_short));
        } else if (this.p_int == 26) {
            vo.p();
            d9.P_d9().N(this.v_short);
            _z.C().h();
        } else {
            wn var1 = this.q_wn;
            if (this.q_wn.n_short == -1) {
                var1 = k9.J(this.v_short);
            }

            if (this.I != -1 && this.p_int != 17 && this.p_int != 18) {
                m6 var2;
                if (this.D.startsWith("Bạn có muốn ghép ") && (var2 = m9.E(this.I)) != null && var2.S.equalsIgnoreCase("tho.kim.hoan")) {
                    Vector var3;
                    (var3 = new Vector()).addElement(new li("Nhấp 1 cái thôi", new t9(this)));
                    var3.addElement(new li("Nâng tự động", new we(this.I, this.p_int, this.O)));
                    var3.addElement(new li("Cài đặt auto", new t3()));
                    __.G().b(var3, 2);
                } else {
                    vo.U(this.D, new ss(this.D, this.I, this.p_int, this.O));
                }
            } else {
                d9.D(var1);
            }
        }
    }
}
