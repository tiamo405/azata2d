package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class m5 extends mf {
    public short X;
    public short f_short;
    public byte t_byte;
    public boolean h_boolean = false;

    public m5() {
    }

    public m5(int var1, int var2, int var3, int var4, short var5) {
        super.u_int = (byte)var1;
        super.H = var2;
        super.G = var3;
        this.X = (short)var4;
        this.f_short = var5;
    }

    public final void V(Graphics var1) {
        v4 var3;
        if (this.h_boolean) {
            var3 = m9.F(this.f_short);
        } else {
            var3 = k9.p(this.f_short);
        }

        if (!this.h_boolean && m9.r_int != 68 && m9.r_int != 69 && m9.r_int != 70 && m9.r_int != 110) {
            kt var12 = k9.E[var3.h_short];
            if ((super.H + var3.A + var12.p_short) * mb.P >= qq.W().u_int
                && (super.H + var3.A - var12.p_short) * mb.P <= qq.W().u_int + vo.N
                && (super.G + var12.U) * mb.P >= qq.W().g_int
                && (super.G + var3.c_short - var12.U) * mb.P <= qq.W().g_int + vo.m_int) {
                int var13 = (super.H + var3.A) * mb.P;
                int var11 = (super.G + var3.c_short) * mb.P;
                int var6 = var12.w_short * _9.j_int;
                int var7 = var12.Z * _9.j_int;
                int var8 = var12.p_short * _9.j_int;
                int var9 = var12.U * _9.j_int;
                var1.drawRegion(k9.j(var12.V).Z, var6, var7, var8, var9, this.t_byte, var13, var11, 0);
            }
        } else {
            int var4 = (super.H + var3.A) * mb.P;
            int var5 = (super.G + var3.c_short) * mb.P;
            qs var10 = k9.I(var3.h_short);
            if (var4 + var10.p_short >= qq.W().u_int
                && var4 <= qq.W().u_int + vo.N
                && var5 + var10.s_short >= qq.W().g_int
                && var5 <= qq.W().g_int + vo.m_int
                && var10.T != -1) {
                var1.drawRegion(var10.g_Image, 0, 0, var10.p_short, var10.s_short, this.p_short, var4, var5, 0);
            }
        }
    }

    public final void S() {
    }
}
