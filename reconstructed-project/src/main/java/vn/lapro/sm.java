/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import java.util.Vector;
import vn.lapro._3;
import vn.lapro._g;
import vn.lapro._i;
import vn.lapro._u;
import vn.lapro.cx;
import vn.lapro.di;
import vn.lapro.el;
import vn.lapro.hj;
import vn.lapro.s7;
import vn.lapro.sx;
import vn.lapro.tt;
import vn.lapro.vo;

public final class sm
extends el
implements tt {
    private static sm L;
    private static long c_long;

    public static void y() {
        _u.q_int = (int)c_long;
        _g.P = 1;
        _i.C(0, _3.f__3());
        s7.g_s7.C = L;
    }

    public final void C(hj hj2) {
        try {
            hj hj3 = hj2;
            byte by = hj3.A.readByte();
            hj3 = hj2;
            int n2 = hj3.A.readByte();
            if (!_u.W(by, (byte)n2)) {
                return;
            }
            String cfr_ignored_0 = "tienlen: " + hj2.Q;
            switch (hj2.Q) {
                case 20: {
                    int n3;
                    hj3 = hj2;
                    byte string = hj3.A.readByte();
                    Vector vector = new Vector();
                    for (n3 = 0; n3 < 13; ++n3) {
                        hj3 = hj2;
                        vector.addElement(new di(hj3.A.readByte()));
                    }
                    hj3 = hj2;
                    n3 = hj3.A.readInt();
                    vo.p();
                    _u.a();
                    _3.f__3().p(n3, string, vector);
                    sx sx2 = sx.D();
                    try {
                        sx2.s((byte)53);
                    }
                    catch (Exception exception) {}
                    sx2.U();
                    return;
                }
                case 21: {
                    int n4;
                    hj3 = hj2;
                    int exception2 = hj3.A.readInt();
                    hj3 = hj2;
                    byte by2 = hj3.A.readByte();
                    n2 = by2;
                    byte[] byArray = new byte[by2];
                    for (n4 = 0; n4 < n2; ++n4) {
                        hj3 = hj2;
                        byArray[n4] = hj3.A.readByte();
                    }
                    hj3 = hj2;
                    n4 = hj3.A.readInt();
                    _u.Q3 = true;
                    _3.f__3().Y(exception2, byArray, n4);
                    _3.f__3().O();
                    return;
                }
                case 49: {
                    hj3 = hj2;
                    int n5 = hj3.A.readInt();
                    hj3 = hj2;
                    n2 = hj3.A.readInt();
                    hj3 = hj2;
                    boolean bl = hj3.A.readBoolean();
                    _3.f__3().D(n5, n2, bl);
                    return;
                }
                case 50: {
                    _3.f__3().Rp = false;
                    _3.f__3();
                    _3.y();
                    hj3 = hj2;
                    if (hj3.A.available() <= 0) break;
                    hj3 = hj2;
                    int n6 = hj3.A.readInt();
                    hj3 = hj2;
                    byte by3 = hj3.A.readByte();
                    n2 = by3;
                    byte[] byArray = new byte[by3];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        hj3 = hj2;
                        byArray[i2] = hj3.A.readByte();
                    }
                    _3.f__3().p(n6, byArray);
                    return;
                }
                case 51: {
                    hj3 = hj2;
                    int n7 = hj3.A.readInt();
                    hj3 = hj2;
                    n2 = hj3.A.readByte();
                    hj3 = hj2;
                    int n8 = hj3.A.readInt();
                    hj3 = hj2;
                    int n9 = hj3.A.readInt();
                    _3.f__3();
                    _3.w(n7, (byte)n2, n8, n9);
                    return;
                }
                case 53: {
                    hj3 = hj2;
                    int n10 = hj3.A.readInt();
                    byte[] byArray = new byte[13];
                    try {
                        for (int i3 = 0; i3 < 13; ++i3) {
                            hj3 = hj2;
                            byArray[i3] = hj3.A.readByte();
                        }
                    }
                    catch (Exception exception) {
                        byArray = null;
                    }
                    vo.p();
                    _3.f__3();
                    _3.y();
                    if (byArray != null) {
                        _3.f__3().p(n10, byArray);
                    }
                    _u.p(n10, cx.Jx);
                    return;
                }
                case 54: {
                    hj3 = hj2;
                    String string = hj3.A.readUTF();
                    _3.f__3().c(string);
                }
                default: {
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = 4665412079110829711L;
        c_long = 0x593CCA6E4A37B68BL ^ l10;
        L = new sm();
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

