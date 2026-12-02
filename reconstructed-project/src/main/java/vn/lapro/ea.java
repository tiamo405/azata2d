/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro._9;
import vn.lapro.hr;
import vn.lapro.kt;

public final class ea {
    public byte[] N;
    public kt[] t_ktArr;
    public Image b_Image;
    public hr[] u_hrArr;
    public short R;

    public final void G(Graphics graphics, int n2, int n3, int n4) {
        hr hr2 = this.u_hrArr[this.N[n4]];
        boolean bl = true;
        for (int i2 = 0; i2 < hr2.W.length; ++i2) {
            kt kt2;
            block2: {
                byte by = hr2.Q[i2];
                for (int i3 = 0; i3 < this.t_ktArr.length; ++i3) {
                    if (this.t_ktArr[i3].n_short != by) continue;
                    kt2 = this.t_ktArr[i3];
                    break block2;
                }
                kt2 = null;
            }
            kt kt3 = kt2;
            graphics.drawRegion(this.b_Image, kt3.w_short * _9.j_int, kt3.Z * _9.j_int, kt3.p_short * _9.j_int, kt3.U * _9.j_int, 0, n2 * _9.j_int + hr2.W[i2] * _9.j_int, n3 * _9.j_int + hr2.t_shortArr[i2] * _9.j_int, 0);
        }
    }
}

