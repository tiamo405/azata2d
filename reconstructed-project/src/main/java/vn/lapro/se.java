package vn.lapro;

import java.util.Vector;

final class se implements hm {
    se(wp var1) {
    }

    public final void l() {
        Vector var1 = new Vector();
        if (d9.TM != null) {
            var1.addElement(new li("Khóa " + d9.TM.S, new vd(this)));
        }

        var1.addElement(new li("Nhập tên", new u2(this)));
        __.G().b(var1, 1);
    }
}
