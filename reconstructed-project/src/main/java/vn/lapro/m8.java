package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class m8 extends mb {
    public int Y;
    public String S = "";
    public int a_int;
    public byte d_byte = 7;
    public byte k_byte;
    public byte W;
    public int V;
    public int h_int;
    public int l_int = 0;
    public int J = 0;
    public int O = 4;
    public byte w_byte = 0;
    public byte r_byte = 2;
    public boolean Z = false;
    public boolean D = false;
    public short t_short = 0;
    public qe m_qe;
    public Vector i_Vector = new Vector();

    public void V(Graphics var1) {
        if (this.m_qe != null && vo.GB != _k.D()) {
            this.m_qe.r(var1);
        }
    }

    public final void f(int var1, int var2) {
        super.H = this.V = var1;
        super.G = this.h_int = var2;
    }

    public void S() {
        if (this.m_qe != null) {
            this.m_qe.L(super.H, super.G - super.p_short - 12);
            if (this.m_qe.k()) {
                this.m_qe = null;
                this.j();
            }
        }
    }

    private void j() {
        if (this.m_qe == null && this.i_Vector.size() > 0) {
            this.m_qe = (qe)this.i_Vector.elementAt(0);
            this.i_Vector.removeElementAt(0);
        }
    }

    public final boolean U(int var1, int var2) {
        if (this.w_byte != -1 && this.w_byte != 14) {
            if (this.w_byte != 10 && this.w_byte != 2 && this.w_byte != 4) {
                this.w_byte = 0;
            }

            if (this.w_byte != 0 && this.w_byte != 1) {
                this.l_int = 0;
                this.J = 0;
                return true;
            } else {
                this.w_byte = 1;
                int var4 = super.H;
                int var5 = super.G;
                if (super.b_byte == 2) {
                    var4 = this.V;
                    var5 = this.h_int;
                }

                if (!m9.R(var4 + var1, var5 + var2) && !mj.O(this.S)) {
                    this.l_int = 0;
                    this.J = 0;
                    return true;
                } else {
                    if (var1 != 0) {
                        if (var1 > 0) {
                            this.l_int = this.O;
                        } else {
                            this.l_int = -this.O;
                        }
                    }

                    if (var2 != 0) {
                        if (var2 > 0) {
                            this.J = this.O;
                        } else {
                            this.J = -this.O;
                        }
                    }

                    return false;
                }
            }
        } else {
            this.l_int = 0;
            this.J = 0;
            return true;
        }
    }

    public final boolean T(int var1, int var2) {
        if (this.w_byte != 0 && this.w_byte != 1) {
            return false;
        } else if (m9.u(super.H + var1, super.G + var2) == 90) {
            return false;
        } else {
            int var4 = super.H;
            if (super.b_byte == 0) {
                var4 += var1 < 0 ? -7 : 7;
            }

            if (var1 != 0) {
                int var5 = m9.u(var4 + var1, super.G - 24);
                int var6 = m9.u(var4, super.G - 24);
                if (var5 == 80 && var6 == 80) {
                    this.J = -this.O;
                    this.V = var4;
                    d9.P_d9();
                    d9.s();
                    return true;
                }

                var1 = m9.u(var4 + var1, super.G + 24);
                var2 = m9.u(var4, super.G + 24);
                if (var1 == 80 && var2 == 80) {
                    this.J = this.O;
                    this.V = var4;
                    d9.P_d9();
                    d9.s();
                    return true;
                }
            } else if (var2 != 0) {
                int var11 = m9.u(var4 - 24, super.G + var2);
                int var12 = m9.u(var4 - 24, super.G);
                if (var11 == 80 && var12 == 80) {
                    this.l_int = -this.O;
                    this.h_int = super.G;
                    d9.P_d9();
                    d9.s();
                    return true;
                }

                var1 = m9.u(var4 + 24, super.G + var2);
                var2 = m9.u(var4 + 24, super.G);
                if (var1 == 80 && var2 == 80) {
                    this.l_int = this.O;
                    this.h_int = super.G;
                    d9.P_d9();
                    d9.s();
                    return true;
                }
            }

            return false;
        }
    }

    public void B(Graphics var1, int var2, int var3, boolean var4) {
    }

    public final void q(int var1, String var2, byte var3) {
        this.i_Vector.addElement(new qe(var1, var2, var3));
        this.j();
    }
}
