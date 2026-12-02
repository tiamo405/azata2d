package vn.lapro;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Image;

public final class s9 extends el implements vz {
    private qb X = new qb();
    private static s9 m_s9;
    public tt h_tt;
    public static Vector I = new Vector();
    private static long e_long;

    public static s9 j() {
        if (m_s9 == null) {
            m_s9 = new s9();
        }

        return m_s9;
    }

    public final void W() {
        if (vo.GB != _t.A) {
            vo.s(cx.Bw, new wl(this));
        } else {
            vo.I(cx.Bw);
        }

        ti.Q();
    }

    public final void X() {
        vo.p();
        GameMidlet.a_int = 8;
        if (vo.GB != _t.A) {
            vo.s(cx.Bi, new e4());
        } else {
            vo.I(cx.Bi);
        }

        vo.j__m = null;
        _o.b__o = null;
        _f.S = null;
        kj.f_kj.v();
        if (dj.n().X.s_hm != null) {
            dj.n().X.s_hm.l();
        }

        t1.T();
        ti.Q();
    }

    public final void q(hj var1) {
        try {
            de.z(var1.Q);
            label985:
            switch (var1.Q) {
                case -107:
                    byte var64 = var1.z().readByte();
                    String var108 = null;
                    String[] var150 = null;
                    String[] var185 = null;
                    String[] var213 = null;
                    short[] var235 = null;
                    short[] var253 = null;
                    short[] var265 = null;
                    int[] var273 = null;
                    if (var64 == 0) {
                        var108 = var1.z().readUTF();
                        short var276;
                        var150 = new String[var276 = var1.z().readShort()];
                        var235 = new short[var276];
                        var185 = new String[var276];
                        var213 = new String[var276];
                        var253 = new short[var276];
                        var265 = new short[var276];

                        for (int var279 = 0; var279 < var276; var279++) {
                            var253[var279] = var1.z().readShort();
                            var235[var279] = var1.z().readShort();
                            var265[var279] = var1.z().readShort();
                            var150[var279] = var1.z().readUTF();
                            var185[var279] = var1.z().readUTF();
                            var213[var279] = var1.z().readUTF();
                        }
                    } else if (var64 == 1) {
                        var108 = var1.z().readUTF();
                        short var275;
                        var253 = new short[var275 = var1.z().readShort()];
                        var150 = new String[var275];
                        var235 = new short[var275];
                        var273 = new int[var275];
                        var213 = new String[var275];
                        var265 = new short[var275];
                        var185 = new String[var275];

                        for (int var278 = 0; var278 < var275; var278++) {
                            var253[var278] = var1.z().readShort();
                            var150[var278] = var1.z().readUTF();
                            var185[var278] = var1.z().readUTF();
                            var235[var278] = var1.z().readShort();
                            var265[var278] = var1.z().readShort();
                            var273[var278] = var1.z().readInt();
                            var213[var278] = var1.z().readUTF();
                        }
                    }

                    _o.d().x(var64, var108, var150, var235, var253, var185, var213, var273, var265);
                    return;
                case -106:
                case -104:
                case -100:
                case -95:
                case -91:
                case -86:
                case -79:
                case -76:
                case -75:
                case -73:
                case -72:
                case -71:
                case -69:
                case -68:
                case -67:
                case -66:
                case -65:
                case -61:
                case -57:
                case -56:
                case -55:
                case -46:
                case -45:
                case -44:
                case -43:
                case -41:
                case -40:
                case -39:
                case -37:
                case -34:
                case -32:
                case -31:
                case -30:
                case -29:
                case -28:
                case -27:
                case -26:
                case -20:
                case -18:
                case -16:
                case -15:
                case -14:
                case -13:
                case -11:
                case -5:
                case -4:
                case -3:
                case -2:
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                case 88:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                case 107:
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                case 115:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                case 121:
                default:
                    break;
                case -105:
                    byte var62 = var1.z().readByte();
                    Vector var105 = new Vector();

                    for (byte var145 = 0; var145 < var62; var145++) {
                        short var179 = var1.z().readShort();
                        String var209 = var1.z().readUTF();
                        var105.addElement(new l6(var209, new lr(var145), var179));
                    }

                    vo.p();
                    _6.w();
                    _6.i(var105);
                    break;
                case -103:
                    m6 var61 = m9.E(var1.z().readInt());
                    if (var1.z().readByte() == 0) {
                        var61.s_short = var1.z().readShort();
                    } else {
                        var61.k4_short = var1.z().readShort();
                    }
                    break;
                case -102:
                    int var60 = var1.z().readInt();
                    int var104 = var1.z().readInt();
                    m6 var144;
                    if (_l.l_boolean) {
                        var144 = _u.j(var60);
                    } else {
                        var144 = m9.E(var60);
                    }

                    if (var144 != null) {
                        var144.kQ[3] = var104;
                    }

                    return;
                case -101:
                    byte var59 = var1.z().readByte();
                    short var103 = var1.z().readShort();
                    if (var59 != 1) {
                        for (int var142 = 0; var142 < d9.I.size(); var142++) {
                            if (((mh)d9.I.elementAt(var142)).T == var103) {
                                d9.I.removeElementAt(var142);
                                break label985;
                            }
                        }
                    } else {
                        mh var143;
                        (var143 = new mh()).T = var103;
                        var143.i_String = var1.z().readUTF();
                        var143.t_int = var1.z().readShort();
                        var143.u_int = var1.z().readByte();
                        if (!d9.I.contains(var143)) {
                            d9.I.addElement(var143);
                        }

                        if (vo.GB == _z.C()) {
                            _z.C().h();
                        }

                        if (m9.u_mb != null) {
                            _k.D().q();
                        } else {
                            _k.D().r();
                        }
                    }
                    break;
                case -99:
                    byte var58 = var1.z().readByte();
                    byte var102 = var1.z().readByte();
                    Vector var141 = new Vector();

                    for (byte var177 = 0; var177 < var102; var177++) {
                        m6 var207;
                        (var207 = new m6()).Y = var1.z().readInt();
                        var207.Z(var1.z().readUTF());
                        byte var231 = var1.z().readByte();

                        for (byte var250 = 0; var250 < var231; var250++) {
                            var207.Q(new e(var1.z().readShort()));
                        }

                        var207.H = var1.z().readShort();
                        var207.G = var1.z().readShort();
                        var207.kl_byte = var1.z().readByte();
                        var207.R = (byte)(100 - var1.z().readByte());
                        var207.s_short = var1.z().readShort();
                        var231 = var1.z().readByte();
                        var207.kj_StringArr = new String[var231];

                        for (byte var251 = 0; var251 < var231; var251++) {
                            var207.kj_StringArr[var251] = var1.z().readUTF();
                        }

                        var141.addElement(var207);
                    }

                    short var178 = var1.z().readShort();
                    Vector var208 = null;
                    Vector var233 = null;
                    if (var178 > 0) {
                        var208 = F(var1);
                        var233 = S(var1);
                    }

                    d9.P_d9().t(var58, var141, var208, var233);
                    break;
                case -98:
                    short var57 = var1.z().readShort();
                    byte[] var101 = new byte[var1.z().readShort()];
                    var1.z().read(var101);
                    k9.J.put("" + var57, new qs(var101));
                    return;
                case -97:
                    byte[] var56 = new byte[var1.z().available()];
                    var1.z().read(var56);
                    wn var100 = (wn)k9.y(var56, true).elementAt(0);
                    k9.T.put("" + var100.n_short, var100);

                    for (int var140 = 0; var140 < m9.K.size(); var140++) {
                        mb var176;
                        if ((var176 = (mb)m9.K.elementAt(var140)).b_byte == 0) {
                            ((m6)var176).G();
                        }
                    }

                    return;
                case -96:
                    vo.p();
                    d9.P_d9();
                    d9.s();
                    _8.k().P();
                    _8.k().m_int = 0;
                    return;
                case -94:
                    byte var55 = var1.z().readByte();
                    byte[] var99 = new byte[var1.z().available()];
                    var1.z().read(var99);
                    vo.q_m9.M(var55, var99);
                    return;
                case -93:
                    byte var54 = var1.z().readByte();
                    byte var98 = var1.z().readByte();
                    var1.z().readShort();
                    byte var139 = var1.z().readByte();
                    byte[] var175 = new byte[var1.z().readShort()];
                    var1.z().read(var175);
                    short[] var206 = null;
                    byte var230;
                    if ((var230 = var1.z().readByte()) > 0) {
                        var206 = new short[var230];

                        for (byte var248 = 0; var248 < var230; var248++) {
                            var206[var248] = var1.z().readShort();
                        }
                    }

                    short var249 = var1.z().readShort();
                    Image var262 = null;
                    if (var249 > 0) {
                        byte[] var270 = new byte[var249];
                        var1.z().read(var270);
                        var262 = tn.N(var270);
                    }

                    short var271 = var1.z().readShort();
                    Vector var274 = null;
                    Vector var277 = null;
                    if (var271 > 0) {
                        var274 = F(var1);
                        var277 = S(var1);
                    }

                    d9.P_d9();
                    d9.F(var175, var54, var98, var139, var262, var206, var274, var277);
                    return;
                case -92:
                    var1.z().readByte();
                    var1.z().read(new byte[var1.z().readInt()]);
                    int var53 = var1.z().readInt();
                    var1.z().readByte();
                    byte[] var97 = new byte[var53];

                    for (int var137 = 0; var137 < var53; var137++) {
                        var97[var137] = var1.z().readByte();
                    }

                    byte var138 = var1.z().readByte();
                    Vector var174 = new Vector();

                    for (byte var205 = 0; var205 < var138; var205++) {
                        k5 var229 = new k5();
                        var1.z().readByte();
                        var229.M = var1.z().readShort();
                        var229.W = var1.z().readUTF();
                        var229.z_byte = var1.z().readByte();
                        var229.E = var1.z().readByte();
                        var174.addElement(var229);
                    }

                    _w.A = false;
                    _w.S().P();
                    m9.r_int = -1;
                    m9.e_int = -108;
                    m9.n_int = -1;
                    return;
                case -90:
                case -53:
                    this.X.y((byte)(var1.Q != -53 ? 1 : 0), var1.z().readByte(), var1.z().readUTF());
                    return;
                case -89:
                    _o.d().f(var1.z().readBoolean(), var1.z().readUTF());
                    return;
                case -88:
                    _o.d();
                    _o.p();
                    return;
                case -87:
                    short var52 = var1.z().readShort();
                    Vector var96 = new Vector();

                    for (short var135 = 0; var135 < var52; var135++) {
                        e var172;
                        (var172 = new e()).X = var1.z().readShort();
                        var172.I = var1.z().readByte();
                        var172.U = var1.z().readUTF();
                        var96.addElement(var172);
                    }

                    int var136 = var1.z().readInt();
                    byte var173 = var1.z().readByte();
                    short var204 = var1.z().readShort();
                    Vector var228 = new Vector();

                    for (short var247 = 0; var247 < var204; var247++) {
                        e var261;
                        (var261 = new e()).X = var1.z().readShort();
                        var261.I = var1.z().readByte();
                        var261.U = var1.z().readUTF();
                        var228.addElement(var261);
                    }

                    if (GameMidlet.a_int == 11) {
                        l_.g_Vector = var228;
                        eu.v().s(var173);
                    }

                    if (m9.r_int == 17) {
                        l_.l_Vector = var228;
                    }

                    l_.n_Vector = var96;
                    new StringBuffer().append("home container ").append(var136).append("  ").append((int)var173).toString();
                    _o.d().R(var96, var228, var136, var173);
                    return;
                case -85:
                    int var51 = var1.z().readInt();
                    byte var95 = var1.z().readByte();
                    Vector var134 = new Vector();

                    for (byte var171 = 0; var171 < var95; var171++) {
                        en var203 = new en();
                        var1.z().readByte();
                        var203.M = var1.z().readShort();
                        var203.T = var1.z().readShort();
                        var134.addElement(var203);
                    }

                    d9.P_d9();
                    d9.s(var51, var134);
                    return;
                case -84:
                    byte var50 = var1.z().readByte();
                    byte var94;
                    if ((var94 = var1.z().readByte()) != 5 && var94 != 2) {
                        if (var50 == 0) {
                            if (k9.t((short)var94) == null) {
                                sj.V().B((short)var94);
                            }

                            km var133;
                            (var133 = new km()).t_short = (short)var94;
                            var133.U = var1.z().readByte();
                            byte var170 = var1.z().readByte();
                            var133.p_short = (short)var170;
                            var133.x_short = (short)var170;
                            if (var133.U == 4) {
                                short var202 = var1.z().readShort();
                                byte var227 = var1.z().readByte();
                                if (vo.k_Vector.size() > 0) {
                                    for (int var245 = 0; var245 < vo.k_Vector.size(); var245++) {
                                        if (((k6)vo.k_Vector.elementAt(var245)).p_short == var94) {
                                            return;
                                        }
                                    }
                                }

                                ky var246;
                                (var246 = new ky(2, var202)).z_int = var227;
                                var246.p_short = (short)var94;
                                var246.x();
                                return;
                            }

                            var133.P = var1.z().readShort();
                            var133.V = var1.z().readByte();
                            if (var133.V == 1) {
                                var133.B = var1.z().readShort();
                            } else if (var133.V == 2) {
                                byte var201 = var1.z().readByte();
                                var133.q_shortArr = new short[var201];
                                var133.T = new short[var201];

                                for (byte var226 = 0; var226 < var201; var226++) {
                                    var133.q_shortArr[var226] = var1.z().readShort();
                                    var133.T[var226] = var1.z().readShort();
                                }
                            }

                            if (var133.U == 0) {
                                var133.H = var1.z().readInt();
                            } else {
                                var133.D = var1.z().readShort();
                                var133.b_short = var1.z().readShort();
                            }

                            d9.P_d9();
                            d9.w(var133);
                            return;
                        }

                        ea var132;
                        (var132 = new ea()).R = (short)var94;
                        byte[] var169 = new byte[var1.z().readShort()];
                        var1.z().read(var169);
                        var132.b_Image = tn.N(var169);
                        byte var200 = var1.z().readByte();
                        var132.t_ktArr = new kt[var200];

                        for (byte var224 = 0; var224 < var200; var224++) {
                            var132.t_ktArr[var224] = new kt();
                            var132.t_ktArr[var224].n_short = (short)var1.z().readByte();
                            var132.t_ktArr[var224].w_short = (short)var1.z().readByte();
                            var132.t_ktArr[var224].Z = (short)var1.z().readByte();
                            var132.t_ktArr[var224].p_short = (short)var1.z().readByte();
                            var132.t_ktArr[var224].U = (short)var1.z().readByte();
                        }

                        byte var225 = var1.z().readByte();
                        var132.u_hrArr = new hr[var225];

                        for (byte var243 = 0; var243 < var225; var243++) {
                            var132.u_hrArr[var243] = new hr();
                            byte var259 = var1.z().readByte();
                            var132.u_hrArr[var243].W = new short[var259];
                            var132.u_hrArr[var243].t_shortArr = new short[var259];
                            var132.u_hrArr[var243].Q = new byte[var259];

                            for (byte var269 = 0; var269 < var259; var269++) {
                                var132.u_hrArr[var243].W[var269] = (short)var1.z().readByte();
                                var132.u_hrArr[var243].t_shortArr[var269] = (short)var1.z().readByte();
                                var132.u_hrArr[var243].Q[var269] = var1.z().readByte();
                            }
                        }

                        byte var244 = var1.z().readByte();
                        var132.N = new byte[var244];

                        for (byte var260 = 0; var260 < var244; var260++) {
                            var132.N[var260] = var1.z().readByte();
                        }

                        k9.k_Vector.addElement(var132);
                        return;
                    }

                    return;
                case -83:
                    byte var49 = var1.z().readByte();
                    Vector var93 = new Vector();

                    for (byte var131 = 0; var131 < var49; var131++) {
                        mh var168;
                        (var168 = new mh()).T = var1.z().readShort();
                        var168.i_String = var1.z().readUTF();
                        var168.t_int = var1.z().readShort();
                        var93.addElement(var168);
                    }

                    d9.P_d9().a(var93);
                    return;
                case -82:
                    int var48 = var1.z().readInt();
                    short var92 = var1.z().readShort();
                    d9.P_d9();
                    d9.g(var48, var92);
                    return;
                case -81:
                    String var47 = var1.z().readUTF();
                    int var91 = 0;

                    for (int var129 = 0; var129 < var47.length(); var129++) {
                        if (var47.charAt(var129) == '-') {
                            var91++;
                        }
                    }

                    byte[] var130 = new byte[var1.z().available()];
                    var1.z().read(var130);
                    if (var91 != 2 && !var47.equals("friendlist")) {
                        _c.R__c().J(var130, var47);
                        vo.p();
                        return;
                    }

                    _c.d_Hashtable.put(var47, var130);
                    _c.R__c().Z(var47);
                    return;
                case -80:
                    short var46 = var1.z().readShort();
                    byte[] var90 = new byte[var1.z().readShort()];
                    var1.z().read(var90);
                    k9.L.put("" + var46, new qs(var90));
                    return;
                case -78:
                    byte var45 = var1.z().readByte();
                    int var89 = var1.z().readInt();
                    byte var128 = var1.z().readByte();
                    String var167 = var1.z().readUTF();
                    short var199;
                    if ((var199 = var1.z().readShort()) > 0) {
                        short[] var223 = new short[var199];
                        String[] var242 = new String[var199];
                        String[] var258 = null;
                        if (var45 == 1) {
                            var258 = new String[var199];
                        }

                        for (short var268 = 0; var268 < var199; var268++) {
                            var223[var268] = var1.z().readShort();
                            var242[var268] = var1.z().readUTF();
                            if (var45 == 1) {
                                var258[var268] = var1.z().readUTF();
                            }
                        }

                        d9.P_d9().U(var45, var128, var167, var223, var89, var242);
                    }

                    return;
                case -77:
                    int var44 = var1.z().readInt();
                    byte var88 = var1.z().readByte();
                    String var127 = var1.z().readUTF();
                    byte var166;
                    String[] var198 = new String[var166 = var1.z().readByte()];

                    for (byte var222 = 0; var222 < var166; var222++) {
                        var198[var222] = var1.z().readUTF();
                    }

                    if (_z.ah != vo.GB) {
                        d9.P_d9().l(var44, var88, var127, var198);
                    }

                    return;
                case -74:
                    m5 var43;
                    (var43 = new m5()).f_short = var1.z().readShort();
                    var43.H = 24 * var1.z().readByte();
                    var43.G = 24 * var1.z().readByte();
                    _o.d().r(var43);
                    return;
                case -70:
                    int var42 = var1.z().readInt();
                    byte var87 = (byte)(100 - var1.z().readByte());
                    d9.P_d9();
                    d9.M(var42, var87);
                    if (var42 == GameMidlet.a_m6.Y && m9.r_int == -1) {
                        vo.I(to.i_t6.Q("inGameNoti"));
                    }

                    return;
                case -64:
                    int var41 = var1.z().readInt();
                    short var86 = var1.z().readShort();
                    byte var126 = var1.z().readByte();
                    Vector var165 = new Vector();

                    for (byte var197 = 0; var197 < var126; var197++) {
                        qr var221;
                        (var221 = new qr()).Y = var1.z().readByte();
                        switch (var221.Y) {
                            case 1:
                                var221.i_short = var1.z().readShort();
                                byte var241;
                                if ((var241 = var1.z().readByte()) == -1) {
                                    var221.q_String = "(" + cx.G0 + ")";
                                    if (var41 == GameMidlet.a_m6.Y && var221.i_short == _h.x_short) {
                                        vo.V(cx.G0, GameMidlet.a_m6.H, GameMidlet.a_m6.G - 50, 1, -1);
                                        _h.L = false;
                                        wn var257 = k9.J(var221.i_short);
                                        vo.I("Chúc mừng bạn đã quay trúng vật phẩm " + var257.m_String + " vĩnh viễn" + "\nSố lần quay: " + _h.w_int);
                                    }
                                } else {
                                    var221.q_String = "(" + var241 + " " + cx.Gn + ")";
                                    if (var41 == GameMidlet.a_m6.Y && _h.mh_boolean) {
                                        if (var221.i_short != 445 && var221.i_short != 446) {
                                            sa.r().f(var221.i_short, 1);
                                        } else {
                                            vo.V(qu.c_StringArr[6], GameMidlet.a_m6.H, GameMidlet.a_m6.G - tn.W(20), 1, -1);
                                        }
                                    }
                                }
                                break;
                            case 2:
                                var221.D = var1.z().readInt();
                                break;
                            case 3:
                                var221.H = var1.z().readInt();
                                break;
                            case 4:
                                var221.C = var1.z().readInt();
                        }

                        var165.addElement(var221);
                    }

                    _h.W().Z(var41, var86, var165);
                    return;
                case -63:
                    m9.J(var1.z().readByte());
                    return;
                case -62:
                    _t.o().Hb.M(var1.z().readUTF());
                    _t.o().O();
                    break;
                case -60:
                    int var40 = var1.z().readInt();
                    byte var85 = var1.z().readByte();
                    String var125 = var1.z().readUTF();
                    byte var164 = var1.z().readByte();
                    byte[] var196 = null;
                    if (var1.z().available() > 0) {
                        var196 = new byte[var1.z().readShort()];
                        var1.z().read(var196);
                    }

                    if (f.r(var125)) {
                        return;
                    }

                    ca var220 = new ca(var40, var85);
                    if (var125.indexOf("nhập mã pin") != -1) {
                        vo.J.c(var125, var220, 1);
                    } else {
                        vo.J.c(var125, var220, var164);
                    }

                    if (var196 != null) {
                        Image var240;
                        if (u3.m(var240 = Image.createImage(var196, 0, var196.length), var220)) {
                            return;
                        }

                        vo.J.U(var240);
                    }

                    return;
                case -59:
                    if (vo.Gs == vo.Gv) {
                        vo.Gs = null;
                    }

                    if (vo.Gs != null) {
                        return;
                    }

                    int var39 = var1.z().readInt();
                    byte var84 = var1.z().readByte();
                    byte var124;
                    String[] var163 = new String[var124 = var1.z().readByte()];
                    short[] var195 = new short[var124];

                    for (byte var218 = 0; var218 < var124; var218++) {
                        var163[var218] = var1.z().readUTF();
                    }

                    if (var1.z().available() > 0) {
                        for (byte var219 = 0; var219 < var124; var219++) {
                            var195[var219] = var1.z().readShort();
                        }
                    }

                    if (var1.z().available() > 0) {
                        var1.z().readUTF();
                        var1.z().readUTF();
                        boolean[] var256 = new boolean[var124];

                        for (byte var267 = 0; var267 < var124; var267++) {
                            var256[var267] = var1.z().readBoolean();
                        }
                    }

                    this.X.N(var39, var84, var163);
                    return;
                case -58:
                    byte var38 = var1.z().readByte();
                    Hashtable var83 = new Hashtable();

                    for (byte var122 = 0; var122 < var38; var122++) {
                        short var161 = var1.z().readShort();
                        byte[] var192 = new byte[var1.z().readShort()];
                        var1.z().read(var192);
                        var83.put("" + var161, tn.N(var192));
                    }

                    String var123 = var1.z().readUTF();
                    String var162 = var1.z().readUTF();
                    if (var123.equals("Cá")) {
                        _p.zD++;
                        h_.I("Đã câu được một em cá!");
                        if (_p.S > 0) {
                            for (int var193 = 0; var193 < _p.o_intArr.length; var193++) {
                                sa.r().f(_p.o_intArr[var193], 1);
                            }
                        }

                        if (var162.toLowerCase().indexOf("cá mập") != -1) {
                            _p.A++;
                        }
                    }

                    new StringBuffer().append("CUSTOM_TAB: ").append(var123).toString();
                    new StringBuffer().append("CUSTOM_TAB111: ").append(var162).toString();
                    byte var194 = -1;
                    if (var1.z().available() > 0) {
                        var194 = var1.z().readByte();
                    }

                    if (var123.equals("Vật phẩm ẩn")) {
                        l_.L = var162;
                    }

                    if (ks.b(var123, var162)) {
                        return;
                    }

                    _1.G = null;
                    _1.Z().G(var83, var123, var162, var194);
                    _1.Z().A();
                    return;
                case -54:
                    String var37 = var1.z().readUTF();
                    String var82 = var1.z().readUTF();
                    String var121 = var1.z().readUTF();
                    vo.p();
                    if (var37.indexOf("6020") != -1) {
                        vo.I("Tên khoản có thể đăng ký\nCú pháp đăng ký:\n" + var82 + "\ngửi 6020");
                        return;
                    }

                    vo.U(var37, new w4(var82, var121));
                    break;
                case -52:
                    String var36 = var1.z().readUTF();
                    var1.z().readInt();
                    _t.o().R(var36);
                    return;
                case -51:
                    byte var35 = var1.z().readByte();
                    byte[] var81 = new byte[var1.z().available()];
                    var1.z().read(var81);
                    kj.f_kj.L(var81, var35);
                    return;
                case -50:
                    kj.f_kj.b(var1.z().readUTF(), var1.z().readByte());
                    return;
                case -49:
                    byte var34 = var1.z().readByte();
                    new StringBuffer().append("OPEN_SHOP: ").append((int)var34).toString();
                    String var80 = var1.z().readUTF();
                    short[] var120 = null;
                    short var160;
                    if ((var160 = var1.z().readShort()) > 0) {
                        var120 = new short[var160];

                        for (short var191 = 0; var191 < var160; var191++) {
                            var120[var191] = var1.z().readShort();
                        }
                    }

                    d9.P_d9().U((byte)0, var34, var80, var120, -1, null);
                    return;
                case -48:
                    int var33 = var1.z().readInt();
                    short var79 = var1.z().readShort();
                    d9.P_d9();
                    d9.E(var33, var79);
                    return;
                case -47:
                    Vector var32 = new Vector();
                    short var78 = var1.z().readShort();

                    for (short var119 = 0; var119 < var78; var119++) {
                        e var159;
                        (var159 = new e()).X = var1.z().readShort();
                        var159.I = var1.z().readByte();
                        var159.U = var1.z().readUTF();
                        var32.addElement(var159);
                    }

                    l_.n_Vector = var32;
                    d9.P_d9().E(var32);
                    return;
                case -42:
                    Vector var31 = new Vector();
                    byte var77 = var1.z().readByte();

                    for (byte var117 = 0; var117 < var77; var117++) {
                        uv var158 = new uv();
                        var1.z().readShort();
                        var158.y_String = var1.z().readUTF();
                        var158.I = var1.z().readUTF();
                        var158.q_String = var1.z().readUTF();
                        var158.O = var1.z().readUTF();
                        var158.u_String = var1.z().readUTF();
                        var158.J = new Vector();
                        byte var190 = var1.z().readByte();

                        for (byte var217 = 0; var217 < var190; var217++) {
                            ta var239;
                            (var239 = new ta()).A = var1.z().readByte();
                            var239.e_int = var1.z().readByte();
                            var239.X = var1.z().readByte();
                            var158.J.addElement(var239);
                        }

                        var31.addElement(var158);
                    }

                    for (byte var118 = 0; var118 < var77; var118++) {
                        ((uv)var31.elementAt(var118)).N = var1.z().readByte();
                    }

                    k9.f(var31);
                    return;
                case -38:
                    short var30 = var1.z().readShort();
                    int var76 = 0;
                    if (var30 != -1) {
                        var76 = var1.z().readInt();
                    }

                    GameMidlet.a_m6.Q(var1.z().readInt(), var1.z().readInt(), var1.z().readInt());
                    d9.P_d9();
                    d9.T(var30, var76);
                    return;
                case -36:
                    int var29 = var1.z().readInt();
                    short var75 = var1.z().readShort();
                    d9.P_d9();
                    d9.i(var29, var75);
                    return;
                case -35:
                    boolean var28 = var1.z().readBoolean();
                    _n.C();
                    _n.C();
                    _n.W(var28);
                    return;
                case -33:
                    int var27 = var1.z().readInt();
                    byte var74 = var1.z().readByte();
                    if (var27 != 0 && var74 != 1 && var74 == 2 && var74 == 5) {
                        GameMidlet.a_m6.L(GameMidlet.a_m6.kQ[3] + var27);
                        vo.V(var27 + "xeng", GameMidlet.a_m6.H, GameMidlet.a_m6.G, 0, -1);
                    }

                    GameMidlet.a_m6.Q(var1.z().readInt(), var1.z().readInt(), var1.z().readInt());
                    if (we.Q) {
                        we.K++;
                    }

                    return;
                case -25:
                    byte var26 = var1.z().readByte();
                    String var73 = null;
                    String var116 = null;
                    String var157 = null;
                    if (var26 == 2) {
                        var116 = var1.z().readUTF();
                        var157 = var1.z().readUTF();
                    } else {
                        var73 = var1.z().readUTF();
                    }

                    _w.S().o(var26, var73, var116, var157);
                    break;
                case -24:
                    short var25;
                    if ((var25 = var1.z().readShort()) != -1) {
                        var1.z().readInt();
                        var1.z().readByte();
                    }

                    String var72 = var1.z().readUTF();
                    int var115 = var1.z().readInt();
                    int var156 = var1.z().readInt();
                    int var189 = var1.z().readInt();
                    d9.P_d9();
                    d9.x(var25, var72, var115, var156, var189);
                    return;
                case -23:
                    Vector var24 = new Vector();

                    while (var1.z().available() > 0) {
                        ve var71;
                        (var71 = new ve()).x_String = var1.z().readUTF();
                        var71.T = var1.z().readUTF();
                        var1.z().readUTF();
                        var71.A = var1.z().readUTF();
                        var24.addElement(var71);
                    }

                    _y.d().u(var24);
                    _y.d().A(vo.GB);
                    vo.p();
                    return;
                case -22:
                    int var23 = var1.z().readInt();
                    cv var70;
                    (var70 = new cv()).z_short = (short)var1.z().readByte();
                    var70.O = var1.z().readByte();
                    var70.V = var1.z().readByte();
                    var70.i_byte = var1.z().readByte();
                    var70.C = var1.z().readByte();
                    var70.v_byte = var1.z().readByte();
                    var70.r_byte = var1.z().readByte();
                    m6 var114 = null;
                    int var153 = var1.z().readInt();
                    String var188 = "";
                    String var216 = "";
                    short var238 = 0;
                    byte var255 = 0;
                    byte var266 = 0;
                    short var12 = -1;
                    String var13 = "";
                    if (var153 != -1) {
                        (var114 = new m6()).Y = var153;
                        var114.Z(var1.z().readUTF());
                        byte var154 = var1.z().readByte();

                        for (byte var14 = 0; var14 < var154; var14++) {
                            var114.Q(new e(var1.z().readShort()));
                        }

                        var188 = var1.z().readUTF();
                        var238 = var1.z().readShort();
                        var255 = var1.z().readByte();
                        var266 = var1.z().readByte();
                        var216 = var1.z().readUTF();
                        if ((var12 = var1.z().readShort()) != -1) {
                            var13 = var1.z().readUTF();
                        }
                    }

                    if (var1.z().available() > 0) {
                        m6 var155 = GameMidlet.a_m6;
                        cv var280 = GameMidlet.a_cv;
                        short var15 = var1.z().readShort();
                        var70.z_short = var15;
                        var280.z_short = var15;
                        var155.kW = var15;
                    }

                    d9.P_d9().h(var23, var70, var114, var188, var238, var255, var266, var216, var12, var13);
                    return;
                case -21:
                    m6 var22;
                    (var22 = new m6()).Y = var1.z().readInt();
                    var22.S = var1.z().readUTF();
                    d9.P_d9().v(var22, var1.z().readUTF());
                    return;
                case -19:
                    m6 var21;
                    (var21 = new m6()).Y = var1.z().readInt();
                    var21.S = var1.z().readUTF();
                    boolean var69 = var1.z().readBoolean();
                    String var113 = var1.z().readUTF();
                    d9.P_d9();
                    d9.D(var69, var113);
                    return;
                case -17:
                    GameMidlet.a_byte = var1.z().readByte();
                    GameMidlet.a_String = var1.z().readUTF();
                    k9.U();
                    break;
                case -12:
                    _t.o().n(var1.z().readUTF(), var1.z().readUTF());
                    break;
                case -10:
                    v_.U(this, var1);
                    return;
                case -9:
                    vo.I(var1.z().readUTF());
                    return;
                case -8:
                    vo.B(var1.z().readUTF());
                    return;
                case -7:
                    this.X.k(var1.z().readUTF(), var1.z().readUTF());
                    return;
                case -6:
                    int var20 = var1.z().readInt();
                    String var68 = var1.z().readUTF();
                    String var112 = var1.z().readUTF();
                    if (var68.equals("admin")) {
                        if (vo.GB == _p.K() && var112.indexOf(qu.k_StringArr[1]) != -1) {
                            if (!dr.u().A) {
                                sa.r().f(2135, 1);
                            } else {
                                _p.q_int++;
                            }
                        } else if (GameMidlet.a_int == 3) {
                            if (var112.indexOf(qu.k_StringArr[0]) != -1) {
                                _d.s2_boolean = true;
                                if (e7.w_boolean && r.V) {
                                    e7.Q = true;
                                }
                            } else if (var112.indexOf(qu.k_StringArr[1]) != -1) {
                                if (!_d.s8_boolean) {
                                    _d.sE++;
                                } else {
                                    sa.r().f(2135, 1);
                                }
                            } else if (var112.indexOf(qu.k_StringArr[2]) != -1) {
                                if (!_d.sn_boolean) {
                                    _d.s4_int++;
                                } else {
                                    sa.r().f(2136, 1);
                                }
                            }
                        }
                    } else if (var68.equalsIgnoreCase(GameMidlet.a_m6.S)) {
                        return;
                    }

                    if (vo.GB != _f.l__f()) {
                        _j.D++;
                    }

                    _f.l__f().x(var20, var68, var112);
                    return;
                case -1:
                    qb.A(var1.z().readByte());
                    return;
                case 34:
                    if (var1.z().readInt() != -1) {
                        String var19 = var1.z().readUTF();
                        int var67 = var1.z().readInt();
                        var1.z().readShort();
                        int var111 = var1.z().readInt();
                        int var152 = var1.z().readInt();
                        int var187 = var1.z().readInt();
                        int var215 = var1.z().readInt();
                        int var237 = var1.z().readInt();
                        m6 var254;
                        (var254 = new m6()).G(var111);
                        vo.I(
                            cx.BU
                                + var19
                                + ". "
                                + cx.JK
                                + var67
                                + "$. Level: "
                                + var254.kW
                                + "+"
                                + var254.Q
                                + "%. "
                                + cx.BE
                                + ": "
                                + var152
                                + ". "
                                + cx.Ge
                                + ": "
                                + var187
                                + ". "
                                + cx.dq_String
                                + ": "
                                + var215
                                + ". "
                                + cx.Jb
                                + ": "
                                + var237
                        );
                    }

                    return;
                case 50:
                    if (this.h_tt == e2.j_e2 || this.h_tt == s1.v_s1 || this.h_tt == ez.Q) {
                        byte var18 = var1.z().readByte();
                        byte var66 = var1.z().readByte();
                        short var110 = 0;
                        short var151 = 0;
                        Vector var186 = new Vector();
                        if (var66 != -1 && var66 != -2) {
                            var110 = var1.z().readShort();
                            var151 = var1.z().readShort();
                            var186 = B(var1);
                        }

                        short var214 = var1.z().readShort();
                        Vector var236 = null;
                        Vector var10 = null;
                        if (var214 > 0) {
                            var236 = F(var1);
                            var10 = S(var1);
                        }

                        if (GameMidlet.a_int == 9) {
                            for (int var11 = 0; var11 < var186.size(); var11++) {
                                ((m6)var186.elementAt(var11)).k4_short = var1.z().readShort();
                            }
                        }

                        d9.P_d9().E(var18, var66, var110, var151, var186, var236, var10);
                        if (m9.r_int == 21) {
                            vo.GL = 0;
                            ez.u();
                            sj.V().w(0);
                            vo.e();
                        }
                    }
                    break;
                case 89:
                    byte var3 = var1.z().readByte();
                    new StringBuffer().append("DROP_PART: ").append((int)var3).append("    ").append(var1.z().available()).toString();
                    if (var3 == 0) {
                        byte var65 = var1.z().readByte();
                        short var109 = var1.z().readShort();
                        int var6 = var1.z().readInt();
                        int var7 = var1.z().readInt();
                        new StringBuffer()
                            .append("aaaaaa: ")
                            .append((int)var65)
                            .append("   ")
                            .append((int)var109)
                            .append("   ")
                            .append(var6)
                            .append("   ")
                            .append(var7)
                            .toString();
                        short var8 = var1.z().readShort();
                        short var9 = var1.z().readShort();
                        d9.P_d9();
                        d9.p(var65, var7, var109, var6, var8, var9);
                        return;
                    }

                    int var4 = var1.z().readInt();
                    int var5 = var1.z().readInt();
                    d9.P_d9();
                    d9.f(var4, var5);
                    return;
                case 122:
                    var1.z().readByte();
                    m9.q(var1.z().readByte(), var1.z().readByte(), var1.z().readShort(), var1.z().readShort());
                    return;
            }
        } catch (Exception var17) {
            var17.printStackTrace();
        }

        if (this.h_tt != null) {
            this.h_tt.C(var1);
        } else {
            try {
                new StringBuffer().append("cmd: ").append(var1.Q).toString();
                switch (var1.Q) {
                    case -5:
                        qb.K(var1.z().readUTF());
                    case -4:
                        _t.o().O();
                        (GameMidlet.a_m6 = new m6()).Y = var1.z().readInt();
                        byte var63 = var1.z().readByte();
                        GameMidlet.a_m6.kS = new Vector();

                        for (byte var106 = 0; var106 < var63; var106++) {
                            e var146;
                            (var146 = new e()).X = var1.z().readShort();
                            GameMidlet.a_m6.Q(var146);
                        }

                        GameMidlet.a_m6.n_byte = var1.z().readByte();
                        GameMidlet.a_cv.z_short = (short)var1.z().readByte();
                        GameMidlet.a_cv.O = var1.z().readByte();
                        int var107;
                        c4.R(var107 = var1.z().readInt());
                        GameMidlet.a_m6.g(var107);
                        GameMidlet.a_cv.V = var1.z().readByte();
                        GameMidlet.a_cv.i_byte = var1.z().readByte();
                        GameMidlet.a_cv.C = var1.z().readByte();
                        GameMidlet.a_cv.v_byte = var1.z().readByte();
                        GameMidlet.a_cv.r_byte = var1.z().readByte();
                        GameMidlet.a_m6.kQ[2] = var1.z().readInt();
                        GameMidlet.a_m6.kl_byte = var1.z().readByte();

                        for (int var147 = 0; var147 < GameMidlet.a_m6.kS.size(); var147++) {
                            e var180;
                            (var180 = (e)GameMidlet.a_m6.kS.elementAt(var147)).I = var1.z().readByte();
                            var180.U = var1.z().readUTF();
                        }

                        GameMidlet.a_m6.s_short = var1.z().readShort();
                        d9.L = new Vector();
                        byte var148 = var1.z().readByte();

                        for (byte var181 = 0; var181 < var148; var181++) {
                            mh var210;
                            (var210 = new mh()).i_String = var1.z().readUTF();
                            var210.t_int = var1.z().readShort();
                            d9.L.addElement(var210);
                        }

                        d9.I = new Vector();
                        var148 = var1.z().readByte();

                        for (byte var182 = 0; var182 < var148; var182++) {
                            mh var211;
                            (var211 = new mh()).T = var1.z().readShort();
                            var211.i_String = var1.z().readUTF();
                            var211.t_int = var1.z().readShort();
                            d9.I.addElement(var211);
                        }

                        d9.P_d9().r_boolean = var1.z().readBoolean();
                        if (var1.z().available() > 0) {
                            for (byte var183 = 0; var183 < var148; var183++) {
                                ((mh)d9.I.elementAt(var183)).u_int = var1.z().readByte();
                            }
                        }

                        if (var1.z().available() > 0) {
                            vo.b_int = var1.z().readByte();
                        }

                        m6 var184 = GameMidlet.a_m6;
                        cv var212 = GameMidlet.a_cv;
                        short var234 = var1.z().readShort();
                        var212.z_short = var234;
                        var184.kW = var234;
                        if (vo.b_int == 1 || vo.b_int == 2) {
                            cx.G8 = cx.d5_StringArr;
                        }

                        GameMidlet.a_m6.k4_short = var1.z().readShort();
                        if (var1.z().available() > 0) {
                            d9.x_boolean = var1.z().readBoolean();
                        }

                        if (d9.x_boolean) {
                            GameMidlet.a_m6.kQ[3] = var1.z().readInt();
                        }

                        d9.Tu = new Vector();
                        byte var252 = var1.z().readByte();

                        for (byte var263 = 0; var263 < var252; var263++) {
                            uh var272;
                            (var272 = new uh()).b_short = var1.z().readShort();
                            var272.L = var1.z().readUTF();
                            var272.F = var1.z().readShort();
                            var272.D = var1.z().readInt();
                            var272.f_byte = var1.z().readByte();
                            d9.Tu.addElement(var272);
                        }

                        GameMidlet.a_m6.b(var1.z().readInt());
                        GameMidlet.a_m6.k5_int = var1.z().readInt();
                        var1.z().readByte();
                        String var264 = var1.z().readUTF();
                        GameMidlet.a_m6.Z(var264);
                        new StringBuffer().append("money: ").append(GameMidlet.a_m6.kQ[2]).append("    ").append(var264).toString();
                        qb.J();
                        vo.B(o());
                        if (eu.v().Y(var264)) {
                            vo.I("You have activated the premium license");
                        }

                        w();
                }
            } catch (Exception var16) {
            }
        }
    }

