package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Vector;

public final class wd {
    static String[] J;
    private static boolean t_boolean;

    private wd() {
    }

    static synchronized void z() {
        if (!t_boolean) {
            t_boolean = true;

            try {
                InputStream var1;
                if ((var1 = tn.J("/vietnamese.cm.dict")) != null) {
                    var1 = var1;
                    ByteArrayOutputStream var2 = new ByteArrayOutputStream();
                    byte[] var3 = new byte[1024];

                    int var4;
                    while ((var4 = var1.read(var3)) >= 0) {
                        var2.write(var3, 0, var4);
                    }

                    var1.close();
                    J = A(new String(var2.toByteArray(), "UTF-8"));
                    t_boolean = true;
                }
            } catch (Exception var5) {
            }
        }
    }

    private static String[] A(String var0) {
        Vector var2 = new Vector();
        int var3 = 0;
        boolean var1 = true;

        for (int var4 = 0; var4 < var0.length(); var4++) {
            if (var0.charAt(var4) == '\n') {
                O(var2, var0.substring(var3, var4));
                var3 = var4 + 1;
            }
        }

        if (var3 < var0.length()) {
            O(var2, var0.substring(var3));
        }

        String[] var5 = new String[var2.size()];
        var2.copyInto(var5);
        return var5;
    }

    private static void O(Vector var0, String var1) {
        if (var1.length() > 0 && var1.charAt(var1.length() - 1) == '\r') {
            var1 = var1.substring(0, var1.length() - 1);
        }

        if (var1.length() > 0) {
            var0.addElement(var1);
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
