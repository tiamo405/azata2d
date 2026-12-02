package vn.lapro;

import java.util.Vector;

final class e8 implements hm {
    private final String Z;

    e8(d9 var1, String var2) {
        this.Z = var2;
    }

    public final void l() {
        Vector var1;
        (var1 = new Vector()).addElement(new li(!ss.W ? "Bật nhập số lượng" : "Tắt nhập số lượng", new qg(this)));
        if (this.Z.equals("Vé Số")) {
            var1.addElement(new li("Mua tất cả vé số", new tu(this)));
        }

        __.G().b(var1, 0);
    }
}
