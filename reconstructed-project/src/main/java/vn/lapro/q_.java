package vn.lapro;

public final class q_ {
    private static String[] Q = new String[]{"Mồi cơm", "Mồi trùng", "Trứng kiến"};
    private static String[] O = new String[]{"Khu cá rô", "Khu cá lóc", "Khu cá mập"};
    private static String[] W = new String[]{"Không", "Cần câu tre", "Cần câu sắt", "Cần câu VIP"};
    private static String[] T = new String[]{"Tự bỏ", "Auto bán"};
    private static String[] K = new String[]{"Tự mua vé câu", "Lọc cá chép vàng"};

    private q_() {
    }

    public static void l() {
        cn var0 = dr.c();
        _b var1;
        (var1 = _b.v("Chi tiết Auto Fish")).r("Khu vực câu cá", "zone", O, var0.e(), null);
        var1.r("Tự mua cần câu", "rod", W, var0.X(), null);
        var1.r("Mồi câu cần mua", "bait", Q, var0.j(), null);
        var1.r("Kim cương xanh", "diamond", T, var0.A ? 1 : 0, null);
        var1.A("Cài đặt nâng cao");
        var1.o(K[0], "ticket", var0.S, null);
        var1.o(K[1], "keepYellow", var0.H, null);
        var1.i("Lưu ý", new qa());
        String var3 = "Đã lưu cài đặt";
        var1.c_String = var3;
        cc var5 = new cc(var0, var1);
        var1.l_hm = var5;
        var1.y();
    }
}
