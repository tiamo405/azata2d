package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class _a extends _4 {
    public static _a S;
    private q5[] f_q5Arr;
    private String u_String;
    private int m_int;
    private int Z;
    private int e_int = 200 + vo.O * 88;
    private int n_int;
    private int I;
    private int W;
    private String[][] k_StringArr2;

    public static _a S() {
        return S == null ? (S = new _a()) : S;
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                vo.E = null;
                return;
            default:
                vo.GB.K(var1, var2);
        }
    }

    public _a() {
        this.m_int = (vo.N - this.e_int) / 2;
    }

    public final void t(q5[] var1, String var2, String[][] var3, li var4) {
        super.X = new li(cx.dp_String, 0);
        super.g_li = var4;
        this.u_String = var2;
        this.f_q5Arr = var1;
        this.k_StringArr2 = var3;
        this.n_int = _j.v_int + _9.M + _9.U + (var1[0].A << 1) * var1.length + vo.O * 12;
        this.Z = (vo.m_int - vo.y_int - this.n_int) / 2;

        for (int var5 = 0; var5 < var1.length; var5++) {
            var1[var5].D = this.e_int - 50 * (vo.O + 1) - vo.S.Q(var3[0][0]);
            var1[var5].R = this.m_int + this.e_int - var1[var5].D - 10 * (vo.O + 1);
            var1[var5].t_int = this.Z + w1.o_byte + _9.M + _9.U + (var1[0].A * var5 << 1);
        }

        this.W = vo.S.Q(var2) + 20 * _9.j_int;
        if (this.W < 50 + 20 * _9.j_int) {
            this.W = 50 + 20 * _9.j_int;
        }

        this.S_void();
    }

    public final void l() {
        for (int var1 = 0; var1 < this.f_q5Arr.length; var1++) {
            this.f_q5Arr[var1].j();
        }

        boolean var2 = false;
        if (vo.g(2)) {
            this.I--;
            if (this.I < 0) {
                this.I = this.f_q5Arr.length - 1;
            }

            var2 = true;
        } else if (vo.g(8)) {
            this.I++;
            if (this.I > this.f_q5Arr.length - 1) {
                this.I = 0;
            }

            var2 = true;
        }

        if (var2) {
            this.S_void();
        }

        super.l();
    }

    private void S_void() {
        for (int var1 = 0; var1 < this.f_q5Arr.length; var1++) {
            this.f_q5Arr[var1].F(false);
        }

        this.f_q5Arr[this.I].F(true);
        super.J = this.f_q5Arr[this.I].c();
    }

    public final void A(int var1) {
        for (int var2 = 0; var2 < this.f_q5Arr.length; var2++) {
            if (this.f_q5Arr[var2].m()) {
                this.f_q5Arr[var2].f(var1);
            }
        }

        super.A(var1);
    }

    public final void y(Graphics var1) {
        vo.U(var1);
        vo.GU.q(var1, this.m_int, this.Z, this.n_int, this.e_int, 0, 0, w1.W().G, this.W, w1.o_byte, 1, 1, w1.W().A, w1.W().z_intArr, this.u_String);
        boolean var2 = false;

        for (int var3 = 0; var3 < this.f_q5Arr.length; var3++) {
            var1.setClip(this.m_int + 4 * _9.j_int, this.Z, this.e_int - 8 * _9.j_int, this.n_int);
            int var4;
            if ((var4 = this.f_q5Arr[var3].R - vo.S.Q(this.k_StringArr2[var3][0]) - 5) > this.m_int + 4 * _9.j_int + 5) {
                var4 = this.m_int + 4 * _9.j_int + 5;
            }

            byte var5 = 2;
            if (this.k_StringArr2[var3][1].equals("")) {
                var5 = 1;
            }

            for (int var6 = 0; var6 < var5; var6++) {
                vo.S.R(var1, this.k_StringArr2[var3][var6], var4, this.f_q5Arr[var3].t_int + this.f_q5Arr[var3].A / 2 - _9.U * var5 / 2 + _9.U * var6, 0);
            }

            this.f_q5Arr[var3].f(var1);
        }

        super.y(var1);
    }
}
