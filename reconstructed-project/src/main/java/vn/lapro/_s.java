package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class _s extends _j {
    private static boolean d_boolean;
    private static int oW;
    private static String ow = "";
    private static int oo = -1;
    private static long s_long;
    private static long oe;
    private static boolean c_boolean;
    private static boolean Q;
    private static int oE;
    private static int G;
    private _j q__j;
    private int od = -1;
    private long Z;
    private String oc = "";
    private boolean a_boolean;
    private int w_int = -1;
    private boolean m_boolean;
    private boolean oa;
    private String oV = "";
    private String o_String = "";
    private String u_String = "";
    private int ox = 50;
    private boolean l_boolean;
    private int[] P;
    private String O = "";
    private String t_String = "";
    private String x_String = "";
    private long o1;
    private long L;
    private int b_int;
    private int oL;
    private int r_int;
    private int oj;
    private int W;
    private int A;
    private int f_int;
    private int e_int;
    private int S;
    private int oT;
    private int oi;
    private int I;

    private _s(_j var1) {
        this.q__j = var1;
        super.X = new li("Cài đặt", 0);
        super.g_li = new li(d5.t_boolean ? "Dừng auto" : "Bắt đầu auto", 2);
        super.J = new li(cx.dp_String, 1);
    }

    public static void j() {
        d5.H();
        _s var0 = new _s(vo.GB);
        long var1 = (long)vo.I();
        var0.o1 = var1;
        var0.L = var1;
        ks.p();
        ks.T();
        var0.T();
        var0.P();
    }

    public static void b() {
        oW++;
    }

    public static boolean q(String var0) {
        if (var0 != null && var0.indexOf("Trạng thái ván chơi") != -1) {
            int var2 = var0.indexOf("Trạng thái ván chơi");
            String var10000;
            if ((var2 = var0.indexOf(58, var2)) == -1) {
                var10000 = "";
            } else {
                int var3;
                if ((var3 = var0.indexOf(10, var2)) == -1) {
                    var3 = var0.length();
                }

                var10000 = var0.substring(var2 + 1, var3).trim();
            }

            ow = var10000;
            if ((oo = c(var0)) < 0) {
                oo = var0 != null && var0.indexOf("Trạng thái ván chơi") >= 0
                    ? ((var2 = var0.indexOf("Thời gian chờ")) < 0 ? -1 : t8.T(var0, var2 + "Thời gian chờ".length()))
                    : -1;
            }

            long[] var1;
            c_boolean = (var1 = i(var0)) != null;
            int[] var5;
            if (Q = (var5 = t8.o(var0)) != null) {
                oE = var5[0];
                G = var5[1];
            }

            if (c_boolean) {
                s_long = var1[0];
                oe = var1[1];
            }

            d_boolean = true;
            oW++;
            return true;
        } else {
            return false;
        }
    }

    private void T() {
        this.od = oW;
        this.Z = (long)vo.I();
        this.oc = ow;
        boolean var1 = false;
        this.a_boolean = ow.toLowerCase().indexOf("đặt") != -1;
        this.w_int = oo;
        this.m_boolean = d_boolean && c_boolean;
        if (this.m_boolean) {
            long var2 = s_long + oe;
            this.ox = var2 > 0L ? (int)(s_long * 100L / var2) : 50;
            this.o_String = "Tài: " + d(s_long) + " (" + this.ox + "%)";
            this.u_String = "Xỉu: " + d(oe) + " (" + (100 - this.ox) + "%)";
        }

        this.oa = Q;
        if (this.oa) {
            this.oV = "Bạn đã đặt: " + t8.f(oE) + " " + d((long)G);
        }

        int[] var6 = ks.Z();
        this.l_boolean = var6 != null && var6.length > 0;
        if (this.l_boolean) {
            int var3 = var6.length > 10 ? var6.length - 10 : 0;
            int var4 = var6.length - var3;
            this.P = new int[var4];

            for (int var5 = 0; var5 < var4; var5++) {
                this.P[var5] = var6[var3 + var5];
            }

            int[] var11;
            String var10000;
            if ((var6 = var11 = t8.Y(var6, var6.length)) == null) {
                var10000 = "";
            } else {
                StringBuffer var9 = new StringBuffer();
                if (var6[0] == 1) {
                    var9.append("bệt").append(var6[3]);
                } else if (var6[0] == 2 || var6[0] == 3) {
                    var9.append(var6[1]).append('-').append(var6[2]);
                }

                var10000 = var9.toString();
            }

            String var8 = var10000;
            if (var10000.length() == 0) {
                this.O = "Cầu: chưa rõ";
            } else {
                this.O = "Cầu " + var8 + " (" + t8.f(var11[4]) + ")";
            }
        }

        if (GameMidlet.a_m6 != null) {
            this.t_String = "Xu: " + vo.b(GameMidlet.a_m6.kQ[0]);
            this.x_String = "Xu kiếm được: " + c4.V(c4.T());
        } else {
            this.t_String = "Xu: --";
            this.x_String = "Xu kiếm được: --";
        }

        this.L();
        String var10 = this.oc;

        while (var10.length() > 3 && vo.GO.Q(var10 + "...") > this.r_int - 20) {
            var10 = var10.substring(0, var10.length() - 1);
        }

        if (!var10.equals(this.oc)) {
            var10 = var10 + "...";
        }

        this.oc = var10;
    }

    private void L() {
        int var1 = _9.z_byte + 3;
        int var2 = (d_boolean ? 1 : 0) + (d_boolean && this.w_int >= 0 ? 1 : 0) + (this.m_boolean ? 2 : 0) + 5 + (this.oa ? 1 : 0) + (this.l_boolean ? 3 : 0);
        this.oT = 10 * _9.j_int;
        this.r_int = vo.N - 20;
        this.b_int = 10;
        int var3 = _9.U + 10;
        this.oj = 4 + var2 * var1 + 4 + (this.m_boolean ? this.oT + 4 : 0);
        if (!d_boolean) {
            this.oj = 4 + var1 * 2 + 4;
        }

        this.oL = var3 + 6;
        this.W = this.oL;
        this.A = this.W + 4;
        this.f_int = this.b_int + 10;
        this.S = this.r_int - 20;
        this.e_int = this.A + var2 * var1 + 4;
        var1 = vo.m_int - vo.y_int;
        if (vo.l_taArr[0] != null) {
            var1 = vo.l_taArr[0].X;
        }

        this.I = this.oL + this.oj - var1 + 2;
        if (this.I < 0) {
            this.I = 0;
        }

        if (this.oi > this.I) {
            this.oi = this.I;
        }
    }

    public final void i() {
        String var1 = d5.t_boolean ? "Dừng auto" : "Bắt đầu auto";
        if (super.g_li == null || !var1.equals(super.g_li.R)) {
            super.g_li = new li(var1, 2);
        }

        if (this.od != oW) {
            this.T();
        }

        int var2;
        int var3;
        if (d_boolean && this.w_int > 0 && (var3 = (var2 = oo - (int)((long)vo.I() - this.Z)) < 0 ? 0 : var2) != this.w_int) {
            this.w_int = var3;
            this.L();
        }

        long var4;
        if ((var4 = (long)vo.I()) - this.o1 >= 3L) {
            this.o1 = var4;
            ks.p();
        }

        if (var4 - this.L >= 20L) {
            this.L = var4;
            ks.T();
        }
    }

    public final void l() {
        super.l();
        if (this.I > 0) {
            int var1 = _9.z_byte + 3;
            if (vo.g(2)) {
                this.oi -= var1;
                if (this.oi < 0) {
                    this.oi = 0;
                    return;
                }
            } else if (vo.g(8)) {
                this.oi += var1;
                if (this.oi > this.I) {
                    this.oi = this.I;
                }
            }
        }
    }

    public final void K(int var1, int var2) {
        if (var1 == 0) {
            new me().l();
        } else if (var1 == 2) {
            if (d5.t_boolean = !d5.t_boolean) {
                ks.F();
            }

            super.g_li = new li(d5.t_boolean ? "Dừng auto" : "Bắt đầu auto", 2);
            vo.I(d5.t_boolean ? "Đã bật auto Tài Xỉu." : "Đã dừng auto Tài Xỉu.");
        } else if (this.q__j != null) {
            this.q__j.P();
        } else {
            d9.P_d9().P();
        }
    }

    public final void v(Graphics var1) {
        vo.U(var1);
        var1.setColor(w1.H[0]);
        boolean var2 = true;
        var1.fillRect(0, 0, vo.N, vo.m_int);
        var1.setColor(16777215);
        vo.S.R(var1, "AUTO TÀI XỈU", vo.f_int, 5, 2);
        int var3 = _9.z_byte + 3;
        int var4 = vo.m_int - vo.y_int;
        if (vo.l_taArr[0] != null) {
            var4 = vo.l_taArr[0].X;
        }

        if (var4 < this.oL + 1) {
            var4 = this.oL + 1;
        }

        var1.setClip(0, this.oL, vo.N, var4 - this.oL);
        var1.translate(0, -this.oi);
        w1.f(this.b_int, this.oL, this.r_int, this.oj, 15530985, var1);
        var1.setColor(w1.H[1]);
        var1.drawRect(this.b_int, this.oL, this.r_int, this.oj);
        var4 = this.A;
        var1.setColor(0);
        if (!d_boolean && !this.l_boolean) {
            vo.GO.R(var1, "Chưa có dữ liệu ván Tài Xỉu", vo.f_int, var4, 2);
            var4 += var3;
            vo.S.R(var1, "Đang tự tải, chờ giây lát...", vo.f_int, var4, 2);
        } else {
            if (d_boolean) {
                var1.setColor(this.a_boolean ? 2002494 : 12919327);
                vo.GO.R(var1, this.oc, vo.f_int, var4, 2);
                var4 += var3;
                var1.setColor(0);
                if (this.w_int >= 0) {
                    vo.GO.R(var1, "Còn " + this.w_int + " giây", vo.f_int, var4, 2);
                    var4 += var3;
                }

                if (this.oa) {
                    vo.GO.R(var1, this.oV, vo.f_int, var4, 2);
                    var4 += var3;
                }
            }

            if (this.m_boolean) {
                vo.S.R(var1, this.o_String, vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, this.u_String, vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, "Cửa: " + d5.W[d5.K], vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, "Tiền: " + d5.z_StringArr[d5.p_int], vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, "Auto: " + (d5.t_boolean ? "Bật" : "Tắt"), vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, this.t_String, vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, this.x_String, vo.f_int, var4, 2);
                var4 += var3;
                this.W(var1, var4);
                var3 = this.S * this.ox / 100;
                w1.f(this.f_int, this.e_int, var3, this.oT, 14241597, var1);
                w1.f(this.f_int + var3, this.e_int, this.S - var3, this.oT, 3049153, var1);
                var1.setColor(0);
                var1.drawRect(this.f_int, this.e_int, this.S, this.oT);
            } else {
                vo.S.R(var1, "Cửa: " + d5.W[d5.K], vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, "Tiền: " + d5.z_StringArr[d5.p_int], vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, "Auto: " + (d5.t_boolean ? "Bật" : "Tắt"), vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, this.t_String, vo.f_int, var4, 2);
                var4 += var3;
                vo.S.R(var1, this.x_String, vo.f_int, var4, 2);
                var4 += var3;
                this.W(var1, var4);
            }
        }

        var1.translate(0, this.oi);
        vo.U(var1);
    }

    private int W(Graphics var1, int var2) {
        if (!this.l_boolean) {
            return var2;
        } else {
            int var3 = _9.z_byte + 3;
            var1.setColor(0);
            vo.S.R(var1, "10 ván gần nhất", vo.f_int, var2, 2);
            var2 += var3;
            int var4 = this.P.length;
            int var5 = 12 * _9.j_int;
            int var6 = 2 * _9.j_int;
            int var7 = this.r_int - 20;
            if (var4 * (var5 + var6) - var6 > var7 && (var5 = (var7 - (var4 - 1) * var6) / var4) < 2 * _9.j_int) {
                var5 = 2 * _9.j_int;
            }

            var7 = vo.f_int - (var4 * (var5 + var6) - var6) / 2;

            for (int var8 = 0; var8 < var4; var8++) {
                w1.f(var7, var2, var5, var3 - 2, this.P[var8] == 1 ? 14241597 : 3049153, var1);
                var7 += var5 + var6;
            }

            var2 += var3;
            var1.setColor(0);
            vo.S.R(var1, this.O, vo.f_int, var2, 2);
            return var2 + var3;
        }
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
    }

    private static int c(String var0) {
        String var1;
        int var2;
        if ((var2 = (var1 = var0.toLowerCase()).indexOf("còn lại")) == -1) {
            var2 = var1.indexOf("thời gian");
        }

        if (var2 == -1) {
            return -1;
        } else {
            StringBuffer var6 = new StringBuffer();
            boolean var3 = false;

            for (int var7 = var2; var7 < var0.length(); var7++) {
                char var4;
                if ((var4 = var0.charAt(var7)) >= '0' && var4 <= '9') {
                    var6.append(var4);
                    var3 = true;
                } else if (var3) {
                    break;
                }
            }

            if (var6.length() == 0) {
                return -1;
            } else {
                try {
                    return Integer.parseInt(var6.toString());
                } catch (NumberFormatException var5) {
                    return -1;
                }
            }
        }
    }

    private static long[] i(String var0) {
        int var1;
        if ((var1 = var0.lastIndexOf(47)) == -1) {
            return null;
        } else {
            StringBuffer var2 = new StringBuffer();

            for (int var3 = var1 - 1; var3 >= 0; var3--) {
                char var4;
                if ((var4 = var0.charAt(var3)) >= '0' && var4 <= '9') {
                    var2.insert(0, var4);
                } else if (var4 != ' ') {
                    break;
                }
            }

            StringBuffer var7 = new StringBuffer();

            for (int var8 = var1 + 1; var8 < var0.length(); var8++) {
                char var6;
                if ((var6 = var0.charAt(var8)) >= '0' && var6 <= '9') {
                    var7.append(var6);
                } else if (var6 != ' ') {
                    break;
                }
            }

            if (var2.length() != 0 && var7.length() != 0) {
                try {
                    long[] var9;
                    (var9 = new long[2])[0] = Long.parseLong(var2.toString());
                    var9[1] = Long.parseLong(var7.toString());
                    return var9;
                } catch (NumberFormatException var5) {
                    return null;
                }
            } else {
                return null;
            }
        }
    }

    private static String d(long var0) {
        String var5 = String.valueOf(var0);
        StringBuffer var1 = new StringBuffer();
        int var2 = var5.length();

        for (int var3 = 0; var3 < var2; var3++) {
            var1.append(var5.charAt(var3));
            int var4;
            if ((var4 = var2 - var3 - 1) > 0 && var4 % 3 == 0) {
                var1.append('.');
            }
        }

        return var1.toString();
    }

    private static NumberFormatException a(NumberFormatException var0) {
        return var0;
    }
}
