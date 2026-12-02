package vn.lapro;

import javax.microedition.lcdui.Graphics;

public class _9 {
    public static int j_int = 1;
    public static int M;
    public static int Y;
    public li X;
    public li g_li;
    public li J;
    public static byte z_byte;
    public static byte C;
    public static byte U;
    public static byte N;
    public boolean B;
    public static boolean F = false;
    private static _9[] V;
    private static long kb_long;

    public void F() {
    }

    public void A(int var1) {
    }

    public void y(Graphics var1) {
        vo.U(var1);
        vo.GU.g(var1, this.X, this.g_li, this.J);
    }

    public void j(int var1, int var2) {
    }

    public void d(int var1) {
    }

    public void K(int var1, int var2) {
    }

    private void N(li var1) {
        if (var1 != null) {
            vo.r_boolean = false;
            vo.G8 = false;
            vo.p();
            this.A(var1);
        }
    }

    public void i() {
    }

    public void l() {
        if (GameMidlet.a_int != 8 && System.currentTimeMillis() - ud.U > kb_long) {
            sa.r().o(GameMidlet.a_m6.Y, "Keep connection");
            ud.U = System.currentTimeMillis();
        }

        if ((d9.T9 || _o.K_boolean() && (_o.s_boolean || _o.W)) && System.currentTimeMillis() - d9.TC > (long)(_o.K_boolean() ? 500 : 3500) && d9.TM != null) {
            d9.c(_o.s_boolean ? 100 : 101);
            d9.TC = System.currentTimeMillis();
        }

        if (kn.P && System.currentTimeMillis() - kn.k_long > (long)(kn.v_int * 1000)) {
            String[] var2 = qu.E(wx.A ? wx.T : kn.D, "/n");
            if (vo.GB == _u.G) {
                _u.G.T(var2[kn.t_int]);
            } else {
                sr.S().d(var2[kn.t_int]);
            }

            if (wx.A) {
                wx.A = false;
                kn.P = false;
            }

            kn.k_long = System.currentTimeMillis();
            kn.t_int = ++kn.t_int % var2.length;
        }

        if (vo.G8) {
            if (vo.g(0, vo.l_taArr[0].X, vo.N - 1, vo.y_int)) {
                switch (vo.GU.E()) {
                    case 0:
                        if (vo.O == 0) {
                            this.N(this.X);
                        }
                        break;
                    case 1:
                        if (vo.O == 0) {
                            this.N(this.g_li);
                        }
                        break;
                    case 2:
                        if (vo.O == 0) {
                            this.N(this.J);
                        }
                }
            }

            if (vo.Z_boolean()) {
                if (vo.S(0, 0, 50 * j_int, 50 * j_int)) {
                    if (!_v.P) {
                        if (q5.W) {
                            F = true;
                            q5.W = false;
                        }
                    } else if (F) {
                        q5.W = true;
                    }

                    _v.P = !_v.P;
                    vo.n_vo.sizeChanged(0, 0);
                    vo.G8 = false;
                }

                if (GameMidlet.a_int == 9 && vo.S(50, 0, 50 * j_int, 50 * j_int)) {
                    if (!_v.P) {
                        _v.P = true;
                        _v.i__v().O[4] = 1;
                        vo.n_vo.f();
                        vo.g_h4.o_boolean = true;
                        if (vo.GB == d9.P_d9()) {
                            dj.n().r_wz = d9.P_d9();
                            dj.k_boolean = true;
                        }
                    } else {
                        _v.P = false;
                        _v.i__v().O[4] = 0;
                        vo.n_vo.f();
                        if (vo.GB == d9.P_d9()) {
                            dj.k_boolean = false;
                        }
                    }

                    vo.G8 = false;
                }
            }
        }

        if (vo.g(5)) {
            if (this.g_li != null) {
                vo.p();
                this.A(this.g_li);
                return;
            }

            if (vo.j__m == this) {
                this.A(this.X);
                return;
            }
        } else {
            if (vo.g(12)) {
                this.A(this.X);
                return;
            }

            if (vo.F) {
                if (vo.g(13) || vo.P[13]) {
                    vo.P[13] = false;
                    this.A(this.J);
                    return;
                }
            } else if (vo.g(13)) {
                this.A(this.J);
            }
        }
    }

    public final void A(li var1) {
        if (var1 != null) {
            if (var1.s_hm != null) {
                var1.s_hm.l();
                return;
            }

            if (var1.j__9 != null) {
                var1.j__9.d(var1.I);
                return;
            }

            if (dj.k_boolean) {
                dj.n().K(var1.I, var1.v_short);
                return;
            }

            this.K(var1.I, var1.v_short);
        }
    }

    static {
        S(null);
        long var0 = 811618938199222599L;
        long var10002 = 811618938199307991L ^ var0;
        byte var10001 = -1;
        kb_long = var10002;
    }

    public static void S(_9[] var0) {
        V = var0;
    }

    public static _9[] J() {
        return V;
    }
}
