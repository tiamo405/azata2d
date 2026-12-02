package vn.lapro;

public final class h4 {
    public int g_int;
    public int p_int;
    public int j_int;
    public int W;
    public int D;
    public int G;
    public int B;
    public int X;
    public int C;
    public int m_int;
    public int L;
    public int M;
    public int Z;
    public int N;
    public String[] K;
    private String[] J;
    public String[] T;
    private String[] U;
    public String[] d_StringArr;
    public byte[] Q;
    public int H = -1;
    public boolean o_boolean;
    public boolean w_boolean;
    public long V;
    public String[] q_StringArr;
    public byte[] R;
    private static long c_long;

    public h4() {
        boolean var1 = false;
        this.o_boolean = false;
        this.w_boolean = false;
        this.q_StringArr = new String[]{"Top", "Down", "Left", "Right"};
        this.R = new byte[]{4, 7, 0, 2};
        if (vo.m_int >= vo.N) {
            vo.U = false;
            this.W = vo.m_int / 6 << 1;
            vo.m_int = vo.m_int - this.W;
            this.g_int = 0;
            this.p_int = vo.m_int + 4;
            this.W -= 4;
            this.j_int = vo.N;
            this.D = this.j_int / 4;
            this.G = this.W / 2;
            this.B = this.g_int;
            this.X = this.p_int;
            this.C = this.W / 3;
            this.m_int = this.j_int / 4;
            this.L = 4;
            this.M = 2;
            this.Z = 4;
            this.N = 3;
            this.K = new String[]{"-", "Top", "ABC", "-", "Left", "Down", "Right", "OK"};
            this.J = new String[]{".,?!1", "abc2", "def3", cx.Ju, "ghi4", "jkl5", "mno6", cx.J8, "pqrs7", "tuv8", "wxyz9", "0"};
            this.T = new String[12];

            for (int var2 = 0; var2 < 12; var2++) {
                this.T[var2] = this.J[var2].toUpperCase();
            }

            this.T[3] = this.J[3];
            this.U = new String[]{"1", "2", "3", cx.Ju, "4", "5", "6", cx.J8, "7", "8", "9", "0"};
            this.Q = new byte[]{-6, -1, 0, -7, -3, -2, -4, -5};
        } else {
            vo.U = true;
            this.j_int = vo.N / 6 << 1;
            vo.N = vo.N - (this.j_int + 1);
            this.p_int = 1;
            this.W = vo.n_vo.getHeight();
            this.g_int = vo.N + 4;
            this.j_int -= 4;
            this.D = this.j_int / 2;
            this.G = this.W / 4;
            this.B = this.g_int;
            this.X = this.p_int;
            this.C = this.W / 4;
            this.m_int = this.j_int / 3;
            this.L = 2;
            this.M = 4;
            this.Z = 3;
            this.N = 4;
            this.K = new String[]{"-", "OK", "ABC", "Top", "Left", "Right", "-", "Down"};
            this.J = new String[]{".,?!1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", cx.J8, "0", cx.Ju};
            this.T = new String[12];

            for (int var4 = 0; var4 < 11; var4++) {
                this.T[var4] = this.J[var4].toUpperCase();
            }

            this.T[11] = this.J[11];
            this.U = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", cx.J8, "0", cx.Ju};
            this.Q = new byte[]{-7, -5, 0, -1, -3, -4, -6, -2};
        }

        this.V = c_long;
        this.X();
    }

    public static void N() {
        if (vo.O > 0) {
            q5.y_hm.l();
        } else if (dj.k_boolean) {
            dj.n().J.r();
        } else {
            if (vo.GB.J != null && vo.GB.J.R.equals(cx.Ju)) {
                vo.GB.J.s_hm.l();
            }
        }
    }

    public void X() {
        switch (q5.i_int) {
            case 0:
            case 1:
                this.d_StringArr = this.J;
                return;
            case 2:
                this.d_StringArr = this.T;
                return;
            case 3:
                this.d_StringArr = this.U;
        }
    }

    static {
        long var0 = 4834971246629250043L;
        long var10002 = -4834971246629250044L ^ var0;
        byte var10001 = -1;
        c_long = var10002;
    }
}
