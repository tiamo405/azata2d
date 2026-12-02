package vn.lapro;

public final class uc {
    public int B;
    public int g_int;
    public int E;
    private int n_int;
    private int L;
    public int K;
    private int M;
    private int y_int;
    private int C;
    private int j_int;
    private int W;
    public int v_int;
    private int T;
    public int w_int;
    public int Z;
    public int u_int;
    public static int I;
    public static int G;
    public static int l_int;
    public static int q_int;
    private int X;
    public boolean k_boolean = false;
    private long r_long;
    private long h_long = 0L;
    private boolean e_boolean;
    private int F = 0;
    private int R = 0;
    public int p_int;
    public int H;
    private int m_int;
    private int t_int;
    private int i_int;
    public boolean x_boolean = false;
    private long f_long = 0L;
    private long A = 0L;
    private int J;
    private int Q;
    private static long o_long;

    public final void C(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        this.W = var1;
        this.v_int = var2;
        this.y_int = var6 / var4;
        this.M = var5 / var3;
        this.T = var9;
        this.C = var3;
        this.j_int = var4;
        this.n_int = var5;
        this.L = var8;
        this.K = var7;
        this.X = 0;
        G = 0;
        I = 0;
        this.E = var6 - this.L;
        if (this.E < 0) {
            this.E = 0;
        }

        q_int = 0;
        l_int = 0;
        this.u_int = var5 - this.K;
        if (this.u_int < 0) {
            this.u_int = 0;
        }

        this.k_boolean = true;
        this.h_long = 0L;
    }

    public final void G(int var1) {
        this.X = var1;
        this.V();
    }

    public final void r() {
        this.h_long++;
        this.e_boolean = false;
        boolean var1 = true;
        if (vo.Gw[8]) {
            this.X = this.X + this.M;
            if (this.X >= this.T) {
                this.X = 0;
            }
        } else if (vo.Gw[2]) {
            this.X = this.X - this.M;
            if (this.X < 0) {
                this.X = this.T - 1;
            }
        } else if (vo.Gw[6]) {
            this.X++;
            if (this.X >= this.T) {
                this.X = 0;
            }
        } else if (vo.Gw[4]) {
            this.X--;
            if (this.X < 0) {
                this.X = this.T - 1;
            }
        }

        if (vo.Gw[4] || vo.Gw[6] || vo.Gw[8] || vo.Gw[2]) {
            this.e_boolean = true;
            vo.GB.Z(this.X, false);
            vo.Gw[4] = false;
            vo.Gw[6] = false;
            vo.Gw[8] = false;
            vo.Gw[2] = false;
        }

        if (this.e_boolean) {
            this.V();
        }

        if (vo.j__m == null && vo.Gs == null) {
            if (this.i_int > 0) {
                this.i_int--;
                if (this.i_int == 0 && vo.GB != _z.ah) {
                    vo.GB.Z(this.X, true);
                    return;
                }
            } else {
                if (vo.r_boolean && vo.S(this.W, this.v_int, this.n_int, this.L)) {
                    this.Q = vo.GR;
                    this.J = vo.Gj;
                    vo.r_boolean = false;
                    this.r_long = this.h_long;
                    this.F = I;
                    this.R = l_int;
                    this.x_boolean = true;
                    this.p_int = 0;
                    this.H = 0;
                }

                if (this.x_boolean) {
                    long var2 = this.h_long - this.r_long;
                    int var4 = this.Q - vo.D;
                    this.Q = vo.D;
                    int var5 = this.J - vo.u_int;
                    this.J = vo.u_int;
                    if (vo.W) {
                        if (this.h_long % 2L == 0L) {
                            this.m_int = vo.D;
                            this.t_int = vo.u_int;
                            this.f_long = this.h_long;
                            this.A = this.h_long;
                        }

                        this.p_int = 0;
                        this.H = 0;
                        if (G > 0 && G < this.E) {
                            G = this.F + var4;
                            this.F = G;
                        } else {
                            G = this.F + vo.Z() / 2;
                        }

                        if (q_int > 0 && q_int < this.u_int) {
                            q_int = this.R + var5;
                            this.R = q_int;
                        } else {
                            q_int = this.R + vo.u() / 2;
                        }

                        I = G;
                        l_int = q_int;
                        if (var2 < 20L) {
                            var4 = (G + vo.D - this.v_int) / this.j_int;
                            var5 = (q_int + vo.u_int - this.W) / this.C;
                            this.X = var4 * this.M + var5;
                            if (this.X < 0) {
                                this.X = 0;
                            }

                            if (this.X >= this.y_int * this.M) {
                                this.X = this.y_int * this.M - 1;
                            }

                            vo.GB.Z(this.X, false);
                        }

                        if (tn.h(vo.Z()) >= 10 * _9.j_int || tn.h(vo.u()) >= 10 * _9.j_int) {
                            vo.GB.o(true);
                        } else if (var2 > 3L && var2 < 8L) {
                            vo.GB.o(false);
                        }
                    }

                    if (vo.G8) {
                        this.x_boolean = false;
                        var4 = (int)(this.h_long - this.f_long);
                        var5 = this.m_int - vo.D;
                        int var6 = this.t_int - vo.u_int;
                        if (tn.h(var5) > 40 && var4 < 20 && G > 0 && G < this.E) {
                            this.p_int = var5 / var4 * 10;
                        }

                        var4 = (int)(this.h_long - this.A);
                        if (tn.h(var6) > 40 && var4 < 20 && q_int > 0 && q_int < this.u_int) {
                            this.H = var6 / var4 * 10;
                        }

                        this.f_long = -1L;
                        this.A = -1L;
                        if (tn.h(vo.Z()) < 10 * _9.j_int && tn.h(vo.u()) < 10 * _9.j_int) {
                            if (var2 <= 4L) {
                                this.i_int = (int)o_long;
                                vo.GB.o(false);
                            } else {
                                vo.GB.Z(this.X, true);
                                if (vo.GB != _z.ah) {
                                    vo.GB.o(true);
                                }
                            }
                        }

                        vo.G8 = false;
                    }
                }
            }
        }
    }

    private void V() {
        if (!vo.W) {
            if ((G = this.X / this.M * this.j_int - this.L / 2 + this.j_int / 2) < 0) {
                G = 0;
            }

            if (G > this.E) {
                G = this.E;
            }

            if (this.X / this.M > this.y_int - 1 || this.X / this.M == 0) {
                I = G;
            }

            if ((q_int = this.X % this.M * this.C - this.K / 2 + this.C / 2) < 0) {
                q_int = 0;
            }

            if (q_int > this.u_int) {
                q_int = this.u_int;
            }

            if (this.X % this.M > this.M - 1 || this.X % this.M == 0) {
                l_int = q_int;
            }
        }
    }

    static {
        long var8 = 4087631151850156913L;
        long var10002 = 255323449576747892L ^ var8;
        byte var10001 = -1;
        o_long = var10002;
    }
}
