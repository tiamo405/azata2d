package vn.lapro;

final class cl implements hm {
    public final void l() {
        q5[] var2 = new q5[4];
        int var3 = 0;

        for (boolean var1 = false; var3 < 4; var3++) {
            var2[var3] = new q5();
        }

        var2[0].c(0);
        var2[1].c(2);
        var2[2].c(2);
        var2[3].c(0);
        String[][] var4 = new String[][]{{"Tên:", ""}, {"Mật khẩu:", ""}, {"Nhập lại", "mật khẩu:"}, {"Số di động", "hoặc email:"}};
        _a.S().t(var2, "Đăng Ký", var4, new li(cx.J8, new p(var2)));
        vo.E = _a.S();
    }
}
