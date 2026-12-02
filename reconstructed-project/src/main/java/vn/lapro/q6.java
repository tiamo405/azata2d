package vn.lapro;

public final class q6 implements vw {
    public byte[] U;

    public q6(byte[] var1) {
        this(var1, 0, var1.length);
    }

    private q6(byte[] var1, int var2, int var3) {
        this.U = new byte[var3];
        System.arraycopy(var1, 0, this.U, 0, var3);
    }
}
