package vn.lapro;

public final class vq {
    private static String[] i_StringArr = new String[]{
        "Tự động đi bán KCX + NHB", "Bỏ hẳn KCX", "Bỏ hẳn NHB", "Đếm lại time khi bán được đá", "Bỏ KCX nếu ko bán được", "Bỏ NHB nếu ko bán được"
    };

    private vq() {
    }

    public static void z() {
        e7.N();
        _b var0;
        (var0 = _b.v("Chi tiết Auto KC")).o(i_StringArr[0], "autosell", e7.w_boolean, null);
        var0.o(i_StringArr[1], "dropKcx", _d.s8_boolean, null);
        var0.o(i_StringArr[2], "dropNhb", _d.sn_boolean, null);
        var0.o(i_StringArr[3], "resetTimer", e7.W, null);
        var0.o(i_StringArr[4], "delKcx", e7.a_boolean, null);
        var0.o(i_StringArr[5], "delNhb", e7.G, null);
        var0.Y("Thời gian bán", "interval", e7.e_int, null);
        String var2 = "Đã lưu cài đặt";
        var0.c_String = var2;
        q7 var3 = new q7(var0);
        var0.l_hm = var3;
        var0.y();
    }
}
