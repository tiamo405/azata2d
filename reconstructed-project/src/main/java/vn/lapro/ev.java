package vn.lapro;

import java.util.Vector;

final class ev implements hm {
    _c R;
    private String x_String;
    private String[] J;
    private int P;
    private byte K;
    private byte[] j_byteArr;

    ev(_c var1, String var2, String[] var3, int var4, byte var5, byte[] var6) {
        this.R = var1;
        this.x_String = var2;
        this.J = var3;
        this.P = var4;
        this.K = var5;
        this.j_byteArr = var6;
    }

    public final void l() {
        Vector var2 = new Vector();
        if (!_c.G(this.R) && this.x_String.equals("friendlist")) {
            var2.addElement(new li(cx.Bn, 50));
        }

        for (int var3 = 0; var3 < this.J.length; var3++) {
            var2.addElement(new li(this.J[var3], new kg(this, this.P, this.K, this.j_byteArr, var3)));
        }

        __.G().b(var2, 0);
    }
}
