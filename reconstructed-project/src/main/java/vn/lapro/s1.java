package vn.lapro;

import java.io.IOException;

public final class s1 extends el implements tt {
    public static s1 v_s1;

    public static void x() {
        if (v_s1 == null) {
            v_s1 = new s1();
        }

        s9.j().h_tt = v_s1;
    }

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case -69:
                    vo.s(cx.l_String, new dq());
                    return;
                case -68:
                    byte var25 = var1.A.readByte();
                    int var35 = var1.A.readInt();
                    d9.P_d9().G(var25, var35);
                    return;
                case 51:
                    d9.P_d9();
                    d9.z(s(var1));
                    return;
                case 53:
                    int var24 = var1.A.readInt();
                    d9.P_d9();
                    d9.S(var24);
                    return;
                case 54:
                    s9.F_void(var1);
                    return;
                case 55:
                    s9.W(var1);
                    return;
                case 57:
                    int var23 = var1.A.readInt();
                    byte var34 = var1.A.readByte();
                    d9.P_d9();
                    d9.p(var23, var34);
                    return;
                case 58:
                    int var22 = var1.A.readInt();
                    int var33 = var1.A.readInt();
                    short var39 = var1.A.readShort();
                    String var42 = "";
                    if (var39 == -1) {
                        var42 = var1.A.readUTF();
                    }

                    int var45 = var1.A.readInt();
                    var1.A.readByte();
                    new StringBuffer().append("AVATAR_GIFT_GIVING: ").append(var1.A.available()).toString();
                    int var46 = var1.A.readInt();
                    int var47 = var1.A.readInt();
                    int var12 = var1.A.readInt();
                    d9.P_d9().K(var22, var33, var39, var42, var45, var46, var47, var12);
                    return;
                case 59:
                    int var21 = var1.A.readInt();
                    int var32 = var1.A.readInt();
                    short var38 = var1.A.readShort();
                    String var41 = "";
                    short var44 = 0;
                    if (var38 == -1) {
                        var41 = var1.A.readUTF();
                    } else {
                        var44 = var1.A.readShort();
                    }

                    d9.P_d9().Z(var21, var32, var38, var41, var44);
                    return;
                case 60:
                    byte var20;
                    int[] var31 = new int[var20 = var1.A.readByte()];

                    for (int var37 = 0; var37 < var20; var37++) {
                        var31[var37] = var1.A.readByte();
                    }

                    d9.P_d9().g(var31);
                    vo.p();
                    return;
                case 78:
                    return;
                case 82:
                    int var19 = var1.A.readInt();
                    _p.K().F(var19);
                    return;
                case 84:
                    int var18 = var1.A.readInt();
                    short var30 = var1.A.readShort();
                    _p.K().R(var18, var30);
                    return;
                case 85:
                    int var17 = var1.A.readInt();
                    _p.K().H(var17);
                    return;
                case 86:
                    boolean var16 = var1.A.readBoolean();
                    String var29 = "";
                    if (!var16) {
                        var29 = var1.A.readUTF();
                    }

                    _p.K().v(var16, var29);
                    return;
                case 87:
                    int var15 = var1.A.readInt();
                    byte var28 = var1.A.readByte();
                    _p.K();
                    _p.b(var15, var28);
                    return;
                case 88:
                    int var14 = var1.A.readInt();
                    byte var27 = var1.A.readByte();
                    byte var36 = var1.A.readByte();
                    int var40 = var1.A.readInt();
                    short var43 = var1.A.readShort();
                    _p.K().j(var14, var27, var36, var40, var43);
                    return;
                case 91:
                    int var13 = var1.A.readInt();
                    short var26 = var1.A.readShort();
                    short var5 = var1.A.readShort();
                    byte var6;
                    byte[][] var7 = new byte[var6 = var1.A.readByte()][];

                    for (int var8 = 0; var8 < var6; var8++) {
                        short var9 = var1.A.readShort();
                        var7[var8] = new byte[var9];
                        var1.A.read(var7[var8]);
                    }

                    _p.K().E(var13, var26, var5, var7);
                    return;
                case 92:
                    if (d9.m_boolean = var1.A.readBoolean()) {
                        GameMidlet.a_m6.kV = var1.A.readShort();
                        return;
                    }

                    return;
                case 93:
                    int var3 = var1.A.readInt();
                    int var4 = var1.A.readInt();
                    d9.P_d9().s(var3, var4);
                    return;
            }
        } catch (Exception var11) {
            var11.printStackTrace();
        }
    }

    public static m6 s(hj var0) throws IOException {
        m6 var1;
        (var1 = new m6()).Y = var0.A.readInt();
        var1.Z(var0.A.readUTF());
        byte var2 = var0.A.readByte();

        for (int var3 = 0; var3 < var2; var3++) {
            var1.Q(new e(var0.A.readShort()));
        }

        var1.H = var1.V = var0.A.readShort();
        var1.G = var1.h_int = var0.A.readShort();
        var1.kl_byte = var0.A.readByte();
        var1.R = (byte)(100 - var0.A.readByte());
        var1.s_short = var0.A.readShort();
        var1.k4_short = var0.A.readShort();
        return var1;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
