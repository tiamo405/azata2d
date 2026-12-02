package vn.lapro;

import vn.lapro.GameMidlet;
import vn.lapro._0;
import vn.lapro._1;
import vn.lapro._2;
import vn.lapro._4;
import vn.lapro._9;
import vn.lapro.__;
import vn.lapro._b;
import vn.lapro._c;
import vn.lapro._d;
import vn.lapro._f;
import vn.lapro._g;
import vn.lapro._i;
import vn.lapro._j;
import vn.lapro._k;
import vn.lapro._l;
import vn.lapro._m;
import vn.lapro._o;
import vn.lapro._q;
import vn.lapro._r;
import vn.lapro._t;
import vn.lapro._u;
import vn.lapro._v;
import vn.lapro._w;
import vn.lapro._y;
import vn.lapro._z;
import vn.lapro.co;
import vn.lapro.cs;
import vn.lapro.cx;
import vn.lapro.d1;
import vn.lapro.d4;
import vn.lapro.d9;
import vn.lapro.d_;
import vn.lapro.dj;
import vn.lapro.dx;
import vn.lapro.h4;
import vn.lapro.hm;
import vn.lapro.k6;
import vn.lapro.k9;
import vn.lapro.kq;
import vn.lapro.kv;
import vn.lapro.li;
import vn.lapro.m9;
import vn.lapro.mb;
import vn.lapro.mh;
import vn.lapro.mr;
import vn.lapro.mx;
import vn.lapro.q5;
import vn.lapro.qq;
import vn.lapro.qu;
import vn.lapro.sa;
import vn.lapro.sk;
import vn.lapro.t1;
import vn.lapro.ta;
import vn.lapro.ti;
import vn.lapro.tn;
import vn.lapro.tr;
import vn.lapro.uc;
import vn.lapro.v1;
import vn.lapro.vs;
import vn.lapro.w1;
import vn.lapro.w9;

import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;

public final class vo extends vs implements Runnable, CommandListener {
    public static vo n_vo;
    private static boolean L;
    public static boolean[] Gw = new boolean[14];
    public static boolean[] P = new boolean[14];
    public static boolean[] GS = new boolean[14];
    public static boolean W;
    public static boolean G8;
    public static boolean r_boolean;
    public static int u_int;
    public static int D;
    public static int Gj;
    public static int GR;
    public static long GC = System.currentTimeMillis();
    public static int v_int;
    public static int N = 0;
    public static int m_int;
    public static int f_int;
    public static int V;
    public static int T;
    private static boolean s_boolean;
    public static _j GB;
    public static dx Gv;
    public static _m j__m;
    public static d_ J;
    public static d1 Gs;
    private static int R;
    public static m9 q_m9;
    public static uc G0;
    public static h4 g_h4;
    public static _4 E;
    public static Vector k_Vector = new Vector();
    private static long[] o_longArr;
    public static Vector d_Vector = new Vector();
    public static d4 Gx;
    public static boolean F;
    private static boolean e_boolean;
    public static boolean C;
    public static boolean U;
    public static boolean K = false;
    public static boolean Gh = false;
    public static int GL = -1;
    private static Command Y;
    private static Command Gr;
    private static Object z_Object = new Object();
    public static mr S;
    public static mr GA;
    public static mr a_mr;
    public static mr GO;
    public static mr h_mr;
    public static mr Ga;
    public static mr p_mr;
    public static mr Z;
    public static mx GU;
    public static int y_int = 0;
    private static int G;
    public static int i_int;
    public static int b_int;
    public static Image x_Image;
    public static int O = 1;
    private int B;
    private static boolean I = false;
    public static Image w_Image;
    public static byte H = 0;
    private long t_long = 0L;
    public static Vector Q = new Vector();
    private int M;
    private int X;
    private static Vector A;
    public static li Gp;
    public static ta[] l_taArr = new ta[3];
    public static ta c_ta;

