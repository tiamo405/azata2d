/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro.mf;

public final class mh
extends mf {
    public String i_String;
    public String W;
    public int N;
    public int t_int = 0;
    public int T = 0;
    private static long a_long;

    public mh() {
    }

    public mh(String string, int n2) {
        this.i_String = string;
        this.N = n2;
    }

    public mh(int n2, int n3, String string) {
        this.H = n2;
        this.G = n3;
        this.i_String = string;
    }

    public final void R(int n2) {
        this.getClass();
        ++this.t_int;
        if (this.t_int > this.N - n2) {
            this.t_int = (int)a_long;
        }
    }

    public final int hashCode() {
        return 31;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        object = (mh)object;
        return (this.i_String != null || ((mh)object).i_String == null) && this.T == ((mh)object).T;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = 7431556941719743897L;
        a_long = 0xCA0E8859E8B4D275L ^ l10;
    }
}

