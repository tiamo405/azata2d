package vn.lapro;

import java.util.Vector;

public final class ww {
    private static int[] X = new int[]{442, 445, 446};
    private static int[] p_intArr = new int[]{12000, 30, 110};
    private static boolean[] u_booleanArr = new boolean[]{false, true, true};
    private static int[] L = new int[]{1, 2, 2};
    private r g_r;
    private wa W = wa.Y();

    public ww(r var1) {
        this.g_r = var1;
    }

    public final void y() throws InterruptedException {
        if (this.W.w_boolean) {
            cn var2;
            if ((var2 = dr.u()).k_int == -1) {
                this.W.w_boolean = false;
            } else {
                h_.I("Đi mua cần câu nè!");
                B();
                Thread.sleep(1000L);
                this.R(var2);
                h_.I("Quay lại chỗ câu cá");
                Thread.sleep(1700L);
                this.W.w_boolean = false;
                this.L();
            }
        }

        if (this.W.X) {
            B();
            Thread.sleep(1000L);
            cn var4 = dr.u();

            for (int var3 = 0; var3 < 50; var3++) {
                Thread.sleep(30L);
                sj.V().i(var4.u_int, 1);
            }

            Thread.sleep(1700L);
            this.W.X = false;
            this.L();
        }

        if (this.W.U) {
            this.g();
        }
    }

    public final void L() throws InterruptedException {
        if (!GameMidlet.a_m6.kK) {
            vo.I("Tài khoản của bạn chưa đăng ký dịch vụ auto câu cá nên không thể sử dụng chức năng này!");
        } else {
            cn var2 = dr.u();
            this.W.l_intArr = null;
            _k.D().j(6, -1);
            if (m9.r_int != 13 && m9.r_int != -1) {
                sa.r().D(8);
                qz.D(-1, 60000L);
                Thread.sleep(500L);
                _w.S().o_int = 1;
                sa.r().D(9);
                qz.D(13, 60000L);
                if (var2.k_int != -1) {
                    int var5 = var2.k_int;
                    if (k9.e(GameMidlet.a_m6.kS, var5) == null) {
                        var5 = var2.k_int;
                        if (k9.e(GameMidlet.a_Vector, var5) == null) {
                            h_.I("Tự động mua cần câu");
                            this.R(var2);
                        } else {
                            h_.I("Tự động dùng cần câu");
                            sa.r().U((short)var2.k_int, (byte)1);
                        }
                    }
                }

                Thread.sleep(4000L);
            }

            sr.S().B(var2.J, -1);
            if (!qz.Z(var2.J, 2500L)) {
                if (this.W.U) {
                    this.g();
                    return;
                }

                qz.D(13, 60000L);
            }

            sr.S().S((byte)var2.J);
            Thread.sleep(2500L);
            cn var3 = var2;
            long var15 = System.currentTimeMillis();
            h_.I("Tự động tìm chỗ ngồi phù hợp..");

            while (System.currentTimeMillis() - var15 <= 60000L) {
                int[] var13 = h_.v(wa.Y().l_intArr, 0);

                for (int var4 = 0; var4 < var13.length; var4++) {
                    if (System.currentTimeMillis() - var15 > 60000L) {
                        qz.N();
                    }

                    try {
                        Vector var9 = m9.K;
                        int var8 = GameMidlet.a_m6.Y;
                        int var7 = m9.r_int;
                        int var10 = m9.r_int;
                        tq[] var17;
                        if ((var17 = m9.r_int == 14 ? cn.I : (var10 == 15 ? cn.P : (var10 == 16 ? cn.i_tqArr : null))) == null) {
                            throw new Exception("Unsupported fishing map: " + var7);
                        }

                        for (int var16 = 0; var16 < var17.length; var16++) {
                            tq var11;
                            if (!g.d(var11 = var17[var16], var8, var9)) {
                                _p.K().i(var11.f_int, var11.H);
                                return;
                            }
                        }

                        throw new Exception("Full Place");
                    } catch (Exception var12) {
                        h_.I("Không còn chỗ ngồi, đang đổi khu..");
                        sr.S().B(var3.J, var13[var4]);
                        Thread.sleep(4500L);
                    }
                }

                sr.S().S((byte)var3.J);
                Thread.sleep(3000L);
            }

            qz.N();
        }
    }

    private static void B() throws InterruptedException {
        sr.S().B(13, -1);
        if (!qz.Z(13, 10000L)) {
            if (m9.r_int != -1) {
                qz.N();
            }

            _w.S().o_int = 1;
            sa.r().D(9);
            if (!qz.Z(13, 10000L)) {
                qz.N();
            }
        }
    }

    private void g() throws InterruptedException {
        if (m9.r_int != 13) {
            B();
            Thread.sleep(1000L);
        }

        h_.I("Mua vé câu cá");
        cn var1 = dr.u();
        int var2 = GameMidlet.a_m6.kQ[2] + GameMidlet.a_m6.k5_int;
        int var3 = GameMidlet.a_m6.kQ[0];
        if (var1.J == 15) {
            if (var3 < 12000) {
                vo.I("Không đủ xu để mua vé câu cá lóc!");
                this.g_r.A(false);
            }

            sj.V().i(459, 1);
        } else if (var1.J == 16) {
            if (var2 < 2) {
                vo.I("Không đủ lượng để mua vé câu cá mập!");
                this.g_r.A(false);
            }

            sj.V().i(460, 2);
        }

        h_.I("Quay lại chỗ câu cá");
        Thread.sleep(1700L);
        this.W.U = false;
        this.L();
    }

    private void R(cn var1) {
        int var2 = var1.k_int;
        int var3 = 0;

        int var10000;
        while (true) {
            if (var3 >= X.length) {
                var10000 = -1;
                break;
            }

            if (X[var3] == var2) {
                var10000 = var3;
                break;
            }

            var3++;
        }

        var2 = var10000;
        if (var10000 != -1) {
            var3 = GameMidlet.a_m6.kQ[2] + GameMidlet.a_m6.k5_int;
            int var4 = GameMidlet.a_m6.kQ[0];
            if (u_booleanArr[var2] ? var3 < p_intArr[var2] : var4 < p_intArr[var2]) {
                vo.I(u_booleanArr[var2] ? "Lượng còn quá ít! Không thể mua cần câu" : "Xu còn quá ít! Không thể mua cần câu");
                this.g_r.A(false);
            }

            sj.V().i(var1.k_int, L[var2]);
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
