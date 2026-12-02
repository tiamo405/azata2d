package vn.lapro;

import java.io.IOException;
import java.util.Vector;

public final class e2 extends el implements tt {
    public static e2 j_e2;

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case 51:
                    byte var47;
                    short[] var77 = new short[var47 = var1.z().readByte()];
                    short[] var91 = new short[var47];

                    for (int var100 = 0; var100 < var47; var100++) {
                        var77[var100] = var1.z().readShort();
                        var91[var100] = var1.z().readShort();
                    }

                    int var101 = var1.z().readInt();
                    int var105 = var1.z().readInt();
                    t1.f(var47, var91, var101, var105);
                    return;
                case 52:
                case 53:
                case 57:
                case 58:
                case 59:
                case 68:
                case 87:
                case 88:
                case 89:
                default:
                    return;
                case 54:
                    short var46 = var1.z().readShort();
                    short var76 = var1.z().readShort();
                    int var90;
                    byte[] var99 = new byte[var90 = var1.z().readUnsignedShort()];

                    for (int var104 = 0; var104 < var90; var104++) {
                        var99[var104] = var1.z().readByte();
                    }

                    t1.p(var46, var76, var99);
                    return;
                case 55:
                    byte[] var45 = new byte[var1.z().available()];
                    var1.z().read(var45);
                    t1.P(var45);
                    return;
                case 56:
                    byte[] var44 = new byte[var1.z().available()];
                    var1.z().read(var44);
                    t1.f(var44);
                    return;
                case 60:
                    byte var40 = var1.z().readByte();
                    Vector var75 = new Vector();
                    Vector var87 = new Vector();

                    for (int var95 = 0; var95 < var40; var95++) {
                        y var102;
                        (var102 = new y()).B = (short)var1.z().readByte();
                        var102.c_int = var1.z().readShort();
                        if (var102.B > 100) {
                            var87.addElement(var102);
                        } else {
                            var75.addElement(var102);
                        }
                    }

                    byte var96 = var1.z().readByte();
                    Vector var103 = new Vector();

                    for (int var106 = 0; var106 < var96; var106++) {
                        y var111;
                        (var111 = new y()).B = (short)var1.z().readByte();
                        var111.c_int = var1.z().readShort();
                        var103.addElement(var111);
                    }

                    GameMidlet.a_m6.kQ[0] = var1.z().readInt();
                    GameMidlet.a_m6.k3_short = (short)var1.z().readByte();
                    GameMidlet.a_m6.o_byte = var1.z().readByte();
                    byte var107 = var1.z().readByte();
                    Vector var112 = new Vector();

                    for (int var41 = 0; var41 < var107; var41++) {
                        y var88;
                        (var88 = new y()).B = var1.z().readShort();
                        var88.c_int = var1.z().readShort();
                        var112.addElement(var88);
                    }

                    var40 = var1.z().readByte();
                    var87 = new Vector();

                    for (int var97 = 0; var97 < var40; var97++) {
                        y var108;
                        (var108 = new y()).B = var1.z().readShort();
                        var108.c_int = var1.z().readShort();
                        var87.addElement(var108);
                    }

                    var96 = var1.z().readByte();
                    var1.z().readInt();
                    boolean var43 = var1.z().readBoolean();
                    GameMidlet.a_m6.k3_short = var1.z().readShort();
                    GameMidlet.a_m6.o_byte = var1.z().readByte();
                    var107 = var1.z().readByte();
                    var103.removeAllElements();

                    for (int var10 = 0; var10 < var107; var10++) {
                        y var11;
                        (var11 = new y()).B = var1.z().readShort();
                        var11.c_int = var1.z().readInt();
                        var103.addElement(var11);
                    }

                    var87.removeAllElements();
                    byte var113 = var1.z().readByte();

                    for (int var114 = 0; var114 < var113; var114++) {
                        y var110;
                        (var110 = new y()).B = var1.z().readShort();
                        new StringBuffer().append("pppppppp: ").append(var110.B).append("    ").append(var110.c_int).toString();
                        var110.c_int = var1.z().readInt();
                        var87.addElement(var110);
                    }