    private static void w() {
        Vector var0 = new Vector();

        for (int var1 = 0; var1 < d9.I.size(); var1++) {
            mh var2 = (mh)d9.I.elementAt(var1);
            if (!var0.contains(var2)) {
                var0.addElement(var2);
            }
        }

        d9.I = var0;
    }

    private static String o() {
        try {
            return to.i_t6.Q("inGameNoti");
        } catch (kd var0) {
            return "Avatar 2X bản quyền thuộc về Teamobi, được mod lại bởi Trần Đức Huy và chia sẽ miễn phí tại http://lapro.vn.";
        }
    }

    public static Vector B(hj var0) {
        Vector var1 = new Vector();

        try {
            byte var2 = var0.A.readByte();

            for (byte var3 = 0; var3 < var2; var3++) {
                m6 var4;
                (var4 = new m6()).Y = var0.A.readInt();
                String var5 = var0.A.readUTF();
                var4.Z(var5);
                if (var4.Y > 2000000000) {
                    var5.equals(qu.Z[0]);
                    if (var5.equals(qu.Z[1])) {
                        c1.S = var4.Y;
                    }

                    if (var5.equals(qu.Z[2])) {
                        c1.d_int = var4.Y;
                    }

                    if (var5.equals(qu.Z[3])) {
                        _d.s1_int = var4.Y;
                    }

                    for (int var6 = 0; d9.T4.size() > 0 && var6 < d9.T4.size(); var6++) {
                        if (qu.E((String)d9.T4.elementAt(var6), mp.t_StringArr[1])[0].equalsIgnoreCase(var5.toLowerCase())) {
                            d9.T4.setElementAt(var5 + mp.t_StringArr[1] + var4.Y, var6);
                            d9.B();
                        }
                    }
                }

                byte var19 = var0.A.readByte();

                for (byte var7 = 0; var7 < var19; var7++) {
                    var4.Q(new e(var0.A.readShort()));
                }

                var4.H = var0.A.readShort();
                var4.G = var0.A.readShort();
                var4.kl_byte = var0.A.readByte();
                var1.addElement(var4);
            }

            for (byte var10 = 0; var10 < var2; var10++) {
                ((m6)var1.elementAt(var10)).r_byte = var0.A.readByte();
            }

            for (byte var11 = 0; var11 < var2; var11++) {
                ((m6)var1.elementAt(var11)).R = (byte)(100 - var0.A.readByte());
            }

            for (byte var12 = 0; var12 < var2; var12++) {
                ((m6)var1.elementAt(var12)).s_short = var0.A.readShort();
            }

            byte var13 = var0.A.readByte();

            for (byte var15 = 0; var15 < var13; var15++) {
                m0 var17;
                (var17 = new m0()).C = var0.A.readByte();
                var17.R = var0.A.readShort();
                var17.z_int = var0.A.readInt();
                var17.H = var0.A.readShort();
                var17.G = var0.A.readShort();
                var1.addElement(var17);
            }

            m9.x_Vector = null;
            var13 = 0;
            if (var0.A.available() > 0) {
                var13 = var0.A.readByte();
            }

            if (var13 > 0) {
                m9.x_Vector = new Vector();

                for (int var16 = 0; var16 < var13; var16++) {
                    ta var18;
                    (var18 = new ta()).A = var0.A.readShort();
                    var18.e_int = var0.A.readShort();
                    var18.X = var0.A.readShort();
                    var18.k_short = (short)var0.A.readByte();
                    m9.x_Vector.addElement(var18);
                }
            }
        } catch (IOException var9) {
            var9.printStackTrace();
        }

        return var1;
    }

