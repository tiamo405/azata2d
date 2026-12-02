package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class tr {
    public static boolean E = false;
    private static mr Q;
    private static int B;
    private static mh[] J = new mh[15];

    public static void e(Graphics var0) {
        if (vo.Z_boolean() && !(vo.GB instanceof _s) || vo.GB == _u.G || vo.GB == _h.W()) {
            G(var0);
        }
    }

    public static void S(Graphics var0) {
        G(var0);
    }

    public static boolean d() {
        return ed.X && System.currentTimeMillis() - vo.GC > 120000L;
    }

    public static void G(Graphics var0) {
        B = _j.n_Image != null ? 34 : 15;
        Q = vo.GA;
        if (_j.T) {
            vo.M(var0);
            Graphics var3 = var0;
            Vector var4;
            (var4 = new Vector()).addElement("Avatar MOD - LAPRO Community");
            var4.addElement("Tài khoản: " + _t.o().HD.L() + " - LV: " + GameMidlet.a_cv.z_short + " + " + GameMidlet.a_cv.O + "%");
            var4.addElement("Số dư : " + vo.b(GameMidlet.a_m6.kQ[0]) + "xu - " + vo.b(GameMidlet.a_m6.kQ[2]) + "L - " + vo.b(GameMidlet.a_m6.k5_int) + "LK");
            var4.addElement("Xu kiếm được: " + c4.V(c4.T()));
            if (vo.GB instanceof _p) {
                var4.addElement("Số cá: " + vo.b(_p.zD) + " - KCX: " + vo.b(_p.q_int));
                if (dr.u().J == 16) {
                    var4.addElement("Cá mập: " + vo.b(_p.A));
                }
            }

            if (GameMidlet.a_int == 10 && GameMidlet.a_m6 != null) {
                var4.addElement("Chuồng trại: " + _6.S() + "/" + eu.v().u());
                var4.addElement("Hồ cá: " + _6.t() + "/" + eu.v().n());
            }

            if (E) {
                var4.addElement(GameMidlet.a_m6.H + ":" + GameMidlet.a_m6.G);
            }

            if (wx.i_boolean) {
                int var5 = 0;

                while (true) {
                    qk var2 = to.e_qk;
                    if (var5 >= to.e_qk.Q.size()) {
                        break;
                    }

                    try {
                        t6 var6;
                        if ((var6 = to.e_qk.V(var5)).O("number") > 0) {
                            var4.addElement(var6.Q("label") + ": " + var6.Q("counter"));
                        }
                    } catch (kd var11) {
                    }

                    var5++;
                }
            }

            var0.setClip(2, B, 120, 200);

            try {
                for (int var14 = 0; var14 < var4.size(); var14++) {
                    if (J[var14] == null) {
                        J[var14] = new mh((String)var4.elementAt(var14), vo.GA.Q((String)var4.elementAt(var14)));
                    }

                    mh var17;
                    (var17 = J[var14]).i_String = (String)var4.elementAt(var14);
                    var17.N = vo.GA.Q((String)var4.elementAt(var14));
                    int var7 = 0;
                    if (var17.N > 120) {
                        var17.R(70);
                        if (var17.t_int >= 0) {
                            var7 = var17.t_int;
                        }
                    }

                    Q.R(var3, var17.i_String, 2 - var7, B, 0);
                    B += 12;
                }
            } catch (Exception var12) {
                var12.printStackTrace();
            }

            B -= 12;
            var0.setClip(0, 0, vo.N, vo.m_int);
            if (r.V && System.currentTimeMillis() - r.z_long < (long)(r.j_short * 60 * 1000) && m9.r_int != 6) {
                mr var10000 = Q;
                StringBuffer var10002 = new StringBuffer().append("Farming: ");
                long var15;
                long var18;
                long var9 = (var18 = (var15 = ((long)(r.j_short * 60 * 1000) - (System.currentTimeMillis() - r.z_long)) / 1000L) / 60L) / 60L;
                var15 %= 60L;
                var18 %= 60L;
                long var20;
                var10000.R(
                    var0,
                    var10002.append(
                            (var20 = var9 % 60L) > 0L
                                ? var20 + ":" + var18 + ":" + var15
                                : (var18 > 0L ? var18 + ":" + var15 : (var15 > 0L ? String.valueOf(var15) : ""))
                        )
                        .toString(),
                    vo.c_ta.e_int,
                    vo.c_ta.X + 12,
                    vo.c_ta.A
                );
                return;
            }

            if (m9.r_int == 6) {
                StringBuffer var13 = new StringBuffer("Số câu đúng: ");
                Q.R(var0, var13.append(d9.G % 2 == 0 ? String.valueOf(eg.L) : String.valueOf(eg.n_int)).toString(), vo.c_ta.e_int, vo.c_ta.X + 12, vo.c_ta.A);
                return;
            }

            if (m9.r_int == 58) {
                Q.R(var0, "Số câu đúng: " + f.O, vo.c_ta.e_int, vo.c_ta.X + 12, vo.c_ta.A);
                return;
            }

            if (vo.GB == _h.W()) {
                vo.GA.R(var0, "Số lần quay: " + vo.b(_h.w_int), vo.f_int, 14, 2);
            }
        }
    }

    private static kd a(kd var0) {
        return var0;
    }
}
