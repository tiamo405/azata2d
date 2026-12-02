package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class kp {
    public boolean t_boolean;
    public String k_String;
    public li S;
    public li h_li;
    public Vector z_Vector = new Vector();
    public String d_String = "";
    public int v_int;
    public boolean I;
    public int Q;
    private static int V = vo.GO.n();
    public static int O;
    private static int R;
    private static int D;
    private static int q_int;
    public static int e_int;
    private int a_int = 0;
    private int B;
    private int i_int;
    private boolean N = false;
    private long L;
    private long Y;
    private static long f_long;

    public kp(String var1, int var2, li var3, li var4, boolean var5) {
        this.k_String = var1;
        this.v_int = var2;
        this.S = var3;
        this.I = var5;
        if (var4 == null && _f.S != null) {
            this.h_li = _f.S.A;
        } else {
            this.h_li = var4;
        }

        this.U();
        this.s();
        this.t_boolean = true;
    }

    private void U() {
        this.Q = w1.W().V - w1.o_byte - (_9.M << 1) - 7 - (this.I ? _f.W.A : 0);
    }

    public final void P(String var1, String var2) {
        this.t_boolean = true;
        this.Q(var1 + ": " + var2);
    }

    public final void Q(String var1) {
        Vector var4;
        int var2 = (var4 = vo.GO.z(var1, vo.N - ((_f.o_int << 1) + 30 + 10 * (_9.j_int - 1)))).size();

        for (int var3 = 0; var3 < var2; var3++) {
            this.z_Vector.addElement(var4.elementAt(var3));
            if (this.z_Vector.size() > 100) {
                this.z_Vector.removeElementAt(0);
            }
        }

        if (_f.l__f().I(_f.l__f().b_int) == this) {
            this.u();
        }
    }

    public final void u() {
        int var1 = this.z_Vector.size();
        wh.C().N(var1 * V, this.Q);
        if ((e_int = var1 * V - this.Q) < 0) {
            e_int = 0;
        }

        if (tn.h(O - e_int) <= V) {
            O = e_int;
        }
    }

    public final void Q(Graphics var1) {
        wh.C().o(var1, vo.N - 50);
        var1.setClip(0, 0, vo.N - (_f.o_int << 1), this.Q + 4);
        var1.translate(0, -R);
        int var2;
        if ((var2 = R / V) < 0) {
            var2 = 0;
        }

        int var3;
        if ((var3 = var2 + this.Q / V + 1) > this.z_Vector.size()) {
            var3 = this.z_Vector.size();
        }

        for (int var5 = var2; var5 < var3; var5++) {
            String var4 = (String)this.z_Vector.elementAt(var5);
            vo.GO.R(var1, var4, 10 * _9.j_int, var5 * V + 5, 0);
        }
    }

    public final void p() {
        this.L++;
        boolean var2 = false;
        boolean var1 = false;
        if (vo.GS[2]) {
            var2 = true;
            O = O - V;
        } else if (vo.GS[8]) {
            O = O + V;
            var2 = true;
        }

        if (vo.r_boolean) {
            vo.r_boolean = false;
            this.a_int = R;
            this.N = true;
            this.B = 0;
        }

        if (this.N) {
            if (vo.W) {
                if (vo.v_int % 3 == 0) {
                    this.i_int = vo.D;
                    this.Y = this.L;
                }

                this.B = 0;
                if ((O = this.a_int + vo.Z()) < 0 || O > e_int) {
                    O = this.a_int + vo.Z() / 2;
                }

                R = O;
            }

            if (vo.G8) {
                int var3 = (int)(this.L - this.Y);
                int var4;
                if (tn.h(var4 = this.i_int - vo.D) > 40 && var3 < 10 && O > 0 && O < e_int) {
                    this.B = var4 / var3 * 10;
                }

                this.Y = f_long;
            }
        }

        if (var2) {
            if (O < 0) {
                O = 0;
            }

            if (O > e_int) {
                O = e_int;
            }
        }

        if (this.B != 0) {
            if (R < 0 || R > e_int) {
                this.B = this.B - this.B / 4;
                R = R + this.B / 20;
                if (this.B / 10 <= 1) {
                    this.B = 0;
                }
            }

            if (R < 0) {
                if (R < -this.Q / 2) {
                    R = -this.Q / 2;
                    O = 0;
                    this.B = 0;
                }
            } else if (R > e_int) {
                if (R < e_int + this.Q / 2) {
                    R = e_int + this.Q / 2;
                    O = e_int;
                    this.B = 0;
                }
            } else {
                R = R + this.B / 10;
            }

            O = R;
            this.B = this.B - this.B / 10;
            if (this.B / 10 == 0) {
                this.B = 0;
            }
        } else if (R < 0) {
            O = 0;
        } else if (R > e_int) {
            O = e_int;
        }

        if (R != O) {
            q_int = O - R << 2;
            D = D + q_int;
            R = R + (D >> 4);
            D &= 15;
        }

        wh.C().r(R, O);
    }

    public final void s() {
        this.U();
        R = 0;
        O = 0;
        this.u();
        O = R;
    }

    static {
        long var0 = 8656742935825693856L;
        long var10002 = -8656742935825693857L ^ var0;
        byte var10001 = -1;
        f_long = var10002;
    }
}