    private static Vector S(hj var0) {
        try {
            byte var1 = var0.A.readByte();
            new StringBuffer().append("readMapItemaaaa: ").append((int)var1).toString();
            Vector var2 = new Vector();

            for (byte var3 = 0; var3 < var1; var3++) {
                m5 var4;
                (var4 = new m5()).u_int = var0.A.readByte();
                var4.f_short = (short)var0.A.readByte();
                var4.H = var0.A.readByte();
                var4.G = var0.A.readByte();
                var4.h_boolean = true;
                var2.addElement(var4);
            }

            return var2;
        } catch (Exception var6) {
            return null;
        }
    }

    private static Vector F(hj var0) {
        try {
            byte var1 = var0.A.readByte();
            Vector var2 = new Vector();
            new StringBuffer().append("size item: ").append((int)var1).toString();

            for (byte var3 = 0; var3 < var1; var3++) {
                v4 var4;
                (var4 = new v4()).S = (short)var0.A.readByte();
                var4.h_short = var0.A.readShort();
                var4.b_short = (short)var0.A.readByte();
                var4.A = var0.A.readShort();
                var4.c_short = var0.A.readShort();
                byte var5 = var0.A.readByte();
                var4.f_Vector = new Vector();

                for (byte var6 = 0; var6 < var5; var6++) {
                    ta var7;
                    (var7 = new ta()).e_int = var0.A.readByte();
                    var7.X = var0.A.readByte();
                    var4.f_Vector.addElement(var7);
                }

                var2.addElement(var4);
            }

            return var2;
        } catch (IOException var9) {
            return null;
        }
    }

