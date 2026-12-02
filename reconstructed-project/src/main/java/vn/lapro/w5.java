package vn.lapro;

import java.io.IOException;

final class w5 implements Runnable {
    private w9 d_w9;
    private static long b_long;

    w5(w9 var1) {
        this.d_w9 = var1;
    }

    public final void run() {
        try {
            while (this.d_w9.O_boolean()) {
                w5 var2 = this;
                byte var3 = this.d_w9.O.readByte();
                if (this.d_w9.W) {
                    var3 = w9.T(this.d_w9, var3);
                }

                int var4;
                if (this.d_w9.W) {
                    byte var5 = this.d_w9.O.readByte();
                    byte var6 = this.d_w9.O.readByte();
                    var4 = (w9.T(this.d_w9, var5) & 255) << 8 | w9.T(this.d_w9, var6) & 255;
                } else {
                    var4 = this.d_w9.O.readUnsignedShort();
                }

                byte[] var11 = new byte[var4];
                int var12 = 0;
                int var7 = 0;

                while (var12 != -1 && var7 < var4) {
                    if ((var12 = var2.d_w9.O.read(var11, var7, var4 - var7)) > 0) {
                        var7 += var12;
                        var2.d_w9.T += var7 + 5;
                        int var8 = w9.g().T + w9.g().X;
                        var2.d_w9.i_String = var8 / 1024 + "." + var8 % 1024 / 102 + "Kb";
                    }
                }

                if (var2.d_w9.W) {
                    for (int var13 = 0; var13 < var11.length; var13++) {
                        var11[var13] = w9.T(var2.d_w9, var11[var13]);
                    }
                }

                hj var14 = new hj(var3, var11);

                try {
                    if (var14.Q == -27) {
                        this.l(var14);
                    } else {
                        this.d_w9.n_vz.q(var14);
                    }
                } catch (Exception var9) {
                    var9.printStackTrace();
                }
            }
        } catch (Exception var10) {
        }

        if (this.d_w9.r_boolean) {
            if (this.d_w9.n_vz != null) {
                if (System.currentTimeMillis() - this.d_w9.J > b_long) {
                    this.d_w9.n_vz.X();
                } else {
                    this.d_w9.n_vz.W();
                }
            }

            if (w9.o(this.d_w9) != null) {
                w9.g(this.d_w9);
            }
        }
    }

    private void l(hj var1) throws IOException {
        byte var2 = var1.A.readByte();
        this.d_w9.V = new byte[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            this.d_w9.V[var3] = var1.A.readByte();
        }

        for (int var5 = 0; var5 < this.d_w9.V.length - 1; var5++) {
            this.d_w9.V[var5 + 1] = (byte)(this.d_w9.V[var5 + 1] ^ this.d_w9.V[var5]);
        }

        this.d_w9.W = true;
    }

    private static Exception a(Exception var0) {
        return var0;
    }

    static {
        long var0 = 726086596978306867L;
        long var10002 = 726086596978306759L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
