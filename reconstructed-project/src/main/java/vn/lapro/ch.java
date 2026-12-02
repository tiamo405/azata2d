package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class ch {
    private int U;
    private int r_int;
    private int C;
    private int A;
    private int t_int;
    int P;
    private static int[][] M = new int[][]{{6, 0, 7, 1, 6, 2, 7, 3}, {6, 5, 7, 4, 6, 3, 7, 2}, {7, 4, 6, 1, 7, 3, 6, 5}};
    boolean x_boolean;
    private static byte z_byte;
    private static byte W;

    public ch(int var1, int var2, int var3, int var4, boolean var5) {
        this.U = var1;
        this.A = var2;
        this.t_int = var3;
        this.P = var4;
        this.x_boolean = false;
        W = 50;
        z_byte = 54;
        if (_9.j_int == 2) {
            W = 108;
            z_byte = 108;
        }
    }

    public final void J(Graphics var1) {
        if (k9.I((short)874).T != -1) {
            int var2 = this.C * W;
            var1.drawRegion(k9.I((short)874).g_Image, 0, var2, z_byte, W, 0, this.U, this.A, 17);
        }
    }

    public final void q() {
        if (!this.x_boolean) {
            if (vo.v_int % 2 == 0) {
                this.r_int++;
                if (this.r_int > M[this.t_int].length - 1) {
                    this.r_int = 0;
                }
            }

            this.C = M[this.t_int][this.r_int];
        } else {
            this.C = this.P;
        }
    }
}
