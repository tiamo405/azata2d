package vn.lapro;

import java.util.Vector;

public final class y {
    public short B;
    public short w_short;
    public byte M;
    public int[] f_intArr = new int[2];
    public int c_int;
    public String C = "";

    public static y w(Vector var0, int var1) {
        int var3 = var0.size();
        int var4 = 0;

        for (boolean var2 = true; var4 < var3; var4++) {
            y var5;
            if ((var5 = (y)var0.elementAt(var4)).B == var1) {
                return var5;
            }
        }

        return null;
    }
}
