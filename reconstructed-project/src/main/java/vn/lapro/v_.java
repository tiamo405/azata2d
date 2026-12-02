package vn.lapro;

import java.io.IOException;

public class v_ implements hm {
    v_(kn var1) {
    }

    public final void l() {
        vo.I(mp.Z[5]);
    }

    private v_() {
    }

    public static void U(s9 var0, hj var1) throws IOException {
        if (!wx.n_boolean || !wx.D) {
            if (!wx.X || !wx.D) {
                String var3 = var1.A.readUTF();
                boolean var4 = false;
                if (var1.A.available() > 0) {
                    var4 = var1.A.readBoolean();
                }

                new StringBuffer().append("ServerNoticeHandler.handle ").append(var3).toString();
                if (we.Q) {
                    if (var3.indexOf("thành công") != -1) {
                        we.A = true;
                    }
                } else {
                    try {
                        X(var3);
                    } catch (kd var6) {
                    }

                    if (var3.indexOf(mp.p_StringArr[3]) != -1 || var3.indexOf("hết") != -1) {
                        t4.l_boolean = false;
                    }

                    if (var3.indexOf("mua được một viên kim cương xanh") != -1 && t4.l_boolean) {
                        t4.l_boolean = false;
                        new u5().start();
                    }

                    if (e7.W && var3.indexOf("mừng bạn đã bán được") != -1) {
                        e7.m();
                    }

                    if (var3.indexOf("nhập mã pin") != -1 && GameMidlet.a_int == 3 && r.V) {
                        if (!GameMidlet.a_m6.kz_boolean) {
                            s9.P((byte)1);
                        }

                        vo.e();
                        d9.T6 = 1;
                        sa.r().m((short)4);
                        if (!GameMidlet.a_m6.kz_boolean) {
                            s9.P((byte)0);
                        }
                    }

                    if (var3.indexOf("pin chính xác") != -1 || var3.indexOf("pin không chính xác") != -1) {
                        System.out.println("[OCR] verdict=" + var3);
                        if (var3.indexOf("pin không chính xác") != -1) {
                            // wrong answers get the account locked for a while: stop auto-solving, let the player type
                            GameMidlet.a_m6.kz_boolean = true;
                        }
                    }

                    if (var3.indexOf("pin chính xác") != -1 && GameMidlet.a_int == 3 && r.V) {
                        vo.e();
                        sx.D().Y();
                    }

                    if (var3.indexOf("pin không chính xác") != -1 && GameMidlet.a_int == 3 && r.V) {
                        if (GameMidlet.a_m6.kz_boolean) {
                            vo.s(var3, new k3());
                        } else {
                            s9.P((byte)1);
                            vo.e();
                            d9.T6 = 1;
                            sa.r().m((short)4);
                            s9.P((byte)0);
                        }
                    } else if (!t4.l_boolean) {
                        if (m9.r_int == 58) {
                            if (var3.indexOf("đúng") != -1) {
                                f.O++;
                            } else {
                                var3.indexOf("sai");
                            }
                        }

                        if (!_h.L || var3.indexOf("Quay từ từ") == -1) {
                            var3.indexOf(qu.U[2]);
                            if (var3.indexOf(qu.U[1]) != -1) {
                                wa.Y().X = true;
                            }

                            if (var3.indexOf("phải có vé câu cá mập để được câu cá") != -1) {
                                wa.Y().U = true;
                            }

                            if (!_h.L
                                || var3.indexOf(qu.c_StringArr[0]) == -1 && var3.indexOf(qu.c_StringArr[1]) == -1 && var3.indexOf(qu.c_StringArr[2]) == -1) {
                                if (var3.indexOf("đã biến hình thành Kirby") != -1 && l9.V()) {
                                    kr var7 = l9.W;
                                    String var8 = var3 + "\n" + "Bạn có muốn biến hình tiếp nữa không?";
                                    d9.P_d9().l(var7.R, var7.z_int, var8, kr.e(var7.J));
                                } else {
                                    _s.q(var3);
                                    ks.e(var3);
                                    ks.R(var3);
                                    if (!ks.p(var3)) {
                                        if (!t8.x(var3) || !(vo.GB instanceof _s)) {
                                            var0.m(var3, var4);
                                        }
                                    }
                                }
                            } else {
                                _h.L = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void X(String var0) throws kd {
        int var2 = 0;

        while (true) {
            qk var7 = to.e_qk;
            if (var2 >= to.e_qk.Q.size()) {
                return;
            }

            t6 var3;
            qk var4 = (var3 = to.e_qk.V(var2)).V("pattern");
            boolean var5 = true;

            for (int var6 = 0; var6 < var4.Q.size(); var6++) {
                if (var0.toLowerCase().indexOf(var4.P(var6).toLowerCase()) == -1) {
                    var5 = false;
                }
            }

            if (var5) {
                new StringBuffer().append("Handled event notice: ").append(var0).toString();
                var3.k("number", var3.O("number") + 1);
                var3.g("counter", b(var0));
            }

            var2++;
        }
    }

    public static String b(String var0) {
        char[] var4 = var0.toCharArray();
        StringBuffer var1 = new StringBuffer();
        boolean var2 = false;

        for (int var3 = 0; var3 < var4.length; var3++) {
            if (var4[var3] == ' ') {
                if (var2) {
                    break;
                }

                var1.delete(0, var1.length());
            } else {
                if (var4[var3] >= '0' && var4[var3] <= '9' || var4[var3] == '/') {
                    var1.append(var4[var3]);
                }

                if (var4[var3] == '/') {
                    var2 = true;
                }
            }
        }

        return var1.toString();
    }

    private static kd a(kd var0) {
        return var0;
    }
}
