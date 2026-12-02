package vn.lapro;

import javax.microedition.lcdui.Graphics;

public abstract class k6 {
    public boolean H = false;
    public short p_short = -1;

    public abstract void r();

    public abstract void V(Graphics var1);

    public final void x() {
        vo.k_Vector.addElement(this);
    }

    public void C() {
        vo.k_Vector.removeElement(this);
    }
}
