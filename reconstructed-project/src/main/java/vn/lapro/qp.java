package vn.lapro;

public final class qp implements hm {
    private static String[] A = new String[]{"Auto chăm farm", "Auto thu tim", "Auto báo danh nông trại", "Auto ấp trứng", "Auto luyện rồng"};
    private static String[] p_StringArr = new String[]{"Tắt", "Auto KC", "Auto câu cá"};

    public final void l() {
        ed.U();
        _b var1;
        _b var10000 = var1 = _b.v("Cài đặt Auto");
        String var3 = "auto_config";
        var10000.W = var3;
        var1.A("Trạng thái: " + (!r.V ? "Đang dừng" : (ed.K ? "Đang chạy Auto KC" : (ed.C ? "Đang chạy Auto Fish" : "Đang chạy Auto Farm"))));
        var1.r("Mode", "mode", p_StringArr, ed.K ? 1 : (ed.C ? 2 : 0), new lj(this, var1));
        var1.A("Farm");
        var1.o(A[0], "farm", ed.y_boolean, null);
        var1.o(A[1], "love", ed.J, null);
        var1.o(A[2], "report", ed.n_boolean, null);
        var1.o(A[3], "egg", ed.P, null);
        var1.o(A[4], "dragon", ed.b_boolean, null);
        var1.o("Tối màn hình khi rảnh", "idleDim", ed.X, null);
        var1.Y("Tự về nông trại sau", "delay", r.j_short, null);
        var1.m("delay", "farm");
        var1.i("Cài đặt Auto farm", new kc(this));
        var1.i("Lưu ý", new te(this));
        qt var5 = new qt(this, var1);
        var1.l_hm = var5;
        var1.y();
    }

    static String g(int var0) {
        if (var0 == 1) {
            return "Cài đặt Auto kim cương";
        } else {
            return var0 == 2 ? "Cài đặt Auto câu cá" : "Cài đặt chi tiết";
        }
    }

    static void o(int var0) {
        if (var0 == 1) {
            vq.z();
        } else if (var0 == 2) {
            q_.l();
        } else {
            vo.I("Hãy chọn Auto kim cương hoặc Auto câu cá trước");
        }
    }
}
