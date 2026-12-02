package vn.lapro;

final class cg implements Runnable {
    private final int S;

    cg(_6 var1, int var2) {
        this.S = var2;
    }

    public final void run() {
        boolean var2 = false;
        int var3 = 0;

        for (boolean var1 = true; var3 < _6._h_Vector.size(); var3++) {
            mu var4;
            if ((var4 = (mu)_6._h_Vector.elementAt(var3)).V != -1 && var4.Z < 5) {
                de.Y = true;
                vo.a("Đang bón phân cây trồng...");
                ep.u().U(_6._v_int, var3, this.S);
                var2 = true;
                _6.H(600);
            }
        }

        if (var2) {
            vo.I("Đã bón cây trồng xong!");
        }
    }
}
