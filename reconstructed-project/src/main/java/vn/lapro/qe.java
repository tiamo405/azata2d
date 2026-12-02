package vn.lapro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class qe {
    private int q_int;
    public int W;
    public int n_int;
    public int v_int;
    private int M;
    public String[] t_StringArr;
    private static t[] P = new t[2];
    private static Image[] b_ImageArr = new Image[2];
    private byte Y = 0;

    public qe() {
    }

    public qe(int var1, String var2, byte var3) {
        this.Y = var3;
        this.p(var1, var2);
    }

    public final void L(int var1, int var2) {
        this.W = var1;
        this.n_int = var2;
    }

    public final boolean k() {
        if (this.q_int > 0) {
            this.q_int--;
        }

        if (this.q_int == 0) {
            return true;
        } else {
            if (vo.GB == _u.G) {
                if (this.n_int - this.v_int < 0) {
                    this.n_int = this.v_int + 10;
                }

                if (this.W - 30 < 0) {
                    this.W = 32;
                }

                if (this.W + 30 > vo.N) {
                    this.W = vo.N - 40;
                }
            }

            return false;
        }
    }

    public final void p(int var1, String var2) {
        this.M = 80 * _9.j_int;
        this.t_StringArr = vo.GO.K(var2, this.M - 25);
        this.v_int = _9.z_byte * this.t_StringArr.length + 4 + 4;
        if (this.v_int < 16) {
            this.v_int = 16;
        }

        if (this.t_StringArr.length == 1) {
            this.M = vo.GO.Q(this.t_StringArr[0]) + 20;
        }

        if (this.M < 30 * _9.j_int) {
            this.M = 30 * _9.j_int;
        }

        this.q_int = var1;
    }

    public final void r(Graphics var1) {
        int var3 = _9.j_int;
        if (vo.GB == _u.G) {
            var3 = 1;
        }

        int var10001 = this.W * var3 - this.M / 2;
        int var10002 = this.n_int * var3 - this.v_int;
        int var10005 = this.Y == 1 ? 16773580 : 16777215;
        int var10006 = this.Y == 1 ? 14957056 : 1;
        byte var11 = this.Y;
        int var10 = var10006;
        int var9 = var10005;
        int var8 = this.v_int;
        int var7 = this.M;
        int var6 = var10002;
        int var5 = var10001;
        P[var11].L(0, var5, var6, 0, var1);
        P[var11].L(1, var5 + var7 - 8, var6, 0, var1);
        P[var11].L(3, var5, var6 + var8 - 8, 0, var1);
        P[var11].L(2, var5 + var7 - 8, var6 + var8 - 8, 0, var1);
        var1.setColor(var9);
        var1.fillRect(var5 + 8, var6, var7 - 16, 8);
        var1.fillRect(var5 + 8, var6 + var8 - 8, var7 - 16, 7);
        var1.fillRect(var5, var6 + 8, var7, var8 - 16);
        var1.setColor(var10);
        var1.fillRect(var5 + 8, var6, var7 - 16, 1);
        var1.fillRect(var5 + 8, var6 + var8 - 1, var7 - 16, 1);
        var1.fillRect(var5, var6 + 8, 1, var8 - 16);
        var1.fillRect(var5 + var7 - 1, var6 + 8, 1, var8 - 16);
        var1.drawImage(b_ImageArr[this.Y], this.W * var3, this.n_int * var3 - 1, 17);
        byte var4 = _9.z_byte;

        for (int var12 = 0; var12 < this.t_StringArr.length; var12++) {
            vo.GO
                .R(
                    var1,
                    this.t_StringArr[var12],
                    this.W * var3 - this.M / 2 + this.M / 2,
                    this.n_int * var3 - this.v_int / 2 + var12 * var4 - this.t_StringArr.length * var4 / 2,
                    2
                );
        }
    }

    static {
        cs.F("/main.av");
        P[0] = t.j("c", 8, 8);
        P[1] = t.j("cB", 8, 8);
        b_ImageArr[0] = cs.r("ar");
        b_ImageArr[1] = cs.r("ara");
        cs.V();
    }
}
