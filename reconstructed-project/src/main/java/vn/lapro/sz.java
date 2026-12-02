package vn.lapro;

public abstract class sz {
    public byte[] c_byteArr = new byte[4];
    public int C = 0;
    public long O;

    public abstract int e();

    public void q(byte var1) {
        this.c_byteArr[this.C++] = var1;
        if (this.C == this.c_byteArr.length) {
            this.I(this.c_byteArr, 0);
            this.C = 0;
        }

        this.O++;
    }

    public void f(byte[] var1, int var2, int var3) {
        while (this.C != 0 && var3 > 0) {
            this.q(var1[var2]);
            var2++;
            var3--;
        }

        while (var3 > this.c_byteArr.length) {
            this.I(var1, var2);
            var2 += this.c_byteArr.length;
            var3 -= this.c_byteArr.length;
            this.O = this.O + (long)this.c_byteArr.length;
        }

        while (var3 > 0) {
            this.q(var1[var2]);
            var2++;
            var3--;
        }
    }

    public abstract int r(byte[] var1, int var2);

    public void d() {
        long var1 = this.O << 3;
        this.q((byte)-128);

        while (this.C != 0) {
            this.q((byte)0);
        }

        this.x(var1);
        this.y();
    }

    public void T() {
        this.O = 0L;
        this.C = 0;

        for (int var1 = 0; var1 < this.c_byteArr.length; var1++) {
            this.c_byteArr[var1] = 0;
        }
    }

    public abstract void I(byte[] var1, int var2);

    public abstract void x(long var1);

    public abstract void y();
}
