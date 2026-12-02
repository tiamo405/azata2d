package vn.lapro;

import java.io.IOException;

public final class sr extends el {
    private static sr Z;

    public static sr S() {
        if (Z == null) {
            Z = new sr();
        }

        return Z;
    }

    public final void B(int var1, int var2) {
        new StringBuffer().append("doJoinPark: ").append(var1).append("   ").append(var2).toString();
        if (_l.Z == 0) {
            vo.e();
        }

        this.W((byte)50);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var3 = super.R;
            super.R.r_DataOutputStream.writeShort(m9.T);
            var3 = super.R;
            super.R.r_DataOutputStream.writeShort(m9.m_int);
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        this.U();
    }

    public final void m(int var1, int var2, int var3, int var4) {
        this.W((byte)54);

        try {
            hj var5 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var5 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
            var5 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
            var5 = super.R;
            super.R.r_DataOutputStream.writeShort(var4);
        } catch (IOException var6) {
        }

        this.U();
    }

    public final void d(String var1) {
        if (GameMidlet.a_int == 10) {
            this.W((byte)77);
        } else {
            this.W((byte)55);
        }

        this.H(var1);
        this.U();
    }

    public final void B(int var1) {
        this.W((byte)-21);
        this.z(var1);
        this.U();
    }

    public final void c(int var1, boolean var2) {
        this.W((byte)-19);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeBoolean(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void v(int var1, int var2, int var3) {
        new StringBuffer().append("doGiftGiving: ").append(var1).append("    ").append(GameMidlet.a_m6.Y).toString();
        this.W((byte)58);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void Z(int var1, int var2) {
        this.W((byte)59);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void a(int var1) {
        new StringBuffer().append("doRequestYourInfo: ").append(var1).toString();
        this.W((byte)-22);
        this.z(var1);
        this.U();
    }

    public final void S(byte var1) {
        this.W((byte)60);
        this.P(var1);
        this.U();
    }

    public final void M(short var1) {
        this.W((byte)-38);
        this.R(var1);
        this.U();
    }

    public final void E(boolean var1, byte[] var2) {
        this.W((byte)84);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeBoolean(true);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2.length);

            for (int var6 = 0; var6 < var2.length; var6++) {
                var4 = super.R;
                super.R.r_DataOutputStream.writeByte(var2[var6]);
            }
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void j() {
        this.W((byte)85);
        this.U();
    }

    public final void k(int var1, int var2) {
        this.W((byte)-68);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void C(int var1, int var2, int var3) {
        this.W((byte)-77);
        new StringBuffer().append("bossId = ").append(var1).append(", popupId = ").append(var2).append(", selection = ").append(var3).toString();

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var3);
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void n(int var1, int var2, int var3) {
        this.W((byte)-78);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var3);
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void A(int var1) {
        this.W((byte)89);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(0);
            var2 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void P(int var1, int var2) {
        this.W((byte)93);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
            var4.printStackTrace();
        }

        this.U();
    }
}
