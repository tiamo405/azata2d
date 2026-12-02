package vn.lapro;

public final class sp extends sz {
    private int f_int;
    private int E;
    private int M;
    private int T;
    private int[] R = new int[16];
    private int Z;

    public sp() {
        this.T();
    }

    public final int e() {
        return 16;
    }

    public final void I(byte[] var1, int var2) {
        this.R[this.Z++] = var1[var2] & 255 | (var1[var2 + 1] & 255) << 8 | (var1[var2 + 2] & 255) << 16 | (var1[var2 + 3] & 255) << 24;
        if (this.Z == 16) {
            this.y();
        }
    }

    public final void x(long var1) {
        if (this.Z > 14) {
            this.y();
        }

        this.R[14] = (int)var1;
        this.R[15] = (int)(var1 >>> 32);
    }

    private static void d(int var0, byte[] var1, int var2) {
        var1[var2] = (byte)var0;
        var1[var2 + 1] = (byte)(var0 >>> 8);
        var1[var2 + 2] = (byte)(var0 >>> 16);
        var1[var2 + 3] = (byte)(var0 >> 24);
    }

    public final int r(byte[] var1, int var2) {
        this.d();
        d(this.f_int, var1, 0);
        d(this.E, var1, 4);
        d(this.M, var1, 8);
        d(this.T, var1, 12);
        this.T();
        return 16;
    }

    public final void T() {
        super.T();
        this.f_int = 1732584193;
        this.E = -271733879;
        this.M = -1732584194;
        this.T = 271733878;
        this.Z = 0;
        boolean var1 = false;

        for (int var2 = 0; var2 != this.R.length; var2++) {
            this.R[var2] = 0;
        }
    }

    private static int r(int var0, int var1) {
        return var0 << var1 | var0 >>> 32 - var1;
    }

    private static int D(int var0, int var1, int var2) {
        return var0 & var1 | ~var0 & var2;
    }

    private static int i(int var0, int var1, int var2) {
        return var0 & var2 | var1 & ~var2;
    }

    private static int L(int var0, int var1, int var2) {
        return var1 ^ (var0 | ~var2);
    }

