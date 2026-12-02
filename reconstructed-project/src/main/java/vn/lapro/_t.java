package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _t extends _j {
    public static _t A;
    public q5 HD = new q5();
    public q5 Hb = new q5();
    public q5 Hm = new q5();
    public q5 HM = new q5();
    private int L;
    private int Z;
    private int o_int;
    private li HJ;
    li b_li;
    private li W;
    li m_li;
    private boolean I = true;
    li r_li;
    public boolean S = false;
    private String G = "19006610";
    public int Hs;
    public int a_int;
    public int x_int;
    public int q_int;
    public int d_int;
    public int H4;
    public int s_int;
    public int e_int;
    public long Hu = 0L;
    public static int w_int = 0;
    public static String f_String;
    public static boolean HI = false;
    public static boolean Q;
    public static boolean c_boolean;
    private String[] H0 = new String[]{"Chơi mới", "Chơi tiếp", "Đổi tài khoản"};
    public int Hn;
    public int t_int;
    private byte O;
    private String Hl = "";
    private String P = "";
    private boolean l_boolean;

    public static _t o() {
        if (A == null) {
            A = new _t();
        }

        return A;
    }

    public final void h() {
        vo.F(cx.JH, 54);
    }

    public final void P() {
        this.F();
        super.P();
        vo.p();
        if (vo.K) {
            this.O = 0;
        }

        Q = true;
        super.g_li = this.m_li;
        if (this.Hl.equals("") && this.HD.L().equals("")) {
            this.H0 = new String[]{"Chơi mới", "Đổi tài khoản"};
        } else {
            this.H0 = new String[]{"Chơi tiếp" + (!this.HD.L().equals("") ? ", " + this.HD.L() : ""), "Chơi mới", "Đổi tài khoản"};
        }
    }

    public final void L() {
        this.Hu = System.currentTimeMillis();
        cs.F("/main.av");

        try {
            if (GameMidlet.a_byte == 6) {
                _j.p_Image = Image.createImage("/lgyeah.png");
            } else {
                _j.p_Image = Image.createImage(cx.s() + "/l.png");
            }
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.Hb.c();
        this.Z = -50;
        vo.q_m9.X(26);
        GameMidlet.a_m6.H = GameMidlet.a_m6.V = m9.h_short * 24 / 2 + 30;
        qq.W().u_int = qq.W().j_int = 200;
        this.HD.F(true);
        this.Hb.F(false);
        this.L = 0;
        this.HD.F(true);
    }

    public final void F() {
        this.r_li = new li(cx.Gi, 0);
        this.W = new li(cx.Gf, 3);
        this.b_li = new li(cx.dZ, 1);
        this.HJ = new li(cx.U, 2);
        this.m_li = new li(cx.dZ, 104);
        super.X = this.r_li;
    }

    public _t() {
        this.p();
        this.HD.F(true);
        this.HD.c(0);
        this.Hb.c(2);
        this.Hm.c(2);
        this.HM.c(0);
        this.HM.F = "Tùy chọn";
        this.L = 0;
        if (tn.R(tn.S) == null) {
            k9.A();
        }
    }

    public final void p() {
        if (vo.m_int > 200) {
            this.o_int = vo.V - 80;
        } else {
            this.o_int = vo.V - 65;
        }

        this.Z = -50;
        this.s_int = vo.N - 30;
        if (this.s_int < 70) {
            this.s_int = 70;
        }

        if (this.s_int > 99) {
            this.s_int = 99;
        }

        this.e_int = (vo.N - this.s_int >> 1) + 29;
        if (vo.N <= 128) {
            this.s_int = 80;
            this.e_int = (vo.N - this.s_int >> 1) + 20;
        }

        this.e_int = this.e_int - (_9.j_int - 1) * 40;
        vo.GU.i(this);
        this.o_int = this.a_int / 2;
        this.Z = this.o_int;
        qq.W().l_m8 = GameMidlet.a_m6;
        qq.W().D();
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 0:
                this.S = true;
                vo.GU.i(this);
                return;
            case 1:
                this.S = false;
                vo.GU.i(this);
                return;
            case 2:
                vo.F(cx.JH, 54);
                return;
            case 3:
                vo.U(cx.J3, 55, null);
                return;
            case 4:
                vo.J.x(cx.Gv, 100, 3);
                return;
            case 5:
                _v.i__v().P();
                return;
            case 6:
                GameMidlet.a_void(AppConfig.get("teamobi.faq.url", "http://wap.teamobi.com/faqs.php?provider=") + GameMidlet.a_byte);
                return;
            case 7:
                GameMidlet.a_void(
                    AppConfig.get("teamobi.checkupdate.url", "http://wap.teamobi.com?info=checkupdate&game=8&version=2.5.8&provider=") + GameMidlet.a_byte + "&agent=" + GameMidlet.a_String
                );
                return;
            case 8:
                if (!this.G.equals("")) {
                    GameMidlet.a_void("tel:" + this.G);
                    return;
                }

                if (!w9.g().r_boolean) {
                    vo.a(cx.L);
                    vo.D();
                } else {
                    vo.e();
                }

                sa.r().W((byte)5, null);
                return;
            case 9:
                vo.I(cx.G_ + cx.dO);
                k9.T();
                return;
            case 10:
                String var10000 = this.HD.L().toLowerCase();
                String var5 = this.Hb.L();
                String var4 = var10000;
                if (var10000 != null && var5 != null && var4.trim().length() != 0 && var5.trim().length() != 0) {
                    if (uu.D(var4) != null) {
                        vo.I("Tài khoản đã tồn tại.");
                        return;
                    }

                    uu.q(new ki(var4, var5));
                    if (GameMidlet.a_Display.getCurrent() == vo.n_vo) {
                        vo.I("Đã lưu tài khoản thành công.");
                    }

                    return;
                }

                vo.I("Bạn chưa nhập tài khoản hoặc mật khẩu.");
                return;
            case 11:
                return;
            case 12:
                Vector var3;
                (var3 = new Vector()).addElement(new li("Check", 13));
                var3.addElement(new li("About", 14));
                __.G().b(var3, 0);
                return;
            case 13:
                vo.J.x("Username: ", 15, 0);
                return;
            case 14:
                vo.I("Kiểm tra xem tài khoản có ai đăng ký chưa!");
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
        }
    }

    private void r() {
        if (!this.I) {
            this.I = true;
            this.HJ.R = cx.C;
        } else {
            this.I = false;
            this.HJ.R = cx.U;
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                Vector var8 = new Vector();
                li var9 = new li(cx.JR, 2);
                if (!this.HD.L().equals("") && !this.Hb.L().equals("")) {
                    var8.addElement(new li("Thêm tài khoản này", 10));
                }

                var8.addElement(new li("Chuyển tài khoản", new tb()));
                var8.addElement(new li("Kiểm tra đăng ký", 12));
                var8.addElement(new li(cx.GB, 5));
                var8.addElement(new li(cx.dO, 9));
                var8.addElement(var9);
                __.G().b(var8, 0);
                return;
            case 1:
                Q = true;
                super.X = this.r_li;
                super.g_li = this.m_li;
                this.O = 0;
                this.H0 = new String[]{"Chơi tiếp" + (!this.HD.L().equals("") ? ", " + this.HD.L() : ""), "Chơi mới", "Đổi tài khoản"};
                return;
            case 2:
                this.r();
                return;
            case 3:
                if (this.HD.L().equals("")) {
                    vo.I(cx.dW[0]);
                    return;
                } else if (this.Hb.L().equals("")) {
                    vo.I(cx.dW[1]);
                    return;
                } else if (this.Hm.L().equals("")) {
                    vo.I(cx.dW[2]);
                    return;
                } else if (!this.Hb.L().equals(this.Hm.L())) {
                    vo.I(cx.dW[3]);
                    return;
                } else {
                    vo.p();
                    this.Hu = System.currentTimeMillis();
                    if (this.HM.L().equals("")) {
                        v();
                        return;
                    } else {
                        vo.F(
                            "Bạn nên điền chính xác số di động hoặc email. Khi quên mật khẩu, bạn sẽ dùng nó để lấy lại. Bạn có chắc chắn đã điền số di động / email đúng chưa?",
                            102
                        );
                    }
                }
            default:
                return;
            case 15:
                d_ var6 = vo.J;
                String var7;
                if ((var7 = vo.J.v_q5.L()).equals("")) {
                    return;
                }

                vo.e();
                vo.D();
                sa.r().M(var7.trim(), "123123", "b");
                return;
            case 50:
                vo.I(cx.JE);
                return;
            case 51:
                this.x();
                return;
            case 52:
                return;
            case 53:
                GameMidlet.a_void(AppConfig.get("teamobi.terms.url", "http://teamobi.com/dieukhoan.htm"));
                return;
            case 54:
                GameMidlet.a();
                return;
            case 55:
                HI = false;
                this.O();
                k9.t("avatarSV");
                GameMidlet.a();
                return;
            case 100:
                d_ var4 = vo.J;
                String var5;
                if ((var5 = vo.J.v_q5.L()).equals("")) {
                    return;
                }

                new vi(var5).l();
                return;
            case 101:
                this.x();
                return;
            case 102:
                v();
                return;
            case 103:
                return;
            case 104:
                this.j();
        }
    }

    private void x() {
        vo.e();
        vo.D();
        sa.r().M(this.HD.L().toLowerCase(), this.Hb.L().toLowerCase(), this.HM.L());
        this.S = false;
        super.g_li = this.b_li;
        vo.GU.i(this);
    }

    private static void v() {
        Vector var0;
        (var0 = new Vector()).addElement(new li(cx.d0_String, 51));
        var0.addElement(new li(cx.Js, 52));
        var0.addElement(new li(cx.d9_String, 53));
        vo.b(cx.GC, var0);
    }

    public final void i() {
        if ((System.currentTimeMillis() - this.Hu) / 1000L < -5L) {
            GameMidlet.a_GameMidlet.notifyDestroyed();
        }

        if (!Q && this == vo.GB && vo.j__m == null && !Q) {
            this.HD.j();
            this.Hb.j();
            if (this.S) {
                this.Hm.j();
                this.HM.j();
            }

            if (this.HD.m()) {
                super.J = this.HD.c();
            } else if (this.Hb.m()) {
                super.J = this.Hb.c();
            } else if (this.Hm.m()) {
                super.J = this.Hm.c();
            }
        } else {
            super.J = null;
        }

        if (this.o_int != this.Z) {
            this.Z = this.Z + (this.o_int - this.Z >> 1);
        }

        if (this.S) {
            super.g_li = this.W;
        } else if (this.L == 2) {
            super.J = this.HJ;
        }

        vo.q_m9.r();
    }

    public final void A(int var1) {
        if (this.HD.m()) {
            this.HD.f(var1);
        } else if (this.Hb.m()) {
            this.Hb.f(var1);
        } else if (this.Hm.m()) {
            this.Hm.f(var1);
        } else if (this.HM.m()) {
            this.HM.f(var1);
        }

        super.A(var1);
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
        vo.M(var1);
    }

    public final void v(Graphics var1) {
        vo.q_m9.U(var1);
        vo.q_m9.m(var1);
        boolean var2 = false;
        vo.U(var1);
        if (Q) {
            _t var3 = this;
            vo.GU.b(var1, this.Hs, this.a_int, this.x_int, this.q_int, 0);
            var1.translate(this.Hs, this.a_int + this.t_int);
            if (this.O != -1) {
                vo.GU.u(var1, 5 * _9.j_int, this.O * this.Hn, this.x_int - 10 * _9.j_int, this.Hn);
            }

            for (int var4 = 0; var4 < var3.H0.length; var4++) {
                vo.S.R(var1, var3.H0[var4], var3.x_int / 2, var4 * var3.Hn + var3.Hn / 2 - vo.S.n() / 2, 2);
            }
        } else if (vo.Gs == null && this == vo.GB) {
            vo.GU.b(var1, this.Hs, this.a_int, this.x_int, this.q_int, 0);
            var1.setClip(this.Hs + 4, this.a_int + 4, this.x_int - 8, this.q_int - 8);
            if (!this.G.equals("") && _v.i__v().O[4] == 0) {
                vo.GU.y(var1, "Hotline: " + this.G, this.Hs + this.x_int - 8, this.a_int + this.q_int - _9.U - 4, 1);
            }

            this.HD.f(var1);
            var1.setClip(this.Hs + 4, this.a_int + 4, this.x_int - 8, this.q_int - 8);
            int var5;
            if ((var5 = vo.S.Q(cx.JU + ":")) < this.HD.R - this.Hs) {
                var5 = (this.HD.R - this.Hs - var5) / 2 + _9.M;
            } else {
                var5 = this.HD.R - var5 - 5;
            }

            vo.GU.y(var1, cx.JU, this.Hs + var5, this.HD.t_int + this.HD.A / 2 - _9.U / 2, 0);
            vo.GU.y(var1, cx.Br + ":", this.Hs + var5, this.Hb.t_int + this.HD.A / 2 - _9.U / 2, 0);
            if (!this.S) {
                vo.GU.p(var1, this.d_int, this.H4, this.L, this.I);
            } else {
                vo.GU.y(var1, cx.d6_String, this.Hs + var5, this.Hm.t_int + this.HD.A / 2 - _9.U, 0);
                vo.GU.y(var1, cx.Br + ":", this.Hs + var5, this.Hm.t_int + this.HD.A / 2, 0);
                vo.GU.y(var1, "Số di động", this.Hs + var5, this.HM.t_int + this.HD.A / 2 - _9.U, 0);
                vo.GU.y(var1, "hoặc email:", this.Hs + var5, this.HM.t_int + this.HD.A / 2, 0);
                this.Hm.f(var1);
                this.HM.f(var1);
            }

            this.Hb.f(var1);
        }

        vo.U(var1);
        var1.drawImage(_j.p_Image, vo.f_int, this.Z, 3);
    }

    public final void l() {
        if (Q) {
            if (vo.g(2)) {
                this.O--;
                if (this.O < 0) {
                    this.O = (byte)(this.H0.length - 1);
                }
            } else if (vo.g(8)) {
                this.O++;
                if (this.O >= this.H0.length) {
                    this.O = 0;
                }
            }

            if (vo.r_boolean) {
                for (int var1 = 0; var1 < this.H0.length; var1++) {
                    if (vo.g(this.Hs, this.a_int + this.t_int + var1 * this.Hn, this.x_int, this.Hn)) {
                        this.O = (byte)var1;
                        vo.r_boolean = false;
                        this.l_boolean = true;
                        break;
                    }
                }
            }

            if (this.l_boolean) {
                if (vo.W && !vo.g(this.Hs, this.a_int + this.t_int + this.O * this.Hn, this.x_int, this.Hn)) {
                    this.O = -1;
                }

                if (vo.G8) {
                    vo.G8 = false;
                    this.l_boolean = false;
                    if (this.O != -1) {
                        this.j();
                    }
                }
            }

            super.l();
        } else {
            if (vo.G8 && vo.S(0, 0, vo.N, vo.m_int) && vo.S(this.d_int - 10, this.H4, 70, _j.y_int * _9.j_int + 10)) {
                this.r();
            }

            if (vo.Gw[2]) {
                if (this.L > 0) {
                    this.L--;
                } else if (this.S) {
                    this.L = 3;
                } else {
                    this.L = 2;
                }
            }

            if (vo.Gw[8]) {
                if (this.L < (this.S ? 3 : 2)) {
                    this.L++;
                } else {
                    this.L = 0;
                }
            }

            if (vo.Gw[2] || vo.Gw[8]) {
                vo.B();
                if (this.L == 0) {
                    this.HD.F(true);
                    this.Hb.F(false);
                    this.Hm.F(false);
                    this.HM.F(false);
                } else if (this.L == 1) {
                    this.HD.F(false);
                    this.Hb.F(true);
                    this.Hm.F(false);
                    this.HM.F(false);
                } else if (this.L == 2) {
                    this.HD.F(false);
                    this.Hb.F(false);
                    super.J = null;
                    if (this.S) {
                        this.Hm.F(true);
                        this.HM.F(false);
                    }
                } else {
                    this.HD.F(false);
                    this.Hb.F(false);
                    this.Hm.F(false);
                    this.HM.F(true);
                }
            }

            super.l();
        }
    }

    private void j() {
        new StringBuffer().append("clickNewGame: ").append(c_boolean).append("    ").append(this.O).toString();
        switch (this.O) {
            case 0:
                if (this.H0.length == 2) {
                    new k1().l();
                    return;
                } else if (c_boolean) {
                    _r.E().P();
                    return;
                } else {
                    String var4 = this.HD.L().toLowerCase().trim();
                    String var5 = this.Hb.L();
                    if (var4.equals("")) {
                        return;
                    } else {
                        if (!var5.equals("")) {
                            _r.E().P();
                            return;
                        }

                        this.L = 1;
                        this.HD.F(false);
                        this.Hb.F(true);
                        return;
                    }
                }
            case 1:
                if (this.H0.length != 2) {
                    k1 var1 = new k1();
                    if (!this.Hl.equals("") && this.HD.L().equals("")) {
                        vo.U(
                            "Tài khoản của bạn chưa được đăng kí liên kết với một tài khoản Team. Bạn sẽ mất tài khoản đang chơi nếu tiếp tục. Bạn có muốn tiếp tục ?",
                            var1
                        );
                        return;
                    }

                    var1.l();
                    return;
                }
            case 2:
                ha var2 = new ha(this);
                if (!this.Hl.equals("") && this.HD.L().equals("")) {
                    vo.U(
                        "Tài khoản của bạn chưa được đăng kí liên kết với một tài khoản Team. Bạn sẽ mất tài khoản đang chơi nếu tiếp tục. Bạn có muốn tiếp tục ?",
                        var2
                    );
                    return;
                } else {
                    var2.l();
                }
        }
    }

    public final void O() {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        DataOutputStream var2 = new DataOutputStream(var1);

        try {
            var2.writeUTF("LAPRO");
            var2.writeByte(super.K);
            var2.writeUTF(this.G);
            var2.writeUTF(this.Hl);
            var2.writeUTF(this.P);
            if (this.I) {
                var2.writeUTF(o().HD.L());
                var2.writeUTF(o().Hb.L());
            }

            var2.writeInt(w_int);
            var2.writeBoolean(HI);
            var2.writeBoolean(c_boolean);
            tn.v("avlogin", var1.toByteArray());
            var2.close();
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    public final void H() {
        DataInputStream var1;
        if ((var1 = k9.E("avlogin")) != null) {
            String var2 = "";

            try {
                var2 = var1.readUTF();
                super.K = var1.readByte();
                this.G = var1.readUTF();
                this.Hl = var1.readUTF();
                this.P = var1.readUTF();
                if (this.I) {
                    this.HD.M(var1.readUTF());
                    this.Hb.M(var1.readUTF());
                }

                w_int = var1.readInt();
                HI = var1.readBoolean();
                c_boolean = var1.readBoolean();
                var1.close();
            } catch (Exception var4) {
                k9.t("avlogin");
            }

            if (!HI) {
                k9.t("avatarSV");
            }

            if (!"LAPRO".equals(var2)) {
                k9.T();
            }
        }
    }

    public final void R(String var1) {
        this.G = var1;
    }

    public final void N() {
        vo.D();
        sa.r().l(o().G.hashCode());
        new StringBuffer().append("login: ").append(Q).append("    ").append(this.O).toString();
        if (!Q || (this.O != 0 || this.H0.length != 2) && (this.O != 1 || this.H0.length != 3)) {
            if (this.HD.L().equals("")) {
                sa.r().R(this.Hl, this.P, "2.5.8");
                c_boolean = true;
            } else {
                c_boolean = false;
                this.Hl = "";
                this.P = "";
                sa.r().R(this.HD.L().toLowerCase(), this.Hb.L(), "2.5.8");
            }
        } else {
            sa var1;
            (var1 = sa.r()).W((byte)-12);
            var1.U();
        }
    }

    public final void n(String var1, String var2) {
        new StringBuffer().append("onLoginNewGame: ").append(var1).append("   ").append(var2).toString();
        this.Hl = var1;
        this.P = var2;
        this.HD.M("");
        this.Hb.M("");
        c_boolean = true;
        Q = false;
        this.N();
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
