/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro.kz;
import vn.lapro.la;
import vn.lapro.sf;
import vn.lapro.vw;

public class ko {
    public byte[] J;
    public int m_int;
    public boolean z_boolean;
    public kz H;
    private boolean S;
    private boolean t_boolean;

    public void V(boolean bl, vw vw2) {
        this.z_boolean = bl;
        this.J();
        this.H.B(bl, vw2);
    }

    public final int L() {
        return this.H.v();
    }

    public int j(int n2) {
        int n3 = this.t_boolean ? n2 % this.J.length - (this.H.v() + 2) : (n2 += this.m_int) % this.J.length;
        return n2 - n3;
    }

    public int K(int n2) {
        return n2 + this.m_int;
    }

    public int E(byte[] byArray, int n2, int n3, byte[] byArray2, int n4) {
        if (n3 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        n4 = this.L();
        int n5 = this.j(n3);
        if (n5 > 0 && n5 + 0 > byArray2.length) {
            throw new la("output buffer too short");
        }
        n5 = 0;
        int n6 = this.J.length - this.m_int;
        if (n3 > n6) {
            System.arraycopy(byArray, 0, this.J, this.m_int, n6);
            n5 = 0 + this.H.d(this.J, 0, byArray2, 0);
            this.m_int = 0;
            n3 -= n6;
            n2 = n6 + 0;
            while (n3 > this.J.length) {
                n5 += this.H.d(byArray, n2, byArray2, n5 + 0);
                n3 -= n4;
                n2 += n4;
            }
        }
        System.arraycopy(byArray, n2, this.J, this.m_int, n3);
        this.m_int += n3;
        if (this.m_int == this.J.length) {
            n5 += this.H.d(this.J, 0, byArray2, n5 + 0);
            this.m_int = 0;
        }
        return n5;
    }

    public int P(byte[] byArray, int n2) throws sf {
        int n3;
        try {
            int n4 = 0;
            if (n2 + this.m_int > byArray.length) {
                throw new la("output buffer too short for doFinal()");
            }
            if (this.m_int != 0) {
                if (!this.S) {
                    throw new la("data not block size aligned");
                }
                this.H.d(this.J, 0, this.J, 0);
                n4 = this.m_int;
                this.m_int = 0;
                System.arraycopy(this.J, 0, byArray, n2, n4);
            }
            n3 = n4;
        }
        finally {
            this.J();
        }
        return n3;
    }

    public final void J() {
        for (int i2 = 0; i2 < this.J.length; ++i2) {
            this.J[i2] = 0;
        }
        this.m_int = 0;
        this.H.W();
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }
}

