package vn.lapro;

final class ql implements hm {
    private final mh G;

    ql(_k var1, mh var2) {
        this.G = var2;
    }

    public final void l() {
        try {
            d_ var2 = vo.J;
            if (!vo.J.v_q5.L().equals("")) {
                var2 = vo.J;
                int var9;
                if ((var9 = Math.abs(Integer.parseInt(vo.J.v_q5.L()))) > 100) {
                    vo.I("Số lượng bạn nhập quá nhiều! Hãy nhập ít hơn 100");
                    return;
                }

                for (int var3 = 0; var3 < var9; var3++) {
                    sa var4 = sa.r();
                    int var5 = this.G.T;
                    int var6;
                    if (d9.TM != null) {
                        var6 = d9.TM.Y;
                    } else {
                        var6 = -1;
                    }

                    var4.R(var5, var6);
                }
            }
        } catch (Exception var7) {
            vo.I("Giá trị không hợp lệ!");
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
