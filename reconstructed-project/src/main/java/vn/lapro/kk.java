package vn.lapro;

public final class kk extends ko {
    private m1 T;

    private kk(kz var1, m1 var2) {
        super.H = var1;
        this.T = var2;
        super.J = new byte[var1.v()];
        super.m_int = 0;
    }

    public kk(kz var1) {
        this(var1, new m1());
    }

    public final void V(boolean var1, vw var2) {
        super.z_boolean = var1;
        this.J();
        if (var2 instanceof dv) {
            dv var3 = (dv)var2;
            super.H.B(var1, null);
        } else {
            super.H.B(var1, var2);
        }
    }

    public final int K(int var1) {
        int var2;
        if ((var2 = (var1 = var1 + super.m_int) % super.J.length) == 0) {
            return super.z_boolean ? var1 + super.J.length : var1;
        } else {
            return var1 - var2 + super.J.length;
        }
    }

    public final int j(int var1) {
        int var2;
        int var3;
        return (var2 = (var3 = var1 + super.m_int) % super.J.length) == 0 ? var3 - super.J.length : var3 - var2;
    }

    public final int E(byte[] var1, int var2, int var3, byte[] var4, int var5) {
        if (var3 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        } else {
            var5 = this.L();
            int var7;
            if ((var7 = this.j(var3)) > 0 && var7 + 0 > var4.length) {
                throw new la("output buffer too short");
            } else {
                var7 = 0;
                int var8 = super.J.length - super.m_int;
                if (var3 > var8) {
                    System.arraycopy(var1, 0, super.J, super.m_int, var8);
                    var7 = 0 + super.H.d(super.J, 0, var4, 0);
                    super.m_int = 0;
                    var3 -= var8;

                    for (var2 = var8 + 0; var3 > super.J.length; var2 += var5) {
                        var7 += super.H.d(var1, var2, var4, var7 + 0);
                        var3 -= var5;
                    }
                }

                System.arraycopy(var1, var2, super.J, super.m_int, var3);
                super.m_int += var3;
                return var7;
            }
        }
    }

    public final int P(byte[] var1, int var2) throws sf {
        int var4 = super.H.v();
        int var5 = 0;
        boolean var3 = false;
        if (super.z_boolean) {
            if (super.m_int == var4) {
                if (var2 + var4 * 2 > var1.length) {
                    this.J();
                    throw new la("output buffer too short");
                }

                var5 = super.H.d(super.J, 0, var1, var2);
                super.m_int = 0;
            }

            this.T.L(super.J, super.m_int);
            var5 += super.H.d(super.J, 0, var1, var2 + var5);
            this.J();
        } else {
            if (super.m_int != var4) {
                this.J();
                throw new la("last block incomplete in decryption");
            }

            var5 = super.H.d(super.J, 0, super.J, 0);
            super.m_int = 0;

            try {
                var5 -= this.T.j(super.J);
                System.arraycopy(super.J, 0, var1, var2, var5);
            } finally {
                this.J();
            }
        }

        return var5;
    }

    private static IllegalArgumentException b(IllegalArgumentException var0) {
        return var0;
    }
}
