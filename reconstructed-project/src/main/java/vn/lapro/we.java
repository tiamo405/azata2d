package vn.lapro;

public final class we implements hm {
    private int V;
    private int n_int;
    private int j_int;
    public static int K = 0;
    public static boolean Q = false;
    public static boolean A = false;
    private static int C;
    private static boolean z_boolean = false;

    public we(int var1, int var2, int var3) {
        this.V = var1;
        this.n_int = var2;
        this.j_int = var3;
    }

    public final void l() {
        if (Q) {
            vo.s("Auto đang chạy (đã nâng " + K + " lần). Bấm OK để tắt.", new d0());
        } else {
            Q = true;
            A = false;
            K = 0;
            vo.s("Auto nâng cấp item đang chạy! Bấm OK để tắt auto", new d0());
            new Thread(new cp(this.V, this.n_int, this.j_int)).start();
        }
    }

    static int d() {
        return C;
    }

    static boolean H() {
        return z_boolean;
    }

    static int A(int var0) {
        C = var0;
        return var0;
    }

    static boolean u(boolean var0) {
        z_boolean = var0;
        return var0;
    }

    static {
        long var2 = 7493295241675098732L;
        long var10002 = 2430770466146438040L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        C = (int)var0;
    }
}
