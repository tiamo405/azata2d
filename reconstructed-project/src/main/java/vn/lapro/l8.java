package vn.lapro;

import java.util.Vector;

final class l8 implements hm {
    d9 V;
    private Vector Q;
    private int r_int;
    private int R;

    l8(d9 var1, Vector var2, int var3, int var4) {
        this.V = var1;
        this.Q = var2;
        this.r_int = var3;
        this.R = var4;
    }

    public final void l() {
        Vector var2 = new Vector();
        int var3 = 0;

        for (boolean var1 = false; var3 < this.Q.size(); var3++) {
            e var4;
            wn var5;
            if ((var5 = k9.J((var4 = (e)this.Q.elementAt(var3)).X)) != null && var5.A != 30 && var5.A != 40) {
                var2.addElement(var4);
            }
        }

        e var6;
        wn var7;
        if (_z.x_int < var2.size() && (!k9.Y((var7 = k9.J((var6 = (e)var2.elementAt(_z.x_int)).X)).A) || this.r_int == 1)) {
            vo.U(cx.dl_String, new h9(this, var7, this.r_int, var2, this.Q, var6, this.R));
        }
    }
}
