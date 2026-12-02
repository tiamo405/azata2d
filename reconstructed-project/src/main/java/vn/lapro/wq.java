package vn.lapro;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.TextField;

public final class wq extends wg implements CommandListener {
    q5 P;
    private boolean G;
    boolean S;
    private Form H;
    private TextField J;
    private int X = -1;
    private Command T = new Command("Lưu", 4, 0);
    private Command u_Command = new Command("Hủy", 3, 1);
    private static long b_long;

    public wq(String var1, String var2, boolean var3) {
        super(var1);
        this.G = var3;
        this.P = new q5();
        if (var3) {
            this.P.c(2);
        }

        if (var2 != null) {
            this.P.M(var2);
        }
    }

    private void c(String var1) {
        this.P.M(var1);
    }

    public final int j() {
        return _9.U + 2 + this.P.A + 2;
    }

    public final boolean k() {
        return false;
    }

    public final boolean L() {
        return false;
    }

    public final void q() {
        this.H = new Form(this.d_String);
        int var1 = this.G ? (int)b_long : (this.S ? 2 : 0);
        this.J = new TextField(null, this.P.L(), 1024, var1);
        this.H.append(this.J);
        this.H.addCommand(this.T);
        this.H.addCommand(this.u_Command);
        this.H.setCommandListener(this);
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(this.H);
    }

    public final void commandAction(Command var1, Displayable var2) {
        if (var1 == this.T && this.J != null) {
            this.c(this.J.getString());
        }

        this.H = null;
        this.J = null;
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(vo.n_vo);
    }

    public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
        int var7 = wg.S();
        if (var5) {
            vo.GA.R(var1, this.d_String, var2 + var7, var3 + 1, 0);
        } else {
            vo.S.R(var1, this.d_String, var2 + var7, var3 + 1, 0);
        }

        this.P.R = var2 + var7;
        this.P.t_int = var3 + _9.U + 3;
        this.P.D = var4 - (var7 << 1);
        if (this.P.D != this.X) {
            this.X = this.P.D;
            this.P.M(this.P.L());
        }

        this.P.f(var1);
    }

    public final void w(t6 var1) throws kd {
        if (this.w_String != null) {
            var1.g(this.w_String, this.P.L());
        }
    }

    public final void j(t6 var1) throws kd {
        if (this.w_String != null && var1.V_boolean(this.w_String)) {
            this.c(var1.Q(this.w_String));
        }
    }

    static {
        long var0 = 4280883021921054537L;
        long var10002 = -668574149675061431L ^ var0;
        byte var10001 = -1;
        b_long = var10002;
    }
}