    public vo() {
        this.setFullScreenMode(true);
        N = this.getWidth();
        T = m_int = this.getHeight();
        qu.I();
        new cx();
        _9.j_int = 1;
        if (tn.R(GameMidlet.b_String) == null) {
            t1.R();
        }

        O = 0;
        S = new kv(0);
        GA = new kv(1);
        a_mr = new kv(2);
        GO = new kv(3);
        h_mr = new kv(4);
        Ga = new kv(5);
        p_mr = new kv(6);
        Z = new kv(7);
        GU = new kq();
        _j.y_int = S.n() + 6;
        _9.z_byte = (byte)GO.n();
        _9.C = (byte)GA.n();
        _9.U = (byte)S.n();
        _9.N = (byte)Ga.n();
        this.f();
        f_int = N / 2;
        V = m_int / 2;
        n_vo = this;
        System.gc();
        q5.L(0);
        if (s_boolean = this.getKeyCode(8) == -20) {
            q5.L(1);
        }

        String var1;
        F = (var1 = System.getProperty("microedition.platform")).indexOf("RIM") == 0 || var1.indexOf("BlackBerry") == 0;
        e_boolean = var1.indexOf("NX") == 0;
        C = var1.indexOf("NokiaN7") == 0;
        K = this.hasPointerEvents();
        if (F) {
            R = 5;
            if (var1.indexOf("BlackBerry") == 0) {
                R = 1;
            }

            q5.L(3);
            this.setCommandListener(this);
            Gr = new Command(cx.dp_String, 2, 1);
            Y = new Command(cx.Gi, 1, 1);
            this.addCommand(Y);
            this.addCommand(Gr);
        }

        if (e_boolean) {
            R = 2;
        }

        if (F || e_boolean) {
            o_longArr = new long[4];
        }

        q5.h(
            n_vo.getGameAction(48) == 0
                && n_vo.getGameAction(49) == 0
                && n_vo.getGameAction(50) == 0
                && n_vo.getGameAction(51) == 0
                && n_vo.getGameAction(52) == 0
                && n_vo.getGameAction(53) == 0
                && n_vo.getGameAction(54) == 0
                && n_vo.getGameAction(55) == 0
                && n_vo.getGameAction(56) == 0
                && n_vo.getGameAction(57) == 0
        );
        tn.k();
        j__m = new __();
        Gv = new dx();
        new k9();
        J = new d_();
        q_m9 = new m9();
        G0 = new uc();
        _v.i__v().L();
        GU.m();
        if (this.hasPointerEvents()) {
            A = new Vector();
        }

        v();
        if ((i_int = (G = (int)(Runtime.getRuntime().totalMemory() / 1024L)) / 17) < 60) {
            i_int = 60;
        }
    }

    public static void v() {
        Gp = new li(cx.dk_String, -1);
        __.G().F();
        if (GB != null) {
            GB.F();
        }
    }

    public final void sizeChanged(int var1, int var2) {
        this.setFullScreenMode(true);
        this.f();
    }

    public final void f() {
        N = this.getWidth();
        m_int = this.getHeight();
        _9.Y = 20;
        if (N < 176) {
            _9.Y = 4;
        }

        if (_v.P && K) {
            g_h4 = new h4();
        } else {
            U = false;
            g_h4 = null;
        }

        T = m_int;
        f_int = N / 2;
        GU.m();
        V = m_int / 2;
        GU.i();
        if (j__m != null) {
            j__m = null;
        }

        if (_t.A != null) {
            _t.o().p();
        }

        qq.W().v(m9.r_int);
        if (_z.ah != null) {
            _z.A();
        }

        if (w1.i_w1 != null) {
            w1.W().P();
        }

        if (Gv != null) {
            Gv.P();
            Gv.i(Gv.r_boolean);
        }

        if (GB != null) {
            if (GB == _q.Ip) {
                _q.x();
            }

            if (_u.G == GB) {
                _u.G.K();
            }

            if (_f.S != null) {
                _f.S.g();
            }

            if (_w.wc__w != null) {
                _w.S().w();
            }

            if (_i.Z == GB) {
                _i.Z.H();
            }

            if (_g.x__g == GB) {
                _g.x__g.Q();
            }
        }

        if (J != null) {
            J.N();
        }

        if (dj.Q != null) {
            dj.n().Z();
        }

        if (_1.G != null) {
            _1.Z().K();
        }

        if (K && _j.n_Image == null) {
            cs.F("/main.av");
            _j.n_Image = cs.r("bpa");
            _j.R = cs.r("icon_chat");
            cs.V();
        }

        if (GB != null) {
            if (GB == _r.t__r) {
                _r.E().G();
            }

            if (GB == _v.G) {
                _v.i__v().L();
            }

            if (GB == _c.R__c()) {
                _c.R__c().t();
            }

            if (GB == _y.d()) {
                _y.d().U();
            }

            if (E != null) {
                E = null;
            }
        }
    }

    public static void B(String var0) {
        if (!_l.l_boolean && !var0.equals("")) {
            mh var1;
            (var1 = new mh(var0, -S.Q(var0))).H = N + 10;
            d_Vector.addElement(var1);
            if (H == 0) {
                H = 1;
            }

            if (var0.indexOf("đăng nhập quá nhanh") != -1 && !ti.I) {
                int var2 = Integer.parseInt(qu.R(var0));
                if (GameMidlet.a_GameMidlet.a_Thread != null) {
                    GameMidlet.a_GameMidlet.a_Thread.interrupt();
                    GameMidlet.a_GameMidlet.a_Thread = null;
                }

                GameMidlet.a_GameMidlet.a_Thread = new sk(var2);
                GameMidlet.a_GameMidlet.a_Thread.start();
            }
        }
    }

    public static void D() {
        if (!w9.g().O_boolean()) {
            int var0;
            if ((var0 = _r.E().K - 1) < 0) {
                var0 = 0;
            }

            String var1 = "socket://"
                + GameMidlet.b_StringArr3[_v.i__v().O[4]][_r.E().e_int][var0]
                + ":"
                + GameMidlet.a_intArr3[_v.i__v().O[4]][_r.E().e_int][var0];
            if (F) {
                var1 = _v.c_boolean ? var1 + ";interface=wifi" : var1 + ";deviceside=true";
            }

            w9.g().r(var1);
            sa.r().D();
        }
    }

