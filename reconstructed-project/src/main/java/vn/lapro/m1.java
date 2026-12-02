package vn.lapro;

public class m1 {
    public int L(byte[] var1, int var2) {
        byte var4;
        for (var4 = (byte)(var1.length - var2); var2 < var1.length; var2++) {
            var1[var2] = var4;
        }

        return var4;
    }

    public int j(byte[] var1) throws sf {
        int var3;
        if ((var3 = var1[var1.length - 1] & 255) <= var1.length && var3 != 0) {
            for (int var4 = 1; var4 <= var3; var4++) {
                if (var1[var1.length - var4] != var3) {
                    throw new sf("pad block corrupted");
                }
            }

            return var3;
        } else {
            throw new sf("pad block corrupted");
        }
    }
}
