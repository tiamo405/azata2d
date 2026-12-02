package vn.lapro;

import java.util.Vector;

public final class ec extends el implements tt {
    private static ec Z = new ec();

    public static void D() {
        s9.j().h_tt = Z;
    }

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case -41:
                    byte[] var20 = new byte[var1.A.available()];
                    var1.A.read(var20);
                    k9.h(var20);
                    return;
                case -40:
                    byte[] var19 = new byte[var1.A.available()];
                    var1.A.read(var19);
                    k9.k(var19);
                    return;
                case -37:
                    byte[] var18 = new byte[var1.A.available()];
                    var1.A.read(var18);
                    k9.a(var18);
                    return;
                case -16:
                    byte[] var17 = new byte[var1.A.available()];
                    var1.A.read(var17);
                    k9.b(var17);
                    return;
                case -15:
                    byte[] var16 = new byte[var1.A.available()];
                    var1.A.read(var16);
                    k9.Q(var16);
                    return;
                case -14:
                    vm var15;
                    (var15 = new vm()).o_short = var1.A.readShort();
                    var15.h_short = var1.A.readShort();
                    int var22 = var1.A.readUnsignedShort();
                    var15.A = new byte[var22];

                    for (int var23 = 0; var23 < var22; var23++) {
                        var15.A[var23] = var1.A.readByte();
                    }

                    var15.x_short = -1;
                    if (var1.A.available() >= 2) {
                        var15.x_short = var1.A.readShort();
                    }

                    k9.P(var15);
                    return;
                case -11:
                    Vector var5 = new Vector();
                    short var3 = (short)var1.A.readByte();

                    for (int var4 = 0; var4 < var3; var4++) {
                        vm var6;
                        (var6 = new vm()).o_short = var1.A.readShort();
                        var6.h_short = var1.A.readShort();
                        var5.addElement(var6);
                    }

                    short var21 = var1.A.readShort();
                    short var24 = var1.A.readShort();
                    var3 = var1.A.readShort();
                    short var7 = var1.A.readShort();
                    short var8 = var1.A.readShort();
                    byte var9 = var1.A.readByte();

                    for (int var10 = 0; var10 < var9; var10++) {
                        vm var11;
                        (var11 = new vm()).o_short = var1.A.readShort();
                        var11.h_short = var1.A.readShort();
                        var5.addElement(var11);
                    }

                    var1.A.readInt();
                    k9.k(var5, var21, var24, var3, var7, var8);
                    return;
            }
        } catch (Exception var13) {
            var13.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