    public final void J() {
        if (!I) {
            new Thread(this).start();
        }

        I = true;
        w9.g().O();
    }

    public final void run() {
        L = true;

        while (L) {
            try {
                if (this.B > 0) {
                    this.B--;
                    if (this.B == 0) {
                        Display.getDisplay(GameMidlet.a_GameMidlet).vibrate(0);
                    }
                }

                long var1 = System.currentTimeMillis();
                if (++v_int > 10000) {
                    if (System.currentTimeMillis() - this.t_long < -5L && GB == _t.A) {
                        GameMidlet.a_GameMidlet.notifyDestroyed();
                    }

                    v_int = 0;
                }

                if (GL != -1) {
                    if (GL == 1) {
                        this.M += 15;
                    } else {
                        this.X++;
                        if (this.X >= 8) {
                            this.X = 0;
                        }
                    }

                    if (this.M >= V) {
                        this.M = 0;
                        GL = -1;
                    }
                }

                if (GL != 0) {
                    if (g_h4 != null) {
                        h4 var4 = g_h4;
                        if (!g_h4.o_boolean) {
                            if (var4.w_boolean && G8) {
                                var4.w_boolean = false;
                                if (System.currentTimeMillis() / 10L - var4.V > 40L) {
                                    q5.X();
                                    var4.X();
                                } else {
                                    var4.H = -1;
                                    var4.o_boolean = true;
                                }
                            }

                            if (S(var4.g_int, var4.p_int, var4.j_int, var4.W)) {
                                if (W) {
                                    int var10 = (u_int - var4.g_int) / var4.D;
                                    int var22 = (D - var4.p_int) / var4.G;
                                    var4.H = var22 * var4.L + var10;
                                    var22 = var4.H;
                                    if (var4.H == 2) {
                                        var4.V = System.currentTimeMillis() / 10L;
                                        var4.w_boolean = true;
                                    } else {
                                        n_vo.keyPressed(var4.Q[var22]);
                                    }

                                    W = false;
                                }

                                if (G8 && var4.H != -1) {
                                    int var11 = var4.H;
                                    if (var4.H != 2 && var11 < var4.Q.length) {
                                        n_vo.keyReleased(var4.Q[var11]);
                                    }

                                    var4.H = -1;
                                    G8 = false;
                                }
                            }
                        } else if (S(var4.B, var4.X, var4.j_int, var4.W)) {
                            if (W) {
                                int var3 = (u_int - var4.B) / var4.m_int;
                                int var5 = (D - var4.X) / var4.C;
                                var4.H = var5 * var4.Z + var3;
                                var5 = var4.H;
                                if (U && var5 < 9) {
                                    n_vo.keyPressed(var5 + 49);
                                } else if (!U && var5 % 4 != 3) {
                                    n_vo.keyPressed(var5 + 49 - var5 / 4);
                                } else {
                                    switch (var5) {
                                        case 3:
                                            h4.N();
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 8:
                                        default:
                                            break;
                                        case 7:
                                        case 9:
                                            var4.o_boolean = false;
                                            break;
                                        case 10:
                                            n_vo.keyPressed(48);
                                            break;
                                        case 11:
                                            if (U) {
                                                h4.N();
                                            } else {
                                                n_vo.keyPressed(48);
                                            }
                                    }
                                }

                                W = false;
                            }

                            if (G8 && var4.H != -1) {
                                var4.H = -1;
                                G8 = false;
                            }
                        }
                    }

                    if (Gx != null && Gs == null) {
                        Gx.l();
                    }

                    if (k_Vector.size() > 0) {
                        for (int var12 = 0; var12 < k_Vector.size(); var12++) {
                            ((k6)k_Vector.elementAt(var12)).r();
                        }
                    }

                    if (GB != null) {
                        if (dj.k_boolean) {
                            dj.n().l();
                        }

                        if (d_Vector.size() <= 0) {
                            if (H > 0) {
                                H--;
                            }
                        } else {
                            if (H < _9.C) {
                                H++;
                            }

                            mh var13;
                            (var13 = (mh)d_Vector.elementAt(0)).H -= 2;
                            if (var13.H < var13.N) {
                                d_Vector.removeElementAt(0);
                            }
                        }

                        GB.i();
                        if (G0.k_boolean) {
                            uc var14 = G0;
                            if (j__m == null && Gs == null) {
                                if (var14.p_int == 0) {
                                    if (uc.I < 0) {
                                        uc.G = 0;
                                    } else if (uc.I > var14.E) {
                                        uc.G = var14.E;
                                    }
                                } else {
                                    if (uc.I < 0 || uc.I > var14.E) {
                                        if (var14.p_int > 500) {
                                            var14.p_int = 500;
                                        } else if (var14.p_int < -500) {
                                            var14.p_int = -500;
                                        }

                                        var14.p_int = var14.p_int - var14.p_int / 5;
                                        if (tn.h(var14.p_int / 10) <= 10) {
                                            var14.p_int = 0;
                                        }
                                    }

                                    uc.G = uc.I = uc.I + var14.p_int / 15;
                                    var14.p_int = var14.p_int - var14.p_int / 20;
                                }

                                if (var14.H == 0) {
                                    if (uc.l_int < 0) {
                                        uc.q_int = 0;
                                    } else if (uc.l_int > var14.u_int) {
                                        uc.q_int = var14.u_int;
                                    }
                                } else {
                                    if (uc.l_int < 0 || uc.l_int > var14.u_int) {
                                        if (var14.H > 500) {
                                            var14.H = 500;
                                        } else if (var14.H < -500) {
                                            var14.H = -500;
                                        }

                                        var14.H = var14.H - var14.H / 5;
                                        if (tn.h(var14.H / 10) <= 10) {
                                            var14.H = 0;
                                        }
                                    }

                                    uc.q_int = uc.l_int = uc.l_int + var14.H / 15;
                                    var14.H = var14.H - var14.H / 20;
                                }

                                if (uc.I != uc.G) {
                                    var14.g_int = uc.G - uc.I << 2;
                                    var14.B = var14.B + var14.g_int;
                                    uc.I = uc.I + (var14.B >> 4);
                                    var14.B &= 15;
                                }

                                if (uc.l_int != uc.q_int) {
                                    var14.Z = uc.q_int - uc.l_int << 2;
                                    var14.w_int = var14.w_int + var14.Z;
                                    uc.l_int = uc.l_int + (var14.w_int >> 4);
                                    var14.w_int &= 15;
                                }
                            }
                        }

                        if (Gs != null) {
                            Gs.l();
                        } else if (E != null) {
                            if (Gx == null) {
                                E.l();
                            }
                        } else if (j__m != null) {
                            j__m.l();
                            if (j__m != null) {
                                j__m.i();
                            }
                        } else {
                            if (E == null && !dj.k_boolean) {
                                GB.l();
                            }

                            if (G0.k_boolean && E == null) {
                                G0.r();
                            }
                        }

                        if (v_int % 20 == 10) {
                            k9.Z();
                            t1.H();
                            if ((byte)((int)(Runtime.getRuntime().freeMemory() / 1024L)) < 100) {
                                System.gc();
                            }
                        }
                    }

                    if (Gx != null) {
                        Gx.i();
                    }

                    r_boolean = false;
                    G8 = false;

                    for (int var15 = 0; var15 < Q.size(); var15++) {
                        v1 var19;
                        if ((var19 = (v1)Q.elementAt(var15)).m_int > 0) {
                            var19.m_int--;
                        } else {
                            var19.j_int++;
                            if (var19.j_int > 40) {
                                var19.O = null;
                                Q.removeElement(var19);
                            }

                            if (var19.j_int < 3) {
                                var19.v_int = var19.v_int + -2 * var19.X;
                            } else {
                                var19.v_int = var19.v_int + var19.X;
                            }
                        }
                    }

                    if (F || e_boolean) {
                        for (int var16 = 0; var16 < 4; var16++) {
                            if (GS[(var16 << 1) + 2] && System.currentTimeMillis() / 100L - o_longArr[var16] > (long)R) {
                                GS[(var16 << 1) + 2] = false;
                            }
                        }
                    }
                }

                this.repaint();
                if (F) {
                    Object var20 = z_Object;
                    synchronized (z_Object) {
                        try {
                            z_Object.wait(1000L);
                        } catch (InterruptedException var7) {
                            var7.printStackTrace();
                        }
                    }
                }

                this.serviceRepaints();
                long var18 = System.currentTimeMillis() - var1;

                try {
                    if (var18 < (long)co.r_int) {
                        Thread.sleep((long)co.r_int - var18);
                    } else {
                        Thread.sleep(1L);
                    }
                } catch (InterruptedException var6) {
                }
            } catch (Exception var9) {
                var9.printStackTrace();
            }
        }
    }

