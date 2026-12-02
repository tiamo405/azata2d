package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class md extends mf {
    public short X;
    public short h_short;
    public short s_short;
    public short o_short;
    public int x_int;
    private int Q = 0;
    private int a_int = 0;
    public long C;
    public byte[] q_byteArr;
    public byte[] J;
    private static long d_long;

    public final void S() {
        if (System.currentTimeMillis() - this.C >= d_long) {
            if (this.x_int > 0) {
                this.x_int--;
                if (this.x_int == 0) {
                    ep.u().W((byte)83);
                    ep.u().U();
                }
            }

            this.C = System.currentTimeMillis();
            qs var2;
            if ((var2 = t1.m(this.h_short)).p_short > 0 && this.Q == 0) {
                this.Q = var2.p_short / 3 << 1;
                this.a_int = var2.s_short / 2;
                if (this.o_short > 0) {
                    int var4 = tn.W(3) + 3;
                    this.q_byteArr = new byte[var4];
                    this.J = new byte[var4];

                    for (int var3 = 0; var3 < var4; var3++) {
                        this.q_byteArr[var3] = (byte)(tn.W(this.Q - 10) - (this.Q - 10) / 2);
                        this.J[var3] = (byte)(tn.W(this.a_int - 10) - (this.a_int - 10) / 2);
                    }
                }
            }
        }
    }

    public final void V(Graphics var1) {
        if (super.u_int >= 0 || super.H * mb.P + this.Q / 2 >= qq.W().u_int && super.H * mb.P - this.Q / 2 <= qq.W().u_int + vo.N) {
            t1.o(var1, this.h_short, super.H * mb.P, super.G * mb.P, 33);
            if (this.o_short > 0 && this.q_byteArr != null) {
                for (int var3 = 0; var3 < this.q_byteArr.length; var3++) {
                    t1.o(var1, this.s_short, super.H * mb.P + this.q_byteArr[var3], super.G * mb.P - (t1.m(this.h_short).s_short / 2 + 5) + this.J[var3], 3);
                }
            }

            int var7 = t1.m(this.h_short).s_short + _9.C;
            if (this.x_int > 0) {
                var7 += _9.N;
            }

            t1.o(var1, this.s_short, (super.H - 8) * mb.P, super.G * mb.P - var7, 3);
            vo.GA.R(var1, "Lv" + this.X, super.H * mb.P, super.G * mb.P - var7 - _9.C / 2, 0);
            if (this.x_int > 0) {
                int var4 = this.x_int / 3600;
                int var5 = (this.x_int - var4 * 3600) / 60;
                int var6 = this.x_int - var4 * 3600 - var5 * 60;
                vo.p_mr.R(var1, var4 + ":" + var5 + ":" + var6, (super.H + 3) * mb.P, super.G * mb.P - var7 + vo.GA.n() / 2 + 2 * mb.P, 2);
            }
        }
    }

    static {
        long var0 = 4958994370237764012L;
        long var10002 = 4958994370237764164L ^ var0;
        byte var10001 = -1;
        d_long = var10002;
    }
}