    public final void y() {
        int var2 = this.f_int;
        int var3 = this.E;
        int var4 = this.M;
        int var5 = this.T;
        var2 = r(var2 + D(var3, var4, var5) + this.R[0] + -680876936, 7) + var3;
        var5 = r(var5 + D(var2, var3, var4) + this.R[1] + -389564586, 12) + var2;
        var4 = r(var4 + D(var5, var2, var3) + this.R[2] + 606105819, 17) + var5;
        var3 = r(var3 + D(var4, var5, var2) + this.R[3] + -1044525330, 22) + var4;
        var2 = r(var2 + D(var3, var4, var5) + this.R[4] + -176418897, 7) + var3;
        var5 = r(var5 + D(var2, var3, var4) + this.R[5] + 1200080426, 12) + var2;
        var4 = r(var4 + D(var5, var2, var3) + this.R[6] + -1473231341, 17) + var5;
        var3 = r(var3 + D(var4, var5, var2) + this.R[7] + -45705983, 22) + var4;
        var2 = r(var2 + D(var3, var4, var5) + this.R[8] + 1770035416, 7) + var3;
        var5 = r(var5 + D(var2, var3, var4) + this.R[9] + -1958414417, 12) + var2;
        var4 = r(var4 + D(var5, var2, var3) + this.R[10] + -42063, 17) + var5;
        var3 = r(var3 + D(var4, var5, var2) + this.R[11] + -1990404162, 22) + var4;
        var2 = r(var2 + D(var3, var4, var5) + this.R[12] + 1804603682, 7) + var3;
        var5 = r(var5 + D(var2, var3, var4) + this.R[13] + -40341101, 12) + var2;
        var4 = r(var4 + D(var5, var2, var3) + this.R[14] + -1502002290, 17) + var5;
        var3 = r(var3 + D(var4, var5, var2) + this.R[15] + 1236535329, 22) + var4;
        var2 = r(var2 + i(var3, var4, var5) + this.R[1] + -165796510, 5) + var3;
        var5 = r(var5 + i(var2, var3, var4) + this.R[6] + -1069501632, 9) + var2;
        var4 = r(var4 + i(var5, var2, var3) + this.R[11] + 643717713, 14) + var5;
        var3 = r(var3 + i(var4, var5, var2) + this.R[0] + -373897302, 20) + var4;
        var2 = r(var2 + i(var3, var4, var5) + this.R[5] + -701558691, 5) + var3;
        var5 = r(var5 + i(var2, var3, var4) + this.R[10] + 38016083, 9) + var2;
        var4 = r(var4 + i(var5, var2, var3) + this.R[15] + -660478335, 14) + var5;
        var3 = r(var3 + i(var4, var5, var2) + this.R[4] + -405537848, 20) + var4;
        var2 = r(var2 + i(var3, var4, var5) + this.R[9] + 568446438, 5) + var3;
        var5 = r(var5 + i(var2, var3, var4) + this.R[14] + -1019803690, 9) + var2;
        var4 = r(var4 + i(var5, var2, var3) + this.R[3] + -187363961, 14) + var5;
        var3 = r(var3 + i(var4, var5, var2) + this.R[8] + 1163531501, 20) + var4;
        var2 = r(var2 + i(var3, var4, var5) + this.R[13] + -1444681467, 5) + var3;
        var5 = r(var5 + i(var2, var3, var4) + this.R[2] + -51403784, 9) + var2;
        var4 = r(var4 + i(var5, var2, var3) + this.R[7] + 1735328473, 14) + var5;
        var3 = r(var3 + i(var4, var5, var2) + this.R[12] + -1926607734, 20) + var4;
        var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[5] + -378558, 4) + var3;
        var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[8] + -2022574463, 11) + var2;
        var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[11] + 1839030562, 16) + var5;
        var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[14] + -35309556, 23) + var4;
        var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[1] + -1530992060, 4) + var3;
        var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[4] + 1272893353, 11) + var2;
        var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[7] + -155497632, 16) + var5;
        var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[10] + -1094730640, 23) + var4;
        var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[13] + 681279174, 4) + var3;
        var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[0] + -358537222, 11) + var2;
        var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[3] + -722521979, 16) + var5;
        var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[6] + 76029189, 23) + var4;
        var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[9] + -640364487, 4) + var3;
        var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[12] + -421815835, 11) + var2;
        var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[15] + 530742520, 16) + var5;
        var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[2] + -995338651, 23) + var4;
        var2 = r(var2 + (var4 ^ (var3 | ~var5)) + this.R[0] + -198630844, 6) + var3;
        var5 = r(var5 + (var3 ^ (var2 | ~var4)) + this.R[7] + 1126891415, 10) + var2;
        var4 = r(var4 + L(var5, var2, var3) + this.R[14] + -1416354905, 15) + var5;
        var3 = r(var3 + L(var4, var5, var2) + this.R[5] + -57434055, 21) + var4;
        boolean var1 = true;
        var2 = r(var2 + L(var3, var4, var5) + this.R[12] + 1700485571, 6) + var3;
        var5 = r(var5 + L(var2, var3, var4) + this.R[3] + -1894986606, 10) + var2;
        var4 = r(var4 + L(var5, var2, var3) + this.R[10] + -1051523, 15) + var5;
        var3 = r(var3 + L(var4, var5, var2) + this.R[1] + -2054922799, 21) + var4;
        var2 = r(var2 + L(var3, var4, var5) + this.R[8] + 1873313359, 6) + var3;
        var5 = r(var5 + L(var2, var3, var4) + this.R[15] + -30611744, 10) + var2;
        var4 = r(var4 + L(var5, var2, var3) + this.R[6] + -1560198380, 15) + var5;
        var3 = r(var3 + L(var4, var5, var2) + this.R[13] + 1309151649, 21) + var4;
        var2 = r(var2 + L(var3, var4, var5) + this.R[4] + -145523070, 6) + var3;
        var5 = r(var5 + L(var2, var3, var4) + this.R[11] + -1120210379, 10) + var2;
        var4 = r(var4 + L(var5, var2, var3) + this.R[2] + 718787259, 15) + var5;
        var3 = r(var3 + L(var4, var5, var2) + this.R[9] + -343485551, 21) + var4;
        this.f_int += var2;
        this.E += var3;
        this.M += var4;
        this.T += var5;
        this.Z = 0;

        for (int var25 = 0; var25 != this.R.length; var25++) {
            this.R[var25] = 0;
        }
    }
}
