package vn.lapro;

import javax.microedition.lcdui.Graphics;

public abstract class wg {
    public String d_String;
    public String w_String;
    public hm n_hm;
    public boolean E;
    public boolean k_boolean;

    public wg() {
    }

    public wg(String var1) {
        this.E = true;
        this.k_boolean = true;
        this.d_String = var1;
    }

    public wg F(String var1) {
        this.w_String = var1;
        return this;
    }

    public wg G(hm var1) {
        this.n_hm = var1;
        return this;
    }

    protected void q(boolean var1) {
        this.E = false;
    }

    public boolean e() {
        return this.E;
    }

    public wg s(boolean var1) {
        this.k_boolean = var1;
        return this;
    }

    public boolean N() {
        return this.k_boolean;
    }

    public wg T(String var1) {
        this.d_String = var1;
        return this;
    }

    public String y() {
        return this.w_String;
    }

    public static int S() {
        int var0;
        return (var0 = 3 * _9.j_int) < 2 ? 2 : var0;
    }

    public int j() {
        int var1 = _j.i_int;
        if (_j.i_int <= 0) {
            var1 = 20;
        }

        return var1;
    }

    public abstract void t(Graphics var1, int var2, int var3, int var4, boolean var5);

    public boolean k() {
        return false;
    }

    public boolean L() {
        return false;
    }

    public boolean U() {
        return false;
    }

    public boolean o() {
        return this.U();
    }

    public void F() {
        if (this.n_hm != null) {
            this.n_hm.l();
        }
    }

    public void w(t6 var1) throws kd {
    }

    public void j(t6 var1) throws kd {
    }
}