                    _6.w();
                    _6.x(var75, var103, var112, var87, var96, var43);
                    if (t1.I == 0 && t() && m9.r_int != 25) {
                        t1.N();
                        sr.S().B(25, 0);
                        _6.T();
                        _6.w().R(GameMidlet.a_m6.Y, false);
                        return;
                    }
                    break;
                case 61:
                    K(var1);
                    return;
                case 62:
                    y var39;
                    (var39 = new y()).B = var1.z().readShort();
                    var39.c_int = var1.z().readByte();
                    var1.z().readInt();
                    var1.z().readByte();
                    int var74 = var1.z().readInt();
                    int var86 = var1.z().readInt();
                    int var94 = var1.z().readInt();
                    _6.w();
                    _6.t(var39, var74, var86, var94);
                    return;
                case 63:
                    int var38 = var1.z().readInt();
                    int var73 = var1.z().readInt();
                    short var85 = var1.z().readShort();
                    _6.w().R(var38, var73, var85);
                    return;
                case 64:
                    var1.z().readInt();
                    byte var37 = var1.z().readByte();
                    byte var72 = var1.z().readByte();
                    _6.w().Z(var37, var72);
                    return;
                case 65:
                    var1.z().readByte();
                    short var36;
                    y var71;
                    if (_6.i(var36 = var1.z().readShort()) != null && (var71 = y.w(_6._2_Vector, var36)) != null) {
                        var71.c_int--;
                        if (var71.c_int <= 0) {
                            _6._2_Vector.removeElement(var71);
                            return;
                        }
                    }
                    break;
                case 66:
                    byte var35 = var1.z().readByte();
                    short var70 = var1.z().readShort();
                    _6.w();
                    _6.L(var35, var70);
                    return;
                case 67:
                    _6.w();
                    var1.z().readInt();
                    _6.X();
                    return;
                case 69:
                    _6.w();
                    _6.e(var1.z().readUTF());
                    return;
                case 70:
                    int var34 = var1.z().readInt();
                    int var69 = var1.z().readInt();
                    byte var84 = var1.z().readByte();
                    String var93 = var1.z().readUTF();
                    int var7 = var1.z().readInt();
                    int var8 = var1.z().readInt();
                    int var9 = var1.z().readInt();
                    _6.w();
                    _6.Z(var34, var69, var84, var93, var7, var8, var9);
                    return;
                case 71:
                    y var33;
                    (var33 = new y()).B = (short)var1.z().readByte();
                    var1.z().readInt();
                    var1.z().readByte();
                    int var68 = var1.z().readInt();
                    int var83 = var1.z().readInt();
                    int var92 = var1.z().readInt();
                    _6.w();
                    _6.t(var33, var68, var83, var92);
                    return;
                case 72:
                    byte var32 = var1.z().readByte();
                    String var67 = var1.z().readUTF();
                    _6.w().f(var32, var67);
                    return;
                case 73:
                    var1.z().readInt();
                    byte var31 = var1.z().readByte();
                    int var66 = var1.z().readInt();
                    _6.w();
                    _6.E(var31, var66);
                    return;
                case 74:
                    byte var30 = var1.z().readByte();
                    short var65 = var1.z().readShort();
                    _6.w();
                    _6.m((int)var30, (int)var65);
                    return;
                case 75:
                    int var29 = var1.z().readInt();
                    int var64 = var1.z().readInt();
                    GameMidlet.a_m6.g(var29);
                    GameMidlet.a_m6.kQ[1] = var64;
                    vo.I(var1.z().readUTF());
                    return;
                case 76:
                    s9.F_void(var1);
                    return;
                case 77:
                    s9.W(var1);
                    return;
                case 78:
                    if (t()) {
                        return;
                    }

                    byte var28 = var1.z().readByte();
                    mu var63;
                    (var63 = (mu)_6._h_Vector.elementAt(var28)).V = var1.z().readByte();
                    B(var63, var1);
                    _6.w().X(var28);
                    return;
                case 79:
                    if (t()) {
                        return;
                    }

