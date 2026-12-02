package vn.lapro;

public final class st {
    int x_int;
    int R;
    int[] S;
    int[] P;
    byte[] y_byteArr;
    byte[] B;
    byte[] g_byteArr;

    public st(int var1, int var2) {
        this.x_int = var1;
        this.R = var2;
        this.S = new int[3];
        this.P = new int[3];
        boolean var3 = true;
        this.y_byteArr = new byte[3];
        this.B = new byte[3];
        this.g_byteArr = new byte[3];

        for (int var4 = 0; var4 < 3; var4++) {
            this.y_byteArr[var4] = (byte)tn.W(8);
            this.P[var4] = -var4 * 20;
            this.B[var4] = (byte)(tn.W(2) == 0 ? 1 : -1);
            this.g_byteArr[var4] = 6;
        }
    }
}
