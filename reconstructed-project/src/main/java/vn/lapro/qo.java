package vn.lapro;

final class qo implements q4 {
    private final long X;

    qo(s6 var1, long var2) {
        this.X = var2;
    }

    public final void T(String var1) {
        try {
            t6 var3;
            (var3 = vu.d("_getPeriodCaptcha", var1)).toString();
            if (!vu.b(var3, this.X)) {
                vo.I("Có lỗi xảy ra!");
            } else {
                vo.I(var3.Q("message"));
            }
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void J() {
        vo.I("Kết nối thất bại hãy kiểm tra lại internet");
    }
}
