package vn.lapro;

import java.util.Vector;

final class wp implements hm {
    wp(d9 var1) {
    }

    public final void l() {
        Vector var1;
        (var1 = new Vector()).addElement(new li("Khóa 30p", new vt(this)));
        var1.addElement(new li("Khóa 120p", new wf(this)));
        var1.addElement(new li("Khóa 5p", new dz(this)));
        var1.addElement(new li("Khóa 600p", new se(this)));
        var1.addElement(new li("Khóa 60p", new ce(this)));
        var1.addElement(new li("Chơi đồ", new dd(this)));
        var1.addElement(new li("Point full map", new c8(this)));
        __.G().b(var1, 0);
    }
}
