package vn.lapro;

import java.util.Vector;

public final class s_ extends el implements tt {
    private static s_ w_s_ = new s_();
    private static long c_long;

    public static void k() {
        _u.q_int = (int)c_long;
        _g.P = 0;
        _i.C(2, _d.D());
        s7.g_s7.C = w_s_;
    }

    public final void C(hj var1) {
        try {
            int var3 = var1.A.readByte();
            int var4 = var1.A.readByte();
            if (_u.W((byte)var3, (byte)var4)) {
                switch (var1.Q) {
                    case 20:
                        byte var19 = var1.A.readByte();
                        var4 = var1.A.readInt();
                        byte[][] var27 = new byte[8][8];

                        for (int var33 = 0; var33 < 8; var33++) {
                            for (int var38 = 0; var38 < 8; var38++) {
                                var27[var33][var38] = var1.A.readByte();
                            }
                        }

                        for (int var34 = 0; var34 < 2; var34++) {
                            m6 var39;
                            (var39 = _u.j(var1.A.readInt())).kx_short = var1.A.readShort();
                            var39.kR = var39.kN = 0;
                            var39.k9_short = var39.j_short = var1.A.readShort();
                            var39.c_short = var1.A.readShort();
                            var39.u_short = var1.A.readShort();
                            var39.O <<= 1;
                            var39.U(4);
                        }

                        _d.D().e(var4, var19, var27);
                        return;
                    case 21:
                        int var32 = var1.A.readInt();
                        byte var37 = var1.A.readByte();
                        byte var13 = var1.A.readByte();
                        _d.D().k(var32, var37, var13);
                        return;
                    case 24:
                        var3 = var1.A.readInt();
                        byte[][] var22 = new byte[8][8];

                        for (int var26 = 0; var26 < 8; var26++) {
                            for (int var31 = 0; var31 < 8; var31++) {
                                var22[var26][var31] = var1.A.readByte();
                            }
                        }

                        _d.D().X(var3, var22);
                        return;
                    case 49:
                        int var25 = var1.A.readInt();
                        _d.D().D(var25);
                        return;
                    case 51:
                        Vector var30 = new Vector();

                        for (int var17 = 0; var17 < 2; var17++) {
                            var4 = var1.A.readInt();
                            int var24 = var1.A.readInt();
                            m6 var36;
                            (var36 = _u.j(var4)).O /= 2;
                            var36.w_byte = 0;
                            var36.L(var36.R() + var24);
                            if (var24 != 0) {
                                vo.j(var24, var36.H, var36.G, 30);
                                String var40 = var36.H + ": ";
                                if (var24 > 0) {
                                    _d.D().sJ = var36.Y;
                                    var40 = var40 + cx.BE + "   +" + var24 + cx.Gu;
                                } else {
                                    var40 = var40 + cx.Ge + "  " + var24 + cx.Gu;
                                }

                                var30.addElement("  ");
                                var30.addElement(var40);
                            }
                        }

                        _d.D().l(var30);
                        return;
                    case 64:
                        byte[] var20 = new byte[var3 = var1.A.readByte()];
                        ta[] var5 = new ta[var3];

                        for (int var7 = 0; var7 < var3; var7++) {
                            var5[var7] = new ta();
                            var20[var7] = var1.A.readByte();
                            var5[var7].A = var1.A.readByte();
                            var5[var7].k_short = (short)var1.A.readByte();
                        }

                        byte var35 = var1.A.readByte();
                        byte var8 = var1.A.readByte();
                        Vector var16 = new Vector();

                        for (int var28 = 0; var28 < var8; var28++) {
                            String var43 = var1.A.readUTF();
                            var16.addElement(var43);
                        }

                        for (int var29 = 0; var29 < 2; var29++) {
                            m6 var44;
                            (var44 = _u.j(var1.A.readInt())).kP = var1.A.readByte();
                            var44.kx_short = var1.A.readShort();
                            var44.kR = (short)(var1.A.readShort() - var44.k9_short);
                            var44.kN = (short)(var1.A.readShort() - var44.c_short);
                            var44.L = var1.A.readBoolean();
                            if (var44.L) {
                                _d.D().sb_boolean = true;
                            }
                        }

                        _d.D().V(var20, var5, var35, var16);
                        return;
                    case 71:
                        byte[][] var6 = new byte[8][];

                        for (int var9 = 0; var9 < 8; var9++) {
                            var6[var9] = new byte[8];
                        }

                        for (int var42 = 0; var42 < 8; var42++) {
                            for (int var14 = 0; var14 < 8; var14++) {
                                var6[var42][var14] = var1.A.readByte();
                            }
                        }

                        _d.D().t(var6);
                        return;
                }
            }
        } catch (Exception var12) {
            var12.printStackTrace();
        }
    }

    static {
        long var0 = 7480804471962311209L;
        long var10002 = 5897472912959969835L ^ var0;
        byte var10001 = -1;
        c_long = var10002;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
