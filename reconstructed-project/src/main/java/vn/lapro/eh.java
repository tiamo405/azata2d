package vn.lapro;

public final class eh {
    private static char[] E = new char[64];
    private static byte[] g_byteArr;

    public static char[] V(byte[] var0) {
        int var1 = var0.length;
        var0 = var0;
        int var2 = ((var1 << 2) + 2) / 3;
        char[] var3 = new char[(var1 + 2) / 3 << 2];
        int var4 = 0;

        for (int var5 = 0; var4 < var1; var5++) {
            int var6 = var0[var4++] & 255;
            int var7 = var4 < var1 ? var0[var4++] & 255 : 0;
            int var8 = var4 < var1 ? var0[var4++] & 255 : 0;
            int var9 = var6 >>> 2;
            var6 = (var6 & 3) << 4 | var7 >>> 4;
            var7 = (var7 & 15) << 2 | var8 >>> 6;
            var8 &= 63;
            var3[var5++] = E[var9];
            var3[var5++] = E[var6];
            var3[var5] = var5 < var2 ? E[var7] : 61;
            var5++;
            var3[var5] = var5 < var2 ? E[var8] : 61;
        }

        return var3;
    }

    public static byte[] O(String var0) {
        int var2;
        char[] var11;
        if ((var2 = (var11 = var0.toCharArray()).length) % 4 != 0) {
            throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
        } else {
            while (var2 > 0 && var11[var2 - 1] == '=') {
                var2--;
            }

            int var3;
            byte[] var4 = new byte[var3 = var2 * 3 / 4];
            int var5 = 0;
            int var6 = 0;

            while (var5 < var2) {
                int var7 = var11[var5++];
                int var8 = var11[var5++];
                int var9 = var5 < var2 ? var11[var5++] : 65;
                char var10 = var5 < var2 ? var11[var5++] : 65;
                if (var7 <= 127 && var8 <= 127 && var9 <= 127 && var10 <= 127) {
                    byte var13 = g_byteArr[var7];
                    byte var15 = g_byteArr[var8];
                    byte var17 = g_byteArr[var9];
                    byte var19 = g_byteArr[var10];
                    if (var13 >= 0 && var15 >= 0 && var17 >= 0 && var19 >= 0) {
                        var7 = var13 << 2 | var15 >>> 4;
                        var8 = (var15 & 15) << 4 | var17 >>> 2;
                        var9 = (var17 & 3) << 6 | var19;
                        var4[var6++] = (byte)var7;
                        if (var6 < var3) {
                            var4[var6++] = (byte)var8;
                        }

                        if (var6 < var3) {
                            var4[var6++] = (byte)var9;
                        }
                        continue;
                    }

                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }

                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }

            return var4;
        }
    }

    private eh() {
    }

    static {
        int var7 = 0;
        char var8 = 'A';

        while (var8 <= 'Z') {
            E[var7++] = var8++;
        }

        var8 = 'a';

        while (var8 <= 'z') {
            E[var7++] = var8++;
        }

        var8 = '0';

        while (var8 <= '9') {
            E[var7++] = var8++;
        }

        E[var7++] = '+';
        E[var7] = '/';
        g_byteArr = new byte[128];

        for (int var10 = 0; var10 < g_byteArr.length; var10++) {
            g_byteArr[var10] = -1;
        }

        for (int var11 = 0; var11 < 64; var11++) {
            g_byteArr[E[var11]] = (byte)var11;
        }
    }

    private static IllegalArgumentException a(IllegalArgumentException var0) {
        return var0;
    }
}
