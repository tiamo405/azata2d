package vn.lapro;

public final class me implements hm {
    public final void l() {
        d5.H();
        _b var1;
        (var1 = _b.v("Cài đặt auto Tài Xỉu")).r("Auto", "enabled", new String[]{"Tắt", "Bật"}, d5.t_boolean ? 1 : 0, null);
        var1.r("Chọn cửa", "sideMode", d5.W, d5.K, null);
        var1.r("Đi tiền", "moneyMode", d5.z_StringArr, d5.p_int, null);
        var1.Y("Mức cược", "betAmount", d5.E, null);
        var1.Y("Bệt tối thiểu", "streakMin", d5.G, null);
        var1.Y("Dừng khi thua liên tiếp", "stopLoss", d5.Q, null);
        var1.Y("Chốt lời", "takeProfit", d5.w_int, null);
        var1.Y("Số ván (0 = vô hạn)", "maxRounds", d5.o_int, null);
        var1.Y("Hệ số gấp thếp (%)", "martMultPct", d5.M, null);
        String var3 = "Đã lưu cài đặt";
        var1.c_String = var3;
        w3 var5 = new w3(this, var1);
        var1.l_hm = var5;
        var1.y();
    }
}
