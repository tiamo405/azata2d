package vn.lapro;

import java.io.DataInputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class kv implements mr {
    private Image w_Image;
    private String R;
    private byte[] f_byteArr;
    private int m_int;
    private static String[] o_StringArr = new String[]{"normal", "border", "arial", "black", "number", "smallRed", "smallYellow", "big"};
    private char U;
    private char n_char;

    public kv(int var1) {
        try {
            DataInputStream var2 = new DataInputStream(tn.J(cx.s() + "/font/" + o_StringArr[var1]));
            this.R = var2.readUTF();
            this.f_byteArr = new byte[this.R.length()];

            for (int var3 = 0; var3 < this.f_byteArr.length; var3++) {
                this.f_byteArr[var3] = var2.readByte();
            }

            this.m_int = var2.readByte();
            cs.F("/font.av");
            this.w_Image = cs.r(String.valueOf(var1));
            cs.V();
        } catch (Exception var4) {
            var4.printStackTrace();
        }
    }

    public final void R(Graphics var1, String var2, int var3, int var4, int var5) {
        int var6 = var2.length();
        if (var5 == 0) {
            var5 = var3;
        } else if (var5 == 1) {
            var5 = var3 - this.Q(var2);
        } else {
            var5 = var3 - (this.Q(var2) >> 1);
        }

        for (int var8 = 0; var8 < var6; var8++) {
            this.U = var2.charAt(var8);
            if (this.U == ' ') {
                var5 += this.f_byteArr[0] >> 1;
            } else {
                int var7;
                if ((var7 = this.R.indexOf(this.U)) == -1) {
                    var7 = 0;
                }

                if (var7 >= 0) {
                    var1.drawRegion(this.w_Image, 0, var7 * this.m_int, this.w_Image.getWidth(), this.m_int, 0, var5, var4, 20);
                }

                var5 += this.f_byteArr[var7];
            }
        }
    }

    public final int Q(String var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < var1.length(); var3++) {
            this.n_char = var1.charAt(var3);
            if (this.n_char == ' ') {
                var2 += this.f_byteArr[0] >> 1;
            } else {
                int var4;
                if ((var4 = this.R.indexOf(this.n_char)) == -1) {
                    var4 = 0;
                }

                var2 += this.f_byteArr[var4];
            }
        }

        return var2;
    }

    public final String[] K(String var1, int var2) {
        Vector var5;
        int var6;
        String[] var3 = new String[var6 = (var5 = this.z(var1, var2)).size()];

        for (int var4 = 0; var4 < var6; var4++) {
            var3[var4] = (String)var5.elementAt(var4);
        }

        return var3;
    }

    public final Vector z(String var1, int var2) {
        Vector var4 = new Vector();
        int var5;
        if ((var5 = var1.length()) <= 1) {
            Vector var10;
            (var10 = new Vector()).addElement(var1);
            return var10;
        } else {
            String var6 = "";
            int var7 = 0;
            int var8 = 0;

            while (true) {
                while (this.Q(var6) < var2) {
                    var6 = var6 + var1.charAt(var8);
                    if (var1.charAt(++var8) == '\n') {
                        break;
                    }

                    if (var8 >= var5 - 1) {
                        var8 = var5 - 1;
                        break;
                    }
                }

                if (var8 != var5 - 1 && var1.charAt(var8 + 1) != ' ') {
                    int var9 = var8;

                    while (var1.charAt(var8 + 1) != '\n' && (var1.charAt(var8 + 1) != ' ' || var1.charAt(var8) == ' ') && var8 != var7) {
                        var8--;
                    }

                    if (var8 == var7) {
                        var8 = var9;
                    }
                }

                var4.addElement(var1.substring(var7, var8 + 1));
                if (var8 == var5 - 1) {
                    break;
                }

                var7 = var8 + 1;

                while (var7 != var5 - 1 && var1.charAt(var7) == ' ') {
                    var7++;
                }

                if (var7 == var5 - 1) {
                    break;
                }

                var8 = var7;
                var6 = "";
            }

            return var4;
        }
    }

    public final String w(String var1, String var2, String var3) {
        StringBuffer var4 = new StringBuffer();
        int var5 = var1.indexOf(var2);
        int var6 = 0;

        for (int var7 = var2.length(); var5 != -1; var5 = var1.indexOf(var2, var6)) {
            var4.append(var1.substring(var6, var5)).append(var3);
            var6 = var5 + var7;
        }

        var4.append(var1.substring(var6, var1.length()));
        return var4.toString();
    }

    public final String[] d(String var1, String var2) {
        int var3 = 0;
        int var4 = var2.length();

        for (int var5 = var1.indexOf(var2, 0); var5 != -1; var3++) {
            var5 += var4;
            var5 = var1.indexOf(var2, var5);
        }

        String[] var10 = new String[var3 + 1];
        var3 = var1.indexOf(var2);
        int var6 = 0;

        int var7;
        for (var7 = 0; var3 != -1; var7++) {
            var10[var7] = var1.substring(var6, var3);
            var6 = var3 + var4;
            var3 = var1.indexOf(var2, var6);
        }

        var10[var7] = var1.substring(var6, var1.length());
        return var10;
    }

    public final int n() {
        return this.m_int;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