    public final void E(int var1) {
        GC = System.currentTimeMillis();
        if (GL == -1) {
            this.t_long = System.currentTimeMillis();
            if (s_boolean) {
                switch (this.getGameAction(var1)) {
                    case 1:
                        GS[2] = true;
                        Gw[2] = true;
                        return;
                    case 2:
                        GS[4] = true;
                        Gw[4] = true;
                        return;
                    case 3:
                    case 4:
                    case 7:
                    default:
                        if (var1 == -21) {
                            var1 = -6;
                        } else if (var1 == -22) {
                            var1 = -7;
                        }
                        break;
                    case 5:
                        GS[6] = true;
                        Gw[6] = true;
                        return;
                    case 6:
                        GS[8] = true;
                        Gw[8] = true;
                        return;
                    case 8:
                        GS[5] = true;
                        Gw[5] = true;
                        return;
                }
            } else if (F) {
                long var2 = System.currentTimeMillis() / 100L;
                switch (var1) {
                    case -8:
                        GS[5] = true;
                        Gw[5] = true;
                        return;
                    case -7:
                    case -6:
                    case -5:
                    case -4:
                    case -3:
                    case -2:
                    case -1:
                    case 0:
                    case 3:
                    case 4:
                    default:
                        break;
                    case 1:
                        o_longArr[0] = var2;
                        GS[2] = true;
                        Gw[2] = true;
                        return;
                    case 2:
                        o_longArr[1] = var2;
                        GS[4] = true;
                        Gw[4] = true;
                        return;
                    case 5:
                        o_longArr[2] = var2;
                        GS[6] = true;
                        Gw[6] = true;
                        return;
                    case 6:
                        o_longArr[3] = var2;
                        GS[8] = true;
                        Gw[8] = true;
                        return;
                }
            }

            if (Gs != null) {
                Gs.A(var1);
            } else if (E != null) {
                E.A(var1);
            } else if (j__m == null) {
                if (dj.k_boolean) {
                    dj.n().G(var1);
                } else {
                    GB.A(var1);
                }
            }

            if (e_boolean) {
                long var4 = System.currentTimeMillis() / 100L;
                switch (var1) {
                    case -39:
                    case -2:
                        o_longArr[3] = var4;
                        break;
                    case -38:
                    case -1:
                        o_longArr[0] = var4;
                        break;
                    case -4:
                        o_longArr[2] = var4;
                        break;
                    case -3:
                        o_longArr[1] = var4;
                }
            }

            switch (var1) {
                case -39:
                case -2:
                    GS[8] = true;
                    Gw[8] = true;
                    return;
                case -38:
                case -1:
                    GS[2] = true;
                    Gw[2] = true;
                    return;
                case -22:
                case -7:
                    GS[13] = true;
                    Gw[13] = true;
                    return;
                case -21:
                case -6:
                    GS[12] = true;
                    Gw[12] = true;
                    return;
                case -5:
                case 10:
                    GS[5] = true;
                    Gw[5] = true;
                    return;
                case -4:
                    GS[6] = true;
                    Gw[6] = true;
                default:
                    return;
                case -3:
                    GS[4] = true;
                    Gw[4] = true;
                    return;
                case 35:
                    GS[11] = true;
                    Gw[11] = true;
                    return;
                case 42:
                    GS[10] = true;
                    Gw[10] = true;
            }
        }
    }

