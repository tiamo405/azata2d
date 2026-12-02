package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class _j extends _9 {
    public static int y_int;
    public static Image p_Image;
    public static Image k_Image;
    public static Image H;
    public static Image n_Image;
    public static Image R;
    public int K = 0;
    public static int D;
    public static int v_int;
    public static int E;
    public static int i_int;
    public static boolean T;
    private static boolean h_boolean;

    public void Z(int var1, boolean var2) {
        this.K = var1;
    }

    public void o(boolean var1) {
        super.B = var1;
    }

    public void P() {
        vo.B();
        vo.GB = this;
        vo.n_vo.setFullScreenMode(true);
    }

    public void y(Graphics var1) {
        if (vo.j__m == null && vo.Gs == null && vo.E == null && !dj.k_boolean) {
            super.y(var1);
        } else {
            vo.U(var1);
        }

        if (!w9.g().O_boolean()) {
            vo.a_mr.R(var1, "LAPRO", vo.c_ta.e_int, vo.c_ta.X, vo.c_ta.A);
        } else if (vo.GB == _r.t__r || vo.GB == _w.wc__w) {
            vo.a_mr.R(var1, w9.g().i_String, vo.c_ta.e_int, vo.c_ta.X, vo.c_ta.A);
        }

        vo.GU.h(var1);
        vo.M(var1);
        tr.e(var1);
    }

    public void v(Graphics var1) {
    }

    public abstract void i();

    public void A(int var1) {
    }

    public void h() {
    }

    public static void V() {
        int var1 = vo.m_int + vo.y_int;
        if (k_Image == null) {
            k_Image = Image.createImage(vo.N, var1);
        }

        Graphics var2 = k_Image.getGraphics();
        if (vo.GB == _d.sI) {
            _d.sI.B(var2);
        } else {
            if (vo.GB == _3.RL || vo.GB == _e.s7__e) {
                int var3;
                if (vo.N < var1) {
                    var3 = var1 / 10;
                } else {
                    var3 = vo.N / 10;
                }

                for (int var4 = 0; var4 < var3; var4++) {
                    var2.setColor(6629892);
                    var2.drawRect(vo.f_int - var4 * var3 - 1, var1 / 2 - var4 * var3, var4 * var3 << 1, var4 * var3 << 1);
                    var2.setColor(13399567);
                    var2.drawRect(vo.f_int - var4 * var3, var1 / 2 - var4 * var3 + 1, var4 * var3 << 1, var4 * var3 << 1);
                }
            }
        }
    }

    static {
        if (R()) {
            B(true);
        }

        y_int = 20;
        D = 0;
        v_int = 20;
        int[] var10000 = new int[]{4802889, 3092271};
        var10000 = new int[]{14400144, 12689526};
        T = true;
    }

    public static void B(boolean var0) {
        h_boolean = var0;
    }

    public static boolean c() {
        return h_boolean;
    }

    public static boolean R() {
        boolean var0 = c();
        return !var0;
    }
}
