package vn.lapro;

import java.util.Vector;

public final class kb {
    public void d(int var1, int var2) throws InterruptedException {
        while (m9.r_int != 23) {
            vo.p();
            Thread.sleep(1000L);
            e7.R = null;
            e7.m_boolean = true;
            sr.S().S((byte)23);
            Thread.sleep(2500L);
            e7.m_boolean = false;
            sr var10000 = sr.S();
            byte var4 = 89;
            int[] var5;
            var10000.B(23, (var5 = h_.v(e7.R, var1)).length > 0 ? var5[c2.X().e(0, var5.length - 1)] : c2.X().e(var1, var4));
            Thread.sleep(3000L);
        }
    }

    public void P() throws InterruptedException {
        Thread.sleep(2400L);
        GameMidlet.a_m6.H = 685;
        GameMidlet.a_m6.G = 56;
        d9.P_d9();
        d9.s();
        Thread.sleep(2400L);
        String var2 = "tho.kim.hoan";
        Vector var3 = m9.K;
        boolean var1 = true;
        int var4 = 0;

        m6 var10000;
        while (true) {
            if (var4 >= var3.size()) {
                var10000 = null;
                break;
            }

            mb var5;
            if ((var5 = (mb)var3.elementAt(var4)).b_byte == 0 && ((m8)var5).S.equals(var2)) {
                var10000 = (m6)var5;
                break;
            }

            var4++;
        }

        m6 var7 = var10000;
        if (var10000 == null) {
            qz.N();
        }

        int var8 = var7.Y;
        vo.U("Đang auto bán kim cương xanh. Có muốn dừng bán luôn không?", new eo());
        this.p(var8, 7, 2135, e7.a_boolean);
        if (!X()) {
            vo.U("Đang auto bán ngọc huyền bí. Có muốn dừng bán luôn không?", new eo());
            this.p(var8, 8, 2136, e7.G);
        }

        Thread.sleep(3000L);
    }

    private void p(int var1, int var2, int var3, boolean var4) throws InterruptedException {
        t4.l_boolean = true;
        e7.m();

        while (t4.l_boolean) {
            if (X()) {
                vo.I("Đã hết thời gian bán đá");
                t4.l_boolean = false;
                break;
            }

            sr.S().n(var1, 0, var2);
            Thread.sleep(50L);
        }

        if (var4) {
            var1 = var3;

            for (int var7 = 0; var7 < 50; var7++) {
                sa.r().f(var1, 1);
                Thread.sleep(50L);
            }
        }
    }

    private static boolean X() {
        return System.currentTimeMillis() - e7.t_long > (long)(e7.e_int * 60 * 1000);
    }
}