    public static boolean g(int var0) {
        if (Gw[var0]) {
            Gw[var0] = false;
            return true;
        } else {
            return false;
        }
    }

    public final void f(int var1) {
        if (s_boolean) {
            switch (this.getGameAction(var1)) {
                case 1:
                    GS[2] = false;
                    return;
                case 2:
                    GS[4] = false;
                    return;
                case 3:
                case 4:
                case 7:
                default:
                    if (var1 == -21) {
                        var1 = -6;
                    } else if (var1 == -22) {
                        var1 = -7;
                    }
                    break;
                case 5:
                    GS[6] = false;
                    return;
                case 6:
                    GS[8] = false;
                    return;
                case 8:
                    GS[5] = false;
                    return;
            }
        } else if (F && var1 == 27) {
            var1 = -7;
        }

        switch (var1) {
            case -39:
            case -2:
                if (!e_boolean && !F) {
                    GS[8] = false;
                }

                P[8] = true;
                return;
            case -38:
            case -1:
                if (!e_boolean && !F) {
                    GS[2] = false;
                }

                P[2] = true;
                return;
            case -22:
            case -7:
                GS[13] = false;
                P[13] = true;
                return;
            case -21:
            case -6:
                GS[12] = false;
                P[12] = true;
                return;
            case -5:
            case 10:
                GS[5] = false;
                P[5] = true;
                return;
            case -4:
                if (!e_boolean && !F) {
                    GS[6] = false;
                }

                P[6] = true;
            default:
                return;
            case -3:
                if (!e_boolean && !F) {
                    GS[4] = false;
                }

                P[4] = true;
                return;
            case 35:
                GS[11] = false;
                P[11] = true;
                return;
            case 42:
                GS[10] = false;
                P[10] = true;
        }
    }

    protected final void pointerDragged(int var1, int var2) {
        GC = System.currentTimeMillis();
        A.addElement(new ta(var1, var2));
        u_int = var1;
        D = var2;
    }

    protected final void pointerPressed(int var1, int var2) {
        GC = System.currentTimeMillis();
        r_boolean = true;
        W = true;
        Gj = var1;
        GR = var2;
        u_int = var1;
        D = var2;
    }

    protected final void pointerReleased(int var1, int var2) {
        W = false;
        G8 = true;
        u_int = var1;
        D = var2;
    }

    public static void B() {
        G8 = false;

        for (int var0 = 0; var0 < 14; var0++) {
            Gw[var0] = false;
        }
    }

    public static void l() {
        G8 = false;
        W = false;

        for (int var0 = 0; var0 < 14; var0++) {
            GS[var0] = false;
        }
    }

    public static void r() {
        W = false;

        for (int var0 = 0; var0 < 14; var0++) {
            P[var0] = false;
        }
    }

