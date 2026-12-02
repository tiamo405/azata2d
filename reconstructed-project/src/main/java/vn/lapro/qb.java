package vn.lapro;

import java.util.Hashtable;
import java.util.Vector;

public final class qb {
    public static boolean n_boolean;
    private static long b_long;

    public static void K(String var0) {
        vo.I(var0);
    }

    public static void J() {
        ec.D();
        if (k9.U == -1) {
            sj.V().G();
        } else {
            d9.P_d9().K();
        }

        sj.V().I(GameMidlet.a_m6.Y);
        k9.L = new Hashtable();
        k9.J = new Hashtable();
    }

    public final void k(String var1, String var2) {
        wu var4 = new wu(var2);
        Vector var3;
        (var3 = new Vector()).addElement(new li(cx.Jr, var4));
        var3.addElement(new li(cx.dp_String, new ej()));
        vo.Gv.i(false);
        vo.b(var1, var3);
        n_boolean = true;
    }

    public static void A(byte var0) {
        if (GameMidlet.a_int == 9) {
            n_boolean = false;
        }

        new StringBuffer().append("doGetHandler: ").append((int)var0).append("    ").append(d9.Z).toString();
        if (s9.j().h_tt != null) {
            switch (var0) {
                case 3:
                    s7.b();
                    d9.P_d9();
                    d9.y();
                case 4:
                case 5:
                case 6:
                case 7:
                default:
                    break;
                case 8:
                    d9.P_d9().r_boolean = true;
                    ec.D();
                    if (d9.s_int != -1) {
                        sa.r().v(d9.s_int);
                        d9.s_int = -1;
                    } else if (d9.Z != -1) {
                        vo.q_m9.X(57 + d9.Z);
                        if (vo.Gh && m9.r_int == 57) {
                            (vo.Gx = new d4()).W(d9.q_d9);
                        }

                        GameMidlet.a_m6.U(4);
                        vo.p();
                    } else {
                        d9.P_d9().K();
                        vo.p();
                    }
                    break;
                case 9:
                    s1.x();
                    if (m9.I == -1) {
                        if (!_l.l_boolean) {
                            if (GameMidlet.a_int == 12) {
                                m9.z_int = (int)b_long;
                                m9.f_int = -1;
                                sr.S().B(d9.TW, -1);
                            } else if (GameMidlet.a_int == 3) {
                                vo.GU.z();
                                sr.S().B(d9.TW, -1);
                            } else if (d9.Z != -1) {
                                d9.P_d9();
                                d9.u();
                            } else if (d9.Tg != -1) {
                                vo.e();
                                sr.S().B(d9.Tg, -1);
                                d9.Tg = -1;
                            } else {
                                d9.P_d9().f();
                            }
                        } else {
                            vo.GU.z();
                            _l.X().P();
                            vo.p();
                        }
                    } else {
                        m9.P = -1;
                    }
                    break;
                case 10:
                    if (e2.j_e2 == null) {
                        e2.j_e2 = new e2();
                    }

                    s9.j().h_tt = e2.j_e2;
                    if (t1.I == -1) {
                        ep.u().W((byte)51);
                        ep.u().H(k9.h_String);
                        ep.u().U();
                    } else if (_6._z_Vector == null) {
                        ep.u().Y();
                    } else {
                        sr.S().B(25, 0);
                        _6.T();
                        _6.w().R(GameMidlet.a_m6.Y, false);
                    }
                    break;
                case 11:
                    ez.u();
                    m9.r_int = -1;
                    sr.S().B(21, 0);
                    if (d9.a_int != -1) {
                        vo.e();
                        sj.V().w(0);
                    }
                    break;
                case 12:
                    if (a.z_a == null) {
                        a.z_a = new a();
                    }

                    s9.j().h_tt = a.z_a;
                    vo.e();
                    sa.r().W((byte)1);
                    sa.r().U();
            }
        }

        GameMidlet.a_int = var0;
    }

    public final void N(int var1, byte var2, String[] var3) {
        if (vo.j__m != null) {
            vo.j__m = null;
        }

        vo.p();
        Vector var4 = new Vector();
        boolean var5 = false;

        for (int var6 = 0; var6 < var3.length; var6++) {
            if (var3[var6].equals("Quyền Riêng Tư")) {
                var5 = true;
            } else {
                if (var3[var6].indexOf(qu.c_StringArr[3]) != -1) {
                    _h.mB = new kw(var6, var1, var2);
                    var4.addElement(new li(qu.c_StringArr[5] + qu.v(_h.mh_boolean), new qy(this, 7)));
                    continue;
                }

                if (var3[var6].indexOf("Nhiệm vụ cá nhân") != -1 && eu.v().K()) {
                    continue;
                }
            }

            var4.addElement(new li(var3[var6], new kw(var6, var1, var2)));
        }

        if (var5) {
            var4.insertElementAt(new li("Tiện ích", new qy(this, 1)), 0);
        }

        __.G().b(var4, 2);
    }

    public final void y(byte var1, byte var2, String var3) {
        new StringBuffer().append("onUpgradeInventory: ").append((int)var1).append(" ").append((int)var2).append(" ").append(var3).toString();
        if (var2 == 0) {
            vo.U(var3, new vf(var1));
        } else {
            vo.I(var3);
        }
    }

    static {
        long var0 = 4420728022268920138L;
        long var10002 = -1575711926913842862L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
