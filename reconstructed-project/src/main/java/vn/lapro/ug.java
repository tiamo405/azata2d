package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class ug extends li {
    private byte[] P;
    private int V;

    ug(String var1, int var2, byte[] var3, int var4) {
        super(var1, 19, var2);
        this.P = var3;
        this.V = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        wy var4;
        (var4 = (wy)k9.J((short)0)).K(var1, var2 + 2 + var4.t_byteArr[0] * _9.j_int, var3 + 21 + 20 * (_9.j_int - 1) + var4.y_byteArr[0] * _9.j_int, 0);
        (var4 = (wy)k9.J((short)this.P[this.V]))
            .K(var1, var2 + 2 + var4.t_byteArr[0] * _9.j_int, var3 + 21 + 20 * (_9.j_int - 1) + var4.y_byteArr[0] * _9.j_int, 0);
    }
}
