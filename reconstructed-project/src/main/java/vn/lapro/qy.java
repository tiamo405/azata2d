package vn.lapro;

import java.util.Hashtable;
import java.util.Vector;

final class qy implements hm {
    private int w_int;
    private final qb W;

    qy(qb var1, int var2) {
        this.W = var1;
        this.w_int = var2;
    }

    private static void G(int var0) {
        __.G().E = var0;
        __.G().B = false;
        __.G().g();
    }

    public final void l() {
        switch (this.w_int) {
            case 1:
                Vector var1;
                // bytecode null-checks this.W (getClass) right before "new qy": an outer-instance check of javac
                (var1 = new Vector()).addElement(new li(qu.L[0], new qy(this.W.getClass() != null ? this.W : null, 4)));
                __.G().b(var1, 2);
                return;
            case 2:
                GameMidlet.a_m6.C = !GameMidlet.a_m6.C;
                this.w_int = 1;
                this.l();
                G(0);
                return;
            case 3:
            default:
                return;
            case 4:
                _1.G = null;
                _1.Z().G(new Hashtable(), qu.L[0], qu.L[1], (byte)-1);
                vo.E = _1.Z();
                return;
            case 5:
                _j.T = !_j.T;
                this.w_int = 1;
                this.l();
                G(1);
                return;
            case 6:
                return;
            case 7:
                _h.mh_boolean = !_h.mh_boolean;
        }
    }
}
