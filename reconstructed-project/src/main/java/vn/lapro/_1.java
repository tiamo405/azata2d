package vn.lapro;

import vn.lapro._4;
import vn.lapro._9;
import vn.lapro._j;
import vn.lapro.cx;
import vn.lapro.dg;
import vn.lapro.li;
import vn.lapro.mh;
import vn.lapro.sa;
import vn.lapro.tn;
import vn.lapro.vo;
import vn.lapro.w1;

import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _1 extends _4 {
    public static _1 G;
    private int x_int;
    private int S;
    private int P;
    private int q_int;
    private int d_int;
    private Vector r_Vector = new Vector();
    private Vector h_Vector = new Vector();
    private Hashtable u_Hashtable;
    private String E = "";
    private String f_String = "";
    private int y_int = 5;
    private int p_int = 5;
    private int v_int = 30;
    private byte W;
    private static int s_int;
    private static int k_int;
    private static int H;
    private static int w_int;
    private static int n_int;
    private static int A;
    private static int b_int = 14;
    private long O;
    private int L = 0;
    private int R = 0;
    private boolean Q = false;
    private int o_int;
    private int D;
    private int l_int;
    private int a_int;
    private static long m_long;

    public static _1 Z() {
        return G == null ? (G = new _1()) : G;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.r_Vector.removeAllElements();
                this.h_Vector.removeAllElements();
                this.u_Hashtable.clear();
                vo.E = null;
                vo.p();
                G = null;
                return;
            case 1:
                sa.r().m(this.W);
        }
    }

    public _1() {
        this.S();
        super.J = new li(cx.dp_String, 0);
        b_int = _9.z_byte;
    }

    private void S() {
        this.q_int = vo.N - 20;
        this.d_int = vo.m_int - vo.y_int - 20;
    }

    public final void K() {
        this.S();
        this.G(this.u_Hashtable, this.E, this.f_String, this.W);
    }

    private void R(String var1) {
        int var2;
        if ((var2 = var1.indexOf("Ę")) != -1) {
            String var3 = var1.substring(0, var2);
            this.F(var3, "");
            if ((var2 = (var1 = var1.substring(var2 + 1)).indexOf("\n")) == -1) {
                this.F(var1, "Ę");
                return;
            }

            var3 = var1.substring(0, var2);
            this.F(var3, "Ę");
            var1 = var1.substring(var2 + 1);
            this.R(var1);
        } else {
            this.F(var1, "");
        }
    }

    private void F(String var1, String var2) {
        if (!var1.equals("")) {
            int var3;
            if ((var3 = var1.indexOf("ę")) != -1) {
                String var4;
                if (!(var4 = var1.substring(0, var3)).equals("")) {
                    this.N(var4, var2, 0);
                }

                int var7 = Integer.parseInt(var1.substring(var3 + 1, var3 + 2));
                if ((var3 = (var1 = var1.substring(var3 + 2, var1.length())).indexOf("\n")) == -1) {
                    this.N(var1, var2, var7);
                    return;
                }

                this.N(var1.substring(0, var3), var2, var7);
                this.F(var1.substring(var3 + 1), var2);
            } else {
                this.N(var1, var2, 0);
            }
        }
    }

    private void N(String var1, String var2, int var3) {
        boolean var4 = false;
        String[] var7;
        if (var1.indexOf("tem") != -1) {
            var4 = true;
            var7 = vo.GO.K(var1, this.q_int - 30 - 8 * _9.j_int);
        } else {
            var7 = vo.S.K(var1, this.q_int - 30 - 8 * _9.j_int);
        }

        for (int var5 = 0; var5 < var7.length; var5++) {
            int var6;
            if (var4) {
                var6 = vo.GO.Q(var7[var5]);
            } else {
                var6 = vo.S.Q(var7[var5]);
            }

            if (var6 > this.L) {
                this.L = var6;
            }

            mh var8;
            (var8 = new mh(this.y_int, this.p_int = this.p_int + b_int, var2 + var7[var5])).T = var3;
            this.r_Vector.addElement(var8);
        }
    }

    public final void G(Hashtable hashtable, String string, String string2, byte by) {
        int n2;
        this.D = 0;
        this.g_li = null;
        boolean bl = false;
        if (by != -1) {
            this.g_li = new li(cx.dZ, 1);
        }
        this.W = by;
        this.L = 0;
        this.v_int = vo.S.Q(string) + 20 * _9.j_int;
        if (this.v_int < 50 + 20 * _9.j_int) {
            this.v_int = 50 + 20 * _9.j_int;
        }
        this.u_Hashtable = hashtable;
        this.E = string;
        this.f_String = string2;
        this.r_Vector.removeAllElements();
        this.h_Vector.removeAllElements();
        boolean bl2 = false;
        this.y_int = 0;
        this.p_int = -10;
        block2: while ((n2 = string2.indexOf("\u00b5")) != -1) {
            Object object;
            String string3 = string2.substring(0, n2);
            string2 = string2.substring(n2 + 1, string2.length());
            if (bl2) {
                int n3 = string3.indexOf(",");
                Object object2 = string3.substring(0, n3);
                string3 = string3.substring(n3 + 1, string3.length());
                n3 = string3.indexOf(",");
                int n4 = Integer.parseInt(string3.substring(0, n3));
                boolean bl3 = Integer.parseInt(string3.substring(n3 + 1, string3.length())) != 0;
                object = (Image)this.u_Hashtable.get(object2);
                int n5 = 0;
                if (n4 == 17) {
                    n5 = 1;
                } else if (n4 == 24) {
                    n5 = 2;
                }
                object2 = new dg(Integer.parseInt((String)object2), n5, this.p_int + b_int + 5, n4);
                ((Image)object).getWidth();
                ((dg)object2).B = ((Image)object).getHeight();
                if (bl3) {
                    dg dg2 = (dg)this.h_Vector.elementAt(this.h_Vector.size() - 1);
                    n4 = ((Image)this.u_Hashtable.get(String.valueOf(dg2.F))).getHeight();
                    if (((Image)object).getHeight() > n4) {
                        dg2.I += ((Image)object).getHeight() - n4;
                    }
                    ((dg)object2).I = dg2.I + n4 - ((Image)object).getHeight();
                }
                this.p_int = ((dg)object2).I + ((Image)object).getHeight() - 10;
                this.h_Vector.addElement(object2);
                string3 = "";
            }
            boolean bl4 = bl2 = !bl2;
            while (true) {
                int n6;
                if ((n6 = string3.indexOf("\u00b6")) == -1) {
                    if (!string3.equals("")) {
                        this.R(string3.substring(0, string3.length() - 1));
                    }
                    if (string2.indexOf("\u00b5") != -1 || string2.indexOf("\u00b6") == -1) continue block2;
                    string3 = string2;
                    string2 = "";
                    continue;
                }
                object = string3.substring(0, n6);
                string3 = string3.substring(n6 + 1, string3.length());
                try {
                    Integer.parseInt((String)object, 16);
                    this.R("\u00b6" + (String)object);
                    this.p_int -= b_int / 2;
                }
                catch (Exception exception) {
                    this.R((String)object);
                }
            }
        }
        this.R(string2);
        this.S = 9 * _9.j_int;
        if (this.L < 140 * _9.j_int) {
            this.L = 140 * _9.j_int;
        }
        if (this.L >= 120 && this.L < this.q_int - 30) {
            this.q_int = this.L + 20 * _9.j_int;
            this.S = 10 * _9.j_int;
        }
        if (this.p_int + 10 + (b_int << 1) < this.d_int - 30) {
            this.d_int = this.p_int + 10 + (b_int << 1) + 20;
        }
        if (this.d_int < 80 * _9.j_int + _j.v_int) {
            this.d_int = 80 * _9.j_int + _j.v_int;
        }
        if ((n_int = this.p_int - (this.d_int - w1.o_byte - 2 * _9.M - (b_int << 1))) < 0) {
            n_int = 0;
        }
        s_int = 0;
        k_int = 0;
        this.x_int = (vo.N - this.q_int) / 2;
        this.P = (vo.m_int - vo.y_int - this.d_int) / 2;
        this.O = System.currentTimeMillis();
    }

    public final void l() {
        if (System.currentTimeMillis() - this.O >= m_long) {
            this.O = System.currentTimeMillis();
        }

        this.D++;
        boolean var1 = false;
        if (A != 0) {
            A = A + (-A >> 1);
        }

        if (A == -1) {
            A = 0;
        }

        if (vo.r_boolean && vo.S(this.x_int, this.P, this.q_int, this.d_int) && !this.Q) {
            this.R = k_int;
            this.Q = true;
            this.o_int = 0;
        }

        if (this.Q) {
            int var2 = vo.Z();
            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.a_int = vo.D;
                    this.l_int = this.D;
                }

                s_int = this.R + var2;
                this.o_int = 0;
                if (s_int < 0 || s_int > n_int) {
                    s_int = this.R + var2 / 2;
                }

                k_int = s_int;
            }

            if (vo.G8) {
                this.Q = false;
                int var3 = this.D - this.l_int;
                int var4;
                if (tn.h(var4 = this.a_int - vo.D) > 40 && var3 < 10 && s_int > 0 && s_int < n_int) {
                    this.o_int = var4 / var3 * 10;
                }

                this.l_int = -1;
                if (Math.abs(var2) < 10) {
                    s_int = this.R + var2;
                }
            }
        }

        if (vo.GS[2]) {
            s_int -= 14;
            var1 = true;
        } else if (vo.GS[8]) {
            var1 = true;
            s_int += 14;
        }

        if (var1) {
            if (s_int < 0) {
                s_int = 0;
            }

            if (s_int > n_int) {
                s_int = n_int;
            }
        }

        if (this.o_int != 0) {
            if (k_int < 0 || k_int > n_int) {
                this.o_int = this.o_int - this.o_int / 4;
                k_int = k_int + this.o_int / 20;
                if (this.o_int / 10 <= 1) {
                    this.o_int = 0;
                }
            }

            if (k_int < 0) {
                if (k_int < -this.d_int / 2) {
                    k_int = -this.d_int / 2;
                    s_int = 0;
                    this.o_int = 0;
                }
            } else if (k_int > n_int) {
                if (k_int < n_int + this.d_int / 2) {
                    k_int = n_int + this.d_int / 2;
                    s_int = n_int;
                    this.o_int = 0;
                }
            } else {
                k_int = k_int + this.o_int / 10;
            }

            s_int = k_int;
            this.o_int = this.o_int - this.o_int / 10;
            if (this.o_int / 10 == 0) {
                this.o_int = 0;
            }
        } else if (k_int < 0) {
            s_int = 0;
        } else if (k_int > n_int) {
            s_int = n_int;
        }

        if (k_int != s_int) {
            w_int = s_int - k_int << 2;
            H = H + w_int;
            k_int = k_int + (H >> 4);
            H &= 15;
        }

        super.l();
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        vo.GU.q(var1, this.x_int, this.P, this.d_int, this.q_int, 0, 0, w1.W().G, this.v_int, w1.o_byte, 1, 1, w1.W().A, w1.W().z_intArr, this.E);
        var1.setClip(this.x_int + 4, this.P + w1.o_byte + 4 * _9.j_int, this.q_int - 8, this.d_int - w1.o_byte - 8 * _9.j_int);
        var1.translate(this.x_int + this.S, this.P + w1.o_byte);
        var1.translate(0, -k_int);
        var1.setColor(0);

        for (int var2 = 0; var2 < this.r_Vector.size(); var2++) {
            mh var3;
            if ((var3 = (mh)this.r_Vector.elementAt(var2)).G > k_int - 10 && var3.G < k_int + this.d_int) {
                if (var3.i_String.length() > 2 && var3.i_String.substring(0, 1).equals("¶")) {
                    int var8 = Integer.parseInt(var3.i_String.substring(1, var3.i_String.length()), 16);
                    w1.f(var3.H, var3.G, vo.N - (var3.H << 1), 1, var8, var1);
                } else {
                    int var4 = var3.H;
                    if (var3.T == 2) {
                        var4 += (this.q_int - 30) / 2 + 4;
                    } else if (var3.T == 1) {
                        var4 += this.q_int - 30 + 10;
                    }

                    if (var3.i_String.length() > 2 && var3.i_String.substring(0, 1).equals("Ę")) {
                        vo.GO.R(var1, var3.i_String.substring(1, var3.i_String.length()), var4, var3.G, var3.T);
                    } else if (var3.i_String.length() > 1 && var3.i_String.substring(0, 1).equals("0")) {
                        var1.setColor(8654855);
                        int var5 = vo.a_mr.Q(var3.i_String.substring(1) + "") + 20;
                        var1.fillRect(var4 - var5 / 2, var3.G + _9.U / 2 - _9.N / 2 - 1, var5, vo.a_mr.n());
                        vo.a_mr.R(var1, var3.i_String.substring(1) + "", var4, var3.G + _9.U / 2 - _9.z_byte / 2, var3.T);
                    } else {
                        vo.S.R(var1, var3.i_String, var4, var3.G, var3.T);
                    }
                }
            }
        }

        for (int var6 = 0; var6 < this.h_Vector.size(); var6++) {
            dg var7;
            if ((var7 = (dg)this.h_Vector.elementAt(var6)).I + var7.B > k_int && var7.I < k_int + this.d_int) {
                var1.drawImage((Image)this.u_Hashtable.get(String.valueOf(var7.F)), var7.Y * ((this.q_int - (this.S << 1)) / 2), var7.I, var7.n_int);
            }
        }

        super.y(var1);
    }

    static {
        long var0 = 2513310857316975344L;
        long var10002 = 2513310857316974872L ^ var0;
        byte var10001 = -1;
        m_long = var10002;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
