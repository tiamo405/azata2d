package vn.lapro;

import java.io.InputStream;

public final class f {
    private static String[] c_StringArr;
    private static String[] V;
    public static boolean b_boolean;
    public static int O;

    public static void E(String var0) {
        if (var0.indexOf(mp.N[1]) != -1 && b_boolean) {
            for (short var2 = 4; var2 < 10; var2++) {
                sa.r().G(var2);
            }
        }
    }

    public static boolean r(String var0) {
        if (m9.r_int == 58 && b_boolean) {
            for (int var2 = 0; var2 < V.length; var2++) {
                if (var0.indexOf(V[var2]) != -1) {
                    new StringBuffer().append("Witch question: ").append(var0).toString();
                    new StringBuffer().append("Witch answer: ").append(c_StringArr[var2]).toString();
                    sa.r().U(6, (byte)0, c_StringArr[var2]);
                    return true;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    static {
        clinit_();
    }

    private static void clinit_() {
        b_boolean = true;

        try {
            InputStream var7;
            byte[] var8 = new byte[(var7 = "".getClass().getResourceAsStream(mp.N[2])).available()];
            var7.read(var8);
            var7.close();
            String[] var11;
            c_StringArr = new String[(var11 = qu.E(new String(var8, "UTF-8"), mp.t_StringArr[0])).length];
            V = new String[var11.length];

            for (int var12 = 0; var12 < var11.length; var12++) {
                String[] var9 = qu.E(var11[var12], mp.t_StringArr[1]);
                V[var12] = var9[0];
                c_StringArr[var12] = var9[1];
            }
        } catch (Exception var10) {
            var10.printStackTrace();
        }
    }
}
