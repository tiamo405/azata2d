package vn.lapro;

final class ct implements Runnable {
    private int I;

    public final void run() {
        switch (this.I) {
            case 1:
                label70:
                for (int var8 = 0; var8 < _6._h_Vector.size(); var8++) {
                    mu var10;
                    (var10 = (mu)_6._h_Vector.elementAt(var8)).O = false;
                    de.Y = true;
                    if (var10.j_byte == 2) {
                        var10.f_short = 123;
                    } else if (var10.j_byte == 3) {
                        var10.f_short = 129;
                    } else {
                        var10.f_short = 37;
                    }

                    var10.T = false;
                    m9.d_shortArr[var10.W * m9.h_short + var10.x_int] = var10.f_short;
                    ep.u().U(_6._v_int, var8, 100);
                    vo.a("Đang tưới nước...");
                    long var11 = System.currentTimeMillis();

                    while (de.Y) {
                        if (System.currentTimeMillis() - var11 > 20000L) {
                            de.Y = false;
                            _6.H(1000);
                            vo.I("Có lỗi xảy ra.");
                            break label70;
                        }

                        _6.H(50);
                    }

                    _6.H(550);
                }

                vo.I("Đã tưới nước xong!");
                return;
            case 2:
                label102:
                for (int var2 = 0; var2 < _6._h_Vector.size(); var2++) {
                    mu var3;
                    (var3 = (mu)_6._h_Vector.elementAt(var2)).O = false;
                    if (var3.V != -1 && var3.Z < 5) {
                        if (var3.A) {
                            de.Y = true;
                            _6.w().C(var2, 7);
                        }

                        if (var3.y_boolean) {
                            de.Y = true;
                            _6.w().C(var2, 3);
                        }

                        if (var3.C < 80) {
                            de.Y = true;
                            _6.w().C(var2, 2);
                        }

                        if (de.Y) {
                            long var4 = System.currentTimeMillis();

                            while (de.Y) {
                                if (System.currentTimeMillis() - var4 > 20000L) {
                                    de.Y = false;
                                    _6.H(1000);
                                    vo.I("Có lỗi xảy ra.");
                                    break label102;
                                }

                                _6.H(50);
                            }

                            _6.H(550);
                        }
                    }
                }

                for (int var7 = 0; var7 < _6._S.size(); var7++) {
                    mq var9;
                    if ((var9 = (mq)_6._S.elementAt(var7)).n_booleanArr[1]) {
                        _6.w().O(var9, 120);
                    }

                    if (var9.n_booleanArr[0]) {
                        _6.w().O(var9, 121);
                    }

                    if (var9.K <= 80) {
                        _6.w().O(var9, 122);
                        if (var9.K <= 80) {
                            var7--;
                        }
                    }
                }

                vo.I("Đã chăm sóc xong!");
        }
    }

    ct(_6 var1, int var2) {
        this.I = var2;
    }
}
