package vn.lapro;

final class ca implements hm {
    private int i_int;
    private byte g_byte;

    ca(int var1, byte var2) {
        this.i_int = var1;
        this.g_byte = var2;
    }

    public final void l() {
        StringBuffer var10000 = new StringBuffer().append(this.i_int).append("-").append(this.g_byte).append("-");
        d_ var1 = vo.J;
        var10000.append(vo.J.v_q5.L()).toString();
        sa var3 = sa.r();
        var1 = vo.J;
        var3.U(this.i_int, this.g_byte, vo.J.v_q5.L());
        vo.p();
    }
}
