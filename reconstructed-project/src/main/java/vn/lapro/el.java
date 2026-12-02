package vn.lapro;

import java.io.IOException;

public class el {
    private v0 x_v0 = w9.g();
    protected hj R;

    protected final void z(int var1) {
        try {
            hj var2 = this.R;
            this.R.r_DataOutputStream.writeInt(var1);
        } catch (IOException var3) {
        }
    }

    protected final void P(int var1) {
        try {
            hj var2 = this.R;
            this.R.r_DataOutputStream.writeByte(var1);
        } catch (IOException var3) {
        }
    }

    protected final void R(int var1) {
        try {
            hj var2 = this.R;
            this.R.r_DataOutputStream.writeShort(var1);
        } catch (IOException var3) {
        }
    }

    public final void H(String var1) {
        try {
            hj var2 = this.R;
            this.R.r_DataOutputStream.writeUTF(var1);
        } catch (IOException var3) {
        }
    }

    public final void U() {
        this.x_v0.C(this.R);
        hj var1 = this.R;

        try {
            if (var1.A != null) {
                var1.A.close();
            }

            if (var1.r_DataOutputStream != null) {
                var1.r_DataOutputStream.close();
            }
        } catch (IOException var2) {
        }
    }

    public final void W(byte var1) {
        if (var1 != -97 && var1 != -98 && var1 != 54 && var1 != 55 && var1 != -80 && var1 != 51 && var1 != 53 && var1 != 57) {
            new StringBuffer().append("sendcmd=").append((int)var1).toString();
        }

        this.R = new hj(var1);
    }

    private static IOException a(IOException var0) {
        return var0;
    }
}
