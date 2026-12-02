/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro._b;
import vn.lapro._d;
import vn.lapro.e7;
import vn.lapro.hm;

public class q7
implements hm {
    private _b M;

    q7(_b _b2) {
        this.M = _b2;
    }

    public final void l() {
        e7.w_boolean = this.M.c("autosell", true);
        _d.s8_boolean = this.M.c("dropKcx", false);
        _d.sn_boolean = this.M.c("dropNhb", false);
        e7.W = this.M.c("resetTimer", true);
        e7.a_boolean = this.M.c("delKcx", true);
        e7.G = this.M.c("delNhb", false);
        e7.e_int = this.M.p("interval", 5);
        e7.W();
    }

    public q7() {
    }
}

