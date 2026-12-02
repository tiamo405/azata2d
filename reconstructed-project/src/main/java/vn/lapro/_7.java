package vn.lapro;

import javax.microedition.lcdui.Graphics;

public final class _7 extends _4 {
    public String R;
    public byte e_byte;
    private int E = _9.U * 11;
    public int v_int;
    public int h_int;
    public int y_int;
    public int L;

    public _7() {
        super.X = _q.x().Q;
    }

    public final void y(Graphics var1) {
        vo.GU.M(var1, (vo.N - 200) / 2, (vo.m_int - this.E) / 2, 200, this.E, w1.H[2], w1.H[3], 1);
        var1.translate((vo.N - 200) / 2, (vo.m_int - this.E) / 2);
        boolean var2 = false;
        int var3;
        vo.S.R(var1, String.valueOf(_q.x().Iq), 100, (var3 = 0 + _9.U) - _9.U / 2 - 2 * _9.j_int, 2);
        int var8;
        vo.S.R(var1, "Thú đua chiến thắng", 100, var8 = var3 + _9.U / 2 + 2 * _9.j_int, 2);
        vo.GA.R(var1, this.R, 100, var3 = var8 + _9.U + 6 * _9.j_int, 2);
        var3 += _9.U << 1;

        for (int var4 = 0; var4 < 6; var4++) {
            qs var5;
            if (this.e_byte == _q.x().P[var4].Y && (var5 = k9.I(_q.x().P[var4].j_short)).T != -1) {
                int var6 = var5.s_short / 5;
                var1.drawRegion(var5.g_Image, 0, _q.r_byteArr2[0][0] * var6, var5.p_short, var6, 0, 100, var3 + _9.U / 2, 3);
            }
        }

        var3 += _9.U / 2;
        int var12;
        vo.S.R(var1, "Tiền cược: ", 10, var12 = var3 + _9.U, 0);
        vo.p_mr.R(var1, "" + this.v_int, 180, var12 + _9.U / 2 - _9.N / 2, 1);
        vo.S.R(var1, "Tiền ăn: ", 10, var3 = var12 + _9.U, 0);
        vo.p_mr.R(var1, "" + this.h_int, 180, var3 + _9.U / 2 - _9.N / 2, 1);
        int var14;
        vo.S.R(var1, "Tiền thuế: ", 10, var14 = var3 + _9.U, 0);
        vo.p_mr.R(var1, "" + this.y_int, 180, var14 + _9.U / 2 - _9.N / 2, 1);
        vo.S.R(var1, "Tiền nhận được: ", 10, var3 = var14 + _9.U, 0);
        vo.p_mr.R(var1, "" + this.L, 180, var3 + _9.U / 2 - _9.N / 2, 1);
        super.y(var1);
    }
}
