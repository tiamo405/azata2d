package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dm extends d1 {
    public Vector L;
    private static dm D;
    public int c_int = 0;
    public int d_int;
    public int p_int;
    public int k_int;
    public int S;
    public String A = "";

    public static dm m() {
        if (D == null) {
            D = new dm();
        }

        return D;
    }

    public final void d(int var1) {
        switch (var1) {
            case 0:
                vo.p();
                D = null;
        }
    }

    public dm() {
        super.g_li = new li(cx.Jr, 0);
    }

    public final void i() {
    }

    public final void x() {
        if (this.L != null && this.L.size() > 0) {
            vo.Gs = this;
        }
    }

    public final void y(Graphics var1) {
        vo.GU.b(var1, this.p_int, this.c_int, this.k_int, this.d_int, 0);
        int var3 = this.c_int + w1.o_byte + (5 + _9.M - _9.U / 2);
        boolean var2 = true;

        for (int var4 = 0; var4 < this.L.size(); var4++) {
            String var5;
            if ((var5 = (String)this.L.elementAt(var4)).substring(0, 1).equals("0")) {
                vo.p_mr.R(var1, var5.substring(1), this.p_int + this.k_int / 2, var3 + 3 + _9.U / 2 - _9.N / 2, 2);
            } else {
                vo.S.R(var1, var5, this.p_int + 15, var3 + 3, 0);
            }

            var3 += _9.U;
        }

        super.y(var1);
    }
}
