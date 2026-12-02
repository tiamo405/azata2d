package vn.lapro;

final class qt implements hm {
    private final _b G;

    qt(qp var1, _b var2) {
        this.G = var2;
    }

    public final void l() {
        ed.y_boolean = this.G.c("farm", true);
        ed.J = this.G.c("love", true);
        ed.n_boolean = this.G.c("report", true);
        ed.P = this.G.c("egg", true);
        ed.b_boolean = this.G.c("dragon", true);
        ed.X = this.G.c("idleDim", true);
        int var1;
        ed.K = (var1 = this.G.p("mode", 0)) == 1;
        ed.C = var1 == 2;
        r.j_short = (short)this.G.p("delay", r.j_short);
        e_.w_boolean = var1 == 1;
        ed.D();
        String var3 = ed.y_boolean ? "Đã lưu cài đặt" : "Bạn nên bật auto farm để đảm bảo có thể sử dụng được các chức năng khác!";
        _b var2 = this.G;
        this.G.c_String = var3;
        if (var1 == 1 || var1 == 2) {
            _b var10000 = this.G;
            cy var5 = new cy(this, var1);
            var10000.u_hm = var5;
        }
    }
}
