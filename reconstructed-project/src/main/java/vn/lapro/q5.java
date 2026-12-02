package vn.lapro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public final class q5 {
    public int R;
    public int t_int;
    public int D;
    public int A;
    private boolean p_boolean;
    public boolean E = true;
    private static int[] w_intArr = new int[]{18, 14, 11, 9, 6, 4, 2};
    public static int M = 0;
    private static String[] s_StringArr = new String[]{
        " 0", ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", "abc2âă", "def3đê", "ghi4", "jkl5", "mno6ôơ", "pqrs7", "tuv8ư", "wxyz9", "*", "#"
    };
    private static String[] T = new String[]{"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
    private static String[] f_StringArr = new String[]{
        " 0", "er1", "ty2", "ui3", "df4", "gh5", "jk6", "cv7", "bn8", "m9", "0", "0", "qw!", "as?", "zx", "op.", "l,"
    };
    private String v_String = "";
    private String g_String = "";
    public String I = "";
    public int n_int = 0;
    public int K = 0;
    private int Q = 500;
    public int C = 0;
    private static int a_int = -1984;
    public int u_int = 0;
    private int m_int = 0;
    public int h_int = 10;
    private int L = 0;
    public static boolean W;
    public static int i_int = 0;
    public static int d_int;
    public static String[] o_StringArr = new String[]{"abc", "Abc", "ABC", "123"};
    private static int S = 11;
    private static int U;
    private li X;
    public String F = "";
    public static t x_t;
    private static Canvas P;
    public static hm y_hm;
    private int O = -1;
    private int H = 0;
    private int b_int = 0;
    private long J = 0L;
    private boolean G = false;
    private static int[][] z_intArr2 = new int[][]{
        {32, 48},
        {49, 69},
        {50, 84},
        {51, 85},
        {52, 68},
        {53, 71},
        {54, 74},
        {55, 67},
        {56, 66},
        {57, 77},
        {42, 128},
        {35, 137},
        {33, 113},
        {63, 97},
        {64, 121, 122},
        {46, 111},
        {44, 108}
    };

    public static void L(int var0) {
        if (var0 == 1) {
            s_StringArr[0] = "0";
            s_StringArr[10] = " *";
            s_StringArr[11] = "#";
            S = 35;
            U = 42;
        } else if (var0 == 0) {
            s_StringArr[0] = " 0";
            s_StringArr[10] = "*";
            s_StringArr[11] = "#";
            S = 35;
            U = 42;
        } else {
            if (var0 == 2) {
                s_StringArr[0] = "0";
                s_StringArr[10] = "*";
                s_StringArr[11] = " #";
                S = 42;
                U = 35;
            }
        }
    }

    public final void F(boolean var1) {
        if (this.p_boolean != var1) {
            i_int = 0;
        }

        a_int = -1984;
        d_int = vo.I();
        this.p_boolean = var1;
    }

    public final li c() {
        y_hm = this.X.s_hm;
        return vo.O == 0 ? this.X : null;
    }

    public static void h(boolean var0) {
        W = var0;
        vo.a_mr.Q("ABC");
    }

    public q5() {
        this.v_String = "";
        M = _9.z_byte + 1;
        this.X = new li(cx.Ju, new td(this));
        if (P == null) {
            P = vo.n_vo;
        }

        this.F(false);
        this.A = x_t.R;
    }

    public final void U() {
        if (this.n_int > 0 && this.v_String.length() > 0) {
            this.v_String = this.v_String.substring(0, this.n_int - 1) + this.v_String.substring(this.n_int, this.v_String.length());
            this.n_int--;
            this.O(0);
            this.F();
        }
    }

    private void O(int var1) {
        if (this.L == 2) {
            this.I = this.g_String;
        } else {
            this.I = this.v_String;
        }

        int var2 = vo.a_mr.Q(this.I.substring(0, this.n_int));
        if (var1 == -1) {
            if (var2 + this.C < 15 && this.n_int > 0 && this.n_int < this.I.length()) {
                this.C = this.C + vo.a_mr.Q(this.I.substring(this.n_int, this.n_int + 1));
            }
        } else if (var1 == 1) {
            if (var2 + this.C > this.D - 25 && this.n_int < this.I.length() && this.n_int > 0) {
                this.C = this.C - vo.a_mr.Q(this.I.substring(this.n_int - 1, this.n_int));
            }
        } else {
            this.C = -(var2 - (this.D - 12));
        }

        if (this.C > 0) {
            this.C = 0;
        } else {
            if (this.C < 0) {
                var1 = vo.a_mr.Q(this.I) - (this.D - 12);
                if (this.C < -var1) {
                    this.C = -var1;
                }
            }
        }
    }

    private void k(int var1) {
        if ((this.L != 2 && this.L != 3 || var1 >= 48 && var1 <= 57 || var1 >= 65 && var1 <= 90 || var1 >= 97 && var1 <= 122)
            && this.v_String.length() < this.Q) {
            String var2 = this.v_String.substring(0, this.n_int) + (char)var1;
            if (this.n_int < this.v_String.length()) {
                var2 = var2 + this.v_String.substring(this.n_int, this.v_String.length());
            }

            this.v_String = var2;
            this.n_int++;
            this.F();
            this.O(0);
        }
    }

    public static void X() {
        if (++i_int > 3) {
            i_int = 0;
        }

        a_int = S;
        d_int = vo.I();
    }

    private void Z(int var1) {
        if (this.L != 0 && this.L != 2 && this.L != 3) {
            if (this.L == 1) {
                this.k(var1);
                this.u_int = 1;
                return;
            }
        } else {
            int var3 = var1;
            String[] var4;
            if (vo.F) {
                var4 = f_StringArr;
            } else if (this.L != 2 && this.L != 3) {
                var4 = s_StringArr;
            } else {
                var4 = T;
            }

            if (vo.F) {
                int var5 = 0;

                label86:
                while (true) {
                    if (var5 >= z_intArr2.length) {
                        var1 = -1;
                        break;
                    }

                    for (int var9 = 0; var9 < z_intArr2[var5].length; var9++) {
                        if (z_intArr2[var5][var9] == var1) {
                            var1 = var5 + 48;
                            break label86;
                        }
                    }

                    var5++;
                }

                var3 = var1;
                if (var1 == -1) {
                    return;
                }
            }

            if (var3 == a_int) {
                this.m_int = (this.m_int + 1) % var4[var3 - 48].length();
                char var10 = var4[var3 - 48].charAt(this.m_int);
                if (i_int == 0) {
                    var10 = Character.toLowerCase(var10);
                } else if (i_int == 1) {
                    var10 = Character.toUpperCase(var10);
                } else if (i_int == 2) {
                    var10 = Character.toUpperCase(var10);
                } else {
                    var10 = var4[var3 - 48].charAt(var4[var3 - 48].length() - 1);
                }

                String var7 = this.v_String.substring(0, this.n_int - 1) + var10;
                if (this.n_int < this.v_String.length()) {
                    var7 = var7 + this.v_String.substring(this.n_int, this.v_String.length());
                }

                this.v_String = var7;
                this.u_int = w_intArr[1];
                this.F();
            } else if (this.v_String.length() < this.Q) {
                if (i_int == 1 && a_int != -1984) {
                    i_int = 0;
                }

                this.m_int = 0;
                char var12 = var4[var3 - 48].charAt(this.m_int);
                if (i_int == 0) {
                    var12 = Character.toLowerCase(var12);
                } else if (i_int == 1) {
                    var12 = Character.toUpperCase(var12);
                } else if (i_int == 2) {
                    var12 = Character.toUpperCase(var12);
                } else {
                    var12 = var4[var3 - 48].charAt(var4[var3 - 48].length() - 1);
                }

                String var8 = this.v_String.substring(0, this.n_int) + var12;
                if (this.n_int < this.v_String.length()) {
                    var8 = var8 + this.v_String.substring(this.n_int, this.v_String.length());
                }

                this.v_String = var8;
                this.u_int = w_intArr[1];
                this.n_int++;
                this.F();
                this.O(0);
            }

            a_int = var3;
        }
    }

    public final boolean f(int var1) {
        if (vo.F) {
            if (var1 == 8 || var1 == 127) {
                this.U();
            }
        } else if (var1 == 8 || var1 == -8 || var1 == 204) {
            this.U();
            return true;
        }

        if (!vo.F && var1 >= 65 && var1 <= 122) {
            W = true;
        }

        if (W && !vo.F) {
            if (var1 == 45) {
                if (var1 == a_int && this.u_int < w_intArr[1]) {
                    this.v_String = this.v_String.substring(0, this.n_int - 1) + '_';
                    this.I = this.v_String;
                    this.F();
                    this.O(0);
                    a_int = -1984;
                    return false;
                }

                a_int = 45;
            }

            if (var1 >= 32) {
                this.k(var1);
                return false;
            }
        }

        if (!W && var1 == S) {
            X();
            this.u_int = 1;
            a_int = var1;
            return false;
        } else if (var1 == U && this.L == 0) {
            this.i();
            return false;
        } else {
            if (var1 == 42) {
                var1 = 58;
            }

            if (var1 == 35) {
                var1 = 59;
            }

            if (vo.F && var1 >= 48) {
                if (W) {
                    this.k(var1);
                    this.u_int = 1;
                } else {
                    this.Z(var1);
                }
            } else if (var1 >= 48 && var1 <= 59) {
                this.Z(var1);
            } else {
                this.m_int = 0;
                a_int = -1984;
                if (var1 == 14) {
                    if (this.n_int > 0) {
                        this.n_int--;
                        this.O(0);
                        this.h_int = 10;
                        return false;
                    }
                } else if (var1 == 15) {
                    if (this.n_int < this.v_String.length()) {
                        this.n_int++;
                        this.O(0);
                        this.h_int = 10;
                        return false;
                    }
                } else {
                    if (var1 == 19) {
                        this.U();
                        return false;
                    }

                    a_int = var1;
                }
            }

            return true;
        }
    }

    private void i() {
        this.J = System.currentTimeMillis() / 100L;
        if (this.O != -1) {
            this.b_int++;
            if (this.b_int >= 6) {
                this.b_int = 0;
            }

            String var5 = this.v_String.substring(0, this.O);
            String var6 = this.v_String.substring(this.O + 1);
            String var7 = "aáàảãạâấầẩẫậăắằẳẵặeéèẻẽẹêếềểễệiíìỉĩịoóòỏõọôốồổỗộơớờởỡợuúùủũụưứừửữựyýỳỷỹỵ".substring(this.H + this.b_int, this.H + this.b_int + 1);
            this.v_String = var5 + var7 + var6;
        } else {
            for (int var1 = this.n_int; var1 > 0; var1--) {
                char var2 = this.v_String.charAt(var1 - 1);

                for (int var3 = 0; var3 < "aáàảãạâấầẩẫậăắằẳẵặeéèẻẽẹêếềểễệiíìỉĩịoóòỏõọôốồổỗộơớờởỡợuúùủũụưứừửữựyýỳỷỹỵ".length(); var3++) {
                    char var4 = "aáàảãạâấầẩẫậăắằẳẵặeéèẻẽẹêếềểễệiíìỉĩịoóòỏõọôốồổỗộơớờởỡợuúùủũụưứừửữựyýỳỷỹỵ".charAt(var3);
                    if (var2 == var4) {
                        this.H = var3;
                        this.b_int = 0;
                        this.O = var1 - 1;
                        return;
                    }
                }
            }

            this.O = -1;
        }
    }

    public final void f(Graphics var1) {
        boolean var2 = this.p_boolean;
        if (this.L == 2) {
            this.I = this.g_String;
        } else {
            this.I = this.v_String;
        }

        int var3 = var1.getClipX();
        int var4 = var1.getClipY();
        int var5 = var3 + var1.getClipWidth();
        int var6 = var4 + var1.getClipHeight();
        int var7 = vo.N + 20;
        if (var5 > var7) {
            var5 = var7;
        }

        if (var6 > vo.m_int) {
            var6 = vo.m_int;
        }

        var5 -= var3 < 0 ? 0 : var3;
        var6 -= var4 < 0 ? 0 : var4;
        var1.setClip(var3 < 0 ? 0 : var3, var4 < 0 ? 0 : var4, var5, var6);
        var1.setColor(7829367);
        vo.GU.Z(var1, this.R, this.t_int, this.D, this.A, this, var2);
    }

    public final boolean m() {
        return this.p_boolean;
    }

    private void F() {
        if (this.L == 2) {
            this.g_String = "";

            for (int var1 = 0; var1 < this.v_String.length(); var1++) {
                this.g_String = this.g_String + "*";
            }

            if (this.u_int > 0 && this.n_int > 0) {
                this.g_String = this.g_String.substring(0, this.n_int - 1)
                    + this.v_String.charAt(this.n_int - 1)
                    + this.g_String.substring(this.n_int, this.g_String.length());
            }
        }
    }

    public final void j() {
        this.K++;
        if (this.u_int > 0) {
            this.u_int--;
            if (this.u_int == 0 || i_int > 2) {
                this.m_int = 0;
                if (this.p_boolean && i_int == 1 && a_int != S) {
                    i_int = 0;
                }

                a_int = -1984;
                this.F();
            }
        }

        if (this.h_int > 0) {
            this.h_int--;
        }

        if (vo.r_boolean && vo.j__m == null && vo.r_boolean && vo.S(0, 0, vo.N, vo.m_int - vo.y_int / 2)) {
            if (vo.S(this.R, this.t_int - 6, this.D, this.A + 12)) {
                if (!this.p_boolean) {
                    this.p_boolean = true;
                } else {
                    if (!_v.P) {
                        this.G = true;
                        _v.P = true;
                        vo.n_vo.f();
                    }

                    vo.g_h4.o_boolean = true;
                }
            } else {
                if (this.G) {
                    _v.P = false;
                    vo.n_vo.f();
                    this.G = false;
                }

                if (this.E) {
                    this.p_boolean = false;
                }
            }
        }

        if (this.O != -1 && System.currentTimeMillis() / 100L - this.J > 5L) {
            this.O = -1;
        }

        if (this.p_boolean && vo.Gs == null) {
            if (vo.Gw[4]) {
                if (this.L != 2) {
                    this.n_int--;
                    if (this.n_int < 0) {
                        this.n_int = 0;
                    }

                    this.O(-1);
                }

                vo.Gw[4] = false;
                return;
            }

            if (vo.Gw[6]) {
                if (this.L != 2) {
                    this.n_int++;
                    if (this.n_int > this.v_String.length()) {
                        this.n_int = this.v_String.length();
                    }

                    this.O(1);
                }

                vo.Gw[6] = false;
            }
        }
    }

    public final String L() {
        return this.v_String;
    }

    public final void M(String var1) {
        if (var1 != null) {
            a_int = -1984;
            this.u_int = 0;
            this.m_int = 0;
            this.v_String = var1;
            this.I = var1;
            this.F();
            this.n_int = var1.length();
            this.O(0);
        }
    }

    public final void z() {
        this.Q = 40;
    }

    public final void c(int var1) {
        this.L = var1;
    }

    static boolean J(q5 var0) {
        return var0.p_boolean;
    }
}
