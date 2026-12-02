package vn.lapro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public class vs extends Canvas {
    protected void paint(Graphics var1) {
    }

    protected void f(int var1) {
    }

    protected void E(int var1) {
    }

    protected void keyRepeated(int var1) {
        kh.k(var1);
    }

    public final void keyReleased(int var1) {
        this.f(var1);
    }

    public final void keyPressed(int var1) {
        if (!kh.z(var1)) {
            this.E(var1);
        }
    }
}
