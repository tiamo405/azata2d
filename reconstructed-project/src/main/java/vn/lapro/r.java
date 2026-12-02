package vn.lapro;

import java.util.Vector;

public final class r implements Runnable {
    private static r g_r;
    public static boolean V;
    public static long z_long;
    public static short j_short = 30;
    public static t6 I;
    private Thread K;
    private kb r_kb = new kb();
    private e3 R = new e3();
    private ww E = new ww(this);
    private wc U = new wc();

    public static r c() {
        if (g_r == null) {
            ed.U();
            e7.N();
            e_.w_boolean = ed.K;
            g_r = new r();
        }

        return g_r;
    }

    public final e3 r() {
        return this.R;
    }

    public final void A(boolean var1) {
        V = var1;
        if (var1) {
            hg.Z = false;

            try {
                if (hg.R != null) {
                    hg.R.interrupt();
                }
            } catch (RuntimeException var2) {
            }

            hg.R = null;
            z_long = 0L;
            this.K = new Thread(this);
            this.K.start();
        } else {
            this.n();

            try {
                ti.f_Thread.interrupt();
            } catch (Exception var3) {
            }
        }
    }

    public final void n() {
        try {
            this.K.interrupt();
        } catch (RuntimeException var1) {
        }
    }

    public static boolean K() {
        return System.currentTimeMillis() - z_long > (long)j_short * 60000L && !t4.l_boolean;
    }

