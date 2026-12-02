package vn.lapro;

import java.util.Random;

public final class hx extends Thread {
    private int S = 0;
    private qk x_qk;
    public static int[] d_intArr;
    private static Random N = new Random();
    public static int I;

    private int A() throws kd {
        qk var1 = this.x_qk;
        int var2 = N.nextInt(this.x_qk.Q.size());
        t6 var3;
        I = (var3 = this.x_qk.V(var2)).O("maxArea");
        return var3.O("map");
    }

    public final void run() {
        try {
            this.x_qk = to.i_t6.V("dataMap");
            int var2 = 0;
            int var3 = this.A();
            long var4 = 0L;

            while (wx.D) {
                Thread.sleep(100L);
                int var7 = 0;

                boolean var10000;
                while (true) {
                    if (var7 >= m9.K.size()) {
                        var10000 = false;
                        break;
                    }

                    mb var8;
                    if ((var8 = (mb)m9.K.elementAt(var7)).b_byte == 0 && ((m8)var8).Y > 2000000000 && wx.h_Vector.contains(((m8)var8).S.toLowerCase())) {
                        this.S = ((m8)var8).Y;
                        var10000 = true;
                        break;
                    }

                    var7++;
                }

                if (!var10000) {
                    if (var2 > I) {
                        var3 = this.A();
                        var2 = 0;
                    }

                    if (m9.r_int != -1) {
                        m9.T = 300;
                        m9.m_int = 100;
                        sr.S().B(var3, var2);
                    } else {
                        Thread.sleep(3000L);
                        sa.r().D(9);
                    }

                    long var6 = System.currentTimeMillis();
                    de.A = true;

                    while (de.A && wx.D) {
                        Thread.sleep(200L);
                        if (System.currentTimeMillis() - var6 > 7000L) {
                            de.A = false;
                            break;
                        }
                    }

                    Thread.sleep((long)wx.K);
                    var4 = 0L;
                    var2++;
                } else {
                    if (wx.X) {
                        sa.r().R(wx.d_int, -1);
                    }

                    if (wx.n_boolean) {
                        sa.r().C(this.S);
                    }

                    if (System.currentTimeMillis() - var4 > 30000L) {
                        var4 = System.currentTimeMillis();
                        d9.P_d9().y("NPC đang ở trong khu vực hiện tại");
                    }
                }
            }
        } catch (InterruptedException var9) {
            wx.D = false;
        } catch (kd var10) {
        }
    }

    private static InterruptedException a(InterruptedException var0) {
        return var0;
    }
}
