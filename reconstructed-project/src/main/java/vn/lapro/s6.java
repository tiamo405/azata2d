package vn.lapro;

public final class s6 implements hm {
    public final void l() {
        long var1;
        t6 var3 = vu.Q(var1 = System.currentTimeMillis());

        try {
            vu.k("_getPeriodCaptcha", "getPeriodCaptcha", var3, new qo(this, var1));
        } catch (Exception var4) {
            vo.I("Có lỗi xảy ra!");
        }
    }
}
