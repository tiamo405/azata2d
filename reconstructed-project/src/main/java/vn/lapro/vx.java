package vn.lapro;

import java.util.Vector;

public final class vx implements hm {
    private static int[] B = new int[]{443, 447, 448};
    private int O;

    public vx(int var1) {
        this.O = var1;
    }

    public final void l() {
        switch (this.O) {
            case 0:
                this.j(2135);
                break;
            case 1:
                this.j(2136);
                break;
            case 2:
                int[] var2 = B;
                Vector var3 = GameMidlet.a_Vector;

                for (int var4 = 0; var4 < var3.size(); var4++) {
                    e var5 = (e)var3.elementAt(var4);

                    for (int var6 = 0; var6 < var2.length; var6++) {
                        if (var5.X == var2[var6]) {
                            sa.r().f(var2[var6], 1);
                        }
                    }
                }
                break;
            default:
                this.j(2396);
        }

        _k.D().j(6, -1);
    }

    private void j(int var1) {
        Vector var2 = GameMidlet.a_Vector;

        for (int var3 = 0; var3 < var2.size(); var3++) {
            if (((e)var2.elementAt(var3)).X == var1) {
                sa.r().f(var1, 1);
                if (var1 == 2135) {
                    if (_d.sE > 0) {
                        _d.sE--;
                    } else if (_p.q_int > 0) {
                        _p.q_int--;
                    }
                } else if (var1 == 2136 && _d.s4_int > 0) {
                    _d.s4_int--;
                }
            }
        }
    }
}
