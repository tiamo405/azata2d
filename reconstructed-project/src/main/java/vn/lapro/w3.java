package vn.lapro;

final class w3 implements hm {
    private final _b K;

    w3(me var1, _b var2) {
        this.K = var2;
    }

    public final void l() {
        int var1;
        d5.K = (var1 = this.K.p("sideMode", 0)) < 0 ? 0 : (var1 >= d5.W.length ? 0 : var1);
        d5.p_int = (var1 = this.K.p("moneyMode", 1)) < 0 ? 0 : (var1 >= d5.z_StringArr.length ? 0 : var1);
        d5.E = (var1 = this.K.p("betAmount", 10000)) < 0 ? 0 : var1;
        d5.G = (var1 = this.K.p("streakMin", 3)) < 2 ? 2 : var1;
        d5.Q = (var1 = this.K.p("stopLoss", 0)) < 0 ? 0 : var1;
        d5.w_int = (var1 = this.K.p("takeProfit", 0)) < 0 ? 0 : var1;
        d5.o_int = (var1 = this.K.p("maxRounds", 0)) < 0 ? 0 : var1;
        d5.M = (var1 = this.K.p("martMultPct", 200)) < 100 ? 100 : (var1 > 1000 ? 1000 : var1);
        boolean var10 = d5.t_boolean;
        if ((d5.t_boolean = this.K.p("enabled", var10 ? 1 : 0) != 0) && !var10) {
            ks.F();
        }

        d5.w();
    }
}
