package vn.lapro;

import java.util.Vector;

final class sd implements hm {
    private final wx k_wx;

    sd(wx var1) {
        this.k_wx = var1;
    }

    public final void l() {
        Vector var2 = new Vector();
        int var3 = 0;

        for (boolean var1 = false; wx.L != null && var3 < wx.L.length; var3++) {
            String[] var4 = qu.E(wx.L[var3], "-");
            String var10003 = var4[0];
            wx var10006 = this.k_wx;
            this.k_wx.getClass();
            var2.addElement(new li(var10003, new qc(var10006, Integer.parseInt(var4[1]))));
        }

        __.G().b(var2, 2);
    }
}
