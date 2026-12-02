package vn.lapro;

import java.util.Vector;

public final class s7 extends el implements tt {
    public static s7 g_s7 = new s7();
    public tt C;
    public static _u m__u;

    public static void b() {
        s9.j().h_tt = g_s7;
    }

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case 6:
                    Vector var22 = new Vector();

                    while (var1.A.available() > 0) {
                        cu var31;
                        (var31 = new cu()).M = var1.A.readByte();
                        var31.H = var1.A.readByte();
                        var1.A.readByte();
                        var31.b_byte = var1.A.readByte();
                        var22.addElement(var31);
                    }

                    _i.d().d(var22);
                    _i.d().P();
                    vo.p();
                    return;
                case 7:
                    Vector var21 = new Vector();
                    byte var30 = var1.A.readByte();

                    while (var1.A.available() > 0) {
                        m var37;
                        (var37 = new m()).h_byte = var1.A.readByte();
                        int var42 = var1.A.readUnsignedByte();
                        var37.W = (byte)(var42 % 16);
                        var37.Y = (byte)(var42 / 16);
                        int var43 = var1.A.readUnsignedByte();
                        var37.L = (var43 & 1) != 0;
                        var37.y_boolean = (var43 & 2) != 0;
                        var37.k_int = var1.A.readInt();
                        var37.J = vo.b(var37.k_int) + cx.C();
                        var21.addElement(var37);
                    }

                    _g.c__g().q_byte = var30;
                    _g.c__g().K(var21);
                    _g.c__g().P();
                    _g.c__g().Q();
                    vo.p();
                    return;
                case 8:
                    try {
                        e7.X = 0L;
                        vo.GL = 0;
                        byte var20 = var1.A.readByte();
                        byte var29 = var1.A.readByte();
                        int var36 = var1.A.readInt();
                        int var41 = var1.A.readInt();
                        Vector var7 = new Vector();

                        while (var1.A.available() > 0) {
                            m6 var8;
                            (var8 = new m6()).Y = var1.A.readInt();
                            if (var8.Y == -1) {
                                var8.Z("");
                            } else {
                                if (var8.Y == GameMidlet.a_m6.Y) {
                                    var8 = GameMidlet.a_m6;
                                }

                                var8.Z(var1.A.readUTF());
                                var8.L(var1.A.readInt());
                                byte var9 = var1.A.readByte();

                                for (int var10 = 0; var10 < var9; var10++) {
                                    e var11 = new e(var1.A.readShort());
                                    if (var8.Y != GameMidlet.a_m6.Y) {
                                        var8.Q(var11);
                                    }
                                }

                                int var46 = var1.A.readInt();
                                var8.G(var46);
                                var8.g_boolean = var1.A.readBoolean();
                                var8.G(var46);
                                var8.L(var8.R());
                                var8.s_short = var1.A.readShort();
                            }

                            var7.addElement(var8);
                        }

                        m__u.Q(var20, var29, var36, var41, var7);
                        _3.f__3().E();
                        _3.f__3().Rp = true;
                        _u.Q3 = false;
                        int var44 = var7.size();

                        for (int var45 = 0; var45 < var44; var45++) {
                            m6 var47;
                            if ((var47 = (m6)var7.elementAt(var45)).Y == var36) {
                                var47.g_boolean = true;
                            }

                            if (var47.Y == GameMidlet.a_m6.Y) {
                                GameMidlet.a_m6.L(var47.R());
                            }
                        }

                        m__u.x();
                        m__u.P();
                        _3.f__3();
                        _3.Q();
                        vo.p();
                        vo.GL = 1;
                        return;
                    } catch (Exception var12) {
                        if (_u.a_boolean && _u.q_int == 2) {
                            m__u.Q(cx.dP);
                        }

                        _3.f__3().Rp = true;
                        vo.p();
                        vo.GL = 1;
                        return;
                    }
                case 9:
                    byte var19 = var1.A.readByte();
                    byte var28 = var1.A.readByte();
                    int var35 = var1.A.readInt();
                    String var40 = var1.A.readUTF();
                    if (_u.W(var19, var28)) {
                        _u.p(var35, var40);
                        return;
                    }
                    break;
                case 11:
                    byte var18 = var1.A.readByte();
                    byte var27 = var1.A.readByte();
                    int var34 = var1.A.readInt();
                    vo.Gs = null;
                    if (_u.W(var18, var27)) {
                        if (var34 == GameMidlet.a_m6.Y) {
                            vp var39 = new vp();
                            vo.s(cx.Gr, var39);
                            e7.i_boolean = true;
                            return;
                        }

                        _u.G.Z(var34);
                        return;
                    }
                    break;
                case 12:
                    m6 var17 = new m6();
                    byte var26 = var1.A.readByte();
                    var17.Y = var1.A.readInt();
                    var17.Z(var1.A.readUTF());
                    var17.L(var1.A.readInt());
                    byte var33 = var1.A.readByte();

                    for (int var38 = 0; var38 < var33; var38++) {
                        var17.Q(new e(var1.A.readShort()));
                    }

                    var17.r_byte = 0;
                    var17.G(var1.A.readInt());
                    var17.s_short = var1.A.readShort();
                    var17.g_boolean = false;
                    _3.f__3().Rp = true;
                    var17.g_boolean = false;
                    m__u.L(var26, var17);
                    return;
                case 14:
                    int var16 = var1.A.readInt();
                    int var25 = var1.A.readInt();
                    if (_u.a_boolean && _u.q_int == 2) {
                        m__u.Q(cx.dP);
                    }

                    _3.f__3().Rp = true;
                    _u.G.Z(var16);
                    _u.S(var25);
                    return;
                case 16:
                    int var15 = var1.A.readInt();
                    boolean var24 = var1.A.readBoolean();
                    if (var15 == GameMidlet.a_m6.Y) {
                        vo.p();
                    }

                    _u.v(var15, var24);
                    return;
                case 19:
                    byte var14 = var1.A.readByte();
                    byte var23 = var1.A.readByte();
                    int var32 = var1.A.readInt();
                    if (_u.W(var14, var23)) {
                        _u.H(var32);
                        return;
                    }
                    break;
                case 52:
                    var1.A.readByte();
                    var1.A.readByte();
                    int var3 = var1.A.readInt();
                    int var4 = var1.A.readInt();
                    String var5 = var1.A.readUTF();
                    m6 var6 = _u.j(var3);
                    if (var4 != 0 && var6 != null) {
                        var6.L(var6.R() + var4);
                        if (GameMidlet.a_m6.Y == var3) {
                            GameMidlet.a_m6.L(var6.R());
                        }

                        _u.p(var3, var5);
                        _u.G(var3, var4);
                        return;
                    }

                    return;
                case 61:
                    switch (var1.A.readByte()) {
                        case 3:
                            sm.y();
                            break;
                        case 7:
                            s4.y();
                            break;
                        case 21:
                            s_.k();
                            break;
                        case 22:
                            _u.q_int = 5;
                            _g.P = 2;
                            _i.C(3, _5.Nz == null ? (_5.Nz = new _5()) : _5.Nz);
                            if (i.M == null) {
                                i.M = new i();
                            }

                            g_s7.C = i.M;
                            break;
                        default:
                            return;
                    }

                    vo.a(cx.p_String);
                    sx.D().L();
                    return;
                default:
                    this.C.C(var1);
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
