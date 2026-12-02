package vn.lapro;

import java.io.IOException;

public final class ep extends el {
    private static ep g_ep;

    public static ep u() {
        if (g_ep == null) {
            g_ep = new ep();
        }

        return g_ep;
    }

    public final void l(short var1) {
        this.W((byte)54);
        this.R(var1);
        this.U();
        vo.a(cx.Jt);
    }

    public final void D() {
        this.W((byte)55);
        this.U();
        vo.a(cx.Jt);
    }

    public final void W() {
        this.W((byte)56);
        this.U();
        vo.a(cx.Jt);
    }

    public final void Y() {
        this.W((byte)60);
        this.U();
    }

    public final void U(int var1) {
        this.W((byte)61);
        this.z(var1);
        this.U();
    }

    public final void b(short var1, byte var2, int var3) {
        this.W((byte)62);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
        } catch (IOException var5) {
        }

        this.U();
        vo.p();
    }

    public final void w(short var1) {
        this.W((byte)63);
        this.R(var1);
        this.U();
    }

    public final void B(int var1, int var2, int var3) {
        this.W((byte)64);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void U(int var1, int var2, int var3) {
        new StringBuffer().append("doUsingItem: ").append(var2).append("    ").append(var3).toString();
        this.W((byte)65);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void n(int var1, int var2) {
        new StringBuffer().append("doHarvest: ").append(var1).append("   ").append(var2).toString();
        this.W((byte)66);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void B(int var1, int var2) {
        this.W((byte)70);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void L(int var1) {
        this.W((byte)69);
        this.z(var1);
        this.U();
    }

    public final void d(int var1, int var2) {
        this.W((byte)74);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void P(int var1, byte var2) {
        this.W((byte)73);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void X(ul var1, int var2) {
        vo.p();
        this.W((byte)71);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.p_byte);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void W(int var1, int var2) {
        this.W((byte)72);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void X(int var1, int var2) {
        this.W((byte)75);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void T(int var1, int var2) {
        this.W((byte)80);
        this.P(var1);
        if (var1 == 1) {
            this.P(var2);
        }

        this.U();
    }

    public final void U(int var1, int var2) {
        this.W((byte)81);
        this.P(var1);
        if (var1 == 1) {
            this.P(var2);
        }

        this.U();
    }

    public final void v(short var1) {
        this.W((byte)82);
        this.R(var1);
        this.U();
    }

    public final void g() {
        this.W((byte)87);
        this.U();
    }

    public final void e(int var1) {
        this.W((byte)84);
        this.P(var1);
        this.U();
    }

    public final void I() {
        this.W((byte)85);
        this.U();
    }

    public final void v(int var1) {
        this.W((byte)86);
        this.P(var1);
        this.U();
    }

    public final void o(int var1, int var2) {
        this.W((byte)90);
        this.P(var1);
        if (var1 == 1) {
            this.P(var2);
        }

        this.U();
    }

    public final void Q(int var1, int var2) {
        this.W((byte)94);
        this.P(var1);
        if (var1 == 1) {
            this.P(var2);
        }

        this.U();
    }

    public final void G(short var1) {
        vo.e();
        this.W((byte)91);
        this.R(var1);
        this.U();
    }

    public final void n(int var1) {
        this.W((byte)93);
        this.P(var1);
        this.U();
    }

    public final void F(int var1) {
        this.W((byte)96);
        this.P(0);
        this.U();
    }
}
