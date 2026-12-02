package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class ky extends k6 {
    private static t l_t;
    private static t K;
    private byte x_byte = 0;
    private int A = 0;
    public int z_int;
    private int i_int;
    private static int y_int = 5;
    private static int f_int;
    private static int L = tn.p(1, -1);
    private Vector s_Vector = new Vector();

    public final void C() {
        super.C();
    }

    public ky(int var1, int var2) {
        this.x_byte = (byte)var1;
        this.A = var2 * 10;
        if (_9.j_int == 1) {
            this.A = var2 * 5;
        }

        this.i_int = (int)(System.currentTimeMillis() / 1000L);
        switch (var1) {
            case 0:
                this.A = vo.N * vo.m_int / 1000 + 50;
                break;
            case 1:
                this.A = 30;
                if (l_t == null) {
                    cs.F("/effect.av");
                    l_t = t.j("cobay", 16 * _9.j_int, 10 * _9.j_int);
                    cs.V();
                }
            case 2:
            default:
                break;
            case 3:
                this.A = vo.N * vo.m_int / 1000;
                cs.F("/effect.av");
                t.j("tuyet", 5 * _9.j_int, 5 * _9.j_int);
                cs.V();
                K = l_t;
        }

        for (int var6 = 0; var6 < this.A; var6++) {
            mg var3;
            (var3 = new mg(0, (qq.W().g_int - (vo.m_int << 1) + tn.W(vo.m_int << 1)) * 10)).H = (-vo.N / 2 + tn.W(m9.h_short * m9.z_int + vo.N)) * 10;
            if (var1 != 3 && this.x_byte != 2) {
                var3.v_int = tn.W(4);
            } else {
                var3.v_int = tn.W(3);
            }

            var3.J = 16 + (tn.W(3) << 2);
            var3.I = tn.p(-1, 1);
            var3.f_int = tn.W(var3.J);
            var3.o_byte = (byte)tn.W(20);
            this.s_Vector.addElement(var3);
        }

        if (var1 == 2) {
            for (int var7 = 0; var7 < this.s_Vector.size() - 1; var7++) {
                mg var8 = (mg)this.s_Vector.elementAt(var7);

                for (int var5 = var7 + 1; var5 < this.s_Vector.size(); var5++) {
                    mg var4 = (mg)this.s_Vector.elementAt(var5);
                    if (var8.v_int > var4.v_int) {
                        this.s_Vector.setElementAt(var8, var5);
                        this.s_Vector.setElementAt(var4, var7);
                        var8 = var4;
                    }
                }
            }
        }
    }

    public final void V(Graphics var1) {
        vo.U(var1);
        var1.translate(-qq.W().u_int, -qq.W().g_int);
        switch (this.x_byte) {
            case 0:
                var1.setColor(14540253);

                for (int var7 = 0; var7 < this.A; var7++) {
                    mg var10 = (mg)this.s_Vector.elementAt(var7);
                    int var11 = 2 - var10.v_int;
                    var11 = qq.W().u_int * var11 * 20 / 120;
                    var1.fillRect(var11 + var10.H / 10, var10.G / 10, 1, var10.v_int + 1);
                }

                return;
            case 1:
                for (int var6 = 0; var6 < this.A; var6++) {
                    mg var9;
                    if ((var9 = (mg)this.s_Vector.elementAt(var6)).H * _9.j_int / 10 > qq.W().u_int
                        && var9.H * _9.j_int / 10 < qq.W().u_int + vo.N
                        && var9.G * _9.j_int / 10 > qq.W().g_int) {
                        l_t.H(var9.f_int / (var9.J / 4), var9.H * _9.j_int / 10, var9.G * _9.j_int / 10, 0, 3, var1);
                    }
                }

                return;
            case 2:
                if (super.p_short == -1) {
                    return;
                } else {
                    ea var5 = k9.t(super.p_short);

                    for (int var8 = 0; var8 < this.A; var8++) {
                        mg var4;
                        (var4 = (mg)this.s_Vector.elementAt(var8)).M++;
                        if (var4.H * _9.j_int / 10 > qq.W().u_int
                            && var4.H * _9.j_int / 10 < qq.W().u_int + vo.N
                            && var4.G * _9.j_int / 10 > qq.W().g_int
                            && var4.G * _9.j_int / 10 < qq.W().g_int + vo.T) {
                            if (var5 != null) {
                                if (var4.M >= var5.N.length) {
                                    var4.M = 0;
                                }

                                var5.G(var1, var4.H / 10, var4.G / 10, var4.M);
                            }

                            var4.o_byte++;
                            if (var4.o_byte >= 20) {
                                var4.o_byte = 0;
                            }
                        }
                    }

                    return;
                }
            case 3:
                for (int var2 = 0; var2 < this.A; var2++) {
                    mg var3;
                    if ((var3 = (mg)this.s_Vector.elementAt(var2)).H * _9.j_int / 10 > qq.W().u_int
                        && var3.H * _9.j_int / 10 < qq.W().u_int + vo.N
                        && var3.G * _9.j_int / 10 > qq.W().g_int) {
                        K.L(2 - var3.v_int, var3.H * _9.j_int / 10, var3.G * _9.j_int / 10, 0, var1);
                    }
                }
        }
    }

    public final void r() {
        int var2 = 1;
        if (vo.v_int % 6 == 3) {
            var2 = tn.W(15);
        }

        if (var2 == 0 && y_int == 5) {
            y_int = 5 + tn.W(20);
            f_int = 50 + tn.W(100);
        }

        if (f_int > 0) {
            f_int--;
        }

        if (f_int == 0 && y_int > 5 && vo.v_int % 4 == 2) {
            y_int--;
        }

        switch (this.x_byte) {
            case 0:
                for (int var9 = 0; var9 < this.A; var9++) {
                    mg var12;
                    (var12 = (mg)this.s_Vector.elementAt(var9)).G = var12.G + (var12.v_int + 1) * 15 + (3 - var12.v_int) * 3;
                    var12.Y++;
                    var12.H = var12.H + (var12.v_int + 1 << 2);
                    if (var12.G / 10 > qq.W().g_int + vo.m_int - (4 - var12.v_int) * 50) {
                        this.A(var12);
                    }

                    int var4 = 2 - var12.v_int;
                    var4 = qq.W().u_int * var4 * 20 / 120;
                    if (var12.H / 10 + var4 < qq.W().u_int - 10) {
                        var12.H = var12.H + (vo.N + 20) * 10;
                    }

                    if (var12.H / 10 + var4 > qq.W().u_int + vo.N + 10) {
                        var12.H = var12.H - (vo.N + 20) * 10;
                    }
                }

                return;
            case 1:
                for (int var8 = 0; var8 < this.A; var8++) {
                    mg var11;
                    (var11 = (mg)this.s_Vector.elementAt(var8)).G += 10;
                    var11.H = var11.H + var11.I * 10 + y_int * L;
                    var11.f_int++;
                    if (var11.f_int >= var11.J) {
                        var11.f_int = 0;
                    }

                    if (var11.G / 10 > m9.Q * m9.z_int - (4 - var11.v_int) * 20) {
                        this.A(var11);
                    }
                }

                return;
            case 2:
                if (System.currentTimeMillis() / 1000L - (long)this.i_int > (long)this.z_int) {
                    this.z_int++;

                    for (int var6 = 0; var6 < 5; var6++) {
                        this.s_Vector.removeElementAt(0);
                        this.A = this.s_Vector.size();
                        if (this.A == 0) {
                            super.C();
                            return;
                        }
                    }
                }

                for (int var7 = 0; var7 < this.A; var7++) {
                    mg var10;
                    (var10 = (mg)this.s_Vector.elementAt(var7)).G = var10.G + (var10.v_int + 2) * 5;
                    var10.H = var10.H + (var10.v_int + 1 << 1) + y_int * L;
                    if (var10.G / 10 > m9.Q * m9.z_int - (4 - var10.v_int) * 20) {
                        this.A(var10);
                    }
                }

                return;
            case 3:
                for (int var5 = 0; var5 < this.A; var5++) {
                    mg var3;
                    (var3 = (mg)this.s_Vector.elementAt(var5)).G = var3.G + (var3.v_int + 4) * 3;
                    var3.H = var3.H + (var3.v_int + 1 << 1) + y_int * L;
                    if (var3.G / 10 > m9.Q * m9.z_int - (4 - var3.v_int) * 20) {
                        this.A(var3);
                    }
                }
        }
    }

    private void A(mg var1) {
        if (super.H) {
            this.s_Vector.removeElement(var1);
            this.A = this.s_Vector.size();
            if (this.s_Vector.size() == 0) {
                super.C();
                return;
            }
        } else {
            var1.G = (qq.W().g_int - vo.V + tn.W(vo.m_int << 1)) * 10;
            var1.H = (-vo.N / 2 + tn.W(m9.h_short * m9.z_int + vo.N)) * 10;
        }
    }
}