    public static String i(String var0, int var1) {
        String var2 = "";

        for (int var3 = 0; var3 < var0.length(); var3++) {
            var2 = var2 + (char)(var0.charAt(var3) + var1);
        }

        return var2;
    }

    public static void j(int var0, int var1, int var2, int var3) {
        Q.addElement(new v1(var1, var2, var0, -1, null, var3, -1, -1));
    }

    public static void u(int var0, int var1, int var2, int var3) {
        Q.addElement(new v1(var1, var2, var0, -1, null, 0, var3, -1));
    }

    public static void y(int var0, int var1, int var2, Image var3, int var4) {
        Q.addElement(new v1(var1, var2, var0, -1, var3, var4, -1, -1));
    }

    public static void V(String var0, int var1, int var2, int var3, int var4) {
        Q.addElement(new v1(var1, var2, var0, -1, var3, var4));
    }

    public static void M(Graphics var0) {
        var0.drawImage(x_Image, 0, 1, 0);
    }

    public static void k(Graphics var0) {
        var0.drawImage(x_Image, 0, 1, 0);
    }

    protected final void paint(Graphics var1) {
        var1.translate(0, 0);
        if (tr.d()) {
            var1.setClip(0, 0, N, m_int);
            var1.setColor(1514276);
            var1.fillRect(0, 0, N, m_int);
            if (Gs != null) {
                Gs.y(var1);
            }

            tr.G(var1);
        } else {
            if (GL != 0) {
                if (GB != null) {
                    GB.y(var1);
                }

                if (k_Vector.size() > 0 && GB != _i.Z && GB != _g.x__g) {
                    for (int var3 = 0; var3 < k_Vector.size(); var3++) {
                        ((k6)k_Vector.elementAt(var3)).V(var1);
                    }
                }

                if (dj.k_boolean) {
                    dj.n().y(var1);
                }

                if (E != null) {
                    E.y(var1);
                }

                if (Gs != null) {
                    Gs.y(var1);
                } else if (j__m != null) {
                    j__m.y(var1);
                }

                if (Gx != null) {
                    Gx.y(var1);
                }

                Graphics var10 = var1;
                U(var1);
                var1.translate(-qq.W().u_int, -qq.W().g_int);

                for (int var4 = 0; var4 < Q.size(); var4++) {
                    v1 var10000 = (v1)Q.elementAt(var4);
                    Graphics var6 = var10;
                    v1 var5 = var10000;
                    if (GB == _q.Ip) {
                        U(var6);
                    }

                    if (var5.m_int <= 0) {
                        int var7 = _9.j_int;
                        if (GB == _u.G && (_u.a_boolean || _u.Q3) || GB == _q.Ip) {
                            var7 = 1;
                        }

                        mr var8 = h_mr;
                        if (var5.J) {
                            if (var5.Q == 0) {
                                var8 = Ga;
                            } else {
                                var8 = GA;
                            }
                        }

                        var8.R(var6, var5.S, var5.c_int * var7, var5.v_int * var7, 2);
                        if (var5.O == null) {
                            if (var5.e_short != -1) {
                                t1.o(var6, var5.e_short, var5.c_int * var7, (var5.v_int - 5) * var7, 33);
                            } else if (var5.l_short != -1) {
                                k9.J(var6, var5.l_short, var5.c_int * var7, (var5.v_int - 5) * var7, 33);
                            }
                        } else if (!var5.J) {
                            var6.drawImage(var5.O, var5.c_int * var7, var5.v_int * var7, 33);
                        }
                    }
                }

                if (H > 0) {
                    var10 = var1;
                    var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
                    var1.setClip(0, 0, N, m_int);
                    var1.setColor(0);

                    for (int var14 = 0; var14 < N / 30 + 1; var14++) {
                        var10.drawImage(w_Image, var14 * 30, H - 30, 0);
                    }

                    var10.fillRect(0, H, N, 1);
                    if (d_Vector.size() > 0) {
                        U(var10);
                        int var15 = H / 2 - _9.C / 2;
                        var10.setClip(0, var15, N, _9.C + 2);
                        mh var18 = (mh)d_Vector.elementAt(0);
                        GA.R(var10, var18.i_String, var18.H, var15, 0);
                        U(var10);
                    }
                }
            }

            if (GL != -1) {
                U(var1);
                var1.setColor(1);
                var1.fillRect(0, 0, N, V - this.M);
                var1.fillRect(0, V + this.M, N, V - this.M + 2 + y_int);
                if (GL != 1) {
                    dx.v_t.H(this.X, f_int, V, 0, 3, var1);
                }
            }

            if (g_h4 != null) {
                Graphics var20 = var1;
                h4 var19 = g_h4;
                var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
                var1.setClip(var19.g_int - 4, var19.p_int - 4, var19.j_int + 4, var19.W + 4);
                if (var19.o_boolean) {
                    var1.setClip(var19.g_int, var19.p_int, var19.j_int, var19.W);
                    w1.f(var19.B, var19.X, var19.j_int, var19.W, 8705740, var1);
                    var1.setColor(1);
                    var1.drawRect(var19.B, var19.X, var19.j_int - 1, var19.W - 1);

                    for (int var24 = 1; var24 < var19.Z; var24++) {
                        var20.fillRect(var19.B + var24 * var19.m_int, var19.X, 1, var19.W);
                    }

                    for (int var25 = 1; var25 < var19.N; var25++) {
                        var20.fillRect(var19.B, var19.X + var25 * var19.C, var19.j_int, 1);
                    }

                    for (int var26 = 0; var26 < var19.T.length; var26++) {
                        int var28 = var19.X + var26 / var19.Z * var19.C;
                        var20.setClip(var19.B + var26 % var19.Z * var19.m_int, var28 - 5, var19.m_int, var19.C + 5);
                        if (var19.H == var26) {
                            var20.setColor(14279153);
                            var20.fillRect(var19.B + var26 % var19.Z * var19.m_int + 1, var28 + 1, var19.m_int - 2, var19.C - 2);
                        }

                        S.R(var20, var19.d_StringArr[var26], var19.B + var26 % var19.Z * var19.m_int + var19.m_int / 2, var28 - 5 + var19.C / 2, 2);
                    }
                } else {
                    var1.setClip(var19.g_int - 4, var19.p_int - 4, var19.j_int + 4, var19.W + 4);
                    w1.f(var19.g_int, var19.p_int, var19.j_int, var19.W, 8705740, var1);
                    var1.setColor(0);
                    var1.drawRect(var19.g_int, var19.p_int, var19.j_int - 1, var19.W - 1);

                    for (int var21 = 1; var21 < var19.L + 1; var21++) {
                        var20.fillRect(var19.g_int + var21 * var19.D, var19.p_int, 1, var19.W);
                    }

                    for (int var22 = 1; var22 < var19.M; var22++) {
                        var20.fillRect(var19.g_int, var19.p_int + var22 * var19.G, var19.j_int, 1);
                    }

                    for (int var23 = 0; var23 < var19.K.length; var23++) {
                        if (var19.H == var23) {
                            var20.setColor(14279153);
                            var20.fillRect(var19.g_int + var23 % var19.L * var19.D + 1, var19.p_int + var23 / var19.L * var19.G + 1, var19.D - 2, var19.G - 2);
                        }

                        int var27 = var19.g_int + var23 % var19.L * var19.D + var19.D / 2;
                        int var12 = var19.p_int + var23 / var19.L * var19.G + var19.G / 2;
                        if (var19.K[var23].equals("ABC")) {
                            S.R(var20, q5.o_StringArr[q5.i_int], var27, var12 - 5, 2);
                        } else {
                            for (int var16 = 0; var16 < 4; var16++) {
                                if (var19.K[var23].equals(var19.q_StringArr[var16])) {
                                    w1.j_t.H(0, var27, var12, var19.R[var16], 3, var20);
                                }
                            }
                        }
                    }
                }

                var20.setClip(var19.g_int - 4, var19.p_int - 4, var19.j_int + 4, var19.W + 4);
                var20.setColor(2378578);
                if (U) {
                    var20.drawRect(var19.g_int - 4, var19.p_int, 4, var19.W);
                    var20.setColor(6201499);
                    var20.fillRect(var19.g_int - 4 + 1, var19.p_int + 1, 3, var19.W - 2);
                    var20.setColor(2716523);
                    var20.fillRect(var19.g_int - 4 + 3, var19.p_int + 1, 1, var19.W - 1);
                } else {
                    var20.drawRect(var19.g_int, var19.p_int - 4, var19.j_int, 4);
                    var20.setColor(6201499);
                    var20.fillRect(var19.g_int + 1, var19.p_int - 4 + 1, var19.j_int - 2, 3);
                    var20.setColor(2716523);
                    var20.fillRect(var19.g_int + 1, var19.p_int - 4 + 3, var19.j_int - 1, 1);
                }
            }

            U(var1);
            if (F) {
                Object var17 = z_Object;
                synchronized (z_Object) {
                    z_Object.notify();
                }
            }
        }
    }

