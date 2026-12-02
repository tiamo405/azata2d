package vn.lapro;

import java.io.IOException;
import javax.microedition.rms.RecordStore;

public final class sa extends el {
    private static sa s_sa;

    public static sa r() {
        if (s_sa == null) {
            s_sa = new sa();
        }

        return s_sa;
    }

    public final void W(byte var1, String var2) {
        if (var2 == null) {
            var2 = "";
        }

        super.W((byte)-55);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
        } catch (Exception var4) {
            var4.printStackTrace();
        }

        this.U();
    }

    public final void D() {
        super.W((byte)-1);
        this.P(GameMidlet.a_int);
        this.U();
        super.W((byte)-17);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(GameMidlet.a_byte);
            Runtime var1 = Runtime.getRuntime();
            var2 = super.R;
            super.R.r_DataOutputStream.writeInt((int)(var1.totalMemory() / 1024L));
            String var6;
            if ((var6 = System.getProperty("microedition.platform")) == null) {
                var6 = "null";
            }

            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(var6);
            var2 = super.R;
            super.R.r_DataOutputStream.writeInt(Y());
            var2 = super.R;
            super.R.r_DataOutputStream.writeInt(vo.N);
            var2 = super.R;
            super.R.r_DataOutputStream.writeInt(vo.m_int);
            var2 = super.R;
            super.R.r_DataOutputStream.writeBoolean(vo.K);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(_9.j_int - 1);
            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF("2.5.8");
            new StringBuffer()
                .append("setProviderAndClientType: ")
                .append(_z.Q)
                .append("    ")
                .append(_w.c_String)
                .append("    ")
                .append(d9.t_String)
                .toString();
            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(_z.Q);
            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(_w.c_String);
            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(d9.t_String);
        } catch (IOException var5) {
        }

        this.U();
        super.W((byte)-79);

        try {
            hj var18 = super.R;
            super.R.r_DataOutputStream.writeUTF(GameMidlet.a_String);
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        this.U();
    }

    private static int Y() {
        long var0 = 0L;
        RecordStore var2 = null;

        try {
            var0 = (long)((var2 = RecordStore.openRecordStore("textrms", true)).getSizeAvailable() + var2.getSize());
        } catch (Exception var9) {
        } finally {
            try {
                if (var2 != null) {
                    var2.closeRecordStore();
                }

                RecordStore.deleteRecordStore("textrms");
            } catch (Exception var8) {
            }
        }

        if (var0 > 0L) {
            var0 /= 1024L;
        }

        return (int)var0;
    }

    public final void G(int var1) {
        super.W((byte)34);
        this.z(var1);
        this.U();
    }

    public final void R(String var1, String var2, String var3) {
        super.W((byte)-2);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void e(int var1) {
        super.W((byte)61);
        this.P(var1);
        this.U();
    }

    public final void o(int var1, String var2) {
        super.W((byte)-6);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void H() {
        super.W((byte)-35);

        try {
            hj var5 = super.R;
            super.R.r_DataOutputStream.writeByte(GameMidlet.a_m6.n_byte);
            int var2 = GameMidlet.a_m6.kS.size();
            var5 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);

            for (int var3 = 0; var3 < var2; var3++) {
                e var4 = (e)GameMidlet.a_m6.kS.elementAt(var3);
                var5 = super.R;
                super.R.r_DataOutputStream.writeShort(var4.X);
            }
        } catch (IOException var6) {
        }

        this.U();
    }

    public final void f(int var1, int var2) {
        super.W((byte)-36);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void Y(int var1) {
        super.W((byte)-47);
        this.z(var1);
        this.U();
    }

    public final void U(short var1, byte var2) {
        super.W((byte)-48);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void D(int var1) {
        super.W((byte)-1);
        this.P(var1);
        this.U();
    }

    public final void x(byte var1) {
        super.W((byte)-51);
        this.P(var1);
        this.U();
    }

    public final void k(int var1) {
        super.W((byte)-49);
        new StringBuffer().append("requestShop: ").append(var1).toString();
        this.P(var1);
        this.U();
    }

    public final void l(int var1) {
        super.W((byte)-52);
        this.z(var1);
        this.U();
    }

    public final void T(int var1) {
        new StringBuffer().append("doUpgradeInventory: ").append(var1).toString();
        super.W((byte)-53);
        this.P(var1);
        this.U();
    }

    public final void F(int var1, byte var2, int var3) {
        super.W((byte)-59);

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

    public final void U(int var1, byte var2, String var3) {
        super.W((byte)-60);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void C(int var1) {
        new StringBuffer().append("doCommunicate: ").append(var1).toString();
        super.W((byte)-61);
        this.z(var1);
        this.U();
    }

    public final void u(String var1, String var2, String var3) {
        super.W((byte)-56);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void o(String var1, String var2) {
        super.W((byte)-62);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void i(short var1, int var2) {
        super.W((byte)-64);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void a(int var1, String var2) {
        super.W((byte)-72);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void F(int var1, byte var2, int var3, byte var4) {
        super.W((byte)-81);

        try {
            hj var5 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
            var5 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var5 = super.R;
            super.R.r_DataOutputStream.writeShort(var3);
            var5 = super.R;
            super.R.r_DataOutputStream.writeByte(var4);
        } catch (Exception var6) {
        }

        this.U();
    }

    public final void R(int var1, int var2) {
        new StringBuffer().append("doRequestCmdRotate: ").append(var1).toString();
        super.W((byte)-83);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeInt(var2);
        } catch (IOException var4) {
        }

        this.U();
    }

    public final void m(byte var1) {
        super.W((byte)-58);
        this.P(var1);
        this.U();
    }

    public final void C(String var1) {
        super.W((byte)-88);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(0);
            var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void s(String var1, String var2) {
        super.W((byte)-88);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeUTF(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void g(int var1) {
        super.W((byte)-90);
        this.P(var1);
        this.U();
    }

    public final void c(int var1, int var2, short var3) {
        super.W((byte)-89);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeShort(var3);
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void M(byte var1) {
        new StringBuffer().append("cityMapId = ").append((int)var1).toString();
        super.W((byte)-92);
        if (var1 != -1) {
            this.P(var1);
        }

        this.U();
    }

    public final void n(byte var1) {
        super.W((byte)-94);
        this.P(var1);
        this.U();
    }

    public final void m(short var1) {
        new StringBuffer().append("joinId = ").append((int)var1).toString();
        super.W((byte)-95);

        try {
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(d9.T6);
            var2 = super.R;
            super.R.r_DataOutputStream.writeByte(0);
            var2 = super.R;
            super.R.r_DataOutputStream.writeShort(var1);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void v(short var1) {
        super.W((byte)-97);
        this.R(var1);
        this.U();
    }

    public final void h(short var1) {
        super.W((byte)-98);
        this.R(var1);
        this.U();
    }

    public final void v(int var1) {
        vo.e();
        super.W((byte)-99);
        this.P(var1);
        this.U();
    }

    public final void J(int var1, int var2) {
        vo.e();
        super.W((byte)5);
        this.P(var1);
        this.z(var2);
        this.U();
    }

    public final void m(int var1) {
        super.W((byte)2);
        this.P(var1);
        this.U();
    }

    public final void V(int var1) {
        super.W((byte)-106);
        this.P(var1);
        this.U();
    }

    public final void p(byte var1, short var2) {
        super.W((byte)-107);

        try {
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeShort(var2);
            this.U();
        } catch (Exception var4) {
            var4.printStackTrace();
        }
    }

    public final void M(String var1, String var2, String var3) {
        new StringBuffer().append("doRegisterByEmail: ").append(var1).append("   ").append(var3).toString();
        super.W((byte)-25);

        try {
            this.H(var1);
            this.H(var2);
            this.H(var3);
            this.U();
        } catch (Exception var4) {
            var4.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
