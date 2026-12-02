package vn.lapro;

public final class v implements hm {
    public final void l() {
        _b var1;
        (var1 = _b.v("Cài đặt quay số")).y("Delay", "delayWheel", 50, 1000, 50, _h.Q, "ms", null);
        var1.r("Chế độ quay", "spinMode", new String[]{"1 góc", "Ngẫu nhiên", "Tuyến tính"}, _h.mt_int, new v6(this, var1));
        var1.Y("Góc quay", "spinAngle", _h.d_int, null);
        var1.Y("Số lần quay", "maxSpins", _h.m_int, null);
        var1.C("spinAngle").s(_h.mt_int == 0);
        String var3 = "Đã lưu cài đặt";
        var1.c_String = var3;
        er var4 = new er(this, var1);
        var1.l_hm = var4;
        var1.y();
    }
}
