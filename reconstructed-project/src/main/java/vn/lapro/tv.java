package vn.lapro;

import vn.lapro._1;
import vn.lapro.hm;
import vn.lapro.kd;
import vn.lapro.sp;
import vn.lapro.sz;
import vn.lapro.t6;
import vn.lapro.vo;

import java.util.Hashtable;

public class tv implements hm {
    private t6 K;

    tv(t6 t62) {
        this.K = t62;
    }

    public final void l() {
        try {
            _1.G = null;
            _1.Z().G(new Hashtable(), "LAPRO COMMUNITY", this.K.Q("about"), (byte)-1);
            vo.E = _1.Z();
        } catch (kd var2) {
            var2.printStackTrace();
        }
    }

    public tv() {
    }

    public static String j(String var0) {
        try {
            byte[] var6 = var0.getBytes("UTF-8");
            sp var2;
            (var2 = new sp()).f(var6, 0, var6.length);
            byte[] var7 = new byte[var2.e()];
            var2.r(var7, 0);
            byte[] var8 = var7;
            StringBuffer var9 = new StringBuffer();

            for (int var3 = 0; var3 < var8.length; var3++) {
                String var4;
                if ((var4 = Integer.toHexString(var8[var3] & 255)).length() == 1) {
                    var9.append("0");
                }

                var9.append(var4);
            }

            return var9.toString();
        } catch (Exception var5) {
            var5.printStackTrace();
            return null;
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
