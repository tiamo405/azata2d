package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class u4 extends li {
    private v4 k_v4;
    private int A;
    private String x_String;
    private String C;
    private static long a_long;

    u4(String var1, hm var2, v4 var3, String var4, String var5) {
        super(var1, var2);
        this.k_v4 = var3;
        this.A = (int)a_long;
        this.x_String = var4;
        this.C = var5;
    }

    public final void O(Graphics var1, int var2, int var3) {
        k9.J(var1, this.k_v4.h_short, var2, var3 + this.A / 2 - _9.z_byte - _9.U - 5, 33);
        vo.GO.R(var1, this.x_String, var2, var3 + this.A / 2 - _9.z_byte, 2);
        vo.S.R(var1, this.C, var2, var3 + this.A / 2 - _9.z_byte - _9.U, 2);
    }

    static {
        long var0 = 7125477972517458929L;
        long var10002 = 3056353457239102379L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
