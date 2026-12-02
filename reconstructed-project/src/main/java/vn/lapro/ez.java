package vn.lapro;

import java.util.Vector;

public final class ez extends el implements tt {
    public static ez Q = new ez();

    public static void u() {
        s9.j().h_tt = Q;
    }

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case -75:
                    int var18 = var1.A.readInt();
                    vo.J.c(cx.JX, new e0(var18), 0);
                default:
                    return;
                case -73:
                    short var17 = var1.A.readShort();
                    byte[] var22 = new byte[var1.A.readInt()];
                    var1.A.read(var22);
                    _o.d().W(var22, var17);
                    return;
                case -67:
                    byte var16 = var1.A.readByte();
                    byte var21 = -1;
                    short var26 = 0;
                    Vector var27 = null;
                    if (var16 == 0) {
                        var26 = var1.A.readShort();
                        var21 = var1.A.readByte();
                    } else {
                        var27 = new Vector();
                        short var29 = var1.A.readShort();

                        for (int var30 = 0; var30 < var29; var30++) {
                            m6 var31;
                            (var31 = new m6()).Y = var1.A.readInt();
                            var31.kn_byte = var1.A.readByte();
                            var27.addElement(var31);
                        }
                    }

                    _o.d().C(var16, var21, var26, var27);
                    return;
                case -66:
                    m5 var15;
                    (var15 = new m5()).f_short = var1.A.readShort();
                    var15.H = var1.A.readByte();
                    var15.G = var1.A.readByte();
                    _o.d().C(var15);
                    return;
                case -65:
                    byte var14 = var1.A.readByte();
                    int var20 = var1.A.readInt();
                    short var23;
                    short[] var6 = new short[var23 = var1.A.readShort()];

                    for (int var7 = 0; var7 < var23; var7++) {
                        var6[var7] = (short)var1.A.readByte();
                    }

                    byte var28 = var1.A.readByte();
                    Vector var8 = new Vector();
                    short var9 = var1.A.readShort();

                    for (int var24 = 0; var24 < var9; var24++) {
                        m5 var10;
                        (var10 = new m5()).f_short = var1.A.readShort();
                        var10.H = var1.A.readByte() * 24;
                        var10.G = var1.A.readByte() * 24;
                        var10.t_byte = var1.A.readByte();
                        var8.addElement(var10);
                    }

                    Vector var25 = s9.B(var1);
                    s1.x();
                    _o.d().g(var14, var20, var6, var28, var8, var25);
                    return;
                case -46:
                    short var13 = var1.A.readShort();
                    String var19 = var1.A.readUTF();
                    _o.d().z(var13, var19);
                    return;
                case -43:
                    short var3;
                    vc[] var4 = new vc[var3 = var1.A.readShort()];

                    for (int var5 = 0; var5 < var3; var5++) {
                        var4[var5] = new vc();
                        var4[var5].u_String = var1.A.readUTF();
                        var4[var5].T = var1.A.readInt();
                        var4[var5].c_int = var1.A.readInt();
                    }

                    _o.d().W(var4);
                    return;
                case 51:
                    d9.P_d9();
                    d9.z(s1.s(var1));
                    return;
                case 76:
                    s9.F_void(var1);
                    return;
                case 77:
                    s9.W(var1);
            }
        } catch (Exception var12) {
            var12.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
