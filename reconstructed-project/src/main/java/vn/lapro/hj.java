package vn.lapro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public final class hj {
    public byte Q;
    ByteArrayOutputStream R = null;
    DataOutputStream r_DataOutputStream = null;
    private ByteArrayInputStream F = null;
    public DataInputStream A = null;

    public hj() {
    }

    public hj(byte var1) {
        this.Q = var1;
        this.R = new ByteArrayOutputStream();
        this.r_DataOutputStream = new DataOutputStream(this.R);
    }

    public hj(byte var1, byte[] var2) {
        this.Q = var1;
        this.F = new ByteArrayInputStream(var2);
        this.A = new DataInputStream(this.F);
    }

    public final DataInputStream z() {
        return this.A;
    }
}
