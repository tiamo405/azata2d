package vn.lapro;

public final class eu {
    private static String[] c_StringArr = new String[]{"ChuBeMap", "pkocarry", "tanloj0203"};
    private static eu i_eu = new eu();
    private boolean O;
    private boolean B;
    private int E;
    private int v_int;
    private int j_int;
    private int u_int;
    private int V;
    private int d_int;

    private eu() {
    }

    public static eu v() {
        return i_eu;
    }

    public final boolean Y(String var1) {
        boolean var10001;
        label21: {
            if ((var1 = var1) != null) {
                for (int var3 = 0; var3 < c_StringArr.length; var3++) {
                    if (c_StringArr[var3].equalsIgnoreCase(var1)) {
                        var10001 = true;
                        break label21;
                    }
                }
            }

            var10001 = false;
        }

        this.O = var10001;
        return this.O;
    }

    public final boolean K() {
        return this.O;
    }

    public final boolean Y() {
        this.B = !this.B;
        return this.B;
    }

    public final void w(int var1, int var2, int var3, int var4) {
        this.E = var1;
        this.v_int = var2;
        this.j_int = var3;
        this.u_int = var4;
    }

    public final int X() {
        return this.E;
    }

    public final int u() {
        return this.v_int;
    }

    public final int n() {
        return this.j_int;
    }

    public final int j() {
        return this.u_int;
    }

    public final void F(int var1) {
        this.V = var1;
    }

    public final int D() {
        return this.V;
    }

    public final void s(int var1) {
        this.d_int = var1;
    }

    public final int A() {
        return this.d_int;
    }
}
