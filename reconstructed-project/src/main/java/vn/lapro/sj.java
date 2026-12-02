package vn.lapro;

import java.io.IOException;

public final class sj extends el {
    private static sj K;

    public static sj V() {
        if (K == null) {
            K = new sj();
        }

        return K;
    }

    public final void G() {
        this.W((byte)-11);
        this.z(_t.w_int);
        this.U();
    }

    public final void q(short var1) {
        this.W((byte)-14);
        this.R(var1);
        this.U();
        vo.a(cx.M);
    }

    public final void F() {
        this.W((byte)-15);
        this.U();
        vo.a(cx.M);
    }

    public final void s() {
        this.W((byte)-16);
        this.U();
        vo.a(cx.M);
    }

    public final void p() {
        this.W((byte)-37);
        this.U();
        vo.a(cx.M);
    }

    public final void O() {
        this.W((byte)-40);
        this.U();
    }

    public final void Q() {
        this.W((byte)-41);
        this.U();
    }

    public final void N(int var1) {
        if (GameMidlet.a_int == 9 || GameMidlet.a_int == 11) {
            this.W((byte)57);
            this.P(var1);
            this.U();
        }
    }

    public final void i(int var1, int var2) {
        this.W((byte)-24);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void e(short[] var1, int var2) {
        this.W((byte)-46);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var1.length);

            for (int var6 = 0; var6 < var1.length; var6++) {
                var4 = super.R;
                super.R.r_DataOutputStream.writeByte(var1[var6]);
            }

            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(0);
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void t(m5 var1) {
        new StringBuffer().append("doBuyItemHouse; ").append(var1.f_short).toString();
        this.W((byte)-74);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeShort(var1.f_short);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.H / 24);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.G / 24);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.u_int);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void y(int var1) {
        vo.e();
        this.W((byte)-65);
        this.z(var1);
        this.U();
    }

    public final void f(m5 var1) {
        this.W((byte)-66);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeShort(var1.f_short);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.H / 24);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.G / 24);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.t_byte);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void w(int var1) {
        this.W((byte)-67);
        this.P(var1);
        this.U();
    }

    public final void A(int var1) {
        this.W((byte)-69);
        this.z(var1);
        this.U();
    }

    public final void I(int var1) {
        this.W((byte)-70);
        this.z(var1);
        this.U();
    }

    public final void N(int var1, int var2, int var3, int var4, int var5, int var6) {
        this.W((byte)-71);

        try {
            hj var7 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var7 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var7 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
            var7 = super.R;
            super.R.r_DataOutputStream.writeByte(var4);
            var7 = super.R;
            super.R.r_DataOutputStream.writeByte(var5);
            var7 = super.R;
            super.R.r_DataOutputStream.writeByte(var6);
        } catch (IOException var8) {
        }

        this.U();
    }

    public final void L(String var1, int var2, int var3) {
        this.W((byte)-75);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
            if (var3 == 1) {
                var4 = super.R;
                super.R.r_DataOutputStream.writeInt(var2);
            }
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void O(short var1) {
        this.W((byte)-80);
        this.R(var1);
        this.U();
    }

    public final void B(short var1) {
        this.W((byte)-84);
        this.P(var1);
        this.U();
    }

    public final void c(int var1) {
        this.W((byte)-104);
        this.z(var1);
        this.U();
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
