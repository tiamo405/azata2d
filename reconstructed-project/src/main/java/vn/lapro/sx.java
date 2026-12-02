package vn.lapro;

import java.io.IOException;
import java.util.Vector;

public final class sx extends el {
    private static sx Y;

    public static sx D() {
        if (Y == null) {
            Y = new sx();
        }

        return Y;
    }

    public final void L() {
        this.W((byte)6);
        this.U();
    }

    public final void A(byte var1) {
        new StringBuffer().append("CasinoService.requestBoardList roomId = ").append((int)var1).toString();
        this.W((byte)7);
        this.P(var1);
        this.U();
    }

    public final void S(int var1) {
        try {
            this.s((byte)56);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void J(byte var1, byte var2, String var3) {
        this.W((byte)8);

        try {
            hj var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var4 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
            var4 = super.R;
            super.R.r_DataOutputStream.writeUTF(var3);
        } catch (IOException var5) {
        }

        this.U();
    }

    public final void Y() {
        this.W((byte)28);
        this.U();
    }

    public final void H() {
        this.W((byte)-18);
        this.U();
    }

    public final void U(byte[] var1) {
        try {
            this.s((byte)21);
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1.length);

            for (int var2 = 0; var2 < var1.length; var2++) {
                var3 = super.R;
                super.R.r_DataOutputStream.write(var1[var2]);
            }
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void c() {
        try {
            this.s((byte)49);
        } catch (Exception var1) {
        }

        this.U();
    }

    public final void s(byte var1) throws IOException {
        super.W(var1);
        hj var2 = super.R;
        super.R.r_DataOutputStream.writeByte(_u.u_byte);
        hj var3 = super.R;
        super.R.r_DataOutputStream.writeByte(_u.Z);
    }

    public final void c(byte var1) {
        try {
            this.s((byte)21);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
        } catch (Exception var3) {
        }

        this.U();
    }

    public final void a() {
        try {
            this.s((byte)63);
        } catch (Exception var1) {
        }

        this.U();
    }

    public final void V(int[] var1, byte var2) {
        try {
            this.s((byte)64);

            for (int var3 = 0; var3 < var1.length; var3++) {
                hj var4 = super.R;
                super.R.r_DataOutputStream.writeByte(var1[var3]);
            }

            hj var6 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void Q(di[] var1) {
        try {
            this.s((byte)65);
            byte var3 = -1;

            for (int var4 = 0; var4 < 10; var4++) {
                if (var1[var4].q_byte != 0) {
                    if (var1[var4].q_byte != var3 && var3 != -1) {
                        hj var5 = super.R;
                        super.R.r_DataOutputStream.writeByte(-1);
                    }

                    var3 = var1[var4].q_byte;
                    hj var7 = super.R;
                    super.R.r_DataOutputStream.writeByte(var1[var4].D);
                } else if (var3 != -1) {
                    hj var8 = super.R;
                    super.R.r_DataOutputStream.writeByte(-1);
                    var3 = -1;
                }
            }
        } catch (Exception var6) {
        }

        this.U();
    }

    public final void P(int[] var1) {
        try {
            this.s((byte)67);

            for (int var2 = 0; var2 < var1.length; var2++) {
                if (var1[var2] != -1) {
                    hj var3 = super.R;
                    super.R.r_DataOutputStream.writeByte(var1[var2]);
                }
            }
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void M(int[] var1, int var2) {
        try {
            this.s((byte)68);
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);

            for (int var5 = 0; var5 < 5 && var1[var5] != -1; var5++) {
                var3 = super.R;
                super.R.r_DataOutputStream.writeByte(var1[var5]);
            }
        } catch (Exception var4) {
        }

        this.U();
    }

    public final void Z(String var1) {
        try {
            this.s((byte)9);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void Y(boolean var1) {
        try {
            this.s((byte)16);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeBoolean(var1);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void o(int var1) {
        try {
            this.s((byte)19);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void A(String var1) {
        try {
            this.s((byte)18);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeUTF(var1);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void k(int var1) {
        try {
            this.s((byte)11);
            hj var2 = super.R;
            super.R.r_DataOutputStream.writeInt(var1);
        } catch (IOException var3) {
        }

        this.U();
    }

    public final void r(mg[][] var1) {
        try {
            this.s((byte)64);

            for (int var3 = 0; var3 < 8; var3++) {
                for (int var4 = 0; var4 < 8; var4++) {
                    if (var1[var3][var4].j_boolean) {
                        var1[var3][var4].j_boolean = false;
                        hj var5 = super.R;
                        super.R.r_DataOutputStream.writeByte((var3 << 3) + var4);
                    }
                }
            }
        } catch (Exception var6) {
            var6.printStackTrace();
        }

        this.U();
    }

    public final void m(int var1, int var2) {
        try {
            this.s((byte)21);
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        this.U();
    }

    public final void E() {
        try {
            this.s((byte)24);
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.U();
    }

    public final void k(Vector var1) {
        try {
            this.s((byte)21);
            if (var1.size() > 0) {
                for (int var2 = 0; var2 < var1.size(); var2++) {
                    vj var3 = (vj)var1.elementAt(var2);
                    hj var4 = super.R;
                    super.R.r_DataOutputStream.writeByte(var3.i_int);
                    var3.i_int = 0;
                }
            }
        } catch (Exception var5) {
        }

        this.U();
    }

    public final void n(byte var1, byte var2) {
        try {
            this.s((byte)65);
            hj var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var1);
            var3 = super.R;
            super.R.r_DataOutputStream.writeByte(var2);
        } catch (Exception var4) {
        }

        this.U();
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
