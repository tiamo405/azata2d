/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro.kd;
import vn.lapro.qk;
import vn.lapro.tn;

public final class ku {
    private static qk F = ku.Z();

    private ku() {
    }

    public static boolean c(String string) {
        if (string == null || string.length() == 0) {
            return false;
        }
        try {
            int n2 = 0;
            while (true) {
                qk qk2 = F;
                if (n2 < qk2.Q.size()) {
                    if (F.P(n2).equalsIgnoreCase(string)) {
                        return true;
                    }
                    ++n2;
                    continue;
                }
                break;
            }
        }
        catch (kd kd2) {
            kd kd3 = kd2;
            kd2.printStackTrace();
        }
        return false;
    }

    public static void R(String string) {
        if (string == null || string.length() == 0 || ku.c(string)) {
            return;
        }
        F.c(string);
        ku.k();
    }

    public static void b() {
        F = new qk();
        ku.k();
    }

    private static qk Z() {
        Object object = tn.R("listBlock");
        if (object != null) {
            try {
                return new qk((String)object);
            }
            catch (kd kd2) {
                object = kd2;
                kd2.printStackTrace();
            }
        }
        return new qk();
    }

    private static void k() {
        tn.b("listBlock", F.toString());
    }

    private static kd a(kd kd2) {
        return kd2;
    }
}

