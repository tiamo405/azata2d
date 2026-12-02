package vn.lapro;

final class kw implements hm {
    private int t_int;
    private byte s_byte;
    private int p_int;

    public kw(int var1, int var2, byte var3) {
        this.p_int = var1;
        this.t_int = var2;
        this.s_byte = var3;
    }

    public final void l() {
        if (!_c.R__c().Z(this.t_int + "-" + this.s_byte + "-" + this.p_int)) {
            sa.r().F(this.t_int, this.s_byte, this.p_int);
            new StringBuffer().append(this.t_int).append("-").append(this.s_byte).append("-").append(this.p_int).toString();
        }
    }
}
