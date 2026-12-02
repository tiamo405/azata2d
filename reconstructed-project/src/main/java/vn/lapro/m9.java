package vn.lapro;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class m9 {
    public static int r_int = -1;
    public static Image U;
    public static t C;
    public static short[] d_shortArr;
    public static short h_short;
    public static short Q;
    public static short[] A;
    public static byte[] G = new byte[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 3, 3, 3, 3, 3, 2, -1, -1, -1, 0, 0, 0, 2, 2};
    public static int z_int = 24;
    public static byte s_byte = 0;
    public static byte O = -1;
    public static Vector i_Vector = new Vector();
    public static Vector K = new Vector();
    public static Vector F = new Vector();
    public static Vector x_Vector;
    private static int N = 0;
    private ta[] p_taArr;
    private static Vector v9_Vector = new Vector();
    private static int[] W = new int[]{15853390, 15006199, 8183509, 12254198};
    public static mb u_mb;
    public static li b_li;
    public static Image v_Image;
    private static t R;
    private static int[] H = new int[]{6143735, 21};
    public static int E;
    public static int f_int = -1;
    private static int v0_int = -1;
    public static ta g_ta;
    public static Vector c_Vector;
    public static Vector a_Vector;
    public static Vector S;
    public static int P = -1;
    private static th k_th = new th();
    private boolean w_boolean;
    private static int Y;
    private static int o_int;
    public static int B = -1;
    public static int y_int = 3;
    public static int T = -1;
    public static int m_int = -1;
    private mb X;
    private mb l_mb;
    private mb D;
    private int Z;
    private int L;
    private int J;
    private static int j_int = 0;
    private static byte q_byte;
    public static int e_int = 0;
    public static int n_int = -1;
    public static Vector V;
    public static Vector M;
    public static int I = -1;
    public static int t_int = -1;
    private static long db_long;

    public m9() {
        b_li = new li(cx.JF, new ck());
        N = tn.W(3);
        z_int = 24;
        cs.F("/effect.av");
        cs.r("den");
        v_Image = cs.r("s0");
        if (vo.K) {
            if (vo.O == 0) {
                R = new t(cs.r("focus"), 21 * _9.j_int, 15 * _9.j_int);
            } else {
                R = new t(cs.r("focus"), 32 * _9.j_int, 11 * _9.j_int);
            }

            g_ta = new ta();
        }

        cs.V();
    }

    public final void U() {
        if (_z.C() != vo.GB && vo.K) {
            if (vo.Gs != null || vo.E != null || vo.j__m != null) {
                return;
            }

            if (vo.g(0, 0, vo.N, vo.m_int)) {
                int var1 = vo.u();
                int var2 = vo.Z();
                if (vo.r_boolean) {
                    vo.r_boolean = false;
                    Y = qq.W().u_int;
                    o_int = qq.W().g_int;
                    this.w_boolean = true;
                }

                if (this.w_boolean) {
                    if (vo.W && (tn.h(var1) > 20 || tn.h(var2) > 20)) {
                        qq.W().j_int = Y + var1;
                        qq.W().c_int = o_int + var2;
                        qq.W().X(qq.W().j_int + vo.f_int, qq.W().c_int + vo.V);
                        qq.W().A = System.currentTimeMillis() / db_long;
                    }

                    if (vo.G8) {
                        vo.G8 = false;
                        this.w_boolean = false;
                        if (tn.h(var1) < 10 && tn.h(var2) < 10 && !d9.T5) {
                            g_ta.e_int = vo.u_int + qq.W().u_int;
                            g_ta.X = vo.D + qq.W().g_int;
                            if (g_ta.X < 0) {
                                g_ta.X = 0;
                            }

                            GameMidlet.a_m6.x_ta = g_ta;
                            GameMidlet.a_m6.K();
                        }
                    }
                }
            }
        }
    }

    public final void r() {
        try {
            qq.W().D();
            if ((vo.O == 0 || vo.GB != _k.D()) && K.size() > 0) {
                for (int var1 = 0; var1 < K.size(); var1++) {
                    ((mb)K.elementAt(var1)).S();
                }

                c(K);
            }

            if (F.size() > 0) {
                c(F);

                for (int var8 = 0; var8 < F.size(); var8++) {
                    ((mb)F.elementAt(var8)).S();
                }
            }

            if (i_Vector.size() > 0) {
                for (int var9 = 0; var9 < i_Vector.size(); var9++) {
                    ((mb)i_Vector.elementAt(var9)).S();
                }
            }

            if (this.p_taArr != null) {
                for (int var10 = 0; var10 < this.p_taArr.length; var10++) {
                    this.p_taArr[var10].e_int--;
                    if (this.p_taArr[var10].e_int < qq.W().u_int - 100) {
                        this.p_taArr[var10].e_int = qq.W().u_int + vo.N + 30 + tn.W(10) * 50;
                        this.p_taArr[var10].X = -110 - tn.W(6) * 10;
                    }
                }
            }

            if (vo.v_int % 4 == 2
                && !_6.Z
                && (r_int != 24 || vo.O == 0)
                && _6.Q == -1
                && !_6._H
                && _q.Ip != vo.GB
                && r_int != -1
                && vo.GB != _k.c__k
                && vo.j__m == null) {
                if (u_mb == null) {
                    int var11 = 0;

                    while (var11 < K.size() && !q_boolean(var11)) {
                        var11++;
                    }
                } else if (tn.h(u_mb.H - GameMidlet.a_m6.H) / z_int >= (u_mb.b_byte == 7 ? y_int << 1 : y_int)
                    || tn.h(u_mb.G - GameMidlet.a_m6.G) / z_int >= (u_mb.b_byte == 7 ? y_int << 1 : y_int)) {
                    u_mb = null;
                    d9.TM = null;
                }
            }

            if (th.i_boolean) {
                k_th.d();
            }

            if (S != null) {
                for (int var12 = 0; var12 < S.size(); var12++) {
                    km var2;
                    if (k9.t((var2 = (km)S.elementAt(var12)).t_short) != null) {
                        if (var2.U == 0) {
                            m6 var3;
                            if ((var3 = E(var2.H)) == null) {
                                S.removeElement(var2);
                                continue;
                            }

                            var2.D = (short)var3.H;
                            var2.b_short = (short)var3.G;
                        }

                        if (var2.p_short == var2.x_short) {
                            var2.p_short = 0;
                            my var15;
                            (var15 = new my()).I = var2.t_short;
                            var15.v_int = var2.H;
                            var15.n_byte = var2.U;
                            switch (var2.V) {
                                case 0:
                                    var15.H = var2.D;
                                    var15.G = var2.b_short;
                                    break;
                                case 1:
                                    int var4 = tn.W(var2.B);
                                    int var5 = tn.W(360);
                                    int var6 = var4 * tn.L(tn.G(var5)) >> 10;
                                    var4 = -(var4 * tn.V(tn.G(var5))) >> 10;
                                    var15.H = var2.D;
                                    var15.G = var2.b_short;
                                    var15.L = (short)var6;
                                    var15.e_short = (short)var4;
                                    break;
                                case 2:
                                    var15.H = var2.D;
                                    var15.G = var2.b_short;
                                    if (var2.U == 0) {
                                        var15.L = var2.q_shortArr[var2.A];
                                        var15.e_short = var2.T[var2.A];
                                    } else {
                                        var15.H = var15.H + var2.q_shortArr[var2.A];
                                        var15.G = var15.G + var2.T[var2.A];
                                    }
                            }

                            var2.s_short++;
                            var2.A++;
                            if (var2.q_shortArr != null && var2.A >= var2.q_shortArr.length) {
                                var2.A = 0;
                            }

                            if (var2.P != -1 && var2.s_short >= var2.P) {
                                S.removeElement(var2);
                            }

                            switch (var2.U) {
                                case 0:
                                    K.addElement(var15);
                                    K = c(K);
                                    break;
                                case 1:
                                    i_Vector.addElement(var15);
                                    i_Vector = c(i_Vector);
                                    break;
                                case 2:
                                    if (c_Vector == null) {
                                        c_Vector = new Vector();
                                    }

                                    c_Vector.addElement(var15);
                                    break;
                                case 3:
                                    if (a_Vector == null) {
                                        a_Vector = new Vector();
                                    }

                                    a_Vector.addElement(var15);
                            }
                        }

                        var2.p_short++;
                    }
                }
            }

            if (c_Vector != null) {
                for (int var13 = 0; var13 < c_Vector.size(); var13++) {
                    ((my)c_Vector.elementAt(var13)).S();
                }
            }

            if (a_Vector != null) {
                for (int var14 = 0; var14 < a_Vector.size(); var14++) {
                    ((my)a_Vector.elementAt(var14)).S();
                }
            }

            if (R != null && B != -1 && GameMidlet.a_m6.y_int > 0) {
                g_ta.A++;
                if (g_ta.A >= 10) {
                    g_ta.A = 0;
                }
            }

            if (++j_int >= 6) {
                j_int = 0;
            }
        } catch (Exception var7) {
        }
    }

    public static void t() {
        if (u_mb != null) {
            int var0 = 0;
            int var1 = K.size();

            for (int var2 = 0; var2 < var1; var2++) {
                mb var3;
                if ((var3 = (mb)K.elementAt(var2)).b_byte != 4 && var3 == u_mb) {
                    var0 = var2;
                    break;
                }
            }

            u_mb = null;
            int var4 = var0 + 1;

            while (var4 < var1 && !q_boolean(var4)) {
                var4++;
            }

            if (u_mb == null) {
                var4 = 0;

                while (var4 <= var0 && !q_boolean(var4)) {
                    var4++;
                }
            }
        }
    }

    private static boolean q_boolean(int var0) {
        mb var1;
        if ((var1 = (mb)K.elementAt(var0)).b_byte != 4
            && var1 != GameMidlet.a_m6
            && var1.b_byte != 6
            && Math.abs(var1.H - GameMidlet.a_m6.H) / z_int < (var1.b_byte == 7 ? y_int << 1 : y_int)
            && Math.abs(var1.G - GameMidlet.a_m6.G) / z_int < (var1.b_byte == 7 ? y_int << 1 : y_int)) {
            if (var1.b_byte != 0 || !((m6)var1).Z) {
                u_mb = var1;
            }

            if (var1.b_byte == 0 && !((m6)var1).Z) {
                d9.TM = (m6)K.elementAt(var0);
            }

            return true;
        } else {
            return false;
        }
    }

    public static boolean u_boolean(int var0) {
        return var0 >= -125 && var0 < 0
            ? true
            : var0 == -1
                || var0 == 108
                || var0 == 109
                || var0 == 57
                || var0 == 62
                || var0 == 0
                || var0 == 1
                || var0 == 2
                || var0 == 3
                || var0 == 4
                || var0 == 5
                || var0 == 6
                || var0 == 7
                || var0 == 8
                || var0 == 12
                || var0 == 11
                || var0 == 14
                || var0 == 15
                || var0 == 16
                || var0 == 13
                || var0 == 25
                || var0 == 24
                || var0 == 52
                || var0 == 53
                || var0 == 9
                || var0 == 58
                || var0 == 63
                || var0 == 59
                || var0 == 64
                || var0 == 56
                || var0 == 21
                || var0 == 68
                || var0 == 69
                || var0 == 70
                || var0 == 17
                || var0 == 18
                || var0 == 51
                || var0 == 71
                || var0 == 95
                || var0 == 96
                || var0 == 107
                || var0 == 10
                || var0 == 19;
    }

    public static boolean w(int var0) {
        return var0 >= -125 && var0 < 0
            ? true
            : var0 == 55
                || var0 == 93
                || var0 == 78
                || var0 == 89
                || var0 == 27
                || var0 == 28
                || var0 == 29
                || var0 == 84
                || var0 == 85
                || var0 == 86
                || var0 == 83
                || var0 == 87
                || var0 == 54
                || var0 == 67
                || var0 == 81
                || var0 == 71
                || var0 == 79
                || var0 == 92
                || var0 == 52
                || var0 == 94
                || var0 == 95
                || var0 == 96
                || var0 == 97
                || var0 == 98
                || var0 == 100
                || var0 == 103
                || var0 == 101
                || var0 == 104
                || var0 == 23;
    }

    public static boolean M(int var0) {
        return var0 >= -125 && var0 < 0
            ? true
            : var0 == 55
                || var0 == 93
                || var0 == 78
                || var0 == 89
                || var0 == 27
                || var0 == 28
                || var0 == 29
                || var0 == 84
                || var0 == 85
                || var0 == 86
                || var0 == 83
                || var0 == 87
                || var0 == 54
                || var0 == 71
                || var0 == 52
                || var0 == 94
                || var0 == 95
                || var0 == 96
                || var0 == 97
                || var0 == 98
                || var0 == 100
                || var0 == 103
                || var0 == 101
                || var0 == 104
                || var0 == 23;
    }

    private void W() {
        vo.U(cx.JH, new dw());
    }

    public final boolean H(int var1, int var2) {
        int var3 = u(var1, var2);
        if ((vo.Gx == null || d4.t(var3)) && var3 != -2) {
            switch (var3) {
                case -1:
                    d9.P_d9();
                    d9.s();
                    if (r_int == 25) {
                        _6.w();
                    }

                    if (U != null) {
                        k_th.b((byte)-1);
                    } else {
                        d9.P_d9().a();
                    }
                    break;
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 11:
                case 13:
                case 14:
                case 15:
                case 16:
                case 18:
                    d9.P_d9();
                    d9.s();
                    sr.S().B(var3, -1);
                    break;
                case 9:
                    this.W();
                    break;
                case 10:
                    vo.e();
                    d9.P_d9();
                    d9.s();
                    f_int = -1;
                    sr.S().B(10, -1);
                    break;
                case 12:
                    this.W();
                    break;
                case 17:
                    this.W();
                    break;
                case 19:
                    vo.e();
                    d9.P_d9();
                    d9.s();
                    f_int = -1;
                    sr.S().B(19, -1);
                    break;
                case 20:
                    sa.r().m((short)0);
                    vo.e();
                    break;
                case 21:
                    _o.d().J_void();
                    break;
                case 22:
                case 26:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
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
                case 50:
                case 51:
                case 60:
                case 61:
                case 65:
                case 66:
                case 67:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 79:
                case 80:
                case 81:
                case 82:
                case 88:
                case 90:
                case 91:
                case 92:
                case 99:
                case 102:
                case 105:
                case 106:
                default:
                    if (var3 >= -125 && var3 < 0) {
                        vo.e();
                        n_int = var3;
                        sa.r().m((short)(var3 - -125));
                        break;
                    }

                    if (!GameMidlet.a_m6.D && var2 / z_int == 0 && var3 == 88) {
                        if (d9.m_boolean) {
                            GameMidlet.a_m6.D = true;
                        } else {
                            sr var15 = sr.S();
                            if (!d9.u_boolean) {
                                d9.u_boolean = true;
                                var15.W((byte)92);
                                var15.U();
                            }
                        }
                    }

                    return false;
                case 23:
                    sa.r().D(9);
                    vo.e();
                    break;
                case 24:
                    if (_6._h_Vector != null && _6._v_int == GameMidlet.a_m6.Y) {
                        _6.w().K(_6._v_int, _6._h_Vector, _6._S, _6._x_byte, _6.S, _6.q_short, _6._U);
                    } else {
                        vo.e();
                        _6.w().R(GameMidlet.a_m6.Y, true);
                    }
                    break;
                case 25:
                    _6.w().M();
                    break;
                case 27:
                case 56:
                    if (r_int != 18 && r_int != 109 && r_int != 108) {
                        d9.P_d9().q();
                    }
                    break;
                case 28:
                    _6.w().L();
                    break;
                case 29:
                    vo.e();
                    sr.S().S(d9.Td);
                    break;
                case 52:
                    _6.w().b();
                    break;
                case 53:
                    _6.w();
                    _6.A();
                    break;
                case 54:
                    return _p.K().i(var1, var2);
                case 55:
                    vo.e();
                    sa var14;
                    (var14 = sa.r()).W((byte)-23);
                    var14.U();
                    break;
                case 57:
                    d9.P_d9();
                    d9.s();
                    d9.P_d9().P((byte)1);
                    break;
                case 58:
                    d9.P_d9().P((byte)2);
                    break;
                case 59:
                    d9.P_d9().P((byte)3);
                    break;
                case 62:
                    d9.P_d9();
                    d9.s();
                    d9.P_d9().P((byte)6);
                    break;
                case 63:
                    d9.P_d9().P((byte)7);
                    break;
                case 64:
                    d9.P_d9().P((byte)8);
                    break;
                case 68:
                case 69:
                case 70:
                    d9.P_d9();
                    d9.V(var3 - 67);
                    break;
                case 71:
                    vo.e();
                    sa.r().M((byte)-1);
                    break;
                case 78:
                    d9.P_d9().l(cx.Gg, 5);
                    break;
                case 83:
                    var1 /= z_int;
                    var3 = var2 / z_int;
                    var2 = var1;
                    if (k9.q_Vector != null) {
                        for (int var12 = 0; var12 < k9.q_Vector.size(); var12++) {
                            uv var20 = (uv)k9.q_Vector.elementAt(var12);

                            for (int var5 = 0; var5 < var20.J.size(); var5++) {
                                ta var6;
                                if ((var6 = (ta)var20.J.elementAt(var5)).e_int == var2 && var6.X == var3 && r_int + 1 == var6.A) {
                                    Vector var13;
                                    (var13 = new Vector()).addElement(new li(cx.Jr, new wv(var20)));
                                    var13.addElement(new li(cx.dp_String, new h8()));
                                    vo.b(var20.I, var13);
                                    return true;
                                }
                            }
                        }
                    }
                    break;
                case 84:
                    _6.w().f((byte)2);
                    break;
                case 85:
                    _6.w().f((byte)3);
                    break;
                case 86:
                    var1 = d(var1, var2);
                    var2 = d(mt.x_ta.e_int, mt.x_ta.X);
                    _6.w();
                    _6.j(2, var1 - var2, _6._r_Vector);
                    break;
                case 87:
                    var1 = d(var1, var2);
                    var2 = d(mk.s_ta.e_int, mk.s_ta.X);
                    _6.w();
                    _6.j(1, var1 - var2, _6.W);
                    break;
                case 89:
                    byte var8;
                    if (r_int == 108 || r_int == 109) {
                        var8 = 1;
                    } else if (r_int == 13) {
                        var8 = 2;
                    } else {
                        var8 = 3;
                    }

                    sa.r().C(var8);
                    vo.e();
                    break;
                case 93:
                    d9.P_d9().l(cx.Gg, 4);
                    break;
                case 94:
                    sa.r().C(4);
                    vo.e();
                    break;
                case 95:
                    vo.e();
                    _6.O = GameMidlet.a_m6.H;
                    _6._D = GameMidlet.a_m6.G;
                    ep.u().T(0, 0);
                    break;
                case 96:
                    vo.e();
                    _6.O = GameMidlet.a_m6.H;
                    _6._D = GameMidlet.a_m6.G;
                    ep.u().U(0, 0);
                    break;
                case 97:
                    _6.w().R_void();
                    break;
                case 98:
                    _6.w().G();
                    break;
                case 100:
                    d9.P_d9();
                    d9.W(5);
                    break;
                case 101:
                    d9.P_d9();
                    d9.W(6);
                    break;
                case 103:
                    d9.P_d9();
                    d9.W(3);
                    break;
                case 104:
                    d9.P_d9();
                    d9.W(4);
                    break;
                case 107:
                    vo.e();
                    d9.TW = r_int;
                    sa.r().D(12);
                    break;
                case 108:
                case 109:
                    T = GameMidlet.a_m6.H;
                    m_int = GameMidlet.a_m6.G;
                    vo.e();
                    d9.T6 = 1;
                    sa.r().m((short)4);
                    break;
                case 110:
                    vo.e();
                    sj.V().c(GameMidlet.a_m6.Y);
                    break;
                case 111:
                    vo.e();
                    sa var4;
                    (var4 = sa.r()).W((byte)-105);
                    var4.U();
                    break;
                case 112:
                    if (GameMidlet.a_m6.w_byte != 14) {
                        _o.d().d_int = GameMidlet.a_m6.G;
                        if ((var1 = var1 / z_int * z_int + z_int / 2 + 1) < GameMidlet.a_m6.H) {
                            _o.d().w_int = var1 + z_int;
                        } else {
                            _o.d().w_int = var1 - z_int;
                        }

                        GameMidlet.a_m6.f(var1, var2 / z_int * z_int + 5);
                        d9.P_d9();
                        d9.b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r_byte, GameMidlet.a_m6.kV);
                        GameMidlet.a_m6.Z((byte)14);
                        sj.V().N(14);
                    }
            }

            return true;
        } else {
            return false;
        }
    }

    public static void h(Graphics var0) {
        if (a_Vector != null) {
            for (int var1 = 0; var1 < a_Vector.size(); var1++) {
                ((my)a_Vector.elementAt(var1)).V(var0);
            }
        }
    }

    public final void U(Graphics var1) {
        vo.U(var1);
        vo.U(var1);
        var1.translate(-qq.W().u_int, -qq.W().g_int);
        this.Y(var1);
    }

    public final void Y(Graphics var1) {
        if (U == null) {
            var1.setColor(1);
            var1.fillRect(qq.W().u_int, qq.W().g_int, vo.N, vo.m_int);
        } else {
            var1.setColor(E);
            var1.fillRect(qq.W().u_int, qq.W().g_int, vo.N, vo.m_int);
            int var2 = qq.W().u_int * 30 / 210;
            int var3 = (qq.W().u_int - var2) / (96 * _9.j_int);
            int var4 = -(94 - z_int + z_int / 2) * _9.j_int;
            if (r_int == 107) {
                var4 += 41 * _9.j_int;
            }

            for (int var5 = var3; var5 <= var3 + vo.N / (96 * _9.j_int) + 1; var5++) {
                var1.drawImage(U, var2 + var5 * 96 * _9.j_int, var4, 0);
            }

            if (x_Vector != null) {
                for (int var12 = 0; var12 < x_Vector.size(); var12++) {
                    ta var6 = (ta)x_Vector.elementAt(var12);
                    int var7 = qq.W().u_int * (30 + var6.k_short * 3) / 210;
                    k9.J(var1, var6.A, var6.e_int + var7, var6.X, 33);
                }
            }

            int var13;
            if ((var13 = v9_Vector.size()) > 0) {
                for (int var15 = 0; var15 < var13; var15++) {
                    ta var20 = (ta)v9_Vector.elementAt(var15);
                    var1.setColor(W[var20.A]);
                    var1.fillRect(var20.e_int + var2, var20.X, 1, 1);
                }
            }

            if (this.p_taArr != null) {
                for (int var16 = 0; var16 < this.p_taArr.length; var16++) {
                    var1.drawImage(_w.wq_ImageArr[0], this.p_taArr[var16].e_int, this.p_taArr[var16].X, 0);
                }
            }

            if (vo.k_Vector.size() > 0) {
                for (int var17 = 0; var17 < vo.k_Vector.size(); var17++) {
                    vo.k_Vector.elementAt(var17);
                }
            }

            if (c_Vector != null) {
                for (int var18 = 0; var18 < c_Vector.size(); var18++) {
                    ((my)c_Vector.elementAt(var18)).V(var1);
                }
            }

            if (vo.N > h_short * z_int) {
                var1.setColor(0);
                var1.fillRect(qq.W().u_int, qq.W().g_int, -qq.W().u_int, vo.m_int);
                var1.fillRect(h_short * z_int * _9.j_int, qq.W().g_int, -qq.W().u_int, vo.m_int);
            }
        }

        int var9;
        if ((var9 = (qq.W().u_int + vo.N) / z_int + 1) > h_short) {
            var9 = h_short;
        }

        int var10;
        if ((var10 = (qq.W().g_int + vo.m_int) / z_int + 1) > Q) {
            var10 = Q;
        }

        int var11;
        if ((var11 = qq.W().u_int / (z_int * _9.j_int)) < 0) {
            var11 = 0;
        }

        for (int var14 = 0; var14 < var10; var14++) {
            for (int var19 = var11; var19 < var9; var19++) {
                short var21;
                t tiles = C; // disconnect thread (d9.X) may null C mid-paint
                if (tiles != null && (var21 = d_shortArr[var14 * h_short + var19]) != -1) {
                    int var8 = var21 / tiles.b_int;
                    tiles.h(var8, var21 % tiles.b_int, var19 * z_int * _9.j_int, var14 * z_int * _9.j_int, var1);
                }
            }
        }

        if (R != null && B != -1 && GameMidlet.a_m6.y_int > 0) {
            R.H(g_ta.A / 2, g_ta.e_int, g_ta.X, B, 3, var1);
        }
    }

    public final void m(Graphics var1) {
        this.Z = 0;
        this.L = 0;
        this.J = 0;

        while (this.Z < K.size() || this.L < i_Vector.size() || this.J < F.size()) {
            this.X = this.l_mb = this.D = null;
            if (this.Z < K.size()) {
                this.X = (mb)K.elementAt(this.Z);
            }

            if (this.L < i_Vector.size()) {
                this.l_mb = (mb)i_Vector.elementAt(this.L);
            }

            if (this.J < F.size()) {
                this.D = (mg)F.elementAt(this.J);
            }

            if (this.X == null || this.l_mb != null && this.X.G >= this.l_mb.G || this.D != null && this.X.G >= this.D.G) {
                if (this.l_mb == null || this.D != null && this.l_mb.G >= this.D.G) {
                    if (this.D != null) {
                        this.D.V(var1);
                        this.J++;
                    }
                } else {
                    this.l_mb.V(var1);
                    this.L++;
                }
            } else {
                this.X.V(var1);
                this.Z++;
            }
        }

        if (vo.O == 0 && u_mb != null) {
            var1.drawImage(d9.l_Image, u_mb.H * _9.j_int, (u_mb.G - (u_mb.b_byte == 7 ? 10 : u_mb.p_short)) * _9.j_int - j_int / 2, 3);
        }

        if (th.i_boolean) {
            k_th.G(var1);
        }
    }

    private static void i() {
        v9_Vector.removeAllElements();
        if (s_byte != 0 && N != 0 && O == -1) {
            if (r_int != 9 && r_int != 12) {
                int var2 = tn.W(vo.N / 10);

                for (int var3 = 0; var3 < var2; var3++) {
                    v9_Vector.addElement(new ta(tn.W(h_short * z_int), -(38 + tn.W(vo.V)), tn.W(4)));
                }

                return;
            }

            int var0 = tn.W(vo.N / 10);

            for (int var1 = 0; var1 < var0; var1++) {
                v9_Vector.addElement(new ta(tn.W(h_short * z_int), -(98 + tn.W(vo.V)), tn.W(4)));
            }
        }
    }

    public static InputStream u(int var0) {
        cs.h_cs = new cs("/a.clazz");
        String var3 = "" + var0;
        byte[] var4 = cs.h_cs.b(var3);
        ByteArrayInputStream var1 = null;
        if (var4 != null) {
            try {
                var1 = new ByteArrayInputStream(var4);
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return var1;
    }

    public final void X(int var1) {
        if (w9.g().O_boolean()) {
            vo.GL = 0;
            vo.p();
        }

        if (vo.Gx != null) {
            vo.Gx = null;
        }

        vo.n_vo.f();
        GameMidlet.a_m6.y_int = 0;
        P = -1;
        b_li.R = cx.JF;
        vo.k_Vector.removeAllElements();
        GameMidlet.a_m6.Z = false;
        th.i_boolean = false;
        qq.n_boolean = false;
        GameMidlet.a_m6.B((byte)0);
        A();
        d9.S.removeAllElements();
        u_mb = null;
        d9.TM = null;
        int var2;
        if ((var2 = Calendar.getInstance().get(11)) < 18 && var2 >= 6) {
            s_byte = 0;
        } else {
            s_byte = 1;
        }

        E = H[s_byte];
        if ((var2 = var1 - 1) == 107 || var2 >= 0 && var2 < G.length && G[var2] != -1) {
            if (var2 == 107 || v0_int != G[var2] || f_int != s_byte) {
                byte var3;
                if (var2 == 107) {
                    var3 = 0;
                } else {
                    var3 = G[var2];
                }

                v0_int = var3;
                cs.F("/bg.av");
                Image var4 = cs.r(String.valueOf((int)var3) + s_byte);
                Image var5 = cs.r(String.valueOf(s_byte));
                Graphics var10 = (U = Image.createImage(96 * _9.j_int, 96 * _9.j_int)).getGraphics();
                w1.f(0, 0, 96 * _9.j_int, 10 * _9.j_int, H[s_byte], var10);
                var10.drawImage(var5, 0, 69 * _9.j_int, 36);
                var10.drawImage(var4, 0, 96 * _9.j_int, 36);
                cs.V();
            }
        } else {
            v0_int = -1;
            U = null;
        }

        if (f_int != s_byte || C == null) {
            if (var2 == 19) {
                try {
                    f_int = -1;
                    C = new t(Image.createImage(cx.s() + "/wedding.png"), z_int * _9.j_int, z_int * _9.j_int);
                } catch (IOException var8) {
                    var8.printStackTrace();
                }
            } else if (var2 != 107) {
                z_int = 24;
                f_int = s_byte;
                InputStream var11 = tn.J(cx.s() + "/data/h" + s_byte);
                InputStream var14 = tn.J(cx.s() + "/data/data");

                try {
                    byte[] var16 = new byte[var11.available()];
                    var11.read(var16);
                    byte[] var12 = new byte[var14.available()];
                    var14.read(var12);
                    C = new t(Image.createImage(cx.s() + "/data.png"), z_int * _9.j_int, z_int * _9.j_int);
                } catch (IOException var7) {
                    var7.printStackTrace();
                }
            } else {
                try {
                    z_int = 12;
                    f_int = -1;
                    C = new t(Image.createImage(cx.s() + "/tileDuaXe.png"), z_int * _9.j_int, z_int * _9.j_int);
                } catch (IOException var6) {
                    var6.printStackTrace();
                }
            }
        }

        InputStream var13;
        if ((var13 = u(var1)) != null) {
            Q = 8;
            switch (var2) {
                case 9:
                    Q = 8;
                    break;
                case 10:
                    Q = 9;
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 22:
                case 23:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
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
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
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
                case 89:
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
                case 102:
                case 105:
                case 106:
                default:
                    break;
                case 17:
                    Q = 6;
                    break;
                case 18:
                    Q = 10;
                    break;
                case 19:
                    Q = 13;
                    break;
                case 20:
                case 57:
                case 58:
                case 59:
                case 62:
                case 63:
                case 64:
                case 100:
                case 101:
                case 103:
                case 104:
                case 109:
                    Q = 11;
                    break;
                case 21:
                    Q = 7;
                    break;
                case 25:
                    Q = 7;
                    break;
                case 60:
                case 61:
                case 65:
                    Q = 5;
                    break;
                case 107:
                    Q = 16;
                    break;
                case 108:
                    Q = 8;
            }
        }

        v(var13, var1, true);
        r_int = var2;
        new StringBuffer().append("index: ").append(r_int).toString();
        if (O != -1 && r_int < G.length && G[r_int] != -1) {
            ky var15 = new ky(O, 0);
            vo.k_Vector.addElement(var15);
        }

        this.O();
        i();
        if (w9.g().O_boolean() && GameMidlet.a_m6.kS != null) {
            M(GameMidlet.a_m6);
        }

        if (vo.GL == 0) {
            vo.GL = 1;
        }

        System.gc();
    }

    public static void v(InputStream var0, int var1, boolean var2) {
        short var4 = 0;
        byte var5 = 0;
        byte var6 = 0;
        byte var7 = 0;
        byte var8 = 0;
        byte var9 = 0;
        boolean var3 = false;
        byte var10 = 0;
        byte var11 = 0;
        byte var12 = 0;
        byte var13 = 0;
        byte var14 = 0;
        byte var15 = 0;
        byte var16 = 0;
        byte var17 = 0;
        byte var18 = 0;
        byte var19 = 0;
        byte var20 = 0;
        byte var21 = 0;
        byte var22 = 0;
        byte var23 = 0;
        byte var24 = 0;
        byte var25 = 0;
        byte var26 = 0;
        byte var27 = 0;
        byte var28 = 0;
        byte var29 = 0;
        byte var30 = 0;
        byte var31 = 0;
        byte var32 = 0;
        byte var33 = 0;
        byte var34 = 0;
        byte var35 = 0;
        byte var36 = 0;
        byte var37 = 0;
        byte var38 = 0;
        byte var39 = 0;
        byte var40 = 0;
        byte var41 = 0;
        byte var42 = 0;
        int var43 = 0;
        byte var44 = 0;
        q_byte = 0;
        byte[] var45 = new byte[13];

        try {
            if (var0 != null) {
                h_short = (short)(var0.available() / Q);
                d_shortArr = new short[Q * h_short];
            }

            if (var2) {
                A = new short[Q * h_short];
            }

            for (int var46 = 0; var46 < Q * h_short; var46++) {
                if (var0 != null) {
                    d_shortArr[var46] = (short)var0.read();
                    if (d_shortArr[var46] == 255) {
                        d_shortArr[var46] = -1;
                    }
                }
            }

            if (var1 - 1 == 19) {
                d9.Tz = new Vector();

                for (int var60 = 0; var60 < d_shortArr.length; var60++) {
                    if (d_shortArr[var60] < 32) {
                        A[var60] = 80;
                    } else {
                        A[var60] = 88;
                    }

                    if (d_shortArr[var60] == 65) {
                        A[var60] = 10;
                        d_shortArr[var60] = 1;
                        if (var43 == 1) {
                            d_shortArr[var60] = 16;
                            GameMidlet.a_m6.H = GameMidlet.a_m6.V = V(var60) + z_int;
                            GameMidlet.a_m6.G = GameMidlet.a_m6.h_int = q(var60) + 12;
                            Y(cx.BN, V(var60) + z_int / 2, q(var60) + 12);
                        }

                        var43++;
                    } else if (d_shortArr[var60] == 27) {
                        ta var47;
                        (var47 = new ta()).e_int = V(var60);
                        var47.X = q(var60);
                        var47.j_short = (short)((5 - d9.Tz.size() % 6 << 1) + d9.Tz.size() / 6);
                        d9.Tz.addElement(var47);
                    }
                }

                m6 var61;
                m6 var10000 = var61 = new m6();
                var10000.H = var10000.V = 26 * z_int;
                var61.G = var61.h_int = 8 * z_int + z_int / 2;
                var61.S = "chu hon";
                var61.Y = -100;
                var61.Q(new e((short)2480));
                var61.r_byte = var61.T = 2;
                K.addElement(var61);
            } else if (var1 - 1 == 107) {
                for (int var62 = 0; var62 < Q * h_short; var62++) {
                    if (d_shortArr[var62] == 61 && tn.W(2) == 1) {
                        m6 var65 = new m6();
                        m6 var52 = (m6)_q.x().I4.elementAt(tn.W(_q.x().I4.size()));
                        var65.kS = var52.kS;
                        var65.H = var65.V = V(var62) + 12;
                        var65.G = var65.h_int = q(var62) + 12;
                        var65.w_byte = 2;
                        var65.b_byte = 9;
                        K.addElement(var65);
                    }

                    if (d_shortArr[var62] == 59) {
                        mv var66 = new mv(1084, V(var62) + z_int, q(var62));
                        i_Vector.addElement(var66);
                    } else if (d_shortArr[var62] == 60) {
                        mv var67 = new mv(1085, V(var62) + z_int, q(var62));
                        i_Vector.addElement(var67);
                    }
                }
            } else {
                for (int var63 = 0; var63 < Q * h_short; var63++) {
                    label699: {
                        if (d_shortArr[var63] != -4) {
                            if (d_shortArr[var63] == -5) {
                                A[var63] = 88;
                                break label699;
                            }

                            if (d_shortArr[var63] == -3 || d_shortArr[var63] == -6) {
                                break label699;
                            }

                            if (d_shortArr[var63] >= 120 && d_shortArr[var63] <= 123) {
                                A[var63] = 80;
                            } else if (d_shortArr[var63] >= 114 && d_shortArr[var63] <= 119) {
                                A[var63] = 80;
                            } else if (d_shortArr[var63] == 67 || d_shortArr[var63] == 85) {
                                A[var63] = 92;
                            } else if (d_shortArr[var63] >= 20 && d_shortArr[var63] <= 23) {
                                A[var63] = 79;
                            } else if (d_shortArr[var63] < 7) {
                                A[var63] = 80;
                            } else {
                                A[var63] = 88;
                            }

                            if (d_shortArr[var63] >= 44 && d_shortArr[var63] <= 55) {
                                A[var63] = 80;
                            }

                            if (d_shortArr[var63] == 62
                                && var1 - 1 != 62
                                && var1 - 1 != 101
                                && var1 - 1 != 104
                                && var1 - 1 != 103
                                && var1 - 1 != 100
                                && var1 - 1 != 101) {
                                A[var63] = 56;
                            }

                            if (d_shortArr[var63] != 111 && d_shortArr[var63] != 112) {
                                break label699;
                            }
                        }

                        A[var63] = 80;
                    }

                    if (var0 != null || GameMidlet.a_int != 11) {
                        switch (d_shortArr[var63]) {
                            case -1:
                                A[var63] = 88;
                                break;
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
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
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
                            case 50:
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
                            case 64:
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
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 99:
                            case 100:
                            case 101:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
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
                            case 122:
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                            case 146:
                            case 154:
                            case 168:
                            case 169:
                            case 170:
                            case 171:
                            default:
                                var37 = 0;
                                var27 = 0;
                                break;
                            case 24:
                            case 25:
                            case 26:
                                if (var2) {
                                    G(845, V(var63) + 11, q(var63));
                                }
                                break;
                            case 27:
                                if (var2) {
                                    G(844, V(var63) + 11, q(var63) + 1);
                                }
                                break;
                            case 28:
                                if (var2) {
                                    if (!w9.g().O_boolean()) {
                                        d_shortArr[var63] = 4;
                                    } else {
                                        G(0, V(var63) + z_int / 2, q(var63) + z_int - 2);
                                    }
                                }
                                break;
                            case 63:
                            case 65:
                                if (var1 - 1 != 101 && var1 - 1 != 104 && var1 - 1 != 103 && var1 - 1 != 100 && var1 - 1 != 101) {
                                    A[var63] = 56;
                                    Y(var63, var25++, 0);
                                    if (var1 - 1 == 57 || var1 - 1 == 62) {
                                        Y(cx.BN, V(var63) - 12, q(var63) + 12);
                                    } else if (var1 - 1 != 58 && var1 - 1 != 63) {
                                        Y(cx.BN, V(var63) - 12, q(var63) + 12);
                                    } else {
                                        Y(cx.BN, V(var63) + 12, q(var63) + 36);
                                    }
                                }
                                break;
                            case 97:
                                A[var63] = 54;
                                break;
                            case 98:
                                A[var63] = 29;
                                z(846, var63);
                                if (var1 - 1 == 108 || var1 - 1 == 109) {
                                    d_shortArr[var63] = 56;
                                }
                                break;
                            case 102:
                                A[var63] = 92;
                                _u.b_Vector.addElement(new ta(V(var63) + z_int / 2, q(var63) + z_int));
                                ta var68 = new ta(-20, q(var63) + z_int);
                                if (var28 % 2 == (var1 == 66 ? 0 : 1)) {
                                    var68.e_int = (vo.N + 20) / _9.j_int;
                                }

                                _u.c_Vector.addElement(var68);
                                var28++;
                                break;
                            case 110:
                                _6.c_ta = new ta(V(var63) - z_int + 8, q(var63) - 2);
                                G(847, V(var63) + 11, q(var63));
                                break;
                            case 127:
                                if (var34 == 0) {
                                    G(830, V(var63) + 36, q(var63) + z_int - 2);
                                    Y(var63, var34++, 2);
                                }

                                L(var63, (byte)108, 96);
                                break;
                            case 128:
                                if (var4 == 0) {
                                    z(828, var63);
                                    int var57 = var4;
                                    var4 = (byte)(var4 + 1); // bytecode: iadd; i2b (not i2s)
                                    Y(var63, (byte)var57, 2);
                                }

                                L(var63, (byte)55, 5);
                                d_shortArr[var63] = d_shortArr[var63 + h_short];
                                break;
                            case 129:
                            case 160:
                                if (var5 == 0) {
                                    if (var1 - 1 == 17) {
                                        z(836, var63);
                                    } else {
                                        z(829, var63);
                                    }

                                    Y(var63, var5++, 2);
                                }

                                L(var63, (byte)(d_shortArr[var63] == 129 ? 57 : 62), 96);
                                break;
                            case 130:
                            case 131:
                            case 132:
                            case 133:
                            case 134:
                            case 135:
                            case 136:
                            case 137:
                            case 138:
                                var43 = d_shortArr[var63] - 130;
                                var45[var43]++;
                                Y(var63, var45[var43], 0);
                                Z(var63, (byte)var43);
                                break;
                            case 139:
                                A[var63] = -1;
                                Y(var63, var27++, 0);
                                if (r_int == -1 && var1 != 21 && U != null) {
                                    th.t_ta = new ta(V(var63) + z_int / 2, q(var63) - z_int / 2);
                                    k_th.b((byte)1);
                                }

                                B(var63, d_shortArr);
                                break;
                            case 140:
                                Y(var63, var26++, 0);
                                L(var63, (byte)25, 55);
                                var26++;
                                break;
                            case 141:
                                if (var7 == 0) {
                                    z(840, var63);
                                    Y(var63, var7++, 0);
                                }

                                L(var63, (byte)24, 5);
                                d_shortArr[var63] = d_shortArr[var63 + h_short];
                                break;
                            case 142:
                                L(var63, (byte)80, 7);
                                int var48 = var63 % h_short;
                                _6.w()._C[var14] = new ta(var48, var63 / h_short, 0);
                                var14++;
                                break;
                            case 143:
                                if (var6 == 0) {
                                    z(831, var63);
                                    Y(var63, var6++, 2);
                                }

                                L(var63, (byte)52, 51);
                                d_shortArr[var63] = d_shortArr[var63 + h_short];
                                break;
                            case 144:
                                if (var8 == 0) {
                                    z(841, var63);
                                    Y(var63, var8++, 2);
                                }

                                L(var63, (byte)53, 5);
                                break;
                            case 145:
                                byte var55 = q_byte++;
                                Y(var63, (byte)var55, 0);
                                if (var1 - 1 != 109 && (var1 - 1 != 57 || r_int != 17)) {
                                    if (r_int == 23) {
                                        L(var63, (byte)23, -1);
                                    } else {
                                        L(var63, (byte)9, -1);
                                        if (var1 - 1 == 100) {
                                            d_shortArr[var63] = 47;
                                        }
                                    }
                                } else {
                                    L(var63, (byte)17, -1);
                                }
                                break;
                            case 147:
                            case 161:
                                if (var9 == 0) {
                                    z(832, var63);
                                    Y(var63, var9++, 2);
                                }

                                L(var63, (byte)(d_shortArr[var63] == 147 ? 58 : 63), 96);
                                break;
                            case 148:
                            case 162:
                                if (var10 == 0) {
                                    if (var1 == 18) {
                                        G(836, V(var63) + 24, q(var63) + z_int - 2);
                                    } else {
                                        G(833, V(var63) + 48, q(var63) + z_int - 2);
                                    }

                                    Y(var63, var10++, 2);
                                }

                                L(var63, (byte)(d_shortArr[var63] == 148 ? 59 : 64), 96);
                                break;
                            case 149:
                                if (var11 == 0) {
                                    z(834, var63);
                                    if (GameMidlet.a_m6.Y == _6._v_int) {
                                        Y(var63, var11, 2);
                                    }

                                    var11++;
                                }

                                L(var63, (byte)28, 4);
                                break;
                            case 150:
                                if (var33 == 0) {
                                    z(842, var63);
                                }

                                L(var63, (byte)93, 0);
                                if (var1 == 26) {
                                    d_shortArr[var63] = 4;
                                }

                                var33++;
                                break;
                            case 151:
                                if (var35 == 0) {
                                    z(843, var63);
                                }

                                L(var63, (byte)78, 0);
                                var35++;
                                break;
                            case 152:
                                if (var12 == 0) {
                                    z(835, var63);
                                }

                                L(var63, (byte)81, var1 - 1 == 25 ? 55 : 0);
                                var12++;
                                break;
                            case 153:
                                if (var29 == 0) {
                                    Y(var63, var29++, 0);
                                }

                                Z(var63, (byte)11);
                                break;
                            case 155:
                                L(var63, (byte)80, 55);
                                if (mt.z_byte > 0) {
                                    L(var63, (byte)84, 112);
                                    G(-5, V(var63) + z_int / 2, q(var63) + z_int / 2);
                                    mt.X = new ta(V(var63) + z_int / 2, q(var63) + z_int / 2);
                                }
                                break;
                            case 156:
                                L(var63, (byte)80, 5);
                                if (mw.g_byte > 0) {
                                    L(var63, (byte)85, 5);
                                    G(-6, V(var63) + z_int / 2, q(var63) + z_int / 2);
                                    mw.z_ta = new ta(V(var63) + z_int / 2, q(var63) + z_int / 2);
                                }
                                break;
                            case 157:
                                L(var63, (byte)80, 111);
                                mt.x_ta = new ta(V(var63) + z_int / 2, q(var63) + z_int / 2);
                                break;
                            case 158:
                                L(var63, (byte)80, 5);
                                if (mk.X > 0) {
                                    mk.s_ta = new ta(V(var63) + z_int / 2, q(var63) + z_int / 2);
                                }
                                break;
                            case 159:
                                byte var54 = 4;
                                if (var1 - 1 == 25) {
                                    var54 = 5;
                                } else if (var1 - 1 == 108 || var1 - 1 == 109) {
                                    var54 = 47;
                                } else if (var1 - 1 == 13) {
                                    var54 = 0;
                                }

                                L(var63, (byte)89, var54);
                                z(848, var63);
                                break;
                            case 163:
                                byte var53 = q_byte++;
                                Y(var63, (byte)var53, 0);
                                L(var63, (byte)12, -1);
                                break;
                            case 164:
                                Y(var63, var45[9], 0);
                                var45[9]++;
                                L(var63, (byte)13, 6);
                                break;
                            case 165:
                                Y(var63, var45[10], 0);
                                L(var63, (byte)14, 0);
                                var45[10]++;
                                break;
                            case 166:
                                Y(var63, var45[11], 0);
                                L(var63, (byte)15, 0);
                                var45[11]++;
                                break;
                            case 167:
                                Y(var63, var45[12], 0);
                                var45[12]++;
                                L(var63, (byte)16, 43);
                                break;
                            case 172:
                                L(var63, (byte)88, 96);
                                if (var30 % 3 == 0) {
                                    G(836, V(var63) + 37, q(var63) + z_int);
                                }

                                var30++;
                                break;
                            case 173:
                                L(var63, (byte)88, 96);
                                if (var31 % 4 == 0) {
                                    G(837, V(var63) + 48, q(var63) + z_int);
                                }

                                var31++;
                                break;
                            case 174:
                                L(var63, (byte)88, 96);
                                if (var32 % 4 == 0) {
                                    G(838, V(var63) + 48, q(var63) + z_int);
                                }

                                var32++;
                                break;
                            case 175:
                                Y(var63, var15++, 0);
                                L(var63, (byte)68, 96);
                                break;
                            case 176:
                                Y(var63, var16++, 0);
                                L(var63, (byte)69, 96);
                                break;
                            case 177:
                                Y(var63, var17++, 0);
                                L(var63, (byte)70, 96);
                                break;
                            case 178:
                                if (var34 == 0) {
                                    G(830, V(var63) + z_int, q(var63) + z_int - 2);
                                    Y(var63, var34++, 2);
                                }

                                L(var63, (byte)109, 96);
                                break;
                            case 179:
                                if (var17 == 0) {
                                    Y(var63, var17++, 2);
                                    z(837, var63);
                                }

                                L(var63, (byte)18, 96);
                                break;
                            case 180:
                                Y(var63, var17++, 0);
                                L(var63, (byte)17, 77);
                                if (var1 - 1 == 101) {
                                    d_shortArr[var63] = 0;
                                }
                                break;
                            case 181:
                                if (var1 - 1 != 101 && var1 - 1 != 104 && var1 - 1 != 103 && var1 - 1 != 100 && var1 - 1 != 101) {
                                    if (var36 == 0) {
                                        Y(cx.BN, V(var63) + z_int / 2, q(var63) + z_int / 2);
                                    }

                                    var36++;
                                    L(var63, (byte)56, 46);
                                }
                                break;
                            case 182:
                                _6._J = new ta(V(var63), q(var63));
                                L(var63, (byte)80, 39);
                                break;
                            case 183:
                                _6._A = new ta(V(var63) + 24, q(var63) + 24);
                                L(var63, (byte)88, 13);
                            case 184:
                                break;
                            case 185:
                                if (var37 == 1 && var1 == 18) {
                                    G(975, V(var63) + 24, q(var63) + 24);
                                }

                                if (var1 == 18) {
                                    L(var63, (byte)71, 43);
                                    if (var37 == 2) {
                                        Y(cx.BN, V(var63), q(var63) + 25);
                                    }
                                } else {
                                    Y(var63, var37++, 0);
                                    L(var63, (byte)71, 47);
                                }

                                var37++;
                                break;
                            case 186:
                                if (++var38 == 3) {
                                    Y(cx.BN, V(var63), q(var63) + 24);
                                }

                                L(var63, (byte)94, 17);
                                if (var38 == 2) {
                                    G(974, V(var63) + 24, q(var63) + 24);
                                }
                                break;
                            case 187:
                                if (var39 == 0 && _6._v_int == GameMidlet.a_m6.Y) {
                                    i_Vector.addElement(new mf(-10, V(var63) + 20, q(var63) + 20, _6.t_Image.getWidth()));
                                }

                                var39++;
                                L(var63, (byte)(_6._v_int == GameMidlet.a_m6.Y ? 95 : 80), 4);
                                break;
                            case 188:
                                if (_6._v_int == GameMidlet.a_m6.Y) {
                                    i_Vector.addElement(new mf(-10, V(var63) + 20, q(var63) + 20, _6.t_Image.getWidth()));
                                }

                                L(var63, (byte)(_6._v_int == GameMidlet.a_m6.Y ? 96 : 80), 4);
                                break;
                            case 189:
                                _6.m_md.H = V(var63) + 12;
                                _6.m_md.G = q(var63) + 12;
                                if (GameMidlet.a_m6.Y == _6._v_int) {
                                    A[var63] = 97;
                                }

                                d_shortArr[var63] = 4;
                                i_Vector.addElement(_6.m_md);
                                GameMidlet.a_m6.getClass();
                                break;
                            case 190:
                                A[var63] = 98;
                                d_shortArr[var63] = 4;
                                if (var40 == 0) {
                                    G(1029, V(var63) + 36, q(var63) + 20);
                                    _6._I = V(var63) + 26;
                                    _6._5_int = q(var63) + 10;
                                    if (_6._v_int == GameMidlet.a_m6.Y) {
                                        Y(cx.BN, V(var63) + 36, q(var63) + 24);
                                    }
                                }

                                var40++;
                                break;
                            case 191:
                                A[var63] = 23;
                                if (var1 - 1 == 104) {
                                    d_shortArr[var63] = 0;
                                    if (var18 == 1) {
                                        Y(cx.BN, V(var63) + 12, q(var63) + 12);
                                    }
                                } else {
                                    if (var18 % 2 == 0) {
                                        d_shortArr[var63] = 46;
                                    } else {
                                        d_shortArr[var63] = 44;
                                    }

                                    if (var18 == 1) {
                                        Y(cx.BN, V(var63) + 24, q(var63) + 12);
                                    }
                                }

                                var18++;
                                break;
                            case 192:
                                A[var63] = 99;
                                d_shortArr[var63] = 4;
                                if (var23 == 0) {
                                    G(1034, V(var63) + 36, q(var63) + 24);
                                }

                                var23++;
                                break;
                            case 193:
                                A[var63] = 100;
                                d_shortArr[var63] = 4;
                                if (var22 == 1) {
                                    G(1032, V(var63) + 24, q(var63) + 24);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var22++;
                                break;
                            case 194:
                                A[var63] = 106;
                                d_shortArr[var63] = 4;
                                if (var24 == 0) {
                                    G(1030, V(var63) + 24, q(var63) + 24);
                                }

                                var24++;
                                break;
                            case 195:
                                A[var63] = 102;
                                d_shortArr[var63] = 4;
                                if (var20 == 1) {
                                    G(1037, V(var63) + 24, q(var63) + 24);
                                }

                                var20++;
                                break;
                            case 196:
                                A[var63] = 103;
                                d_shortArr[var63] = 4;
                                if (var19 == 1) {
                                    G(1035, V(var63) + 24, q(var63) + 24);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var19++;
                                break;
                            case 197:
                                A[var63] = 104;
                                d_shortArr[var63] = 4;
                                if (var21 == 1) {
                                    G(1033, V(var63) + 12, q(var63) + 24);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var21++;
                                break;
                            case 198:
                                A[var63] = 105;
                                d_shortArr[var63] = 4;
                                G(1036, V(var63) + 12, q(var63) + 20);
                                break;
                            case 199:
                                A[var63] = 101;
                                d_shortArr[var63] = 4;
                                if (var13 == 1) {
                                    G(1031, V(var63) + 24, q(var63) + 24);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var13++;
                                break;
                            case 200:
                                A[var63] = 107;
                                if (var41 == 1) {
                                    G(1075, V(var63) + 24, q(var63) + 24);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var41++;
                                d_shortArr[var63] = 5;
                                break;
                            case 201:
                                A[var63] = 19;
                                d_shortArr[var63] = 5;
                                if (var42 == 1) {
                                    G(1094, V(var63) + 24, q(var63) + 20);
                                    Y(cx.BN, V(var63) + 24, q(var63) + 30);
                                }

                                var42++;
                                break;
                            case 202:
                                L(var63, (byte)88, 96);
                                if (var44 % 4 == 0) {
                                    G(4, V(var63) + (z_int << 1), q(var63) + z_int);
                                }

                                var44++;
                                break;
                            case 203:
                                Y(var63, var36++, 0);
                                L(var63, (byte)110, 96);
                                break;
                            case 204:
                                d_shortArr[var63] = 43;
                                A[var63] = 10;
                                if (var42 == 1) {
                                    Y(cx.BN, V(var63), q(var63) + 30);
                                }

                                var42++;
                        }
                    }
                }
            }
        } catch (Exception var49) {
            var49.printStackTrace();
        }

        y(var1);
        c(i_Vector);
        if (r_int == 24 && _6._v_int != GameMidlet.a_m6.Y) {
            r_int = 53;
        }

        int var64 = r_int;
        if (r_int != -1 && P != -1) {
            var64 = e_int;
        }

        if (var1 - 1 != 19) {
            for (int var69 = 0; var69 < A.length; var69++) {
                var43 = var69 % h_short;
                int var70 = var69 / h_short;
                var4 = (short)var64;
                if (A[var70 * h_short + var43] == var4) {
                    ta var59;
                    if ((var59 = E_ta(var69)) != null) {
                        GameMidlet.a_m6.H = var59.e_int;
                        GameMidlet.a_m6.G = var59.X;
                    }
                    break;
                }
            }
        }

        if (var1 == 60) {
            GameMidlet.a_m6.H = 150;
            GameMidlet.a_m6.G = Q * z_int - z_int;
        }

        if (n_int != -1) {
            e_int = n_int;
        }

        qq.W().l_m8 = GameMidlet.a_m6;
        qq.W().v(var1);
        if (vo.K) {
            GameMidlet.a_m6.w();
        }
    }

    private static ta E_ta(int var0) {
        if (var0 + 1 < A.length && A[var0] == A[var0 + 1]) {
            for (int var3 = var0; var3 < A.length; var3++) {
                if (A[var3] != A[var3 + 1]) {
                    int var4 = z_int;
                    if (var0 / h_short == Q - 1) {
                        var4 = -z_int;
                    }

                    return new ta(V(var0) + (var3 - var0 + 1) * z_int / 2, q(var0) + z_int / 2 + var4);
                }
            }
        } else if (var0 + h_short < A.length && A[var0] == A[var0 + h_short]) {
            for (int var1 = var0; var1 < A.length; var1 += h_short) {
                if (A[var1] != A[var1 + h_short]) {
                    int var2 = -z_int;
                    if (var0 % h_short == 0) {
                        var2 = z_int;
                    }

                    return new ta(V(var0) + z_int / 2 + var2, q(var0) + ((var1 - var0) / h_short + 1) * z_int / 2);
                }
            }
        }

        return null;
    }

    public static void G(int var0, int var1, int var2) {
        if (P == -1) {
            Object var3;
            if (var0 > 0) {
                var3 = new mv(var0, var1, var2);
            } else {
                var3 = new mf(var0, var1, var2, 0);
            }

            i_Vector.addElement(var3);
        }
    }

    private static void z(int var0, int var1) {
        if (P == -1) {
            mv var2 = new mv(var0, V(var1) + P(var1, d_shortArr), q(var1) + z_int - 4);
            i_Vector.addElement(var2);
        }
    }

    private static int V(int var0) {
        return var0 % h_short * z_int;
    }

    private static int q(int var0) {
        return var0 / h_short * z_int;
    }

    private static void L(int var0, byte var1, int var2) {
        A[var0] = (short)var1;
        d_shortArr[var0] = (short)var2;
    }

    private static void Z(int var0, byte var1) {
        A[var0] = (short)var1;
        if (var0 / h_short == 0) {
            d_shortArr[var0] = 43;
        } else {
            d_shortArr[var0] = 6;
        }
    }

    public static void D(int var0, int var1) {
        A[var1 * h_short + var0] = 51;
    }

    private static void Y(String var0, int var1, int var2) {
        if (w9.g().r_boolean) {
            i_Vector.addElement(new m3(var0, var1, var2));
        }
    }

    public static void n() {
        if (M != null && V != null) {
            for (int var0 = 0; var0 < M.size(); var0++) {
                m5 var1;
                v4 var2 = F((var1 = (m5)M.elementAt(var0)).f_short);
                x(var1, var2);
                m5 var3;
                (var3 = new m5(var1.u_int, var1.H * z_int, var1.G * z_int, var1.X, var1.f_short)).h_boolean = var1.h_boolean;
                i_Vector.addElement(var3);
            }

            c(i_Vector);
        }
    }

    private static void y(int var0) {
        for (int var1 = 0; var1 < k9.Q.size(); var1++) {
            m5 var2;
            if ((var2 = (m5)k9.Q.elementAt(var1)).u_int == var0) {
                v4 var3 = k9.p(var2.f_short);
                x(var2, var3);
                i_Vector.addElement(new m5(var2.u_int, var2.H * z_int, var2.G * z_int, var2.X, var2.f_short));
            }
        }

        if (k9.q_Vector != null) {
            for (int var5 = 0; var5 < k9.q_Vector.size(); var5++) {
                uv var6 = (uv)k9.q_Vector.elementAt(var5);

                for (int var7 = 0; var7 < var6.J.size(); var7++) {
                    ta var4;
                    if ((var4 = (ta)var6.J.elementAt(var7)).A == var0) {
                        if (var4.X * h_short + var4.e_int >= 0 && var4.X * h_short + var4.e_int < A.length) {
                            A[var4.X * h_short + var4.e_int] = 83;
                        }

                        Y(var6.y_String, var4.e_int * z_int + z_int / 2, var4.X * z_int + z_int / 2);
                    }
                }
            }
        }
    }

    private void O() {
        this.p_taArr = null;
        if (s_byte != 1) {
            this.p_taArr = new ta[4];

            for (int var1 = 0; var1 < this.p_taArr.length; var1++) {
                int var2 = qq.W().u_int + tn.W(vo.N / 20 + 5) * 20;
                int var3 = -110 - tn.W(3) * 10;
                this.p_taArr[var1] = new ta(var2, var3);
            }

            tn.h();
        }
    }

    public static Vector c(Vector var0) {
        try {
            int var1 = var0.size();

            for (int var2 = 0; var2 < var1 - 1; var2++) {
                mb var3 = (mb)var0.elementAt(var2);

                for (int var4 = var2 + 1; var4 < var1; var4++) {
                    mb var5 = (mb)var0.elementAt(var4);
                    if (var3.G > var5.G) {
                        var0.setElementAt(var3, var4);
                        var0.setElementAt(var5, var2);
                        var3 = var5;
                    }
                }
            }
        } catch (Exception var6) {
        }

        return var0;
    }

    private static void A() {
        vo.k_Vector.removeAllElements();
        i_Vector.removeAllElements();
        K.removeAllElements();
        F.removeAllElements();
        c_Vector = null;
        a_Vector = null;
        S = null;
        System.gc();
    }

    public static boolean R(int var0, int var1) {
        int var2;
        return (var2 = u(var0, var1)) != 80 && var2 != 51 ? GameMidlet.a_m6.M == -5 && (var2 == 79 || var2 == 81 || var2 == 92 || var2 == 67) : true;
    }

    public static int u(int var0, int var1) {
        return var0 >= 0 && var0 <= h_short * z_int && var1 / z_int * h_short + var0 / z_int >= 0 && var1 / z_int * h_short + var0 / z_int < A.length
            ? A[var1 / z_int * h_short + var0 / z_int]
            : -2;
    }

    public static int d(int var0, int var1) {
        return var0 >= 0 && var0 <= h_short * z_int && var1 / z_int * h_short + var0 / z_int < A.length ? var1 / z_int * h_short + var0 / z_int : -1;
    }

    public static m6 E(int var0) {
        for (int var1 = 0; var1 < K.size(); var1++) {
            mb var2;
            if ((var2 = (mb)K.elementAt(var1)).b_byte == 0 && ((m8)var2).Y == var0) {
                return (m6)var2;
            }
        }

        return null;
    }

    public static void J(byte var0) {
        for (int var1 = 0; var1 < vo.k_Vector.size(); var1++) {
            ((k6)vo.k_Vector.elementAt(var1)).H = true;
        }

        if (var0 != -1) {
            ky var2 = new ky(var0, 0);
            vo.k_Vector.addElement(var2);
        }

        O = var0;
    }

    public static void n(m6 var0) {
        if (var0.kL != -1) {
            mi var1 = new mi(var0);
            K.addElement(var1);
        }
    }

    public static mi k(int var0) {
        for (int var1 = 0; var1 < K.size(); var1++) {
            mb var2;
            if ((var2 = (mb)K.elementAt(var1)).b_byte == 4 && ((mi)var2).g_m6.Y == var0) {
                return (mi)var2;
            }
        }

        return null;
    }

    public static void M(m6 var0) {
        K.addElement(var0);
        var0.Y();
    }

    public static void e(m6 var0) {
        K.removeElement(var0);
        mi var1;
        if ((var1 = k(var0.Y)) != null) {
            K.removeElement(var1);
        }
    }

    public static void d(mb var0) {
        if (u_mb == var0) {
            u_mb = null;
        }

        K.removeElement(var0);
    }

    public final void M(byte var1, byte[] var2) {
        P = var1;
        C = new t(tn.N(var2), z_int * _9.j_int, _9.j_int * z_int);
        this.G();
        vo.GL = 0;
    }

    private static void B(int var0, short[] var1) {
        if (var0 % h_short == 0) {
            var1[var0] = var1[var0 + 1];
        } else {
            var1[var0] = var1[var0 - 1];
        }
    }

    public final void G() {
        th.i_boolean = false;
        A();
        M(GameMidlet.a_m6);
        short[] var1 = new short[d_shortArr.length];
        A = new short[d_shortArr.length];
        byte[] var2 = new byte[100];
        byte var3 = 0;

        for (int var4 = 0; var4 < d_shortArr.length; var4++) {
            var1[var4] = d_shortArr[var4];
        }

        for (int var7 = 0; var7 < d_shortArr.length; var7++) {
            if (d_shortArr[var7] < C.b_int) {
                d_shortArr[var7] = -4;
            } else if (d_shortArr[var7] < C.b_int << 1) {
                d_shortArr[var7] = -5;
            } else {
                int var5;
                switch (var5 = d_shortArr[var7] - (C.b_int << 1)) {
                    case 0:
                        d_shortArr[var7] = 98;
                        mv var6 = new mv(846, V(var7) + z_int / 2, q(var7) + z_int / 2);
                        i_Vector.addElement(var6);
                        break;
                    case 1:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        Y(var7, var2[var5], 0);
                        A[var7] = (byte)(var5 + -125);
                        d_shortArr[var7] = -3;
                        break;
                    case 2:
                        d_shortArr[var7] = 139;
                        break;
                    case 3:
                        d_shortArr[var7] = 152;
                        break;
                    case 12:
                        d_shortArr[var7] = 150;
                        break;
                    case 13:
                        d_shortArr[var7] = 151;
                        break;
                    case 14:
                        Y(var7, var3, 0);
                        var3++;
                        d_shortArr[var7] = 184;
                        var1[var7] = 33;
                        break;
                    case 15:
                        var1[var7] = 0;
                        d_shortArr[var7] = 185;
                }

                if (var5 > 0 && var2[var5] == 0 && var5 - 1 < d9.TX.length && d9.TX[var5 - 1] != -1) {
                    mv var8 = new mv(d9.TX[var5 - 1], V(var7) + P(var7, var1), q(var7) + z_int - 4);
                    i_Vector.addElement(var8);
                }

                if (var5 != 14) {
                    B(var7, var1);
                }

                var2[var5]++;
            }
        }

        qq.n_boolean = false;
        GameMidlet.a_m6.w_byte = 0;
        v(null, d9.Td + 1, false);
        r_int = d9.Td;
        d_shortArr = var1;
        qq.W().v(d9.Td + 1);
        vo.p();
        v0_int = -1;
        f_int = -1;
        n();
        sr.S().B(d9.Td, -1);
    }

    private static int P(int var0, short[] var1) {
        for (int var2 = var0; var2 < var1.length; var2++) {
            if (var1[var2] != var1[var2 + 1]) {
                return (var2 - var0 + 1) * z_int / 2;
            }
        }

        return 0;
    }

    private static void Y(int var0, byte var1, int var2) {
        if (var1 == 0) {
            if (var0 + 1 < d_shortArr.length && d_shortArr[var0] == d_shortArr[var0 + 1]) {
                for (int var4 = var0; var4 < d_shortArr.length; var4++) {
                    if (d_shortArr[var4] != d_shortArr[var4 + 1]) {
                        Y(
                            var2 != 1 ? cx.BN : "thoat",
                            V(var0) + (var4 - var0 + 1) * z_int / 2,
                            q(var0) + (P == -1 ? z_int / 2 : z_int) + (var2 == 2 ? z_int / 2 : 0)
                        );
                        return;
                    }
                }

                return;
            }

            if (var0 + h_short < d_shortArr.length && d_shortArr[var0] == d_shortArr[var0 + h_short]) {
                for (int var3 = var0; var3 < d_shortArr.length; var3 += h_short) {
                    if (d_shortArr[var3] != d_shortArr[var3 + h_short]) {
                        Y(var2 != 1 ? cx.BN : "thoat", V(var0) + 3, q(var0) + ((var3 - var0) / h_short + 1) * z_int / 2);
                        return;
                    }
                }
            }
        }
    }

    private static void x(m5 var0, v4 var1) {
        byte var2 = 88;
        if (var1.b_short == 1) {
            var2 = 79;
        } else if (var1.b_short == 2) {
            var2 = 67;
        }

        for (int var3 = 0; var3 < var1.f_Vector.size(); var3++) {
            ta var4 = (ta)var1.f_Vector.elementAt(var3);
            A[(var0.G + var4.X) * h_short + var0.H + var4.e_int] = (short)var2;
        }
    }

    public static void q(byte var0, byte var1, int var2, int var3) {
        I = var2;
        t_int = var3;
        P = -1;
        vo.e();
        if (GameMidlet.a_int != 9) {
            sa.r().D(9);
        }

        sr.S().B(var0, var1);
    }

    public static v4 F(int var0) {
        var0 = var0;
        int var1 = V.size();

        for (int var2 = 0; var2 < var1; var2++) {
            v4 var3;
            if ((var3 = (v4)V.elementAt(var2)).S == var0) {
                return var3;
            }
        }

        return null;
    }

    static {
        long var0 = 2711004760243080810L;
        long var10002 = 2711004760243080718L ^ var0;
        byte var10001 = -1;
        db_long = var10002;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
