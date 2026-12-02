package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class _v extends _j {
    public static _v G;
    private int S = 0;
    private int t_int = 0;
    public int[] O;
    public int r_int = 0;
    private int I;
    private int L;
    private _j Z;
    public static boolean P = false;
    public static boolean c_boolean = false;
    private boolean[] u_booleanArr = new boolean[5];

    public static _v i__v() {
        if (G == null) {
            G = new _v();
        }

        return G;
    }

    public final void P() {
        this.L();
        this.Z = vo.GB;
        super.P();
        this.e();
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                this.E(this.r_int);
                this.Z.P();
        }
    }

    public final void L() {
        super.X = new li(cx.JS, 0);
        this.L = _j.i_int;
        this.I = vo.m_int;
        int var1 = w1.o_byte + (_9.M << 1);
        if (this.u_booleanArr != null) {
            for (int var2 = 0; var2 < this.u_booleanArr.length; var2++) {
                if (this.u_booleanArr[var2]) {
                    var1 += this.L;
                }
            }

            int var4 = 176;
            if (vo.N < 176) {
                var4 = vo.N;
            }

            w1.W().e(cx.GB, var4 * _9.j_int, var1, 1);
            if (vo.GB != this) {
                for (int var3 = 0; var3 < 3; var3++) {
                    this.u_booleanArr[var3] = true;
                }

                if (vo.F) {
                    this.u_booleanArr[3] = true;
                }

                this.O = new int[5];
            }
        }
    }

    public final void E(int var1) {
        this.r_int = var1;
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DataOutputStream var3 = new DataOutputStream(var2);

        try {
            var3.writeByte(var1);

            for (int var4 = 0; var4 < 5; var4++) {
                var3.writeByte(this.O[var4]);
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }

        try {
            tn.v("avatarShowName", var2.toByteArray());
            var3.close();
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        this.H();
        kj.f_kj.U(var1 / 10);
    }

    public final void e() {
        this.L();
        DataInputStream var1 = k9.E("avatarShowName");
        P = false;
        if (var1 != null) {
            try {
                this.r_int = var1.readByte();
                this.O = new int[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    this.O[var2] = var1.readByte();
                    if (this.O[var2] > 1) {
                        this.O[var2] = 0;
                    }
                }

                var1.close();
            } catch (Exception var3) {
                k9.t("avatarShowName");
            }

            this.H();
            kj.f_kj.U(this.r_int / 10);
        }
    }

    private void H() {
        if (vo.F) {
            c_boolean = this.O[3] == 1;
        }

        vo.v();
    }

    public final void l() {
        super.l();
        if (vo.g(2)) {
            this.Z(-1);
        } else if (vo.g(8)) {
            this.Z(1);
        } else if (vo.g(4)) {
            this.O(-1);
        } else if (vo.g(6)) {
            this.O(1);
        }

        if (vo.r_boolean && vo.S(w1.W().T, w1.W().R, w1.W().e_int, w1.W().V)) {
            vo.r_boolean = false;
            if (vo.S(w1.W().T, w1.W().R, w1.W().e_int, w1.W().V)) {
                int var2;
                for (int var3 = var2 = (vo.D - (w1.W().R + w1.o_byte + _9.M)) / this.L; var3 >= 0; var3--) {
                    if (!this.u_booleanArr[var3]) {
                        var2++;
                    }
                }

                if (var2 == this.t_int) {
                    if (this.O[this.t_int] == 1) {
                        this.O(-1);
                    } else {
                        this.O(1);
                    }
                }

                if (var2 >= 5) {
                    var2 = 4;
                }

                this.t_int = var2;
            }
        }
    }

    private void Z(int var1) {
        while (true) {
            this.t_int += var1;
            if (this.t_int < 0) {
                this.t_int = 4;
            }

            if (this.t_int >= 5) {
                this.t_int = 0;
            }

            if (this.u_booleanArr[this.t_int]) {
                return;
            }

            var1 /= tn.h(var1);
        }
    }

    private void O(int var1) {
        if (this.t_int == 2) {
            this.r_int += var1 * 10;
            if (this.r_int < 0) {
                this.r_int = 100;
            }

            if (this.r_int > 100) {
                this.r_int = 0;
                return;
            }
        } else {
            if (this.O[this.t_int] == 0) {
                this.O[this.t_int] = 1;
                return;
            }

            this.O[this.t_int] = 0;
        }
    }

    public final void i() {
        this.Z.i();
        if (this.I != 0) {
            this.I = this.I + (-this.I >> 1);
            if (this.I < 0) {
                this.I = 0;
            }
        }
    }

    public final void y(Graphics var1) {
        this.Z.v(var1);
        this.v(var1);
        super.y(var1);
    }

    public final void v(Graphics var1) {
        var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
        var1.translate(0, this.I);
        w1.W().F(var1);
        var1.translate(vo.f_int - 65, w1.W().R + w1.o_byte + _9.M);
        boolean var2 = false;
        if (this.S >= 4) {
            this.S = 0;
        }

        int var3 = -_9.U / 2 + this.L / 2;
        int var4 = 0;

        for (int var5 = 0; var5 < 5; var5++) {
            if (this.u_booleanArr[var5]) {
                vo.S.R(var1, cx.E[var5][2], -50 * (_9.j_int - 1), var4 + var3, 0);
                vo.S.R(var1, cx.E[var5][this.O[var5]], 52 + 50 * _9.j_int, var4 + var3 - 1, 2);
                byte var6 = 0;
                int var7;
                if ((var7 = vo.S.Q(cx.E[var5][this.O[var5]]) + 10 + 15 * (vo.O + 1) + w1.j_t.G) < 25 * _9.j_int) {
                    var7 = 25 * _9.j_int;
                }

                if (var5 == this.t_int) {
                    var6 = 1;
                }

                int var8 = var4 + var3 + _9.U / 2 - w1.j_t.R / 2;
                w1.j_t.L(var6, 52 + 50 * _9.j_int - var7 / 2, var8, 0, var1);
                w1.j_t.L(var6, 52 + 50 * _9.j_int + var7 / 2 - w1.j_t.G, var8, 2, var1);
                var4 += this.L;
            }
        }

        vo.S.R(var1, String.valueOf(this.r_int), 52 + 50 * _9.j_int, 2 * this.L + var3, 2);
        this.S++;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
