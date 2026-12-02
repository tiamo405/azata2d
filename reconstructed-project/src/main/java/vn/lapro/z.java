package vn.lapro;

public final class z implements kz {
    private byte[] h_byteArr;
    private byte[] y_byteArr;
    private byte[] X;
    private int p_int;
    private kz m_kz = null;
    private boolean Z;

    public z(kz var1) {
        this.m_kz = var1;
        this.p_int = var1.v();
        this.h_byteArr = new byte[this.p_int];
        this.y_byteArr = new byte[this.p_int];
        this.X = new byte[this.p_int];
    }

    public final void B(boolean var1, vw var2) {
        boolean var3 = this.Z;
        this.Z = var1;
        if (var2 instanceof d3) {
            byte[] var4;
            d3 var5;
            if ((var4 = (var5 = (d3)var2).W).length != this.p_int) {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }

            System.arraycopy(var4, 0, this.h_byteArr, 0, var4.length);
            this.W();
            if (var5.o_vw == null) {
                if (var3 != var1) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }

                return;
            }

            this.m_kz.B(var1, var5.o_vw);
        } else {
            this.W();
            if (var2 != null) {
                this.m_kz.B(var1, var2);
                return;
            }

            if (var3 != var1) {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            }
        }
    }

    public final int v() {
        return this.m_kz.v();
    }

    public final int d(byte[] var1, int var2, byte[] var3, int var4) {
        if (this.Z) {
            int var15 = var2;
            byte[] var13 = var1;
            z var9 = this;
            if (var2 + this.p_int > var1.length) {
                throw new la("input buffer too short");
            } else {
                for (int var19 = 0; var19 < var9.p_int; var19++) {
                    var9.y_byteArr[var19] = (byte)(var9.y_byteArr[var19] ^ var13[var15 + var19]);
                }

                int var20 = var9.m_kz.d(var9.y_byteArr, 0, var3, var4);
                System.arraycopy(var3, var4, var9.y_byteArr, 0, var9.y_byteArr.length);
                return var20;
            }
        } else {
            int var6 = var4;
            byte[] var16 = var3;
            z var8 = this;
            if (var2 + this.p_int > var1.length) {
                throw new la("input buffer too short");
            } else {
                System.arraycopy(var1, var2, this.X, 0, this.p_int);
                int var7 = this.m_kz.d(var1, var2, var3, var4);

                for (int var11 = 0; var11 < var8.p_int; var11++) {
                    var16[var6 + var11] = (byte)(var16[var6 + var11] ^ var8.y_byteArr[var11]);
                }

                byte[] var12 = var8.y_byteArr;
                var8.y_byteArr = var8.X;
                var8.X = var12;
                return var7;
            }
        }
    }

    public final void W() {
        System.arraycopy(this.h_byteArr, 0, this.y_byteArr, 0, this.h_byteArr.length);
        boolean var1 = false;
        byte[] var3 = this.X;

        for (int var2 = 0; var2 < var3.length; var2++) {
            var3[var2] = 0;
        }

        this.m_kz.W();
    }

    private static IllegalArgumentException a(IllegalArgumentException var0) {
        return var0;
    }
}
