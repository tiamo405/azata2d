package vn.lapro;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextField;

final class tg implements CommandListener {
    private Command o_Command;
    private TextField F;

    tg(Command var1, TextField var2) {
        this.o_Command = var1;
        this.F = var2;
    }

    public final void commandAction(Command var1, Displayable var2) {
        if (var1 == this.o_Command) {
            if (this.F.getString().equals("")) {
                return;
            }

            sa.r().W((byte)2, this.F.getString());
        }

        vo.n_vo.setFullScreenMode(true);
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(vo.n_vo);
    }
}
