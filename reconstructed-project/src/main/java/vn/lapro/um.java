package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class um extends li {
    private String c_String;
    private m6 n_m6;
    private m6 Z;
    private short C;
    private byte t_byte;
    private byte K;
    private String X;

    um(String var1, String var2, m6 var3, m6 var4, short var5, byte var6, byte var7, String var8) {
        super(var1, null);
        this.c_String = var2;
        this.n_m6 = var3;
        this.Z = var4;
        this.C = var5;
        this.t_byte = var6;
        this.K = var7;
        this.X = var8;
    }

    public final void O(Graphics var1, int var2, int var3) {
        var2 = 15 * _9.j_int;
        vo.S.R(var1, this.c_String, _z.q_int / 2 - 7, var2, 2);
        var2 += this.n_m6.p_short + vo.S.n() + 15 * _9.j_int;
        this.n_m6.B(var1, _z.q_int / 4 - 7, var2, true);
        this.Z.B(var1, _z.q_int / 4 * 3 - 7, var2, true);
        qs var7;
        if ((var7 = k9.I(this.C)).T != -1) {
            var1.drawImage(var7.g_Image, _z.q_int / 2 - 7, var2 - this.n_m6.p_short / 2, 3);
            if (this.t_byte > 0) {
                vo.GO.R(var1, "lv" + this.t_byte + "+" + this.K + "%", _z.q_int / 2 - 7, var2, 2);
                var2 += vo.GO.n();
                d9.U(var1, "", _z.q_int / 2 - 8, var2, this.K);
            }
        }

        var2 += vo.GO.n() << 1;
        vo.S.R(var1, this.X, _z.q_int / 2 - 7, var2 - 5, 2);
    }

    public final void Z() {
        this.Z.S();
    }
}
