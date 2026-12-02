package vn.lapro;

final class qn implements Runnable {
    private final cr w_cr;

    qn(cr var1) {
        this.w_cr = var1;
    }

    public final void run() {
        try {
            cr var1 = this.w_cr;
            switch (this.w_cr.j_int) {
                case 1:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    this.w_cr.E();
                    sa.r().m((short)18);
                    qz.J(56, 5000L);
                    m9.T = 343;
                    m9.m_int = 180;
                    sr.S().B(56, 10);
                    return;
                case 2:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    this.w_cr.E();
                    m9.T = 194;
                    m9.m_int = 213;
                    sa.r().m((short)19);
                    qz.J(57, 5000L);
                    return;
                case 3:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    this.w_cr.E();
                    m9.T = 240;
                    m9.m_int = 215;
                    sa.r().m((short)18);
                    qz.J(56, 5000L);
                    return;
                case 4:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    cr.Z();
                    sa.r().F(5, (byte)0, 0);
                    qz.J(27, 10000L);
                    Thread.sleep(1000L);
                    m9.T = 166;
                    m9.m_int = 90;
                    sa.r().m((short)20);
                    return;
                case 5:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    m9.T = 76;
                    m9.m_int = 89;
                    cr.A(2, -1);
                    return;
                case 6:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    m9.T = 48;
                    m9.m_int = 94;
                    cr.A(3, 10);
                    return;
                case 7:
                    var1 = this.w_cr;
                    var1 = this.w_cr;
                    cr.Z();
                    sa.r().F(5, (byte)0, 0);
                    qz.J(27, 10000L);
                    Thread.sleep(1000L);
                    m9.T = 116;
                    m9.m_int = 173;
                    sa.r().m((short)19);
                    return;
            }
        } catch (InterruptedException var2) {
        }
    }
}
