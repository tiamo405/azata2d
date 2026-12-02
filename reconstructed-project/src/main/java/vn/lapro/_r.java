package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _r extends _j {
    public static _r t__r;
    public int e_int;
    private Image Z;
    private boolean O = false;
    private static int L;
    private static int a_int;
    private static int Q;
    private static int b_int;
    private static int l_int;
    private static int I;
    private static int u_int;
    private static int S;
    private int q_int = 0;
    private long G;
    private int o_int;
    private boolean c_boolean;
    private int x_int;
    private long m_long;
    private long d_long;
    private int w_int;

    public static _r E() {
        return t__r == null ? (t__r = new _r()) : t__r;
    }

    public final void P() {
        super.P();
        this.G();
        this.q_int = 0;
        if (super.g_li == null) {
            this.F();
        }

        this.w();
    }

    public _r() {
        cs.F("/effect.av");
        this.Z = cs.r("tp");
        cs.V();
        this.F();
        tn.A();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                if (this.O && super.K > 0) {
                    vo.k(cx.dN);
                    _t.o().Hu = System.currentTimeMillis();
                    _t.o().N();
                    return;
                } else {
                    if (!this.O) {
                        this.O = true;
                        this.G();
                        super.K = 1 + tn.W(GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length - 1);
                        this.w();
                        return;
                    }

                    this.O = false;
                    return;
                }
            case 1:
                _r var7 = this;

                while (true) {
                    vo.k(cx.p_String);
                    if (var7.q_int >= GameMidlet.a_StringArr2[_v.i__v().O[4]].length) {
                        vo.I(cx.Gh);
                        var7.q_int = 0;
                        return;
                    }

                    String var8;
                    if ((var8 = GameMidlet.a(GameMidlet.a_StringArr2[_v.i__v().O[4]][var7.q_int])) != null) {
                        String[] var9 = vo.S.d(var8, "*");
                        GameMidlet.a_intArr3[_v.i__v().O[4]] = new int[var9.length - 1][];
                        GameMidlet.b_StringArr3[_v.i__v().O[4]] = new String[var9.length - 1][];
                        GameMidlet.a_StringArr3[_v.i__v().O[4]] = new String[var9.length - 1][];

                        for (int var3 = 1; var3 < var9.length; var3++) {
                            String[] var4 = vo.S.d(var9[var3], "\n");
                            GameMidlet.a_StringArr3[_v.i__v().O[4]][var3 - 1] = new String[var4.length - 1];
                            GameMidlet.b_StringArr3[_v.i__v().O[4]][var3 - 1] = new String[var4.length - 2];
                            GameMidlet.a_intArr3[_v.i__v().O[4]][var3 - 1] = new int[var4.length - 2];
                            GameMidlet.a_StringArr3[_v.i__v().O[4]][var3 - 1][0] = var4[0];

                            for (int var5 = 1; var5 < var4.length - 1; var5++) {
                                String[] var6 = vo.S.d(var4[var5], ":");
                                GameMidlet.a_StringArr3[_v.i__v().O[4]][var3 - 1][var5] = var6[0];
                                GameMidlet.b_StringArr3[_v.i__v().O[4]][var3 - 1][var5 - 1] = var6[1];
                                var6[2] = var6[2].substring(0, var6[2].length() - 1);
                                GameMidlet.a_intArr3[_v.i__v().O[4]][var3 - 1][var5 - 1] = Integer.parseInt(var6[2]);
                            }
                        }

                        k9.c();
                        vo.p();
                        var7.G();
                        return;
                    }

                    var7.q_int++;
                }
            case 2:
                this.O = false;
                this.e_int = 0;
                super.K = 0;
                _t.o().P();
        }
    }

    public final void F() {
        if (cx.dZ != null) {
            if (vo.O == 0) {
                super.g_li = new li(cx.dZ, 0);
            }

            if (GameMidlet.a_byte == 0) {
                super.X = new li(cx.Bn, 1);
            }

            super.J = new li(cx.dx_String, 2);
        }
    }

    public final void G() {
        if (vo.O > 0) {
            super.B = true;
        }

        int var1 = 176;
        if (176 > vo.N) {
            var1 = vo.N;
        }

        w1.W().e(cx.GS, var1 * _9.j_int, _j.i_int * 6, 1);
        u_int = w1.W().T + 4;
        S = w1.W().R + w1.o_byte + _9.M;
        I = w1.W().V - (w1.o_byte + (_9.M << 1));
        l_int = GameMidlet.a_StringArr3[_v.i__v().O[4]].length * _j.i_int
            + (this.O ? GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length * _j.i_int : 0)
            - I;
        L = 0;
        a_int = 0;
        if (l_int < 0) {
            l_int = 0;
        }
    }

    public final void i() {
        if (this.o_int != 0) {
            if (a_int < 0 || a_int > l_int) {
                this.o_int = this.o_int - this.o_int / 4;
                a_int = a_int + this.o_int / 20;
                if (this.o_int / 10 <= 1) {
                    this.o_int = 0;
                }
            }

            if (a_int < 0) {
                if (a_int < -I / 2) {
                    a_int = -I / 2;
                    L = 0;
                    this.o_int = 0;
                }
            } else if (a_int > l_int) {
                if (a_int < l_int + I / 2) {
                    a_int = l_int + I / 2;
                    L = l_int;
                    this.o_int = 0;
                }
            } else {
                a_int = a_int + this.o_int / 10;
            }

            L = a_int;
            this.o_int = this.o_int - this.o_int / 10;
            if (this.o_int / 10 == 0) {
                this.o_int = 0;
            }
        } else if (a_int < 0) {
            L = 0;
        } else if (a_int > l_int) {
            L = l_int;
        }

        if (a_int != L) {
            b_int = L - a_int << 2;
            Q = Q + b_int;
            a_int = a_int + (Q >> 4);
            Q &= 15;
        }

        vo.q_m9.r();
    }

    private void v(int var1) {
        this.e_int = var1;
        if (this.e_int >= GameMidlet.a_StringArr3[_v.i__v().O[4]].length) {
            this.e_int = 0;
        }

        if (this.e_int < 0) {
            this.e_int = GameMidlet.a_StringArr3[_v.i__v().O[4]].length - 1;
        }
    }

    public final void Z(int var1, boolean var2) {
        super.K = var1;
        if (super.K >= GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length || super.K <= 0) {
            super.K = 0;
            if (var2) {
                this.O = false;
                this.G();
            }
        }
    }

    public final void l() {
        this.m_long++;
        boolean var2 = false;
        boolean var1 = false;
        if (vo.g(8)) {
            var2 = true;
            if (!this.O) {
                this.v(this.e_int + 1);
            } else {
                this.Z(super.K + 1, true);
            }
        } else if (vo.g(2)) {
            var2 = true;
            if (!this.O) {
                this.v(this.e_int - 1);
            } else {
                this.Z(super.K - 1, true);
            }
        }

        if (vo.r_boolean && vo.g(u_int, S, w1.W().e_int, I)) {
            vo.r_boolean = false;
            this.x_int = a_int;
            this.c_boolean = true;
            this.G = System.currentTimeMillis() / 10L;
        }

        if (this.c_boolean) {
            long var3 = System.currentTimeMillis() / 10L - this.G;
            int var5 = vo.Z();
            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.w_int = vo.D;
                    this.d_long = this.m_long;
                }

                this.o_int = 0;
                int var6 = (L + vo.D - S) / _j.i_int;
                if (this.O) {
                    super.K = var6 - this.e_int;
                } else if (var6 >= 0 && var6 < GameMidlet.a_StringArr3[_v.i__v().O[4]].length) {
                    this.e_int = var6;
                }

                if (tn.h(var5) >= 20 * _9.j_int) {
                    super.B = true;
                } else if (var3 > 10L && var3 < 20L) {
                    super.B = false;
                }

                if ((L = this.x_int + var5) < 0 || L > l_int) {
                    L = this.x_int + var5 / 2;
                }

                a_int = L;
            }

            if (vo.G8 && vo.g(u_int, S, w1.W().e_int, I)) {
                int var9 = (int)(this.m_long - this.d_long);
                int var7;
                if (tn.h(var7 = this.w_int - vo.D) > 40 && var9 < 10 && L > 0 && L < l_int) {
                    this.o_int = var7 / var9 * 10;
                }

                this.d_long = -1L;
                if (Math.abs(var5) < 20 * _9.j_int) {
                    if (var3 <= 10L) {
                        super.B = false;
                    }

                    if (!super.B) {
                        int var8 = (L + vo.D - S) / _j.i_int;
                        if (this.O) {
                            if (var8 - this.e_int > 0 && var8 - this.e_int < GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length) {
                                super.K = var8 - this.e_int;
                                this.K(0, -1);
                            } else {
                                if (var8 - this.e_int <= 0) {
                                    this.O = false;
                                    super.K = 0;
                                    this.e_int = var8;
                                    var2 = true;
                                }

                                if (var8 >= GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length - this.e_int
                                    && var8 < GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length - 1 + GameMidlet.a_StringArr3[_v.i__v().O[4]].length) {
                                    this.O = false;
                                    super.K = 0;
                                    this.e_int = var8 - GameMidlet.a_StringArr3[_v.i__v().O[4]][this.e_int].length + 1;
                                    var2 = true;
                                }
                            }
                        } else if (var8 >= 0 && var8 < GameMidlet.a_StringArr3[_v.i__v().O[4]].length) {
                            this.e_int = var8;
                            this.K(0, -1);
                        }
                    }
                }
            }
        }

        if (vo.G8) {
            this.c_boolean = false;
        }

        if (var2) {
            this.w();
        }

        super.l();
    }

    private void w() {
        if ((L = (this.e_int + (this.O ? super.K : 0)) * _j.i_int - I / 2 + _j.i_int / 2) < 0) {
            L = 0;
        }

        if (L > l_int) {
            L = l_int;
        }
    }

    public final void y(Graphics var1) {
        vo.q_m9.U(var1);
        vo.q_m9.m(var1);
        vo.U(var1);
        w1.W().F(var1);
        if (GameMidlet.a_m6 != null && !GameMidlet.a_m6.S.equals("")) {
            vo.GA.R(var1, cx.GJ + ", " + GameMidlet.a_m6.H, w1.W().T + w1.W().e_int / 2, w1.W().R - _9.C, 2);
        }

        var1.translate(u_int, S);
        var1.setClip(0, 0, w1.W().e_int - 9, w1.W().V - (w1.o_byte + (_9.M << 1)));
        var1.translate(0, -a_int);
        if (!super.B) {
            vo.GU.u(var1, 2 * _9.j_int, this.e_int * _j.i_int + (this.O ? super.K * _j.i_int : 0), w1.W().e_int - 8 - 4 * _9.j_int, _j.i_int);
        }

        int var2 = (_j.i_int - _9.U) / 2;

        for (int var3 = 0; var3 < GameMidlet.a_StringArr3[_v.i__v().O[4]].length; var3++) {
            vo.S.R(var1, GameMidlet.a_StringArr3[_v.i__v().O[4]][var3][0], 24 * _9.j_int, var2, 0);
            var2 += _j.i_int;
            if (this.O && this.e_int == var3) {
                for (int var4 = 1; var4 < GameMidlet.a_StringArr3[_v.i__v().O[4]][var3].length; var4++) {
                    vo.S.R(var1, GameMidlet.a_StringArr3[_v.i__v().O[4]][var3][var4], 36 * _9.j_int, var2, 0);
                    var1.drawImage(this.Z, 24 * _9.j_int, var2 + _9.U / 2, 3);
                    var2 += _j.i_int;
                }
            }
        }

        super.y(var1);
        vo.M(var1);
    }
}