                    byte var27 = var1.z().readByte();
                    byte var62;
                    if ((var62 = var1.z().readByte()) == -1) {
                        return;
                    }

                    mq var82;
                    (var82 = _6.o(var27)).A = var62;
                    p(var82, var1);
                    _6.w();
                    _6.a();
                    return;
                case 80:
                    if (var1.z().readByte() == 0) {
                        String var26 = var1.z().readUTF();
                        Vector var61;
                        (var61 = new Vector()).addElement(new li(cx.Gu, 3, _6._s__6));
                        var61.addElement(new li(cx.Ji, 4, _6._s__6));
                        var61.addElement(vo.Gp);
                        vo.b(var26, var61);
                        return;
                    }

                    var1.z().readByte();
                    var1.z().readInt();
                    int var25 = var1.z().readInt();
                    int var60 = var1.z().readInt();
                    int var81 = var1.z().readInt();
                    GameMidlet.a_m6.Q(var25, var60, var81);
                    vo.GL = 1;
                    _6.w().R(GameMidlet.a_m6.Y, true);
                    _6.x_boolean = true;
                    return;
                case 81:
                    if (var1.z().readByte() == 0) {
                        String var24 = var1.z().readUTF();
                        Vector var59;
                        (var59 = new Vector()).addElement(new li(cx.Gu, 5, _6._s__6));
                        var59.addElement(new li(cx.Ji, 6, _6._s__6));
                        var59.addElement(vo.Gp);
                        vo.b(var24, var59);
                        return;
                    }

                    var1.z().readByte();
                    var1.z().readInt();
                    vo.GL = 1;
                    new StringBuffer().append("UPDATE_FARM_FISH: ").append(var1.z().available()).toString();
                    int var23 = var1.z().readInt();
                    int var58 = var1.z().readInt();
                    int var80 = var1.z().readInt();
                    GameMidlet.a_m6.Q(var23, var58, var80);
                    _6.w().R(GameMidlet.a_m6.Y, true);
                    _6.x_boolean = true;
                    return;
                case 82:
                    short var22 = var1.z().readShort();
                    byte[] var57 = new byte[var1.z().readShort()];
                    var1.z().read(var57);
                    t1.A.put("" + var22, new qs(tn.N(var57)));
                    return;
                case 83:
                    if (var1.z().readBoolean()) {
                        _6.m_md.h_short = var1.z().readShort();
                        _6.m_md.X++;
                        return;
                    }
                    break;
                case 84:
                    if (var1.z().readByte() == 0) {
                        vo.h(var1.z().readUTF(), 7, _6._s__6);
                        return;
                    }

                    int var21 = var1.z().readInt();
                    short var56 = var1.z().readShort();
                    GameMidlet.a_m6.kQ[0] = GameMidlet.a_m6.kQ[0] - var21;
                    _6.m_md.x_int = var56 * 60;
                    _6.m_md.C = System.currentTimeMillis();
                    vo.j(-var21, GameMidlet.a_m6.H, GameMidlet.a_m6.G, -1);
                    return;
                case 85:
                    short var20 = var1.z().readShort();
                    short var55 = var1.z().readShort();
                    _6.w();
                    _6.m(var20, var55);
                    return;
                case 86:
                    if (var1.z().readByte() == 0) {
                        vo.h(var1.z().readUTF(), 8, _6._s__6);
                        return;
                    }

                    var1.z().readInt();
                    _6.m_md.h_short = var1.z().readShort();
                    _6.m_md.x_int = 0;
                    _6.m_md.X++;
                    int var19 = var1.z().readInt();
                    int var54 = var1.z().readInt();
                    GameMidlet.a_m6.Q(GameMidlet.a_m6.kQ[0], var19, var54);
                    return;
                case 90:
                    if (var1.z().readByte() == 0) {
                        String var18 = var1.z().readUTF();
                        Vector var53;
                        (var53 = new Vector()).addElement(new li(cx.Gu, 9, _6._s__6));
                        var53.addElement(new li(cx.Ji, 10, _6._s__6));
                        var53.addElement(vo.Gp);
                        vo.b(var18, var53);
                        return;
                    }

