package vn.lapro;

import java.io.ByteArrayInputStream;
import java.util.Vector;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class kj {
    private int X;
    private Player j_Player;
    public static kj f_kj = new kj();
    private Vector I;
    private Vector A;
    int q_int = -1;

    public final void b(String var1, byte var2) {
        if (this.q_int != 0) {
            v9 var4 = new v9(this, var2);
            if (this.q_int == 1) {
                var4.l();
                return;
            }

            Vector var3 = new Vector();
            if (d9.T5) {
                _v.i__v().E(_v.i__v().r_int / 10);
                var4.l();
                return;
            }

            var3.addElement(new li(cx.J7[1], new m2(var4)));
            var3.addElement(new li(cx.J7[2], new hb(var4)));
            var3.addElement(new li(cx.dk_String, new es(this)));
            var3.addElement(new li(cx.J7[0], new tw(var4)));
            vo.b(var1, var3);
        }
    }

    public final int Q(String var1) {
        if (this.A == null) {
            this.A = new Vector();
        }

        for (int var3 = 0; var3 < this.A.size(); var3++) {
            if (((String)this.A.elementAt(var3)).equals(var1)) {
                return var3;
            }
        }

        return -1;
    }

    public final void L(byte[] var1, byte var2) {
        if (this.I == null) {
            this.I = new Vector();
            this.A = new Vector();
        }

        try {
            this.A.addElement("" + var2);
            this.I.addElement(var1);
            f_kj.e(var1);
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    public final void v() {
        if (this.j_Player != null) {
            if (this.j_Player.getState() == 400) {
                try {
                    this.j_Player.stop();
                } catch (MediaException var2) {
                    var2.printStackTrace();
                }
            }

            this.j_Player.close();
        }
    }

    public final void e(byte[] var1) {
        this.v();

        try {
            ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
            this.j_Player = Manager.createPlayer(var3, "audio/midi");
            this.j_Player.setLoopCount(1);
            var3.close();
            if (this.X > 0) {
                this.j_Player.start();
                ((VolumeControl)this.j_Player.getControl("VolumeControl")).setLevel(this.X * 20);
            }
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void U(int var1) {
        if (this.j_Player != null && this.j_Player.getState() != 0) {
            try {
                if (var1 > 0) {
                    this.j_Player.start();
                    ((VolumeControl)this.j_Player.getControl("VolumeControl")).setLevel(var1 * 20);
                } else {
                    this.j_Player.stop();
                }
            } catch (MediaException var4) {
                var4.printStackTrace();
            }
        }

        this.X = var1;
    }

    static Vector P(kj var0) {
        return var0.I;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
