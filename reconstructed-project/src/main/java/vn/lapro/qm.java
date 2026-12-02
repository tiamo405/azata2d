package vn.lapro;

import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public class qm implements hm {
    private _6 V;
    private e6 P;
    private int u_int;

    qm(_6 var1, e6 var2, int var3) {
        this.V = var1;
        this.P = var2;
        this.u_int = var3;
    }

    public final void l() {
        _6.f(this.V, (byte)3, this.P.J);
        ep.u().U(_6._v_int, this.u_int, this.P.J);
    }

    public qm() {
    }

    public static void p(byte[] var0) {
        for (int var1 = 0; var1 < var0.length; var1++) {
            var0[var1] = (byte)(var0[var1] ^ "TranDucHuy1997".hashCode());
        }
    }

    public static byte[] m(String var0) {
        byte[] var3;
        try {
            RecordStore var1;
            var3 = (var1 = RecordStore.openRecordStore(var0, false)).getRecord(1);
            var1.closeRecordStore();
        } catch (Exception var2) {
            return null;
        }

        p(var3);
        return var3;
    }

    public static String P(String var0) {
        byte[] var2;
        if ((var2 = m(var0)) == null) {
            return null;
        } else {
            try {
                return new String(var2, "UTF-8");
            } catch (Exception var1) {
                return new String(var2);
            }
        }
    }

    public static void N(String var0, String var1) {
        try {
            byte[] var6 = var1.getBytes("UTF-8");
            var0 = var0;

            try {
                p(var6);
                RecordStore var5;
                if ((var5 = RecordStore.openRecordStore(var0, true)).getNumRecords() > 0) {
                    var5.setRecord(1, var6, 0, var6.length);
                } else {
                    var5.addRecord(var6, 0, var6.length);
                }

                var5.closeRecordStore();
            } catch (RecordStoreException var2) {
                var2.printStackTrace();
                return;
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
