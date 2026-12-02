/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import java.util.Vector;
import vn.lapro._h;
import vn.lapro.hm;

public class wj
implements hm {
    private _h p__h;

    wj(_h _h2) {
        this.p__h = _h2;
    }

    public final void l() {
        _h.r(this.p__h, _h.e(this.p__h, 90));
        this.p__h.mg_booleanArr = new boolean[3];
        this.p__h.q_Vector = new Vector();
        _h.e(this.p__h, new Vector());
        this.p__h.g_li = _h.m(this.p__h);
        _h.i(this.p__h, false);
        _h.F(this.p__h, false);
    }

    public wj() {
    }

    public static void t(byte[] byArray) {
        for (int i2 = 0; i2 < byArray.length - 1; ++i2) {
            for (int i3 = i2 + 1; i3 < byArray.length; ++i3) {
                if (byArray[i2] <= byArray[i3]) continue;
                byte by = byArray[i2];
                byArray[i2] = byArray[i3];
                byArray[i3] = by;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static byte k(byte[] byArray) {
        int n2;
        if (byArray.length == 1) {
            return 0;
        }
        if (byArray.length == 2 && byArray[0] / 4 == byArray[1] / 4) {
            return 2;
        }
        if (byArray.length == 3 && byArray[0] / 4 == byArray[1] / 4 && byArray[1] / 4 == byArray[2] / 4) {
            return 3;
        }
        if (byArray.length != 6) {
            n2 = 0;
        } else {
            n2 = 1;
            while (true) {
                if (n2 >= byArray.length) {
                    return 4;
                }
                if (n2 % 2 == 1 && byArray[n2 - 1] / 4 != byArray[n2] / 4) {
                    n2 = 0;
                    break;
                }
                if (n2 % 2 == 0 && byArray[n2 - 1] / 4 != byArray[n2] / 4 - 1) {
                    n2 = 0;
                    break;
                }
                ++n2;
            }
        }
        if (n2 != 0) {
            return 4;
        }
        if (byArray.length != 8) {
            n2 = 0;
        } else {
            n2 = 1;
            while (true) {
                if (n2 >= byArray.length) {
                    return 5;
                }
                if (n2 % 2 == 1 && byArray[n2 - 1] / 4 != byArray[n2] / 4) {
                    n2 = 0;
                    break;
                }
                if (n2 % 2 == 0 && byArray[n2 - 1] / 4 != byArray[n2] / 4 - 1) {
                    n2 = 0;
                    break;
                }
                ++n2;
            }
        }
        if (n2 != 0) {
            return 5;
        }
        if (byArray.length == 4 && byArray[0] / 4 == byArray[1] / 4 && byArray[1] / 4 == byArray[2] / 4 && byArray[2] / 4 == byArray[3] / 4) {
            return 6;
        }
        if (byArray.length < 3) return -1;
        for (n2 = 1; n2 < byArray.length; ++n2) {
            if (byArray[n2 - 1] / 4 == byArray[n2] / 4 - 1) continue;
            return -1;
        }
        if (byArray[byArray.length - 1] / 4 == 12) return -1;
        return 1;
    }
}

