package vn.lapro;

import java.util.Vector;

final class h9 implements hm {
    private l8 B;
    private wn F;
    private int E;
    private Vector M;
    private Vector y_Vector;
    private e i_e;
    private int J;

    h9(l8 var1, wn var2, int var3, Vector var4, Vector var5, e var6, int var7) {
        this.B = var1;
        this.F = var2;
        this.E = var3;
        this.M = var4;
        this.y_Vector = var5;
        this.i_e = var6;
        this.J = var7;
    }

    public final void l() {
        sa.r().f(this.F.n_short, this.E);
        this.M.removeElementAt(_z.x_int);
        boolean var1 = false;
        this.y_Vector.removeElement(this.i_e);
        if (this.J == 0) {
            int var2 = _z.aw;
            int var3 = _z.x_int;
            if (!_k.D().Q) {
                this.B.V.O();
                _z.aw = var2;
                _z.C().a();
                if (var3 >= _z.C().l_VectorArr[var2].size()) {
                    var3 = 0;
                }

                _z.x_int = var3;
                _z.C().R_void();
                vo.G0.G(_z.x_int);
                return;
            }

            _k.D();
            _k.b();
        } else {
            _o.d().b();
        }
    }
}
