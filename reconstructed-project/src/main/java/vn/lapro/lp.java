package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lp extends li {
    private e m_e;
    private int k_int;
    private int a_int;
    private static long c_long;

    lp(String var1, hm var2, e var3, int var4, int var5) {
        super(var1, var2);
        this.m_e = var3;
        this.k_int = var4;
        this.a_int = var5;
    }

    public final void O(Graphics var1, int var2, int var3) {
        if (this.m_e.X >= 2000) {
            k9.J(this.m_e.X).K(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
        } else {
            k9.J(this.m_e.X).A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
        }

        w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j_int, _z.aJ - 5, 2 * _9.j_int, 1, var1);
        w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j_int, _z.aJ - 5 - this.m_e.I * (_z.aJ - 5) / 100, 2 * _9.j_int, (int)c_long, var1);
    }

    public final void Z() {
        if (_z.aI && this.k_int == _z.x_int) {
            wn var2 = k9.J(this.m_e.X);
            _z.f();
            _z.k("ID: " + this.m_e.X);
            _z.k(cx.GD + (100 - this.m_e.I) + "%");
            String var3 = "";
            if (var2.A == 20) {
                var3 = cx.Bs;
            } else if (var2.A == 10) {
                var3 = cx.dd_String;
            }

            _z.k(var3 + k9.W(var2));
            if (this.m_e.U != null && !this.m_e.U.equals("")) {
                _z.k(this.m_e.U);
            }

            if (this.a_int == 0) {
                _z.k(cx.Jf[2] + ": " + k9.h(var2));
                return;
            }

            if (var2.Y != -2) {
                byte var5;
                if (var2.Y >= 0) {
                    var5 = ((wy)k9.J(var2.Y)).l_byte;
                } else {
                    var5 = ((wy)var2).l_byte;
                }

                _z.k(cx.Jf[2] + ": " + var5);
            }
        }
    }

    static {
        long var0 = 3500882629239360378L;
        long var10002 = 6800404856836225911L ^ var0;
        byte var10001 = -1;
        c_long = var10002;
    }
}
