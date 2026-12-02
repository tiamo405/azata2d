package vn.lapro;

public final class e_ {
    public static boolean w_boolean = false;
    public static long O;
    private mg[][] u_mgArr2;
    private int v_int = 0;
    private int S = -1;
    private static long b_long;

    public e_(mg[][] var1) {
        this.u_mgArr2 = var1;
        this.C();
    }

    public static void n() {
        if (O == 0L) {
            O = System.currentTimeMillis();
        } else {
            if (System.currentTimeMillis() - O >= b_long) {
                _u.G.w();
                O = 0L;
            }
        }
    }

    private void C() {
        short[] var2 = new short[64];
        int var3 = 0;
        boolean var1 = false;

        for (int var4 = 0; var4 < 8; var4++) {
            for (int var5 = 0; var5 < 8; var5++) {
                var2[var3] = this.u_mgArr2[var4][var5].C;
                var3++;
            }
        }

        int var9 = 0;

        for (int var11 = 0; var11 < 8; var11++) {
            for (int var7 = 0; var7 < 8; var7++) {
                if (var7 < 7 && var2[var9] == var2[var9 + 1]) {
                    if (var7 > 1 && var2[var9] == var2[var9 - 2]) {
                        this.v_int = var9 - 2;
                        this.S = var9 - 1;
                    }

                    if (var7 < 5 && var2[var9] == var2[var9 + 3]) {
                        this.v_int = var9 + 3;
                        this.S = var9 + 2;
                    }

                    if (var11 > 0) {
                        if (var7 > 0 && var2[var9] == var2[var9 - 9]) {
                            this.v_int = var9 - 9;
                            this.S = var9 - 1;
                        }

                        if (var7 < 6 && var2[var9] == var2[var9 - 6]) {
                            this.v_int = var9 - 6;
                            this.S = var9 + 2;
                        }
                    }

                    if (var11 < 7) {
                        if (var7 > 0 && var2[var9] == var2[var9 + 7]) {
                            this.v_int = var9 + 7;
                            this.S = var9 - 1;
                        }

                        if (var7 < 6 && var2[var9] == var2[var9 + 10]) {
                            this.v_int = var9 + 10;
                            this.S = var9 + 2;
                        }
                    }
                }

                if (var7 < 6 && var2[var9] == var2[var9 + 2]) {
                    if (var11 > 0 && var2[var9] == var2[var9 - 7]) {
                        this.v_int = var9 - 7;
                        this.S = var9 + 1;
                    }

                    if (var11 < 7 && var2[var9] == var2[var9 + 9]) {
                        this.v_int = var9 + 9;
                        this.S = var9 + 1;
                    }
                }

                var9++;
            }
        }

        if (this.S == -1) {
            int var12 = 0;
            var3 = 0;

            for (int var10 = 0; var10 < 8; var10++) {
                for (int var6 = 0; var6 < 8; var6++) {
                    if (var10 < 7 && var2[var12] == var2[var12 + 8]) {
                        if (var10 > 1 && var2[var12] == var2[var12 - 16]) {
                            this.v_int = var12 - 16;
                            this.S = var12 - 8;
                        }

                        if (var10 < 5 && var2[var12] == var2[var12 + 24]) {
                            this.v_int = var12 + 24;
                            this.S = var12 + 16;
                        }

                        if (var10 > 0) {
                            if (var6 > 0 && var2[var12] == var2[var12 - 9]) {
                                this.v_int = var12 - 9;
                                this.S = var12 - 8;
                            }

                            if (var6 < 7 && var2[var12] == var2[var12 - 7]) {
                                this.v_int = var12 - 7;
                                this.S = var12 - 8;
                            }
                        }

                        if (var10 < 6) {
                            if (var6 > 0 && var2[var12] == var2[var12 + 15]) {
                                this.v_int = var12 + 15;
                                this.S = var12 + 16;
                            }

                            if (var6 < 7 && var2[var12] == var2[var12 + 17]) {
                                this.v_int = var12 + 17;
                                this.S = var12 + 16;
                            }
                        }
                    }

                    if (var10 < 6 && var2[var12] == var2[var12 + 16]) {
                        if (var6 > 0 && var2[var12] == var2[var12 + 7]) {
                            this.v_int = var12 + 7;
                            this.S = var12 + 8;
                        }

                        if (var6 < 7 && var2[var12] == var2[var12 + 9]) {
                            this.v_int = var12 + 9;
                            this.S = var12 + 8;
                        }
                    }

                    var12++;
                }

                if (var3 > 3 && this.S != -1) {
                    return;
                }

                var3++;
            }
        }
    }

    public final int K() {
        return this.v_int;
    }

    public final int N() {
        return this.S;
    }

    static {
        long var0 = 5557527678564011737L;
        long var10002 = 5557527678564011313L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