    public static void F_void(hj var0) {
        try {
            int var1 = var0.A.readInt();
            short var2 = var0.A.readShort();
            short var3 = var0.A.readShort();
            byte var4 = var0.A.readByte();
            short var5 = 0;
            if (var0.A.available() > 0) {
                var5 = var0.A.readShort();
            }

            d9.P_d9();
            d9.s(var1, var2, var3, var4, var5);
        } catch (IOException var7) {
        }
    }

    public static void P(byte var0) {
        sa.r().W((byte)-17);

        try {
            sa.r().R.r_DataOutputStream.writeByte(GameMidlet.a_byte);
            sa.r().R.r_DataOutputStream.writeInt((int)(Runtime.getRuntime().totalMemory() / e_long));
            String var1;
            if ((var1 = System.getProperty("microedition.platform")) == null) {
                var1 = "null";
            }

            sa.r().R.r_DataOutputStream.writeUTF(var1);
            sa.r().R.r_DataOutputStream.writeInt(237263);
            sa.r().R.r_DataOutputStream.writeInt(vo.N);
            sa.r().R.r_DataOutputStream.writeInt(vo.m_int);
            sa.r().R.r_DataOutputStream.writeBoolean(vo.K);
            sa.r().R.r_DataOutputStream.writeByte(var0);
            sa.r().R.r_DataOutputStream.writeUTF("2.5.8");
            sa.r().R.r_DataOutputStream.writeUTF(_z.Q);
            sa.r().R.r_DataOutputStream.writeUTF(_w.c_String);
            sa.r().R.r_DataOutputStream.writeUTF(d9.t_String);
        } catch (IOException var3) {
            var3.printStackTrace();
        }

        sa.r().U();
    }

    public final void m(String var1, boolean var2) {
        qb var4 = this.X;
        if (var2) {
            vo.s(var1, new dy());
        } else {
            vo.I(var1);
        }
    }

    public static void W(hj var0) {
        try {
            int var1 = var0.A.readInt();
            String var4 = var0.A.readUTF();
            d9.P_d9();
            d9.y(var1, var4);
        } catch (IOException var3) {
        }
    }

    static {
        long var0 = 7687936915924195356L;
        long var10002 = 7687936915924196380L ^ var0;
        byte var10001 = -1;
        e_long = var10002;
        int[] var10000 = new int[]{50, 60, 70, 80, 90};
        var10000 = new int[]{30, 35, 40, 45};
        new Random();
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