    public static void U(Graphics var0) {
        var0.translate(-var0.getTranslateX(), -var0.getTranslateY());
        var0.translate(0, 0);
        var0.setClip(0, 0, N, T);
    }

    public static void p() {
        Gv.i(false);
        Gs = null;
    }

    public static void H(String var0) {
        dx var2 = Gv;
        if (var0 != null) {
            var2.y_String = var0;
            var2.P();
            var2.U();
            var2.h_long = (long)I();
        }
    }

    public static void I(String var0) {
        Gv.k(var0, new li(cx.Jr, -1), null);
    }

    public static void b(String var0, Vector var1) {
        if (_l.l_boolean) {
            Gv.k(var0, null, var1);
        } else {
            Gv.k(var0, new li("", -1), var1);
        }
    }

    public static void U(String var0, hm var1) {
        Vector var2;
        (var2 = new Vector()).addElement(new li(cx.B7, var1));
        var2.addElement(Gp);
        b(var0, var2);
    }

    public static void h(String var0, int var1, _9 var2) {
        Vector var3;
        (var3 = new Vector()).addElement(new li(cx.B7, var1, var2));
        var3.addElement(Gp);
        b(var0, var3);
    }

    public static void s(String var0, hm var1) {
        Vector var2;
        (var2 = new Vector()).addElement(new li(cx.Jr, var1));
        b(var0, var2);
    }

