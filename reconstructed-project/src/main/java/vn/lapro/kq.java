package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class kq implements mx {
    private static t n_t;
    private static Image A;
    private static Image c_Image;
    private static Image i_Image;
    private static Image k_Image;
    private static Image[] C;
    private static t[] r_tArr;
    private static t l_t;
    private static t q_t;
    private static Image[] W;
    private static t a_t;
    private static t D;
    private static byte[][] Q = new byte[][]{
        {4, 6, 17, 0, 27, 14, 0, 27, 36},
        {4, 6, 17, 0, 17, 13, 0, 37, 13},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 27, 36},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 17, 36, 0, 37, 36},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 17, 36, 0, 37, 36, 0, 27, 30},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 17, 28, 0, 37, 28},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 17, 28, 0, 37, 28, 0, 27, 36},
        {4, 6, 17, 0, 17, 13, 0, 37, 13, 0, 17, 28, 0, 37, 28, 0, 27, 20},
        {4, 6, 17, 8, 27, 36},
        {4, 6, 17, 9, 27, 36},
        {4, 6, 17, 10, 27, 36},
        {4, 6, 17, 0, 27, 36},
        {4, 6, 17, 0, 27, 14}
    };
    private static int P = 0;
    private byte z_byte;
    private byte p_byte;
    private byte J;

    public kq() {
        try {
            vo.x_Image = Image.createImage(cx.s() + "/12Plus.png");
        } catch (IOException var5) {
            var5.printStackTrace();
        }

        cs.F("/effect.av");
        m6.N = t.j("5", 50, 48);
        m6.ko_t = t.j("2", 11, 10);
        vo.w_Image = cs.r("transtab");
        Image[] var1;
        (var1 = mi.x_ImageArr)[0] = cs.r("s1");
        (var1 = mi.x_ImageArr)[1] = cs.r("s2");
        w1.M = t.j("arrowup", 9, 6);
        dx.v_t = t.j("busy", 16, 16);
        __.t_t = t.j("cmd", 24, 24);
        d9.o_Image = cs.r("bar");
        d9.l_Image = cs.r("arF");
        t.j("icon", 17, 19);
        m6.E = new t(cs.r("dauhoathi"), 9, 9);
        l_t = t.j("check", 12, 12);
        q5.x_t = t.j("tb", 4, 19);
        n_t = t.j("round", 8, 8);
        w1.j_t = t.j("ar2", 4, 6);
        q_t = new t(cs.r("arW"), 6, 11);

        for (int var7 = 0; var7 < 2; var7++) {
            Image[] var2;
            (var2 = _w.wq_ImageArr)[var7] = cs.r("cl" + var7);
        }

        cs.V();

        try {
            _j.H = Image.createImage(cx.s() + "/on/msg0.on");
            _i.w_t = new t(Image.createImage(cx.s() + "/on/stat.on"), 11, 11);
        } catch (IOException var4) {
            var4.printStackTrace();
        }
    }

    public final void Z(Graphics var1, int var2, int var3, int var4, int var5, q5 var6, boolean var7) {
        if (var7) {
            q5.x_t.L(2, var2 + 1, var3 + 1, 0, var1);
            q5.x_t.L(3, var2 + var4 - 5, var3 + 1, 0, var1);
            w1.f(var2 + 4, var3 + 1, var4 - 8, 2, 2716523, var1);
            var1.fillRect(var2 + 4, var3 + 18, var4 - 8, 2);
            w1.f(var2 + 4, var3 + 3, var4 - 8, 1, 2704964, var1);
            w1.f(var2 + 4, var3 + 4, var4 - 8, 1, 5014141, var1);
            w1.f(var2 + 4, var3 + 5, var4 - 8, 13, 6201499, var1);
        } else {
            q5.x_t.L(0, var2 + 1, var3 + 1, 0, var1);
            q5.x_t.L(1, var2 + var4 - 5, var3 + 1, 0, var1);
            w1.f(var2 + 4, var3 + 2, var4 - 9, 1, 11074288, var1);
            var1.fillRect(var2 + 4, var3 + 18, var4 - 9, 1);
            w1.f(var2 + 4, var3 + 3, var4 - 9, 1, 2704964, var1);
            w1.f(var2 + 4, var3 + 4, var4 - 9, 1, 5014141, var1);
            w1.f(var2 + 4, var3 + 5, var4 - 9, 13, 6201499, var1);
        }

        int var9 = var1.getClipX();
        int var10 = var1.getClipY();
        int var11 = var9 + var1.getClipWidth();
        int var12 = var10 + var1.getClipHeight();
        int var13 = var2 + 3;
        int var14 = var3 + 1;
        int var15 = var13 + var4 - 8;
        int var16 = var14 + var5 - 2;
        var9 = var13 > var9 ? var13 : var9;
        var10 = var14 > var10 ? var14 : var10;
        var11 = var15 < var11 ? var15 : var11;
        var12 = var16 < var12 ? var16 : var12;
        if (var11 > var9 && var12 > var10) {
            var1.setClip(var9, var10, var11 - var9, var12 - var10);
        }

        var1.setColor(0);
        if (var6.I.equals("")) {
            vo.S.R(var1, var6.F, 5 + var6.C + var2, var3 + (var5 - _9.z_byte) / 2, 0);
        } else {
            vo.a_mr.R(var1, var6.I, 5 + var6.C + var2, var3 + (var5 - _9.z_byte) / 2 + 1, 0);
        }

        if (var6.m() && var6.u_int == 0 && (var6.h_int > 0 || var6.K / 5 % 2 == 0)) {
            var1.setColor(16777215);
            var1.fillRect(5 + var6.C + var2 + vo.a_mr.Q(var6.I.substring(0, var6.n_int)) - 1 + 1, var3 + (var5 - q5.M) / 2 + 2, 1, var5 - 5 * _9.j_int);
        }

        if (var7 && vo.I() - q5.d_int < 2) {
            int var17 = vo.S.Q(q5.o_StringArr[q5.i_int]);
            var1.setClip(0, 0, vo.N, vo.m_int);
            w1.f(var2 + var4 - var17 - 4, var3 + 4, var17 + 1, var5 - 6, 8969676, var1);
            w1.f(var2 + var4 - var17 - 4, var3 + 4, var17 + 1, 1, 5614233, var1);
            vo.S.R(var1, q5.o_StringArr[q5.i_int], var2 + var4 - 3, var3 + 3, 1);
        }
    }

    public final void M(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        n_t.L(0 + (var8 << 2), var2, var3, 0, var1);
        n_t.L(1 + (var8 << 2), var2 + var4 - 8, var3, 0, var1);
        n_t.L(2 + (var8 << 2), var2, var3 + var5 - 8, 0, var1);
        n_t.L(3 + (var8 << 2), var2 + var4 - 8, var3 + var5 - 8, 0, var1);
        w1.f(var2 + 8, var3, var4 - 16, 8, var6, var1);
        var1.fillRect(var2 + 8, var3 + var5 - 8, var4 - 16, 7);
        var1.fillRect(var2, var3 + 8, var4, var5 - 16);
        w1.f(var2 + 8, var3, var4 - 16, 1, var7, var1);
        var1.fillRect(var2 + 8, var3 + var5 - 1, var4 - 16, 1);
        var1.fillRect(var2, var3 + 8, 1, var5 - 16);
        var1.fillRect(var2 + var4 - 1, var3 + 8, 1, var5 - 16);
    }

    public final void q(
        Graphics var1,
        int var2,
        int var3,
        int var4,
        int var5,
        int var6,
        int var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int[] var13,
        int[] var14,
        String var15
    ) {
        vo.U(var1);
        this.M(var1, var2, var3, var5, var4, w1.H[0], w1.H[1], 0);
        int var17 = var7;

        for (boolean var16 = false; var17 < var6; var17++) {
            var13[var17]++;
            if (var13[var17] > 20) {
                var13[var17] = 0;
            }

            int var18 = var14[var17];
            if (w1.W().A[var17] > 5) {
                var18 = 0;
            }

            int var19 = var17 - var7;
            n_t.L(var18 + 4, var2 + 3 + var19 * var8, var3 + 3, 0, var1);
            w1.f(var2 + 11 + var19 * var8, var3 + 3, var9 - 16, var10 - 2, w1.H[2 + var18 / 2], var1);
            var1.fillRect(var2 + 3 + var19 * var8, var3 + 11, var9 - 1, var10);
            w1.f(var2 + 11 + var19 * var8, var3 + 3, var9 - 16, 1, w1.H[3 + var18 / 2], var1);
            var1.fillRect(var2 + 3 + var19 * var8, var3 + 11, 1, var10 + 1);
            var1.fillRect(var2 + 2 + var9 + var19 * var8, var3 + 11, 1, var10 + 1);
        }

        var17 = var11;
        if (var11 >= var12) {
            var17 = var12 + var7;
        }

        for (int var22 = var17 - 1; var22 >= var6; var22--) {
            var13[var22]++;
            if (var13[var22] > 20) {
                var13[var22] = 0;
            }

            int var23 = var14[var22];
            if (var13[var22] > 5) {
                var23 = 0;
            }

            var11 = var22 - var7;
            if (var22 == var6) {
                n_t.L(var23 + 4, var2 + 3 + var11 * var8, var3 + 3, 0, var1);
            }

            n_t.L(var23 + 5, var2 + 3 + var9 - 8 + var11 * var8, var3 + 3, 0, var1);
            w1.f(var2 + 11 + var11 * var8, var3 + 3, var9 - 16, 8, w1.H[2 + var23 / 2], var1);
            var1.fillRect(var2 + 3 + var11 * var8, var3 + 11, var9 - 1, var10 - 11);
            w1.f(var2 + 11 + var11 * var8, var3 + 3, var9 - 16, 1, w1.H[3 + var23 / 2], var1);
            var1.fillRect(var2 + 3 + var11 * var8, var3 + 11, 1, var10 - 6);
            var1.fillRect(var2 + 2 + var9 + var11 * var8, var3 + 11, 1, var10 - 11);
        }

        this.M(var1, var2 + 3, var3 + var10, var5 - 6, var4 - var10 - 3, w1.H[2], w1.H[3], 1);
        w1.f(var2 + 4 + (var6 - var7) * var8, var3 + var10 / 2, var9 - 2, var10, w1.H[2], var1);
        vo.S.R(var1, var15, var2 + 3 + var9 / 2 + (var6 - var7) * var8, var3 + var10 / 2 - _9.U / 2, 2);
    }

    public final void g(Graphics var1, li var2, li var3, li var4) {
        if (var2 != null && var2.R != null) {
            vo.GA.R(var1, var2.R, vo.l_taArr[0].e_int + 2, vo.l_taArr[0].X + vo.y_int / 2 - _9.C / 2, 0);
        }

        if (var3 != null && var3.R != null) {
            vo.GA.R(var1, var3.R, vo.l_taArr[1].e_int + _j.E / 2, vo.l_taArr[1].X + vo.y_int / 2 - _9.C / 2, 2);
        }

        if (var4 != null && var4.R != null) {
            vo.GA.R(var1, var4.R, vo.l_taArr[2].e_int + _j.E - 2, vo.l_taArr[2].X + vo.y_int / 2 - _9.C / 2, 1);
        }
    }

    public final void f(Graphics var1, int var2, int var3, int var4, int var5) {
        this.b(var1, var2, var3, var4, var5, 0);
    }

    public final void V() {
        if (A == null) {
            try {
                C = new Image[14];
                r_tArr = new t[2];

                for (int var1 = 0; var1 < 14; var1++) {
                    C[var1] = Image.createImage(cx.s() + "/card/c" + var1 + ".png");
                }

                int var6 = C[12].getWidth();
                int var2 = C[12].getHeight();
                Image var3;
                Graphics var4;
                (var4 = (var3 = Image.createImage(var6 << 1, var2 << 1)).getGraphics()).setColor(-523560);
                var4.fillRect(0, 0, var6 << 1, var2 << 1);
                var4.drawImage(C[12], 0, 0, 0);
                var4.drawRegion(C[12], 0, 0, var6, var2, 2, var6, 0, 0);
                var4.drawRegion(C[12], 0, 0, var6, var2, 1, 0, var2, 0);
                var4.drawRegion(C[12], 0, 0, var6, var2, 3, var6, var2, 0);
                var3 = tn.D(var3, -65315);
                C[12] = var3;
                r_tArr[0] = new t(Image.createImage(cx.s() + "/card/f.png"), 8, 9);
                r_tArr[1] = new t(Image.createImage(cx.s() + "/card/g.png"), 8, 9);
                A = Image.createImage(cx.s() + "/card/cb.png");
                c_Image = Image.createImage(cx.s() + "/card/cb1.png");
                i_Image = Image.createImage(cx.s() + "/card/cb2.png");
                return;
            } catch (Exception var5) {
                var5.printStackTrace();
            }
        }
    }

    public final void J(Graphics var1, di var2) {
        if (var2.D == -1) {
            var1.drawImage(C[12], var2.Y - 27, var2.k_int - 36, 0);
        } else {
            var1.drawImage(c_Image, var2.Y - 27, var2.k_int - 36, 0);
            n(var1, var2);
        }
    }

    public final void A(Graphics var1, di var2) {
        if (var2.D == -1) {
            var1.drawImage(C[12], var2.Y - 27, var2.k_int - 36, 0);
        } else {
            var1.drawImage(A, var2.Y - 27, var2.k_int - 36, 0);
            n(var1, var2);
        }
    }

    private static void n(Graphics var0, di var1) {
        int var2 = 0;

        while (var2 < 2) {
            int var3;
            if ((var3 = Q[var1.n_intArr[var1.V]][var2++]) == 0 || var3 == 4) {
                var3 += var1.p_int;
            }

            if (var1.p_int == 0 && var1.n_intArr[var1.V] == 11 && var3 == 0) {
                var3 = 11;
            }

            byte var4 = Q[var1.n_intArr[var1.V]][var2++];
            byte var5 = Q[var1.n_intArr[var1.V]][var2++];
            var0.drawImage(C[var3], var1.Y - 27 + var4, var1.k_int - 36 + var5, 3);
        }

        r_tArr[var1.M].H(var1.n_intArr[var1.V], var1.Y - 27 + 5, var1.k_int - 36 + 7, 0, 3, var0);
    }

    public final void W(Graphics var1, di var2) {
        if (var2.D == -1) {
            var1.drawImage(C[12], var2.Y - 27, var2.k_int - 36, 0);
        } else {
            var1.drawImage(A, var2.Y - 27, var2.k_int - 36, 0);
            int var3 = 0;

            while (var3 < Q[var2.n_intArr[var2.V]].length) {
                int var4;
                if ((var4 = Q[var2.n_intArr[var2.V]][var3++]) == 0 || var4 == 4) {
                    var4 += var2.p_int;
                }

                if (var2.p_int == 0 && var2.n_intArr[var2.V] == 11 && var4 == 0) {
                    var4 = 11;
                }

                byte var5 = Q[var2.n_intArr[var2.V]][var3++];
                byte var6 = Q[var2.n_intArr[var2.V]][var3++];
                var1.drawImage(C[var4], var2.Y - 27 + var5, var2.k_int - 36 + var6, 3);
                if (var6 < 30) {
                    var1.drawRegion(C[var4], 0, 0, C[var4].getWidth(), C[var4].getHeight(), 1, var2.Y + 27 - var5, var2.k_int + 36 - var6, 3);
                }
            }

            r_tArr[var2.M].H(var2.n_intArr[var2.V], var2.Y - 27 + 5, var2.k_int - 36 + 7, 0, 3, var1);
            r_tArr[var2.M].H(var2.n_intArr[var2.V], var2.Y + 27 - 5, var2.k_int + 36 - 7, 3, 3, var1);
        }
    }

    public final void v(Graphics var1, di var2, boolean var3) {
        if (var2.D == -1) {
            var1.drawImage(C[12], var2.Y - 13, var2.k_int - 16, 0);
        } else {
            var1.drawImage(i_Image, var2.Y - 13, var2.k_int - 16, 0);
            r_tArr[var2.M].H(var2.n_intArr[var2.V], var2.Y - 13 + 6, var2.k_int - 16 + 7, 0, 3, var1);
            if (var3) {
                var1.drawImage(C[var2.p_int + 4], var2.Y - 13 + 6 + 7, var2.k_int - 16 + 7, 3);
            } else {
                var1.drawImage(C[var2.p_int + 4], var2.Y - 13 + 6, var2.k_int - 16 + 17, 3);
            }

            var1.drawImage(C[var2.p_int], var2.Y - 13 + 17, var2.k_int - 16 + 17, 3);
        }
    }

    public final void i() {
        _9.M = 5;
    }

    public final void h(Graphics var1) {
        byte var2 = 0;
        if (vo.GB == _t.A || vo.GB == _w.wc__w) {
            var2 = 14;
        }

        if (_j.D > 0 && vo.Gs == null) {
            var1.drawImage(_j.H, vo.N - 8 * _9.j_int - 2, var2 + 2, 17);
            vo.GA.R(var1, "" + _j.D, vo.N - 16 * _9.j_int - 4, 1 + 6 * _9.j_int - _9.C / 2 + var2, 1);
        }

        if (_j.n_Image != null && vo.Z_boolean()) {
            var1.drawImage(_j.n_Image, 25, 25, 3);
            if (GameMidlet.a_int == 9) {
                var1.drawImage(_j.R, 75, 25, 3);
            }
        }
    }

    public final void m() {
        _j.i_int = vo.m_int / 12;
        if ((_j.v_int = vo.m_int / 18) < 18) {
            _j.v_int = 18;
        }

        if (_j.v_int > 45) {
            _j.v_int = 45;
        }

        if (vo.K) {
            _j.v_int = 35;
        }

        int var1 = vo.y_int = _j.v_int;
        if (_j.i_int < 20 || vo.n_vo == null || !vo.K) {
            _j.i_int = 20;
        }

        if (_j.i_int > 50) {
            _j.i_int = 50;
        }

        _j.E = vo.N / 4;
        vo.l_taArr[0] = new ta(2, vo.m_int - var1, 2);
        vo.l_taArr[1] = new ta(vo.f_int - _j.E / 2, vo.m_int - var1, 2);
        vo.l_taArr[2] = new ta(vo.N - _j.E - 2, vo.m_int - var1, 2);
        vo.c_ta = new ta(vo.N - 2, 1, 1);
    }

    public final int E() {
        for (int var1 = 0; var1 < 3; var1++) {
            if (vo.S(vo.l_taArr[var1].e_int, vo.l_taArr[var1].X, _j.E, vo.y_int)) {
                return var1;
            }
        }

        return -1;
    }

    public final void i(_t var1) {
        var1.x_int = 176;
        if (var1.S) {
            var1.q_int = 170;
        } else {
            var1.q_int = 130;
        }

        if (var1.x_int > vo.N) {
            var1.x_int = vo.N;
            var1.q_int = 100;
        }

        var1.Hn = (var1.q_int - 20) / 3;
        var1.t_int = 10;
        var1.Hs = vo.f_int - var1.x_int / 2;
        var1.a_int = vo.V - var1.q_int / 2 + 5;
        int var2 = var1.a_int + 15 + 4;
        var1.HD.t_int = var2;
        var1.HD.R = var1.Hb.R = var1.Hm.R = var1.HM.R = var1.e_int;
        var1.HD.D = var1.Hb.D = var1.Hm.D = var1.HM.D = var1.s_int;
        var2 += var1.HD.A + 15;
        var1.Hb.t_int = var2;
        var2 += var1.HD.A + 15;
        var1.Hm.t_int = var2;
        var1.H4 = var2 - 10;
        var2 += var1.HD.A + 15;
        var1.HM.t_int = var2;
        var1.d_int = var1.Hb.R - 40;
    }

    public final void b(Graphics var1, int var2, int var3, int var4, int var5, int var6) {
        this.M(var1, var2, var3, var4, var5, w1.H[var6], w1.H[var6 + 1], 0);
        this.M(var1, var2 + 3, var3 + 3, var4 - 6, var5 - 6, w1.H[2], w1.H[3], 1);
    }

    public final void p(Graphics var1, int var2, int var3, int var4, boolean var5) {
        byte var6 = 0;
        if (var4 == 2) {
            var6 = 1;
        }

        l_t.L(var6, var2, var3 + _9.U / 2, 0, var1);
        if (var5) {
            l_t.L(2, var2, var3 + _9.U / 2, 0, var1);
        }

        vo.S.R(var1, cx.BK, var2 + 15, var3 + l_t.R / 2, 0);
    }

    public final void C(Graphics var1, int var2, int var3, int var4) {
        var1.setColor(15530985);
        var1.fillRect(0, var2, var3, var4);
    }

    public final void i(Graphics var1, int var2, int var3, int var4, int var5, int var6) {
        w1.j_t.H(var5, var2 - P / 5, var3 - 3, 0, 3, var1);
        w1.j_t.H(var6, var2 + var4 + P / 5, var3 - 3, 3, 3, var1);
        if (++P >= 15) {
            P = 0;
        }
    }

    public final void y(Graphics var1, String var2, int var3, int var4, int var5) {
        vo.S.R(var1, var2, var3, var4, var5);
    }

    public final void u(Graphics var1, int var2, int var3, int var4, int var5) {
        var1.setColor(14279153);
        var1.fillRect(var2, var3, var4, var5);
    }

    public final void k(int var1) {
        if (var1 == 14 || var1 == 15 || var1 == 16) {
            if (_9.F) {
                q5.W = true;
            }

            _v.P = true;
            vo.n_vo.sizeChanged(0, 0);
        }
    }

    public final void Z() {
        int var1 = vo.m_int;
        int var2 = vo.m_int - 24;
        var1 = var1 - 15 - vo.y_int;
        if (vo.N < 200) {
            _e.sV = new ta[]{
                new ta(vo.f_int, _u.w_int / 2, 0),
                new ta(_u.QH / 2, var2 / 2, 0),
                new ta(vo.f_int, var1 - _u.w_int + 20, 0),
                new ta(vo.N - _u.QH / 2 - 3, var2 / 2, 0)
            };
            _e.s8_taArr = new ta[]{
                new ta(vo.f_int, _u.w_int, 0), new ta(_u.QH + 3, var2 / 2, 0), new ta(vo.f_int, var1 - _u.w_int / 2 + 20, 0), new ta(vo.N - 3, var2 / 2, 0)
            };
            _e.sj_taArr = new ta[]{
                new ta(vo.f_int, _u.w_int + _u.w_int / 2 + 2, 2),
                new ta(_u.QH / 4 * 3 + _u.QH / 2 + 5, var2 / 2, 0),
                new ta(vo.f_int, var1 - _u.w_int - _9.N - 5, 2),
                new ta(vo.N - _u.QH - 5, var2 / 2 - 5, 1)
            };
        } else {
            _e.sV = new ta[]{
                new ta(vo.f_int, _u.w_int / 2, 0),
                new ta(_u.QH / 2, var2 / 2, 0),
                new ta(vo.f_int, var1 - _u.w_int / 2, 0),
                new ta(vo.N - _u.QH / 2, var2 / 2, 0)
            };
            _e.s8_taArr = new ta[]{
                new ta(vo.f_int, 0, 0),
                new ta(_u.QH / 4 * 3, var2 / 2, 0),
                new ta(vo.f_int, var1 - _u.w_int / 2 + _u.w_int / 4, 0),
                new ta(vo.N - _u.QH / 4, var2 / 2, 0)
            };
            _e.sj_taArr = new ta[]{
                new ta(vo.f_int, _u.w_int + 2, 2),
                new ta(_u.QH / 4 * 3 + _u.QH / 2 + 5, var2 / 2 - 10, 0),
                new ta(vo.f_int, var1 - _u.w_int - _9.N - 1, 2),
                new ta(vo.N - _u.QH - 5, var2 / 2 - 10, 1)
            };
        }
    }

    public final void n(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, String var9, int var10, int var11) {
        int var12 = var2 % var3 * var4;
        var3 = (var2 / var3 + 1) * var4;
        var4 = var12 + var4 / 2;
        var1.setClip(var4 - var5 / 2, var3, var5, var6);
        var12 = (var6 - (_9.M << 1)) / 4;
        this.b(var1, var4 - var5 / 2, var3, var5, var6, 0);
        var3 += _9.M + 8;
        if (var7 == 1) {
            ((e6)t1.o_Vector.elementAt(var2)).Q(var1, var4, var3 + var12 / 2);
        } else {
            t1.F[var2].r(var1, 7, var4, var3 + var12 / 2, 3);
        }

        vo.GA.R(var1, String.valueOf(var8), var4, var3 + var12 / 2 + var12 - 2, 2);
        vo.S.R(var1, var9, var4, var3 + var12 / 2 + (var12 << 1), 2);
        var2 = var3 + var12 / 2 + var12 + _9.U / 2;
        q_t.H(var10 / 3, var4 - 17, var2 + 1, 2, 3, var1);
        q_t.H(var11 / 3, var4 - 17 + 35, var2, 0, 3, var1);
    }

    public final void j(Graphics var1, int var2, int var3, int var4, boolean var5, int var6, int[] var7) {
        vo.GO.R(var1, cx.JQ + var6, vo.f_int, vo.V + var2 * var4 / 2 - 20, 2);
        var1.translate(vo.f_int - (var2 * 5 + 10) / 2 + 4, vo.V - var2 * var4 / 2 + 4);
        var1.setClip(0, 3, var2 * 5 + 2, var2 * var4 - 32);
        var1.translate(1, -uc.I);
        if (!var5) {
            vo.GU.u(var1, var6 % 5 * var2, var6 / 5 * var2, var2, var2);
        }

        if ((var4 = (var3 = uc.I / var2 * 5) + var2 * 7 / var2 * 5 + 5) > var7.length) {
            var4 = var7.length;
        }

        for (int var9 = var3; var9 < var4; var9++) {
            _i.w_t.H(var7[var9], var9 % 5 * var2 + var2 / 2, var9 / 5 * var2 + var2 / 2, 0, 3, var1);
        }
    }

    public final void y(Graphics var1) {
        for (int var2 = 0; var2 < vo.N / 50 + 1; var2++) {
            for (int var3 = 0; var3 < vo.T / 71 + 1; var3++) {
                var1.drawImage(k_Image, var2 * 50, var3 * 71, 0);
            }
        }
    }

    public final void s(Graphics var1, int var2, int var3) {
        var1.drawImage(_8.c_Image, var2, var3, 3);
    }

    public final void V(Graphics var1, String var2, String var3, String var4) {
        var1.setClip(0, 0, vo.N, vo.m_int);
        vo.GU.y(var1);
        vo.Z.R(var1, var2, vo.f_int, 2, 2);
        var1.setColor(6192786);
        var1.fillRect(0, 25, vo.N, _j.y_int);
        vo.a_mr.R(var1, var3, 10, 28, 0);
        vo.a_mr.R(var1, var4, vo.N - 10, 28, 1);
    }

    public final void i(int var1) {
        try {
            if (var1 == 0) {
                _g.f_t = new t(Image.createImage(cx.s() + "/on/imgBan2.on"), 60, 46);
            } else {
                if (var1 != 1) {
                    _g.f_t = new t(Image.createImage(cx.s() + "/on/imgBan5.on"), 60, 46);
                    return;
                }

                _g.f_t = new t(Image.createImage(cx.s() + "/on/imgBan4.on"), 60, 46);
            }
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }

    public final void F() {
        try {
            w1.H = new int[]{21080, 12313816, 8703190, 2713971, 5107863, 4559225};
            n_t = new t(Image.createImage(cx.s() + "/on/round.on"), 8, 8);
            k_Image = Image.createImage(cx.s() + "/on/bg.on");
            W = new Image[8];

            for (int var1 = 0; var1 < 8; var1++) {
                W[var1] = Image.createImage(cx.s() + "/on/imgPopup" + var1 + ".on");
            }

            D = new t(Image.createImage(cx.s() + "/barMoney.png"), 10, 10);
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }

    public final void w() {
        w1.H = new int[]{6201499, 2378578, 8705740, 2716523, 16701696, 7042560};
        cs.F("/effect.av");
        n_t = t.j("round", 8, 8);
        cs.V();
        k_Image = null;
        D = null;
        _l.s__l = null;
        _3.RL = null;
        _e.s7__e = null;
        _8.W = null;
        _u.G = null;
        s7.m__u = null;
    }

    public final void d() {
        try {
            a_t = new t(Image.createImage(cx.s() + "/on/imgDoor.on"), 45, 44);
            new t(Image.createImage(cx.s() + "/on/trangthai.on"), 11, 4);
            _g.m_Image = Image.createImage(cx.s() + "/on/imgSelectban.on");
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }

    public final void z() {
        _i.Z = null;
        _g.x__g = null;
        _u.G = null;
        _d.sI = null;
        _5.Nz = null;
    }

    public final void W(Graphics var1, int var2, int var3, int var4, int var5) {
        var1.setColor(12442838);
        byte var6 = 0;
        byte var7 = 30;
        if (var2 > 0) {
            var7 = 50;
            var6 = 40;
        }

        var1.fillRect(4, w1.o_byte + 20 + _9.z_byte / 2 + var6 - var7 / 2, w1.W().e_int - 8, var7);
        vo.S.R(var1, var3 == 1 ? cx.Ga[0] : cx.Ga[1], w1.W().e_int / 2, w1.o_byte + 20, 2);
        w1.M.H(0, w1.W().e_int / 2 - 35 - var4 / 2, w1.o_byte + 20 + _9.z_byte / 2 + var6, 4, 3, var1);
        w1.M.H(0, w1.W().e_int / 2 + 35 + var5 / 2, w1.o_byte + 20 + _9.z_byte / 2 + var6, 7, 3, var1);
        GameMidlet.a_m6.B(var1, w1.W().e_int / 2 + 1, w1.o_byte + 87, false);
        vo.S.R(var1, cx.BU + GameMidlet.a_m6.S, w1.W().e_int / 2, w1.o_byte + 100, 2);
        vo.S.R(var1, cx.JK + GameMidlet.a_m6.F, w1.W().e_int / 2, w1.o_byte + 115, 2);
    }

    public final void e() {
        if (vo.r_boolean) {
            if (vo.g(w1.W().T + w1.W().e_int / 2 - 20, w1.W().R + w1.o_byte + _9.z_byte / 2, 40, 40)) {
                _n.C().j(0);
                vo.r_boolean = false;
            } else if (vo.g(w1.W().T + w1.W().e_int / 2 - 20, w1.W().R + w1.o_byte + 95 - GameMidlet.a_m6.p_short / 2 - 20, 40, 45)) {
                _n.C().j(1);
                vo.r_boolean = false;
            } else if (vo.g(w1.W().T + w1.W().e_int / 2 - 20 - 40, w1.W().R + w1.o_byte + _9.z_byte / 2 + 50 * _n.C().L, 40, 40)) {
                _n.C().I(-1);
                _n.C().r_int = 6;
                vo.r_boolean = false;
            } else if (vo.g(w1.W().T + w1.W().e_int / 2 - 20 + 40, w1.W().R + w1.o_byte + _9.z_byte / 2 + 50 * _n.C().L, 40, 40)) {
                _n.C().I(1);
                _n.C().o_int = 6;
                vo.r_boolean = false;
            }
        }

        if (vo.g(2)) {
            _n.C().j(_n.C().L - 1);
        } else if (vo.g(4)) {
            _n.C().I(-1);
            _n.C().r_int = 6;
        } else if (vo.g(6)) {
            _n.C().I(1);
            _n.C().o_int = 6;
        } else {
            if (vo.g(8)) {
                _n.C().j(_n.C().L + 1);
            }
        }
    }

    public final void L(Graphics var1, li var2, li var3, li var4) {
        int var5 = vo.T - vo.y_int / 2 - _9.C / 2;
        if (var2 != null && var2.R != "") {
            vo.GA.R(var1, var2.R, 4, var5, 0);
        }

        if (var3 != null && var3.R != "") {
            vo.GA.R(var1, var3.R, vo.f_int, var5, 2);
        }

        if (var4 != null && var4.R != "") {
            vo.GA.R(var1, var4.R, vo.N - 4, var5, 1);
        }
    }

    public final void P(Graphics var1, int var2, int var3, int var4, int var5) {
        Graphics var6 = var1;
        int var7 = W[0].getWidth();
        int var8 = W[0].getHeight();
        var1.drawImage(W[0], var2, var3, 0);

        for (int var9 = 1; var9 < var4 / var7 - 1; var9++) {
            var6.drawImage(W[1], var2 + var7 * var9, var3, 0);
        }

        var6.drawImage(W[1], var2 + var4 - (var7 << 1), var3, 0);
        var6.drawImage(W[2], var2 + var4 - var7, var3, 0);
        if (var5 / var8 > 2) {
            for (int var10 = 1; var10 < var5 / var8; var10++) {
                var6.drawImage(W[3], var2, var3 + var8 * var10, 0);
                var6.drawImage(W[4], var2 + var4 - var7, var3 + var8 * var10, 0);
            }

            var6.drawImage(W[3], var2, var3 + var5 - (var8 << 1), 0);
            var6.drawImage(W[4], var2 + var4 - var7, var3 + var5 - (var8 << 1), 0);
        }

        if (var5 > (var8 << 1) - 20 && var5 <= var8 * 3) {
            var6.drawImage(W[3], var2, var3 + var5 / 2 - var8 / 2, 0);
            var6.drawImage(W[4], var2 + var4 - var7, var3 + var5 / 2 - var8 / 2, 0);
        }

        var6.drawImage(W[5], var2, var3 + var5 - var8, 0);

        for (int var11 = 1; var11 < var4 / var7 - 1; var11++) {
            var6.drawImage(W[6], var2 + var7 * var11, var3 + var5 - var8, 0);
        }

        var6.drawImage(W[6], var2 + var4 - (var7 << 1), var3 + var5 - var8, 0);
        var6.drawImage(W[7], var2 + var4 - var7, var3 + var5 - var8, 0);
        var6.setColor(23135);
        var6.fillRect(var2 + 10, var3 + 10, var4 - 20, var5 - 20);
    }

    public final void B(Graphics var1, int var2, int var3, int var4) {
        if (_9.j_int == 1) {
            var1.setColor(32382);
            var1.fillRect(0, var2 + 1, var3, var4 - var2 + 1);
        } else {
            var1.setColor(32382);
            var1.fillRect(0, var2 + 1, var3, var4 - var2 + 2);
        }
    }

    public final void U(Graphics var1, int var2, int var3, int var4) {
        var1.setColor(35217);
        var1.fillRect(2, var2, var3, var4);
    }

    public final void F(Graphics var1) {
        var1.setColor(32382);
        var1.fillRect(0, vo.T - vo.y_int + 1, vo.N, vo.y_int);
        var1.setColor(14414578);
        var1.fillRect(0, vo.T - vo.y_int, vo.N, 1);
    }

    public final void A(li var1, li var2, li var3) {
        if (vo.r_boolean) {
            switch (A_int(var1, var2, var3)) {
                case 1:
                    this.z_byte = 1;
                    vo.r_boolean = false;
                    break;
                case 2:
                    this.p_byte = 1;
                    vo.r_boolean = false;
                    break;
                case 3:
                    this.J = 1;
                    vo.r_boolean = false;
            }
        }

        if (vo.W) {
            switch (A_int(var1, var2, var3)) {
                case 1:
                    this.p_byte = this.J = 0;
                    break;
                case 2:
                    this.z_byte = this.J = 0;
                    break;
                case 3:
                    this.p_byte = this.z_byte = 0;
                    break;
                default:
                    this.p_byte = this.z_byte = this.J = 0;
            }
        }

        if (vo.G8) {
            switch (A_int(var1, var2, var3)) {
                case 1:
                    if (this.z_byte == 1) {
                        var1.r();
                        vo.G8 = false;
                        this.z_byte = 0;
                        return;
                    }
                    break;
                case 2:
                    if (this.p_byte == 1) {
                        this.p_byte = 0;
                        var2.r();
                        vo.G8 = false;
                        return;
                    }
                    break;
                case 3:
                    if (this.J == 1) {
                        this.J = 0;
                        var3.r();
                        vo.G8 = false;
                    }
            }
        }
    }

    private static int A_int(li var0, li var1, li var2) {
        if (var0 != null && !var0.R.equals("") && vo.S(0, vo.T - vo.y_int, 95, vo.y_int)) {
            return 1;
        } else if (var1 != null && !var1.R.equals("") && vo.S(vo.N / 2 - 43 - 8, vo.T - vo.y_int, 95, vo.y_int)) {
            return 2;
        } else {
            return var2 != null && !var2.R.equals("") && vo.S(vo.N - 87 - 8, vo.T - vo.y_int, 95, vo.y_int) ? 3 : 0;
        }
    }

    public final void y(Graphics var1, Vector var2, int var3, int var4) {
        vo.U(var1);
        var1.translate(0, vo.G0.v_int);
        var1.translate(0, -uc.I);
        int var5 = (var3 - _9.C) / 2;
        int var6;
        if ((var6 = uc.I / var3 - 2) < 0) {
            var6 = 0;
        }

        int var7;
        if ((var7 = var6 + (vo.m_int - 40) / var3 + 3) > var2.size()) {
            var7 = var2.size();
        }

        int var8 = 4 + var6 * var3;

        for (int var10 = var6; var10 < var7; var10++) {
            cu var9 = (cu)var2.elementAt(var10);
            if (var10 == var4 && var9.M != -1) {
                vo.GU.U(var1, var8, vo.N - 4, var3);
            }

            if (var9.M == -1) {
                vo.GA.R(var1, cx.dE[var9.b_byte], 15, var8 + 8 + (vo.O == 0 ? -4 : 0), 0);
                vo.GU.B(var1, var8 + 25, vo.N, var8 + 25);
            } else {
                a_t.H(0, 22, var8 + var3 / 2 + 1, 0, 3, var1);
                vo.a_mr.R(var1, cx.dQ + var9.M, 50, var8 + var5, 0);
                if (var9.H >= 0 && var9.H <= 2) {
                    _i.w_t.H(var9.H, vo.N - 20, var8 + var3 / 2, 0, 3, var1);
                }
            }

            var8 += var3;
        }
    }

    public final void S(Graphics var1, int var2, int var3, int var4, int var5) {
        D.L(0, var2, var3, 0, var1);
        D.L(1, var2 + var4 - 10, var3, 0, var1);
        D.L(2, var2, var3 + var5 - 10, 0, var1);
        D.L(3, var2 + var4 - 10, var3 + var5 - 10, 0, var1);
        var1.setColor(29555);
        var1.fillRect(var2 + 10, var3 + 1, var4 - 20, var5 - 2);
        var1.fillRect(var2 + 1, var3 + 10, 9, var5 - 20);
        var1.fillRect(var2 + var4 - 10, var3 + 10, 9, var5 - 20);
        var1.setColor(16777215);
        var1.fillRect(var2 + 10, var3, var4 - 20, 1);
        var1.fillRect(var2 + 10, var3 + var5 - 1, var4 - 20, 1);
        var1.fillRect(var2, var3 + 10, 1, var5 - 20);
        var1.fillRect(var2 + var4 - 1, var3 + 10, 1, var5 - 20);
    }

    static {
        w1.H = new int[]{6201499, 2378578, 8705740, 2716523, 16701696, 7042560};
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
