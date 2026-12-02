/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro._b;
import vn.lapro.d9;
import vn.lapro.hm;
import vn.lapro.kn;
import vn.lapro.mp;
import vn.lapro.qu;
import vn.lapro.tn;

public class tc
implements hm {
    private _b v__b;

    tc(kn kn2, _b _b2) {
        this.v__b = _b2;
    }

    public final void l() {
        int n2 = this.v__b.p("delay", 5);
        if (n2 <= 0) {
            n2 = 1;
        }
        kn.v_int = n2;
        String string = qu.Z(this.v__b.p("text"), "\n", "/n");
        if (string.length() > 0) {
            kn.D = string;
        }
        tn.b("autochat", kn.D);
        d9.P_d9().y(mp.Z[6]);
    }

    public tc() {
    }
}

