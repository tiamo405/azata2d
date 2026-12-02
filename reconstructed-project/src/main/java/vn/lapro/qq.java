package vn.lapro;

public final class qq {
    private static qq X;
    public int u_int;
    public int g_int;
    public int j_int;
    public int c_int;
    private int r_int;
    private int K;
    public long A;
    private int p_int;
    private int C;
    private int Z;
    private int Q;
    private static int R;
    private static int d_int;
    public static boolean n_boolean = false;
    public static boolean T;
    public m8 l_m8;

    public static qq W() {
        if (X == null) {
            X = new qq();
        }

        return X;
    }

    public static void G(int var0) {
        R = var0;
    }

    public final void v(int var1) {
        if (this.l_m8 != null) {
            label53: {
                T = false;
                d_int = m9.z_int * _9.j_int;
                R = vo.N / 10;
                if (this.l_m8.H * _9.j_int > vo.f_int) {
                    if (this.l_m8.H * _9.j_int < m9.h_short * d_int - vo.f_int - d_int) {
                        this.j_int = this.l_m8.H * _9.j_int - vo.f_int;
                        break label53;
                    }

                    this.j_int = m9.h_short * d_int - vo.N;
                    if (this.j_int >= 0) {
                        break label53;
                    }
                }

                this.j_int = 0;
            }

            if (vo.N > m9.h_short * d_int) {
                this.j_int = -(vo.N - m9.h_short * d_int) / 2;
            }

            if (vo.m_int > m9.Q * d_int && (var1 - 1 == 57 || var1 - 1 == 58 || var1 - 1 == 59 || var1 - 1 == 108)) {
                this.c_int = -(vo.m_int - m9.Q * d_int) / 2;
            } else {
                this.c_int = m9.Q * d_int - vo.m_int;
            }

            this.r_int = m9.h_short * d_int - vo.N;
            this.K = m9.Q * d_int - vo.m_int;
            this.u_int = this.j_int;
            if (this.u_int < 0) {
                this.u_int = 0;
            }

            if (this.u_int > this.r_int) {
                this.u_int = this.r_int;
            }

            if (this.g_int > this.K) {
                this.g_int = this.K;
            }

            if (this.c_int > this.K) {
                this.c_int = this.K;
            }
        }
    }

    public final void b() {
        this.u_int = this.j_int;
        this.g_int = this.c_int;
    }

    public final void H() {
        if (!n_boolean) {
            if (this.u_int != this.j_int) {
                this.p_int = this.j_int - this.u_int << 1;
                this.C = this.C + this.p_int;
                this.u_int = this.u_int + (this.C >> 4);
                this.C &= 15;
                if (this.u_int < 0) {
                    this.u_int = 0;
                }

                if (this.u_int > this.r_int) {
                    this.u_int = this.r_int;
                }
            }
        } else {
            if (this.u_int < 0) {
                this.u_int = 0;
            }

            if (this.u_int > m9.h_short * m9.z_int * _9.j_int - vo.N) {
                this.u_int = m9.h_short * m9.z_int * _9.j_int - vo.N;
            }
        }

        if (this.g_int != this.c_int) {
            this.Z = this.c_int - this.g_int << 1;
            this.Q = this.Q + this.Z;
            this.g_int = this.g_int + (this.Q >> 4);
            this.Q &= 15;
            if (this.g_int > this.K) {
                this.g_int = this.K;
            }
        }
    }

    public final void X(int var1, int var2) {
        this.A = 0L;
        this.j_int = var1 - vo.f_int;
        this.c_int = var2 - vo.V;
        if (this.j_int < 0) {
            this.j_int = 0;
        }

        if (this.j_int > m9.h_short * d_int - vo.N) {
            this.j_int = m9.h_short * d_int - vo.N;
        }

        if (this.c_int > m9.Q * d_int - vo.m_int) {
            this.c_int = m9.Q * d_int - vo.m_int;
        }

        this.F();
    }

    public final void f() {
        this.u_int = this.j_int = 0;
        this.g_int = this.c_int = 0;
    }

    public final void D() {
        this.H();
        if (System.currentTimeMillis() / 100L - this.A >= 20L && !T) {
            int var1;
            if (this.l_m8.r_byte == 0) {
                var1 = this.l_m8.H * _9.j_int + R;
            } else {
                var1 = this.l_m8.H * _9.j_int - R;
            }

            this.j_int = var1 - vo.f_int;
            this.c_int = (this.l_m8.G + this.l_m8.t_short) * _9.j_int - (vo.m_int - (vo.V - d_int));
            if (this.l_m8.r_byte == 2) {
                if (this.l_m8.H * _9.j_int < vo.f_int) {
                    this.j_int = 0;
                }
            } else if (this.l_m8.H * _9.j_int > m9.h_short * d_int - vo.f_int) {
                this.j_int = m9.h_short * d_int - vo.N;
            }

            this.F();
        }
    }

    private void F() {
        if (m9.r_int >= 0 && m9.r_int < m9.G.length && m9.G[m9.r_int] == -1 && m9.U == null && vo.m_int > m9.Q * d_int) {
            this.g_int = this.c_int = -(vo.m_int - m9.Q * d_int) / 2;
        }

        if (vo.N > m9.h_short * d_int) {
            this.u_int = this.j_int = -(vo.N - m9.h_short * d_int) / 2;
        }
    }
}
