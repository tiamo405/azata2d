package vn.lapro;

import java.io.UnsupportedEncodingException;

public final class dh {
    private byte[] S;
    private byte[] N;

    public dh(String var1) {
        this.S = var1.getBytes();
        this.N = new byte[16];
    }

    public final String G(String var1) throws UnsupportedEncodingException, sf {
        byte[] var4 = var1.getBytes("UTF-8");
        e5 var2 = new e5();
        kk var6;
        (var6 = new kk(new z(var2))).V(true, new d3(new q6(this.S), this.N));
        byte[] var3 = new byte[var6.K(var4.length)];
        int var5 = var6.E(var4, 0, var4.length, var3, 0);
        var6.P(var3, var5);
        return new String(eh.V(var3));
    }

    public final String H(String var1) throws UnsupportedEncodingException, sf {
        byte[] var4 = eh.O(var1);
        e5 var2 = new e5();
        kk var7;
        (var7 = new kk(new z(var2))).V(false, new d3(new q6(this.S), this.N));
        byte[] var3 = new byte[var7.K(var4.length)];
        int var5;
        int var6;
        byte[] var8 = new byte[var6 = (var5 = var7.E(var4, 0, var4.length, var3, 0)) + var7.P(var3, var5)];
        System.arraycopy(var3, 0, var8, 0, var6);
        return new String(var8, "UTF-8");
    }
}
