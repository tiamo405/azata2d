package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _y extends _j {
    public static _y G;
    private Vector W;
    private int f_int = 0;
    private int s_int = 0;
    private _j r__j;
    private li Z;
    private li t_li;
    private li a_li;
    private Image m_Image;
    private int w_int;
    private int S;
    private int o_int;
    private int l_int;
    private int x_int;
    private int L;
    private int e_int;
    private static long c_long;

    public static _y d() {
        if (G == null) {
            G = new _y();
        }

        return G;
    }

    public final void A(_j var1) {
        this.U();
        this.s_int = 0;
        super.K = 0;
        this.r__j = var1;
        this.F();
        super.P();
    }

    public final void U() {
        if (this.m_Image == null) {
            cs.F("/farm.av");
            this.m_Image = cs.r("coin");
            cs.V();
        }

        String var1;
        if (m9.r_int == 25) {
            this.f_int = 1;
            var1 = cx.GO[1];
            ep.u().X(0, 0);
            vo.e();
        } else {
            var1 = cx.GO[0];
            this.f_int = 0;
        }

        this.u();
        w1.W().e(var1, this.o_int, this.l_int, 2);
        if (_l.l_boolean) {
            w1.W().R = 25 + _j.y_int + 1;
        }

        this.S = w1.W().R;
        this.J_void();
    }

    public final void Z(int var1, boolean var2) {
        if (var2 && super.K == var1) {
            if (super.g_li != null) {
                super.g_li.r();
            } else if (super.X != null) {
                super.X.r();
            }
        }

        super.Z(var1, var2);
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                vo.G0.k_boolean = false;
                this.r__j.P();
                this.m_Image = null;
                return;
            case 1:
            case 2:
                if (this.f_int != 0) {
                    vo.J.x(cx.J, 100, 1);
                    return;
                } else {
                    ve var8;
                    if ((var8 = (ve)this.W.elementAt(super.K)).T.indexOf("http://") != -1) {
                        String var16 = vo.S.w(var8.T, "@username", GameMidlet.a_m6.S);
                        vo.U(cx.Jv, new mj(var16));
                        return;
                    } else if (var8.T.indexOf("napthe:") != -1) {
                        String var14 = var8.T.substring(0, var8.T.indexOf("napthe:") + "napthe:".length());
                        String var15 = vo.S.w(var8.T, var14, "");
                        String var9 = var8.x_String;
                        q5[] var3;
                        (var3 = new q5[2])[0] = new q5();
                        var3[1] = new q5();
                        var3[0].c(0);
                        var3[1].c(1);
                        _a.S().t(var3, var9, cx.P, new li(cx.J8, new q2(this, var15, var3)));
                        vo.E = _a.S();
                        return;
                    } else {
                        if (var8.T.indexOf("ServerNap:") == -1) {
                            vo.e();
                            String var13 = var8.A;
                            sa.r().W((byte)-91);
                            sa.r().H(var13);
                            sa.r().U();
                            return;
                        }

                        String var11 = var8.T.substring(0, var8.T.indexOf("ServerNap:") + "ServerNap:".length());
                        String var12 = vo.S.w(var8.T, var11, "");
                        sj.V().W((byte)-76);
                        sj.V().H(var12);
                        sj.V().U();
                        vo.e();
                        return;
                    }
                }
            case 100:
                try {
                    d_ var6 = vo.J;
                    if (vo.J.v_q5.L().equals("")) {
                        return;
                    }

                    d_ var7 = vo.J;
                    var2 = Integer.parseInt(vo.J.v_q5.L());
                    ep.u().X(var2, super.K == 0 ? 1 : 0);
                    vo.e();
                    return;
                } catch (Exception var5) {
                }
        }
    }

    public final void F() {
        this.Z = new li(cx.GO[0], 1);
        super.X = this.Z;
        this.t_li = new li(cx.dZ, 2);
        super.g_li = this.t_li;
        this.a_li = new li(cx.dp_String, 0);
        super.J = this.a_li;
    }

    public _y() {
        new ta(0, 1);
        this.L = 0;
        this.e_int = -1;
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        if (_l.l_boolean) {
            vo.GU.y(var1);
            vo.GU.V(var1, cx.dR.toUpperCase(), GameMidlet.a_m6.kQ[0] + cx.Gu, GameMidlet.a_m6.kQ[2] + cx.Ji);
        } else if (this.r__j != null) {
            this.r__j.v(var1);
        }

        if (_a.S == null || vo.E != _a.S) {
            if (!_l.l_boolean) {
                w1.W().F(var1);
                var1.translate(0, this.S + w1.o_byte + _9.M);
                var1.setClip(this.w_int + 5, 0, this.o_int - 10, w1.W().V - w1.o_byte - 2 * _9.M);
            } else {
                var1.translate(0, this.S);
                var1.setClip(this.w_int + 5, 0, this.o_int - 10, this.l_int);
            }

            if (this.s_int == 1) {
                int var3 = (this.l_int - w1.o_byte + (_9.M << 1)) / 6;
                vo.GO.R(var1, cx.BU + GameMidlet.a_m6.S, this.w_int + this.o_int / 2, var3 / 2, 2);
                if (!_6._e_boolean) {
                    vo.GO.R(var1, cx.Je + ": " + GameMidlet.a_m6.F, this.w_int + this.o_int / 2, var3 / 2 + var3, 2);
                }

                vo.GO.R(var1, GameMidlet.a_m6.kQ[2] + cx.Ji, this.w_int + this.o_int / 2, var3 / 2 + (var3 << 1), 2);
                if (_6._e_boolean) {
                    vo.GO.R(var1, d9.J_String(), this.w_int + this.o_int / 2, var3 / 2 + var3 * 3, 2);
                }
            } else {
                var1.translate(0, -uc.I);
                if (this.f_int == 0) {
                    this.H(var1);
                } else {
                    this.e(var1);
                }
            }

            if (vo.Gx == null || !d4.u_boolean) {
                super.y(var1);
            }

            vo.M(var1);
        }
    }

    public final void u(Vector var1) {
        this.u();
        this.W = var1;
        this.J_void();
        this.L = 0;
    }

    private void J_void() {
        if (this.W != null) {
            this.W.size();
            int var1 = this.W.size() * this.x_int;
            int var2 = this.W.size();
            if (m9.r_int == 25) {
                var1 = this.x_int << 1;
                var2 = 2;
            }

            vo.G0
                .C(
                    this.w_int,
                    this.S + (!_l.l_boolean ? w1.o_byte + _9.M : 0),
                    this.o_int,
                    this.x_int,
                    this.o_int,
                    var1,
                    this.o_int,
                    this.l_int - (w1.o_byte + 2 * _9.M) - _9.M,
                    var2
                );
        }
    }

    private void u() {
        if (_l.l_boolean) {
            this.o_int = vo.N + 8;
            this.l_int = vo.m_int - 25 - _j.y_int + (_9.M << 1);
        } else {
            this.o_int = _t.o().x_int;
            this.l_int = _t.o().q_int;
        }

        this.x_int = _j.i_int;
        this.w_int = vo.f_int - this.o_int / 2;
    }

    private void e(Graphics var1) {
        for (int var2 = 0; var2 < 2; var2++) {
            if (!super.B && var2 == super.K) {
                vo.GU.u(var1, this.w_int + 3 * _9.j_int, var2 * this.x_int + 5, this.o_int - 6 * _9.j_int, this.x_int);
            }

            vo.S.R(var1, cx.u_StringArr[var2], this.w_int + 10 + (super.K == var2 ? this.L : 0), var2 * this.x_int + 5 + this.x_int / 2 - _9.U / 2, 0);
        }
    }

    private void H(Graphics var1) {
        int var2 = this.m_Image.getWidth() + 14;
        int var3 = this.W.size();

        for (int var4 = 0; var4 < var3; var4++) {
            if (var4 == super.K && !super.B) {
                if (_l.l_boolean) {
                    var1.setColor((int)c_long);
                    var1.fillRect(this.w_int, var4 * this.x_int, this.o_int - 3 * _9.j_int, this.x_int);
                } else {
                    vo.GU.u(var1, this.w_int + 6, var4 * this.x_int, this.o_int - 6 * _9.j_int, this.x_int);
                }
            }

            var1.drawImage(this.m_Image, this.w_int + var2 / 2, var4 * this.x_int + this.x_int / 2, 3);
        }

        for (int var6 = 0; var6 < var3; var6++) {
            ve var5 = (ve)this.W.elementAt(var6);
            var1.setClip(this.w_int + var2 - 3, uc.I, this.o_int - var2 - 2, this.l_int - (!_l.l_boolean ? w1.o_byte + 2 * _9.M : 0));
            vo.S.R(var1, var5.x_String, this.w_int + var2, var6 * this.x_int + this.x_int / 2 - _9.U / 2, 0);
        }
    }

    public final void l() {
        super.l();
        if (!_l.l_boolean) {
            if (vo.Gw[4] || vo.Gw[6]) {
                this.e();
            }

            if (vo.r_boolean && vo.S(0, w1.W().R, vo.N, w1.o_byte)) {
                vo.r_boolean = false;
                this.e();
            }
        }
    }

    private void e() {
        String var1;
        if (this.s_int == 0) {
            this.s_int = 1;
            super.X = null;
            var1 = cx.GO[2];
        } else {
            if (this.f_int == 1) {
                var1 = cx.GO[1];
            } else {
                var1 = cx.GO[0];
            }

            this.s_int = 0;
        }

        w1.W().F(var1, this.s_int);
    }

    public final void A(int var1) {
    }

    public final void i() {
        if (this.r__j != null) {
            this.r__j.i();
        }

        int var2;
        if (this.f_int == 0) {
            ve var1 = (ve)this.W.elementAt(super.K);
            var2 = vo.S.Q(var1.x_String);
        } else {
            var2 = vo.S.Q(cx.u_StringArr[super.K]);
        }

        if (var2 > this.o_int - 20) {
            this.L = this.L + this.e_int;
            if (this.L <= -(var2 - (this.o_int - 30))) {
                this.e_int = 1;
            }

            if (this.L > 0) {
                this.e_int = -1;
            }
        } else {
            this.L = 0;
        }

        if (this.s_int == 0) {
            if (m9.r_int != 25) {
                super.X = this.Z;
                super.g_li = null;
            } else {
                super.X = null;
                super.g_li = this.t_li;
            }
        } else {
            super.X = null;
            super.g_li = null;
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }

    static {
        long var0 = 1029144392637704736L;
        long var10002 = 2266783512966975031L ^ var0;
        byte var10001 = -1;
        c_long = var10002;
    }
}
