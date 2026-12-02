package vn.lapro;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

final class q3 implements CommandListener {
    private final ChoiceGroup w_ChoiceGroup;
    private static long a_long;

    q3(_6 var1, ChoiceGroup var2) {
        this.w_ChoiceGroup = var2;
    }

    public final void commandAction(Command var1, Displayable var2) {
        if (var1.getCommandType() == 4) {
            e7.w_boolean = this.w_ChoiceGroup.isSelected(0);
            _d.s8_boolean = this.w_ChoiceGroup.isSelected(1);
            _d.sn_boolean = this.w_ChoiceGroup.isSelected(2);
        }

        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(vo.n_vo);
        _6.w().j(30, -1);
        __.G().E = (int)a_long;
        __.G().B = false;
        __.G().g();
    }

    static {
        long var0 = 5588421199693974288L;
        long var10002 = -5403722836143142124L ^ var0;
        byte var10001 = -1;
        a_long = var10002;
    }
}
