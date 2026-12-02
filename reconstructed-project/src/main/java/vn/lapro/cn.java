package vn.lapro;

public final class cn {
    public int u_int = 448;
    public int k_int = 442;
    public int J = 15;
    private long e_long;
    public boolean H;
    public boolean A;
    public boolean S = true;
    public static tq[] I = new tq[]{
        new tq(396, 95), new tq(396, 119), new tq(396, 143), new tq(396, 167), new tq(84, 95), new tq(84, 119), new tq(84, 143), new tq(84, 167)
    };
    public static tq[] P = new tq[]{
        new tq(84, 71),
        new tq(84, 95),
        new tq(84, 119),
        new tq(372, 71),
        new tq(372, 95),
        new tq(372, 119),
        new tq(468, 71),
        new tq(468, 95),
        new tq(468, 119),
        new tq(756, 71),
        new tq(756, 95),
        new tq(756, 119)
    };
    public static tq[] i_tqArr = new tq[]{new tq(228, 95), new tq(228, 119), new tq(228, 143), new tq(420, 95), new tq(420, 119), new tq(420, 143)};
    private static int[] p_intArr = new int[]{14, 15, 16};
    private static int[] r_intArr = new int[]{-1, 442, 445, 446};
    private static int[] N = new int[]{443, 447, 448};

    public final void Z(int var1) {
        if (var1 >= 0 && var1 < p_intArr.length) {
            this.J = p_intArr[var1];
        }
    }

    public final int e() {
        for (int var1 = 0; var1 < p_intArr.length; var1++) {
            if (this.J == p_intArr[var1]) {
                return var1;
            }
        }

        return 0;
    }

    public final void U(int var1) {
        if (var1 >= 0 && var1 < r_intArr.length) {
            this.k_int = r_intArr[var1];
        } else {
            this.k_int = -1;
        }
    }

    public final int X() {
        for (int var2 = 0; var2 < r_intArr.length; var2++) {
            if (this.k_int == r_intArr[var2]) {
                return var2;
            }
        }

        return 0;
    }

    public final void i(int var1) {
        if (var1 >= 0 && var1 < N.length) {
            this.u_int = N[var1];
        }
    }

    public final int j() {
        for (int var2 = 0; var2 < N.length; var2++) {
            if (this.u_int == N[var2]) {
                return var2;
            }
        }

        return 0;
    }

    public static cn y() {
        String var0;
        if ((var0 = qm.P("fish_config")) != null) {
            try {
                t6 var3 = new t6(var0);
                cn var1;
                (var1 = new cn()).u_int = var3.O("baitId");
                var1.k_int = var3.O("fishingRodId");
                var1.J = var3.O("fishingZone");
                var1.e_long = var3.f("timeSellDiamond");
                var1.H = var3.G("isKeepYellowFish");
                var1.A = var3.G("isSellDiamond");
                var1.S = var3.G("isAutoBuyTicket");
                return var1;
            } catch (kd var2) {
            }
        }

        return new cn();
    }

    public final void r() {
        try {
            t6 var1;
            (var1 = new t6())
                .t("baitId", (long)this.u_int)
                .t("fishingRodId", (long)this.k_int)
                .t("fishingZone", (long)this.J)
                .t("timeSellDiamond", this.e_long)
                .g("isKeepYellowFish", this.H)
                .g("isSellDiamond", this.A)
                .g("isAutoBuyTicket", this.S);
            qm.N("fish_config", var1.toString());
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }
}