                    var1.z().readByte();
                    var1.z().readInt();
                    byte var17 = var1.z().readByte();
                    vo.I(var1.z().readUTF());
                    ((mu)_6._h_Vector.elementAt(var17)).j_byte++;
                    _6.w().K(_6._v_int, _6._h_Vector, _6._S, _6._x_byte, _6.S, _6.q_short, _6._U);
                    int var52 = var1.z().readInt();
                    int var79 = var1.z().readInt();
                    GameMidlet.a_m6.Q(GameMidlet.a_m6.kQ[0], var52, var79);
                    return;
                case 91:
                    short var16;
                    if ((var16 = var1.z().readShort()) == -1) {
                        _6.q_short = 0;
                    } else {
                        short var51 = var1.z().readShort();
                        _6.q_short = var16;
                        _6._U = var51 * 60;
                    }

                    vo.p();
                    return;
                case 92:
                    l var15;
                    e6 var50 = _6.i((var15 = t1.C(_6.q_short)).T);
                    y var78;
                    if ((var78 = _6.x(var15.T)) != null) {
                        var78.c_int++;
                    } else {
                        y var6;
                        (var6 = new y()).B = var15.T;
                        var6.c_int = 1;
                        _6._f_Vector.addElement(var6);
                    }

                    vo.u(0, _6._I, _6._5_int, var50.a_short);
                    _6.q_short = 0;
                    return;
                case 93:
                    if (var1.z().readByte() == 0) {
                        vo.h(var1.z().readUTF(), 11, _6._s__6);
                        return;
                    }

                    int var14 = var1.z().readInt();
                    GameMidlet.a_m6.kQ[2] = GameMidlet.a_m6.kQ[2] - var14;
                    _6._U = 0;
                    int var49 = var1.z().readInt();
                    int var5 = var1.z().readInt();
                    GameMidlet.a_m6.Q(GameMidlet.a_m6.kQ[0], var49, var5);
                    return;
                case 94:
                    if (var1.z().readByte() == 0) {
                        String var13 = var1.z().readUTF();
                        Vector var48;
                        (var48 = new Vector()).addElement(new li(cx.Gu, 13, _6._s__6));
                        var48.addElement(new li(cx.Ji, 14, _6._s__6));
                        var48.addElement(vo.Gp);
                        vo.b(var13, var48);
                        return;
                    }

                    byte var3 = var1.z().readByte();
                    int var4 = var1.z().readInt();
                    if (var3 == 1) {
                        GameMidlet.a_m6.kQ[0] = GameMidlet.a_m6.kQ[0] - var4;
                    } else {
                        GameMidlet.a_m6.kQ[2] = GameMidlet.a_m6.kQ[2] - var4;
                    }

