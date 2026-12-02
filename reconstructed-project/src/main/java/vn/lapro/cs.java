package vn.lapro;

import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class cs {
    static cs h_cs;
    private String[] E;
    private int[] f_intArr;
    private int[] t_intArr;
    private byte[] s_byteArr;
    private int J;
    private int x_int;
    private String u_String;
    private byte[] c_byteArr = new byte[]{78, 103, 117, 121, 101, 110, 86, 97, 110, 77, 105, 110, 104};
    private int b_int = this.c_byteArr.length;
    private DataInputStream g_DataInputStream;

    public cs() {
    }

    public static void V() {
        h_cs.f();
        h_cs = null;
        System.gc();
    }

    public cs(String var1) {
        int var2 = 0;
        int var3 = 0;
        this.u_String = var1;
        this.x_int = 0;
        this.g_DataInputStream = new DataInputStream(this.getClass().getResourceAsStream(this.u_String));

        try {
            this.J = this.g_DataInputStream.readUnsignedByte();
            this.x_int++;
            this.E = new String[this.J];
            this.f_intArr = new int[this.J];
            this.t_intArr = new int[this.J];

            for (int var7 = 0; var7 < this.J; var7++) {
                byte var4;
                byte[] var5 = new byte[var4 = this.g_DataInputStream.readByte()];
                this.g_DataInputStream.read(var5);
                this.o(var5);
                this.E[var7] = new String(var5);
                this.f_intArr[var7] = var2;
                this.t_intArr[var7] = this.g_DataInputStream.readUnsignedShort();
                var2 += this.t_intArr[var7];
                var3 += this.t_intArr[var7];
                this.x_int += var4 + 3;
            }

            this.s_byteArr = new byte[var3];
            this.g_DataInputStream.readFully(this.s_byteArr);
            this.o(this.s_byteArr);
        } catch (IOException var6) {
            var6.printStackTrace();
        }

        this.f();
    }

    public static Image r(String var0) {
        return h_cs.s(var0 + ".png");
    }

    public static void F(String var0) {
        h_cs = new cs(cx.s() + var0);
    }

    private void o(byte[] var1) {
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; var3++) {
            var1[var3] ^= this.c_byteArr[var3 % this.b_int];
        }
    }

    private void f() {
        try {
            if (this.g_DataInputStream != null) {
                this.g_DataInputStream.close();
            }
        } catch (IOException var1) {
        }
    }

    private Image s(String var1) {
        for (int var2 = 0; var2 < this.J; var2++) {
            if (this.E[var2].compareTo(var1) == 0) {
                return Image.createImage(this.s_byteArr, this.f_intArr[var2], this.t_intArr[var2]);
            }
        }

        return null;
    }

    public final byte[] b(String var1) {
        for (int var3 = 0; var3 < this.J; var3++) {
            if (this.E[var3].compareTo(var1) == 0) {
                byte[] var4 = new byte[this.t_intArr[var3]];
                System.arraycopy(this.s_byteArr, this.f_intArr[var3], var4, 0, this.t_intArr[var3]);
                return var4;
            }
        }

        return null;
    }
}
