package vn.lapro;

import javax.microedition.lcdui.Image;

public final class qs {
    public Image g_Image;
    public short p_short;
    public short s_short;
    public int T = -1;

    public qs() {
    }

    public qs(Image var1) {
        this.g_Image = var1;
        this.T = 0;
        this.p_short = (short)var1.getWidth();
        this.s_short = (short)var1.getHeight();
    }

    public qs(byte[] var1) {
        if (var1 == null) {
            Object var10000 = null;
        } else {
            byte[] var3 = new byte[var1.length];
            System.arraycopy(var1, 0, var3, 0, var1.length);
        }

        this.g_Image = tn.N(var1);
        this.T = 0;
        this.p_short = (short)this.g_Image.getWidth();
        this.s_short = (short)this.g_Image.getHeight();
    }
}