                    var1.z().readInt();
                    _6._g_byte++;
                    vo.I(var1.z().readUTF());
                    _6.w().K(_6._v_int, _6._h_Vector, _6._S, _6._x_byte, _6.S, _6.q_short, _6._U);
                    return;
            }
        } catch (Exception var12) {
            var12.printStackTrace();
        }
    }

    private static boolean t() {
        return m9.r_int != 24 && m9.r_int != 53;
    }

    private static void B(mu var0, hj var1) throws IOException {
        short var2 = var1.A.readShort();
        _6.J(var0.B, var2, var0, null);
        var0.B = var2;
        var0.X = (long)(var0.B * 60);
        byte var5 = var1.A.readByte();
        _6.J(var0.C, var5, var0, null);
        var0.C = var5;
        var0.m_byte = var1.A.readByte();
        var0.T = var1.A.readBoolean();
        boolean var6 = var1.A.readBoolean();
        int var3 = -1;
        if (!var6 && var0.A) {
            var3 = 0;
        }

        var0.A = var6;
        boolean var4;
        if (!(var4 = var1.A.readBoolean()) && var0.y_boolean) {
            var3 = 9 * _9.j_int;
        }

        var0.y_boolean = var4;
        if (var3 >= 0) {
            vo.y(0, var0.x_int * m9.z_int + 11, var0.W * m9.z_int, tn.M(0, var3, 13 * _9.j_int, 9 * _9.j_int, _6.r_t.D), -1);
        }
    }

    private static void p(mq var0, hj var1) throws IOException {
        var0.E = var1.A.readInt();
        byte var2 = var1.A.readByte();
        _6.J(var0.K, var2, null, var0);
        var0.K = var2;
        var1.A.readByte();
        var0.I = var1.A.readByte();
        var0.R = var1.A.readBoolean();
        boolean var5 = var1.A.readBoolean();
        boolean var4 = var1.A.readBoolean();
        int var3 = -1;
        if (!var5 && var0.n_booleanArr[0]) {
            var3 = 0;
        }

        if (!var4 && var0.n_booleanArr[1]) {
            var3 = 13 * _9.j_int;
        }

        if (var3 >= 0) {
            vo.y(0, var0.H, var0.G - var0.p_short, tn.M(0, var3, 9 * _9.j_int, 13 * _9.j_int, _6.G.D), -1);
        }

        var0.n_booleanArr[0] = var5;
        var0.n_booleanArr[1] = var4;
    }

    private static void K(hj var0) throws IOException {
        int var1 = var0.A.readInt();
        Vector var2 = new Vector();
        Vector var3 = new Vector();
        byte var4 = 0;
        if (var1 != -1) {
            var4 = var0.A.readByte();

            for (int var5 = 0; var5 < var4; var5++) {
                mu var6;
                (var6 = new mu()).V = var0.A.readByte();
                if (var6.V == -1) {
                    var2.addElement(var6);
                } else {
                    B(var6, var0);
                    var2.addElement(var6);
                }
            }

            byte var10 = var0.A.readByte();
            if (m9.r_int != 24 || GameMidlet.a_m6.Y != var1) {
                mt.z_byte = 0;
                mw.g_byte = 0;
                mk.X = 0;
                _6._S.removeAllElements();
            }

            for (int var12 = 0; var12 < var10; var12++) {
                Object var7 = null;
                byte var8 = var0.A.readByte();
                int var9 = _6._S.size();
                if (m9.r_int == 24 && var9 != 0 && var9 == var10) {
                    _6.o(var12);
                    var7 = (mq)_6._S.elementAt(var12);
                } else {
                    ul var17 = t1.L(var8);
                    if (var8 != -1) {
                        switch (var17.Q) {
                            case 1:
                                var7 = new mk(var12, var8);
                                break;
                            case 2:
                                var7 = new mt(var12, var8);
                                break;
                            case 3:
                                var7 = new mw(var12, var8);
                                break;
                            case 4:
                                var7 = new mo(var12, var8);
                        }
                    }
                }

                if (var8 != -1 && var7 != null) {
                    ((mq)var7).A = var8;
                    p((mq)var7, var0);
                    var3.addElement(var7);
                }
            }
        }

        byte var11 = var0.A.readByte();
        byte var13 = var0.A.readByte();
        (_6.m_md = new md()).X = var0.A.readShort();
        _6.m_md.h_short = var0.A.readShort();
        _6.m_md.s_short = var0.A.readShort();
        _6.m_md.o_short = var0.A.readShort();
        var0.A.readShort();
        var0.A.readShort();
        _6.m_md.x_int = var0.A.readShort() * 60;
        _6.m_md.C = System.currentTimeMillis();

        for (int var14 = 0; var14 < var4; var14++) {
            ((mu)var2.elementAt(var14)).j_byte = var0.A.readByte();
        }

        short var15 = 0;
        int var16 = 0;
        if (var0.A.available() > 0) {
            var15 = var0.A.readShort();
            var16 = var0.A.readShort() * 60;
        }

        _6.w().K(var1, var2, var3, var11, var13, var15, var16);
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