    public final void run() {
        long var2 = 0L;
        long var4 = 0L;
        boolean var1 = true;
        int var6 = 0;
        z_long = 0L;
        e7.i_boolean = false;
        t4.l_boolean = false;
        Vector var7 = _6.w().q();
        if (ed.C && !GameMidlet.a_m6.kK) {
            new uf().l();
        }

        try {
            for (; V; Thread.sleep(100L)) {
                if (K()) {
                    if (ed.y_boolean) {
                        if (ed.K && GameMidlet.a_int == 3) {
                            vo.a("Thoát phòng game..");
                            m9.r_int = -1;
                            _d.D().d(0);
                            sa.r().D(9);
                            _l.Z = 1;
                            vo.G0.k_boolean = false;
                            sa.r().D(10);
                            qz.D(25, 60000L);
                            Thread.sleep(2400L);
                        }

                        if (ed.C && dr.u().A) {
                            kb var9 = this.r_kb;
                            e7.e_int = 5;
                            e7.W = true;
                            e7.a_boolean = true;
                            e7.G = true;
                            if (m9.r_int != -1) {
                                sa.r().D(8);
                                qz.D(-1, 60000L);
                                Thread.sleep(2000L);
                            }

                            if (m9.r_int == -1) {
                                _w.S().o_int = 6;
                                sa.r().D(9);
                                qz.D(17, 60000L);
                                Thread.sleep(5000L);
                            }

                            var9.d(20, 89);
                            var9.P();
                        }

                        this.R.L(I);
                    }

                    I.t("nokia", (long)tv.j(_t.o().HD.L().trim()).hashCode());
                    if (ed.J && GameMidlet.a_m6.k4_short != -1) {
                        h_.I("Đi thu tim thôi nào <3, ai không có người yêu khỏi đi!");
                        wc var18 = this.U;
                        if (GameMidlet.a_int == 3) {
                            _d.D().d(0);
                            sa.r().D(8);
                            _l.Z = 1;
                            vo.G0.k_boolean = false;
                        }

                        if (m9.r_int != -1) {
                            sa.r().D(8);
                            qz.D(-1, 60000L);
                        }

                        Thread.sleep(2000L);
                        if (m9.r_int == -1) {
                            _w.S().o_int = 0;
                            sa.r().D(11);
                            qz.D(21, 60000L);
                            Thread.sleep(5000L);
                        }

                        if (m9.r_int == 21) {
                            sj.V().c(GameMidlet.a_m6.Y);
                            qz.D(110, 60000L);
                            Thread.sleep(3000L);
                        }

                        if (m9.r_int == 110) {
                            sa.r().V(0);
                            Thread.sleep(1000L);
                            sa.r().D(8);
                            qz.D(-1, 60000L);
                            Thread.sleep(2000L);
                        }

                        if (m9.r_int == -1) {
                            _w.S().o_int = 7;
                            sa.r().D(10);
                            qz.D(25, 60000L);
                            Thread.sleep(3000L);
                        }
                    }

                    if (ed.K && GameMidlet.a_int != 3) {
                        h_.I("Vào đánh kim cương kiếm xu thôi!");
                        vo.a("Đang vào phòng game..");
                        sr.S().C(3, 0, 0);
                        long var12 = System.currentTimeMillis();

                        label161:
                        while (true) {
                            Thread.sleep(200L);
                            if (System.currentTimeMillis() - var12 > 30000L) {
                                Thread.sleep(1000L);
                                s9.j().X();
                                break;
                            }

                            if (vo.GB != null && vo.GB == _l.X()) {
                                Thread.sleep(1000L);
                                vo.e();
                                sa.r().D(3);
                                d9.Tx = 2;
                                var12 = System.currentTimeMillis();

                                do {
                                    Thread.sleep(200L);
                                    if (System.currentTimeMillis() - var12 > 30000L) {
                                        Thread.sleep(1000L);
                                        s9.j().X();
                                        break label161;
                                    }
                                } while (vo.GB == null || vo.GB != _i.d());

                                Thread.sleep(200L);
                                vo.e();
                                sx.D().Y();
                                e7.O();

                                while (true) {
                                    Thread.sleep(200L);
                                    if (System.currentTimeMillis() - e7.N > (GameMidlet.a_m6.kz_boolean ? 60000L : 10000L)) {
                                        vo.e();
                                        sx.D().Y();
                                        e7.O();
                                    }

                                    if (vo.GB != null && vo.GB == _d.D() || GameMidlet.a_int != 3) {
                                        break label161;
                                    }
                                }
                            }
                        }
                    }

                    if (ed.C) {
                        h_.I("Đi câu cá về cho má nấu canh chua!");
                        this.E.L();
                    }

                    z_long = System.currentTimeMillis();
                } else {
                    long var8;
                    if ((var8 = System.currentTimeMillis()) - var2 > 5000L && m9.r_int == 25) {
                        GameMidlet.a_m6.q(100, (String)var7.elementAt(var6), (byte)1);
                        var2 = var8;
                        var6 = ++var6 % var7.size();
                    }

                    if (var8 - var4 > 60000L && m9.r_int == 25) {
                        sr var10000 = sr.S();
                        _6.w();
                        var10000.d(_6.P_String());
                        var4 = var8;
                    }

                    if (ed.K) {
                        kb var19 = this.r_kb;
                        if (e7.Q) {
                            e7.Q = false;
                            if (GameMidlet.a_int == 3) {
                                m9.r_int = -1;
                                _d.D().d(0);
                                sa.r().D(9);
                                _l.Z = 1;
                                vo.G0.k_boolean = false;
                                var19.d(40, 89);
                                var19.P();
                                z_long = 0L;
                            }
                        } else if (e7.i_boolean) {
                            vo.e();
                            _d.D().d(0);
                            Thread.sleep(5000L);
                            vo.e();
                            sx.D().Y();
                            long var21;
                            e7.N = var21 = System.currentTimeMillis();

                            do {
                                Thread.sleep(200L);
                                if (System.currentTimeMillis() - var21 > 10000L) {
                                    vo.e();
                                    sx.D().Y();
                                    var21 = System.currentTimeMillis();
                                }
                            } while ((vo.GB == null || vo.GB != _d.D()) && GameMidlet.a_int == 3);

                            e7.i_boolean = false;
                        }
                    } else if (ed.C) {
                        this.E.y();
                    }
                }
            }
        } catch (InterruptedException var14) {
        } catch (RuntimeException var15) {
            var15.printStackTrace();
        } catch (kd var16) {
            var16.printStackTrace();
        }

        t4.l_boolean = false;
        e7.i_boolean = false;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
