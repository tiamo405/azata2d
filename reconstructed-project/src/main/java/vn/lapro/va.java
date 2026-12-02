package vn.lapro;

import java.util.Vector;

final class va implements hm {
    private li R;

    va(li var1) {
        this.R = var1;
    }

    public final void l() {
        Vector var2;
        (var2 = new Vector()).addElement(this.R);
        int var3 = 0;

        for (boolean var1 = false; var3 < qu.V.length; var3++) {
            var2.addElement(new li(qu.V[var3], new vx(var3)));
        }

        var2.addElement(new li(cx.d3_String, new m7()));
        __.G().b(var2, 0);
    }
}
