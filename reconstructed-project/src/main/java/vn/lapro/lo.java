package vn.lapro;

import javax.microedition.lcdui.Graphics;

final class lo extends li {
    private l o_l;
    private int w_int;

    lo(String var1, hm var2, l var3, int var4) {
        super(var1, var2);
        this.o_l = var3;
        this.w_int = var4;
    }

    public final void O(Graphics var1, int var2, int var3) {
        e6 var5 = _6.i(this.o_l.T);
        t1.o(var1, var5.a_short, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
        var1.translate(0, uc.I);
        boolean var4 = false;
        var1.setClip(0, 0, _z.e_int * _z.aJ, _z.L);
        if (this.w_int == _z.x_int) {
            for (int var6 = 0; var6 < this.o_l.z_shortArr.length; var6++) {
                y var7;
                if (this.o_l.z_shortArr[var6] < 50) {
                    var7 = _6.Z(this.o_l.z_shortArr[var6]);
                    t1.q(this.o_l.z_shortArr[var6])
                        .r(
                            var1,
                            7,
                            _z.q_int / 2 - this.o_l.z_shortArr.length * 30 * _9.j_int / 2 + var6 * 30 * _9.j_int + 15 * (_9.j_int - 1),
                            (_z.aJ << 1) + 25 * _9.j_int + (_9.z_byte - 5 << 2) + 10 * (_9.j_int - 1),
                            3
                        );
                } else if (this.o_l.z_shortArr[var6] < 100) {
                    var7 = _6.Z(this.o_l.z_shortArr[var6]);
                    ul var8 = t1.L(this.o_l.z_shortArr[var6]);
                    k9.J(
                        var1,
                        var8.O,
                        _z.q_int / 2 - this.o_l.z_shortArr.length * 30 * _9.j_int / 2 + var6 * 30 * _9.j_int + 15 * (_9.j_int - 1),
                        (_z.aJ << 1) + 25 * _9.j_int + (_9.z_byte - 5 << 2) + 10 * (_9.j_int - 1),
                        3
                    );
                } else {
                    var7 = _6.x(this.o_l.z_shortArr[var6]);
                    var5 = _6.i(this.o_l.z_shortArr[var6]);
                    t1.o(
                        var1,
                        var5.a_short,
                        _z.q_int / 2 - this.o_l.z_shortArr.length * 30 * _9.j_int / 2 + var6 * 30 * _9.j_int + 15 * (_9.j_int - 1),
                        (_z.aJ << 1) + 25 * _9.j_int + (_9.z_byte - 5 << 2) + 10 * (_9.j_int - 1),
                        3
                    );
                }

                mr var10 = vo.GO;
                if (var7 == null || var7.c_int < this.o_l.B[var6]) {
                    var10 = vo.a_mr;
                }

                var10.R(
                    var1,
                    String.valueOf(this.o_l.B[var6]),
                    _z.q_int / 2 - this.o_l.z_shortArr.length * 30 * _9.j_int / 2 + var6 * 30 * _9.j_int - 1 + 15 * (_9.j_int - 1),
                    (_z.aJ << 1) + 25 * _9.j_int + (_9.z_byte - 5 << 2) + 8 * _9.j_int + 10 * (_9.j_int - 1),
                    2
                );
                if (var6 != this.o_l.z_shortArr.length - 1) {
                    vo.GO
                        .R(
                            var1,
                            "+",
                            _z.q_int / 2 - this.o_l.z_shortArr.length * 30 * _9.j_int / 2 + var6 * 30 * _9.j_int + 15 * _9.j_int + 15 * (_9.j_int - 1),
                            (_z.aJ << 1) + 25 * _9.j_int + (_9.z_byte - 5 << 2) + 10 * (_9.j_int - 1),
                            2
                        );
                }
            }
        }

        var1.setClip(0, 0, _z.e_int * _z.aJ, _z.aY * _z.aJ - _z.a0);
        var1.translate(0, -uc.I);
    }

    public final void Z() {
        if (this.w_int == _z.x_int) {
            _z.f();
            _z.k("ID: " + this.o_l.X + " - " + this.o_l.x_String);
            _z.k(cx.JM + this.o_l.w_short + "p");
            e6 var1;
            if ((var1 = _6.i(this.o_l.T)).j_int > 0) {
                _z.k(cx.Jy + vo.b(var1.j_int) + cx.Jd);
            } else if (var1.o_int > 0) {
                _z.k(cx.Jy + vo.b(var1.o_int) + cx.Jd);
            }

            _z.k(cx.X);
        }
    }
}
