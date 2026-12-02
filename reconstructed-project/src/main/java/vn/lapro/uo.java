package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class uo extends li {
    private cv h_cv;

    uo(cv var1) {
        super(null, null);
        this.h_cv = var1;
    }

    public final void O(Graphics var1, int var2, int var3) {
        var2 = _z.q_int / 2 + 7;
        int var4 = (var3 = (_z.L - _j.v_int - (_9.M << 1)) / 7) / 2 - d9.o_Image.getHeight() / 2;
        d9.U(var1, cx.Y[0] + this.h_cv.z_short, var2, var4, this.h_cv.O);
        int var7;
        d9.U(var1, cx.Y[1], var2, var7 = var4 + var3, this.h_cv.V);
        d9.U(var1, cx.Y[2], var2, var4 = var7 + var3, this.h_cv.i_byte);
        int var9;
        d9.U(var1, cx.Y[3], var2, var9 = var4 + var3, this.h_cv.C);
        d9.U(var1, cx.Y[4], var2, var4 = var9 + var3, this.h_cv.v_byte);
        d9.U(var1, cx.Y[5], var2, var4 + var3, this.h_cv.r_byte);
    }
}
