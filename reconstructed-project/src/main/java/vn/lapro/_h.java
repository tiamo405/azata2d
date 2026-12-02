package vn.lapro;

import vn.lapro.GameMidlet;
import vn.lapro._9;
import vn.lapro._j;
import vn.lapro.cs;
import vn.lapro.cx;
import vn.lapro.d8;
import vn.lapro.hm;
import vn.lapro.k9;
import vn.lapro.kt;
import vn.lapro.li;
import vn.lapro.m6;
import vn.lapro.m9;
import vn.lapro.mg;
import vn.lapro.qr;
import vn.lapro.t;
import vn.lapro.ta;
import vn.lapro.tn;
import vn.lapro.v;
import vn.lapro.vo;
import vn.lapro.wj;
import vn.lapro.wn;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _h extends _j {
    private static _h mn__h;
    private Image l_Image;
    private Image mC;
    private Image m4_Image;
    private Image e_Image;
    private t Z;
    private int mj_int;
    private int P;
    private int S;
    private int W;
    private int s_int;
    private int A;
    private int m7_int;
    private ta mS;
    private boolean o_boolean;
    private boolean O;
    private boolean m8_boolean = false;
    private _j m9__j;
    private short r_short;
    private li mq_li;
    private li mT;
    private li b_li;
    private li G;
    private li u_li;
    private li t_li;
    private Vector mm_Vector = new Vector();
    private long md_long = 0L;
    public boolean[] mg_booleanArr;
    public Vector q_Vector;
    public static boolean L;
    static short x_short;
    static int f_int;
    public static int w_int;
    static boolean mh_boolean;
    public static hm mB = null;
    public static int Q = 1200;
    public static int mt_int = 1;
    public static int d_int = 0;
    public static int m_int = 0;
    private static int I;

    public static _h W() {
        return mn__h == null ? (mn__h = new _h()) : mn__h;
    }

    public final void Z(_j var1, short var2) {
        this.m9__j = var1;
        this.r_short = var2;
        vo.GS[5] = false;
        super.P();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.m8_boolean = true;
                return;
            case 1:
                return;
            case 2:
                this.m7_int = this.s_int = 90;
                this.m9__j.P();
                _h var4 = this;
                this.O = false;
                this.m8_boolean = true;
                super.g_li = this.mq_li;
                super.X = this.u_li;

                for (int var5 = 0; var5 < 3; var5++) {
                    var4.mg_booleanArr[var5] = false;
                }

                var4.q_Vector.removeAllElements();

                try {
                    n(var4.mm_Vector, GameMidlet.a_m6, 0);
                } catch (Exception var3) {
                }

                w_int = 0;
                return;
            case 3:
                L = false;
                super.g_li = this.mT;
                super.J = null;
                return;
        }
    }

    public _h() {
        cs.F("/dialLucky.av");
        this.l_Image = cs.r("c");
        this.m4_Image = cs.r("sq");
        this.e_Image = cs.r("q");
        this.Z = t.j("st", 11 * _9.j_int, 11 * _9.j_int);
        this.mC = cs.r("cb");
        cs.V();
        if (vo.N < 200) {
            this.mj_int = 80;
        } else {
            this.mj_int = 90;
        }

        this.mS = new ta(vo.N, vo.V);
        this.S = 30;
        this.A = 360 / this.S;
        this.mq_li = new li(cx.i_String, 0);
        this.mT = new li(cx.p_String, 1);
        this.b_li = new li(cx.dp_String, 2);
        this.G = new li("Dừng quay", 3);
        this.u_li = new li("Menu", new v());
        this.t_li = new li("Quay tiếp", new wj(this));
        super.g_li = this.mq_li;
        super.X = this.u_li;
        super.J = this.b_li;
        this.s_int = 90;
        this.mg_booleanArr = new boolean[3];
        this.q_Vector = new Vector();
    }

    private static void n(Vector var0, m6 var1, int var2) {
        try {
            for (int var3 = 0; var3 < var0.size(); var3++) {
                qr var4 = (qr)var0.elementAt(var3);
                String var5 = "";
                switch (var4.Y) {
                    case 1:
                        wn var9 = k9.J(var4.i_short);
                        kt var10 = k9.E[var9.S];
                        int var11 = var1.H;
                        int var7 = var1.G - 50;
                        vo.y(
                            0,
                            var11,
                            var7,
                            tn.M(var10.w_short * _9.j_int, var10.Z * _9.j_int, var10.p_short * _9.j_int, var10.U * _9.j_int, k9.j(var10.V).Z),
                            var2
                        );
                        break;
                    case 2:
                        var5 = "+" + var4.D + cx.Gu;
                        var1.g(var1.kQ[0] + var4.D);
                        var2 += 20;
                        break;
                    case 3:
                        var5 = "+" + var4.H + " xp";
                        var1.G(var1.kU + var4.H);
                        var2 += 20;
                        break;
                    case 4:
                        var5 = "+" + var4.C + cx.Ji;
                        int[] var6 = var1.kQ;
                        var1.kQ[2] = var1.kQ[2] + var4.C;
                        var2 += 20;
                }

                if (!var5.equals("")) {
                    vo.V(var5, var1.H, var1.G - 50, 1, var2);
                }
            }
        } catch (Exception var8) {
        }
    }

    public final void i() {
        int n2;
        int n3;
        int n4;
        int n5;
        this.m9__j.i();
        if (this.W > 0) {
            this.P -= this.W;
            if (this.P < 0) {
                this.P += 7200;
            }
            if (this.W < 10) {
                if (this.P / 20 % 30 == 0) {
                    this.W = 0;
                }
            } else {
                --this.W;
            }
            if (vo.v_int % 8 == 4) {
                int n6 = tn.W(this.A);
                n5 = this.P / 20 + n6 * this.S;
                if (n5 > 360) {
                    n5 -= 360;
                }
                n5 = tn.G(n5);
                int n7 = this.mj_int;
                n6 = n7 * tn.L(n5) >> 10;
                n7 = this.mj_int;
                n5 = -(n7 * tn.V(n5)) >> 10;
                this.l(this.mS.e_int + n6, this.mS.X + n5);
            }
        } else if (this.o_boolean) {
            _h _h2 = this;
            this.o_boolean = false;
            this.O = true;
            this.m8_boolean = false;
            this.md_long = System.currentTimeMillis() / 1000L;
            for (n5 = 0; n5 < _h2.mm_Vector.size(); ++n5) {
                qr qr2 = (qr)_h2.mm_Vector.elementAt(n5);
                n4 = n5 == 0 ? 150 : (n5 == 1 ? 180 : 210);
                n3 = tn.G(n4);
                n4 = _h2.mj_int;
                int n8 = n4 * tn.L(n3) >> 10;
                n4 = _h2.mj_int;
                n3 = -(n4 * tn.V(n3)) >> 10;
                qr2.J = _h2.mS.e_int + n8;
                qr2.s_int = _h2.mS.X + n3;
            }
        }
        if (this.g_li == this.mT) {
            int n9 = 0;
            for (n5 = 0; n5 < this.mg_booleanArr.length; ++n5) {
                if (!this.mg_booleanArr[n5]) continue;
                ++n9;
            }
            if (n9 == 3) {
                this.g_li = this.t_li;
                this.J = this.b_li;
            } else if (!(L || this.o_boolean || this.O || this.W > 0)) {
                this.g_li = this.mq_li;
            }
        }
        for (n2 = 0; n2 < this.q_Vector.size(); ++n2) {
            mg mg2;
            mg mg3 = mg2 = (mg)this.q_Vector.elementAt(n2);
            mg2.H = mg3.H + mg2.Y;
            if (mg2.Y > 1 || mg2.Y < -1) {
                n4 = mg2.Y;
                n3 = mg2.Y;
                mg2.Y = n4 - n3 / tn.h(mg2.Y);
            }
            mg2.G += mg2.v_int;
            ++mg2.v_int;
            ++mg2.f_int;
            if (mg2.f_int <= 20) continue;
            this.q_Vector.removeElement(mg2);
        }
        if (this.O) {
            for (n2 = 0; n2 < this.mm_Vector.size(); ++n2) {
                if (this.mg_booleanArr[n2] || System.currentTimeMillis() / 100L - this.md_long <= (long)((n2 + 1) * 5)) continue;
                this.mg_booleanArr[n2] = true;
                qr qr3 = (qr)this.mm_Vector.elementAt(n2);
                this.l(qr3.J, qr3.s_int);
            }
        }
    }

    private void l(int var1, int var2) {
        for (int var3 = 0; var3 < 10; var3++) {
            byte var4 = 1;
            if (var3 % 2 == 0) {
                var4 = -1;
            }

            mg var5;
            (var5 = new mg(var1, var2)).f_int = 0;
            var5.Y = var4 * (tn.W(80) / 10);
            var5.v_int = -tn.W(70) / 10;
            this.q_Vector.addElement(var5);
        }
    }

    public final void l() {
        if (!this.O) {
            if (vo.GU.E() == 1) {
                if (vo.W) {
                    vo.GS[5] = true;
                }

                if (vo.G8) {
                    vo.P[5] = true;
                }
            }

            if (vo.GS[5] && !this.o_boolean && this.m8_boolean) {
                if (this.s_int < 270) {
                    this.s_int += 3;
                }
            } else if (this.s_int > 90) {
                this.s_int -= 3;
            }

            if (vo.P[5]) {
                if (this.s_int > 90 && !this.o_boolean && this.m8_boolean) {
                    this.m7_int = this.s_int;
                    x_short = this.r_short;
                    f_int = mt_int == 0 ? d_int : this.m7_int - 90;
                    w_int = 0;
                    L = true;
                    vo.e();
                    new Thread(new d8(this)).start();
                }

                vo.P[5] = false;
            }
        }

        super.l();
    }

    static void C(_h var0) {
        int var10003;
        if (mt_int == 0) {
            var10003 = d_int;
        } else if (mt_int == 2) {
            if (++I >= 180) {
                I = 0;
            }

            var10003 = I;
        } else {
            var10003 = tn.v_Random.nextInt(180);
        }

        var0.m7_int = var0.s_int = 90 + var10003;
        x_short = var0.r_short;
        f_int = var0.m7_int - 90;
    }

    public final void Z(int var1, int var2, Vector var3) {
        if (var1 != GameMidlet.a_m6.Y) {
            m6 var4;
            if ((var4 = m9.E(var1)) != null) {
                n(var3, var4, var2 + 100 + 20);
            }
        } else {
            System.currentTimeMillis();
            w_int++;
            if (m_int > 0 && w_int >= m_int) {
                L = false;
            }

            super.X = this.u_li;
            super.g_li = L ? this.G : this.mT;
            super.J = null;
            this.mm_Vector = var3;
            this.W = 0;
            this.o_boolean = true;
            vo.p();
        }
    }

    public final void v(Graphics var1) {
        if (this.m9__j != null) {
            this.m9__j.v(var1);
        }

        vo.U(var1);
        int var3 = this.P / 20;

        for (int var4 = 0; var4 < this.A; var4++) {
            int var5;
            if ((var5 = var3 + var4 * this.S) > 360) {
                var5 -= 360;
            }

            if (var5 >= 82 && var5 <= 278) {
                int var6 = tn.G(var5);
                int var7;
                int var8 = (var7 = this.mj_int) * tn.L(var6) >> 10;
                int var9 = -((var7 = this.mj_int) * tn.V(var6)) >> 10;
                var1.drawImage(this.mC, this.mS.e_int + var8, this.mS.X + var9, 3);
            }
        }

        if (this.O) {
            Graphics var14 = var1;
            _h var17 = this;

            for (int var22 = 0; var22 < var17.mm_Vector.size(); var22++) {
                if (System.currentTimeMillis() / 100L - var17.md_long > (long)((var22 + 1) * 5)) {
                    qr var25;
                    switch ((var25 = (qr)var17.mm_Vector.elementAt(var22)).Y) {
                        case 1:
                            k9.J(var25.i_short).K(var14, var25.J, var25.s_int, 3);
                            vo.GA.R(var14, var25.q_String, var25.J - 17, var25.s_int - 7, 1);
                            break;
                        case 2:
                            vo.GA.R(var14, cx.Gu, var25.J, var25.s_int - _9.C / 2, 2);
                            vo.GA.R(var14, String.valueOf(var25.D), var25.J - 17, var25.s_int - 8, 1);
                            break;
                        case 3:
                            vo.GA.R(var14, "xp", var25.J, var25.s_int - _9.C / 2, 2);
                            vo.GA.R(var14, String.valueOf(var25.H), var25.J - 17, var25.s_int - 8, 1);
                            break;
                        case 4:
                            vo.GA.R(var14, cx.Ji, var25.J, var25.s_int - _9.C / 2, 2);
                            vo.GA.R(var14, String.valueOf(var25.C), var25.J - 17, var25.s_int - 8, 1);
                    }
                }
            }
        }

        int var15 = 0;

        for (int var18 = 0; var18 < this.A; var18++) {
            int var23;
            if ((var23 = var3 + var18 * this.S) > 360) {
                var23 -= 360;
            }

            if (var23 >= 82 && var23 <= 278) {
                int var26 = tn.G(var23);
                int var29;
                int var32 = (var29 = this.mj_int) * tn.L(var26) >> 10;
                var26 = -((var29 = this.mj_int) * tn.V(var26)) >> 10;
                long var10 = System.currentTimeMillis() / 100L - this.md_long;
                if (this.O && var23 >= 150 && var23 <= 210 && (var10 > (long)((var15 + 1) * 5) || var10 <= (long)((var15 + 1) * 5 - 5))) {
                    var15++;
                } else {
                    var1.drawImage(this.e_Image, this.mS.e_int + var32, this.mS.X + var26, 3);
                }

                var1.drawImage(this.l_Image, this.mS.e_int + var32, this.mS.X + var26, 3);
            }
        }

        var1.drawRegion(this.m4_Image, 0, 0, 64, 62, 0, this.mS.e_int, this.mS.X, 40);
        var1.drawRegion(this.m4_Image, 0, 0, 64, 62, 1, this.mS.e_int, this.mS.X, 24);
        int var19 = tn.G(this.s_int);
        int var28 = (this.mj_int / 3 + 2) * tn.L(var19) >> 10;
        int var31 = -((this.mj_int / 3 + 2) * tn.V(var19)) >> 10;
        int var33;
        if ((var33 = this.s_int + 90) > 360) {
            var33 -= 360;
        }

        var33 = tn.G(var33);
        var19 = 6 * tn.L(var33) >> 10;
        var33 = -(6 * tn.V(var33)) >> 10;
        int var36;
        if ((var36 = this.s_int - 90) < 0) {
            var36 += 360;
        }

        var36 = tn.G(var36);
        int var11 = 6 * tn.L(var36) >> 10;
        var36 = -(6 * tn.V(var36)) >> 10;
        var1.setColor(14483456);
        var1.fillTriangle(this.mS.e_int + var28, this.mS.X + var31, this.mS.e_int + var19, this.mS.X + var33, this.mS.e_int + var11, this.mS.X + var36);
        var1.fillRoundRect(this.mS.e_int - 6, this.mS.X - 6, 12, 12, 12, 12);
        if (this.O || this.W > 0) {
            Graphics var13 = var1;
            _h var12 = this;

            for (int var16 = 0; var16 < var12.q_Vector.size(); var16++) {
                mg var21 = (mg)var12.q_Vector.elementAt(var16);
                var12.Z.H(var21.f_int / 5, var21.H, var21.G, 0, 3, var13);
            }
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
    }

    static int r(_h var0, int var1) {
        return var0.m7_int = var1;
    }

    static int e(_h var0, int var1) {
        return var0.s_int = 90;
    }

    static Vector e(_h var0, Vector var1) {
        return var0.mm_Vector = var1;
    }

    static li m(_h var0) {
        return var0.mq_li;
    }

    static boolean i(_h var0, boolean var1) {
        return var0.o_boolean = false;
    }

    static boolean F(_h var0, boolean var1) {
        return var0.O = false;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