    public static void F(String var0, int var1) {
        Vector var2;
        (var2 = new Vector()).addElement(new li(cx.B7, var1));
        var2.addElement(Gp);
        b(var0, var2);
    }

    public static void U(String var0, int var1, _9 var2) {
        Vector var3;
        (var3 = new Vector()).addElement(new li(cx.Jr, var1, var2));
        b(var0, var3);
    }

    public static void a(String var0) {
        Gv.k(var0, null, null);
        Gv.i(true);
    }

    public static void k(String var0) {
        Gv.k(var0, new li(cx.z_String, -1), null);
    }

    public static void e() {
        a(cx.p_String);
    }

    public static String c(int var0, int var1, int var2) {
        String var3 = "";
        if (var0 > 0) {
            var3 = var3 + b(var0) + cx.Gu;
        }

        if (var1 > 0) {
            if (var0 > 0) {
                var3 = var3 + " - ";
            }

            var3 = var3 + b(var1) + cx.Ji;
        }

        if (var2 >= 0) {
            if (!var3.equals("")) {
                var3 = var3 + " - ";
            }

            var3 = var3 + b(var2) + cx.G1;
        }

        return var3;
    }

    public static String x(int var0, int var1, boolean var2) {
        String var3 = "";
        if (var0 > 0) {
            var3 = var3 + b(var0) + (var2 ? cx.Gu : cx.Jd);
        }

        if (var1 > 0) {
            if (var0 > 0) {
                var3 = var3 + " - ";
            }

            var3 = var3 + b(var1) + cx.Ji;
        }

        return var3;
    }

    public static String b(int var0) {
        String var1 = "";
        int var2 = var0 / 1000 + 1;

        for (int var3 = 0; var3 < var2; var3++) {
            if (var0 < 1000) {
                var1 = var0 + var1;
                break;
            }

            int var4;
            var1 = (var4 = var0 % 1000) == 0 ? ".000" + var1 : (var4 < 10 ? ".00" + var4 + var1 : (var4 < 100 ? ".0" + var4 + var1 : "." + var4 + var1));
            var0 /= 1000;
        }

        return var1;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == null || command == List.SELECT_COMMAND) {
            int n2 = ((List)null).getSelectedIndex();
            if (n2 != 0) {
                _l.l_boolean = true;
                _l.X().P();
            }
            Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(this);
            this.setFullScreenMode(true);
        } else if (command == null) {
            if (GB == _0.x__0) {
                _l.X().P();
            } else {
                d9.P_d9().P();
            }
            Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(this);
            this.setFullScreenMode(true);
        }
        if (command == Y) {
            vo.Gw[12] = true;
            return;
        }
        if (command == Gr) {
            vo.Gw[13] = true;
        }
    }

    public static boolean S(int var0, int var1, int var2, int var3) {
        return !W && !G8 ? false : g(var0, var1, var2, var3);
    }

    public static boolean g(int var0, int var1, int var2, int var3) {
        return u_int >= var0 && u_int <= var0 + var2 && D >= var1 && D <= var1 + var3;
    }

    public static void B(int var0, int var1, hm var2, hm var3, hm var4) {
        String var5 = "";
        Vector var6 = new Vector();
        if (var0 > 0) {
            var6.addElement(new li(var1 <= 0 ? cx.B7 : cx.Gu, var2));
            var5 = " " + var0 + cx.Gu;
        }

        if (var1 > 0) {
            var6.addElement(new li(var0 <= 0 ? cx.B7 : cx.Ji, var3));
            var5 = " " + var1 + cx.Ji;
        }

        var5 = var6.size() == 1 ? cx.dt_String + var5 + " " + cx.dk_String + " ?" : cx.Gc + " \n" + var0 + cx.Gu + " - " + var1 + " " + cx.Ji;
        if (var4 == null) {
            var6.addElement(Gp);
        } else {
            var6.addElement(new li(cx.dk_String, var4));
        }

        b(var5, var6);
    }

    public static int I() {
        return (int)(System.currentTimeMillis() / 1000L);
    }

    public static int u() {
        return Gj - u_int;
    }

    public static int Z() {
        return GR - D;
    }

    public static boolean Z_boolean() {
        return Gs == null
            && j__m == null
            && GB != _f.S
            && GB != _z.C()
            && GB != _c.b__c
            && GB != _i.Z
            && GB != _g.x__g
            && GB != _k.c__k
            && GB != _l.s__l
            && GB != _w.wc__w
            && !(GB instanceof _b)
            && GB != _y.G
            && !_o.u_boolean
            && !_o.r_boolean
            && GB != _2.O
            && (GB != _d.sI || !_u.a_boolean);
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }
}
