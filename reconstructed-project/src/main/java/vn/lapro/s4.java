package vn.lapro;

import java.util.Vector;

public final class s4 extends el implements tt {
    private static s4 z_s4 = new s4();
    private static long b_long;

    public static void y() {
        _u.q_int = (int)b_long;
        _g.P = 1;
        _i.C(1, _e.e());
        s7.g_s7.C = z_s4;
    }

    public final void C(hj var1) {
        try {
            int var3 = var1.A.readByte();
            int var4 = var1.A.readByte();
            if (_u.W((byte)var3, (byte)var4)) {
                switch (var1.Q) {
                    case 20:
                        byte var25 = var1.A.readByte();
                        Vector var35 = new Vector();

                        for (int var42 = 0; var42 < 9; var42++) {
                            byte var49 = var1.A.readByte();
                            var35.addElement(new di(var49));
                        }

                        int var43 = var1.A.readInt();
                        int var50 = var1.A.readInt();
                        vo.p();
                        _u.a();
                        _e.e().z((byte)var25, var35, var43, var50);
                        return;
                    case 21:
                        var3 = var1.A.readInt();
                        var4 = var1.A.readInt();
                        byte var41 = var1.A.readByte();
                        byte var48 = 0;
                        if (var41 != -1) {
                            var48 = var1.A.readByte();
                        }

                        vo.p();
                        _e.e().D(var3, var4, var41, var48);
                        return;
                    case 49:
                        var3 = var1.A.readInt();
                        var4 = var1.A.readInt();
                        _e.e().v(var3, var4);
                        return;
                    case 51:
                        int[] var22 = new int[4];

                        for (int var31 = 0; var31 < 4; var31++) {
                            var22[var31] = var1.A.readInt();
                        }

                        int[] var32 = new int[4];

                        for (int var39 = 0; var39 < 4; var39++) {
                            var32[var39] = var1.A.readInt();
                        }

                        int[][] var40 = new int[4][11];

                        for (int var46 = 0; var46 < 4; var46++) {
                            for (int var52 = 0; var52 < 11; var52++) {
                                var40[var46][var52] = -1;
                            }
                        }

                        int var47 = 0;
                        int var53 = 0;

                        while (var1.A.available() > 0) {
                            byte var57;
                            if ((var57 = var1.A.readByte()) == -1) {
                                if (var47 < 3) {
                                    var47++;
                                }

                                var53 = 0;
                            } else {
                                var40[var47][var53] = var57;
                                if (var53 < 10) {
                                    var53++;
                                }
                            }
                        }

                        vo.p();
                        _e.e().l(var32, var40);
                        return;
                    case 62:
                        byte var21 = var1.A.readByte();
                        var4 = var1.A.readInt();
                        int var38 = var1.A.readInt();
                        int var45 = var1.A.readInt();
                        int[][] var51 = new int[4][4];
                        int[][] var56 = new int[4][3];

                        for (int var9 = 0; var9 < 4; var9++) {
                            for (int var10 = 0; var10 < 4; var10++) {
                                var51[var9][var10] = -1;
                                if (var10 < 3) {
                                    var56[var9][var10] = -1;
                                }
                            }
                        }

                        int var58 = 0;
                        int var59 = 0;

                        byte var11;
                        for (int var12 = 0; var12 < 4; var12++) {
                            for (int var13 = 0; var13 < 3 && (var11 = var1.A.readByte()) != -2 && var11 != -1; var13++) {
                                var56[var12][var13] = var11;
                            }
                        }

                        while (var1.A.available() > 0) {
                            byte var60 = var1.A.readByte();
                            if (var58 < 3 && var60 == -1) {
                                var58++;
                                var59 = 0;
                            } else {
                                var51[var58][var59] = var60;
                                if (var59 < 3) {
                                    var59++;
                                }
                            }
                        }

                        _e.e().S(var21, var4, var38, var51, var56, var45);
                        return;
                    case 63:
                        byte var20 = var1.A.readByte();
                        vo.p();
                        _e.e().q(var20);
                        return;
                    case 64:
                        var3 = var1.A.readInt();
                        boolean var29 = var1.A.readBoolean();
                        byte var37 = 0;
                        if (var29) {
                            var37 = var1.A.readByte();
                        }

                        byte var44 = var1.A.readByte();
                        vo.p();
                        _e.e().F(var29, var37, var3, var44);
                        return;
                    case 65:
                        var3 = var1.A.readInt();
                        boolean var28 = var1.A.readBoolean();
                        boolean var36 = var1.A.readBoolean();
                        int[] var6 = new int[4];
                        int[] var7 = new int[12];
                        if (var28) {
                            for (int var8 = 0; var8 < 4; var8++) {
                                var6[var8] = var1.A.readInt();
                            }

                            for (int var54 = 0; var54 < 12; var54++) {
                                var7[var54] = -1;
                            }

                            for (int var55 = 0; var1.A.available() > 0; var55++) {
                                var7[var55] = var1.A.readByte();
                            }
                        }

                        vo.p();
                        _e.e().Y(var28, var7, var36, var3);
                        return;
                    case 67:
                        boolean var17 = var1.A.readBoolean();
                        byte var27 = -1;
                        if (var17) {
                            var27 = var1.A.readByte();
                        }

                        vo.p();
                        _e.e().y(var17, var27);
                        return;
                    case 68:
                        byte var16 = var1.A.readByte();
                        vo.p();
                        _e.e().c(var16);
                        return;
                    case 69:
                        var3 = var1.A.readInt();
                        int[] var26 = new int[4];

                        for (int var5 = 0; var5 < 4; var5++) {
                            var26[var5] = var1.A.readInt();
                        }

                        _e.e().t(var3);
                        return;
                    case 70:
                        var1.A.readInt();
                        _e.e().u();
                }
            }
        } catch (Exception var14) {
            var14.printStackTrace();
        }
    }

    static {
        long var0 = 2609982172055445324L;
        long var10002 = 8559102555277729608L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
