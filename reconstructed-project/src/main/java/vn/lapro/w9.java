package vn.lapro;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;

public final class w9 implements v0 {
    private static w9 f_w9 = new w9();
    private DataOutputStream S;
    public DataInputStream O;
    public vz n_vz;
    private SocketConnection l_SocketConnection;
    public boolean r_boolean;
    public boolean t_boolean;
    private k4 j_k4 = new k4(this);
    private Thread g_Thread;
    public Thread k_Thread;
    public int X;
    public int T;
    boolean W;
    public byte[] V = null;
    private byte G;
    private byte H;
    long J;
    public String i_String = "";
    public static boolean h_boolean;

    public static w9 g() {
        return f_w9;
    }

    public final boolean O_boolean() {
        return this.r_boolean;
    }

    public final void m(vz var1) {
        this.n_vz = var1;
    }

    public final void r(String var1) {
        if (!this.r_boolean && !this.t_boolean) {
            this.W = false;
            this.l_SocketConnection = null;
            this.g_Thread = new Thread(new qf(this, var1));
            this.g_Thread.start();
        }
    }

    public final void C(hj var1) {
        k4 var3 = this.j_k4;
        this.j_k4.l_Vector.addElement(var1);
    }

    private synchronized void j(hj var1) {
        byte[] var3 = var1.R.toByteArray();

        try {
            if (this.W) {
                byte var6 = this.N(var1.Q);
                this.S.writeByte(var6);
            } else {
                this.S.writeByte(var1.Q);
            }

            if (var3 != null) {
                int var7 = var3.length;
                if (this.W) {
                    byte var4 = this.N((byte)(var7 >> 8));
                    this.S.writeByte(var4);
                    byte var8 = this.N((byte)var7);
                    this.S.writeByte(var8);
                } else {
                    this.S.writeShort(var7);
                }

                if (this.W) {
                    for (int var9 = 0; var9 < var3.length; var9++) {
                        var3[var9] = this.N(var3[var9]);
                    }
                }

                this.S.write(var3);
                this.X += 5 + var3.length;
            } else {
                this.S.writeShort(0);
                this.X += 5;
            }

            this.S.flush();
        } catch (IOException var5) {
        }
    }

    private byte N(byte var1) {
        var1 = (byte)(this.V[this.H++] & 255 ^ var1 & 255);
        if (this.H >= this.V.length) {
            this.H = (byte)(this.H % this.V.length);
        }

        return var1;
    }

    public final void O() {
        this.i();
    }

    private void i() {
        this.V = null;
        this.G = 0;
        this.H = 0;

        try {
            this.r_boolean = false;
            this.t_boolean = false;
            if (this.l_SocketConnection != null) {
                this.l_SocketConnection.close();
                this.l_SocketConnection = null;
            }

            if (this.S != null) {
                this.S.close();
                this.S = null;
            }

            if (this.O != null) {
                this.O.close();
                this.O = null;
            }

            this.k_Thread = null;
            System.gc();
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    static SocketConnection o(w9 var0) {
        return var0.l_SocketConnection;
    }

    static k4 u(w9 var0) {
        return var0.j_k4;
    }

    static void o(w9 var0, SocketConnection var1) {
        var0.l_SocketConnection = var1;
    }

    static void u(w9 var0, DataOutputStream var1) {
        var0.S = var1;
    }

    static void D(w9 var0, hj var1) {
        var0.j(var1);
    }

    static void g(w9 var0) {
        var0.i();
    }

    static byte T(w9 var0, byte var1) {
        var1 = (byte)(var0.V[var0.G++] & 255 ^ var1 & 255);
        if (var0.G >= var0.V.length) {
            var0.G = (byte)(var0.G % var0.V.length);
        }

        return var1;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
