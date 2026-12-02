package vn.lapro;

public final class kr {
    public int R;
    public int z_int;
    public String[] J;

    public kr(int var1) {
        this(var1, 0, null, null);
    }

    public kr(int var1, int var2, String var3, String[] var4) {
        this.R = var1;
        this.z_int = var2;
        this.J = e(var4);
    }

    private void C() {
        sr.S().n(this.R, 0, 9);
    }

    public void S() {
        this.C();
        this.C();
        this.C();
        sr.S().n(this.R, 0, 4);
    }

    public static String[] e(String[] var0) {
        if (var0 == null) {
            return null;
        } else {
            String[] var1 = new String[var0.length];
            System.arraycopy(var0, 0, var1, 0, var0.length);
            return var1;
        }
    }
}
