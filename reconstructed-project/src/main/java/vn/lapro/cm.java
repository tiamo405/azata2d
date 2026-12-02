package vn.lapro;

final class cm implements hm {
    final int X;

    cm(_6 var1, int var2) {
        this.X = var2;
    }

    public final void l() {
        try {
            d_ var2 = vo.J;
            int var4;
            if ((var4 = Integer.parseInt(vo.J.v_q5.L())) > 0) {
                vo.J.c("Đến ô:", new j(this, var4), 1);
                vo.J.v_q5.F(true);
                vo.J.v_q5.M(String.valueOf(_6._h_Vector.size()));
                return;
            }

            vo.I("Bạn phải nhập 1 số lớn hơn 0");
        } catch (Exception var3) {
            vo.I("Bạn phải nhập vào một số");
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
