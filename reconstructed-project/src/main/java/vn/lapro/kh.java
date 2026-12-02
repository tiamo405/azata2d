/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import vn.lapro.GameMidlet;
import vn.lapro._6;
import vn.lapro.cw;
import vn.lapro.hm;
import vn.lapro.mp;
import vn.lapro.tn;
import vn.lapro.vo;

public final class kh
implements Runnable,
CommandListener,
hm {
    public static boolean X;
    private static boolean c_boolean;
    private static boolean e_boolean;
    private static boolean p_boolean;
    private static kh v_kh;
    private static int m_int;
    private static cw[] t_cwArr;
    private static int Y;
    private Form O;
    private TextField D;
    private Command T;
    private Command f_Command;
    private Command M;
    private Command b_Command;

    private static void x() {
        StringBuffer stringBuffer = new StringBuffer("v2;");
        stringBuffer.append(m_int).append(';');
        boolean bl = true;
        for (int i2 = 0; i2 < t_cwArr.length; ++i2) {
            stringBuffer.append(kh.t_cwArr[i2].V).append(',').append(kh.t_cwArr[i2].P).append(';');
        }
        tn.b(mp.d_StringArr[2], stringBuffer.toString());
    }

    private static String x(int n2) {
        try {
            return vo.n_vo.getKeyName(n2);
        }
        catch (Exception exception) {
            return mp.F[10] + n2;
        }
    }

    public static boolean z(int n2) {
        if (e_boolean) {
            e_boolean = false;
            m_int = n2;
            kh.x();
            vo.I(mp.F[19] + kh.x(n2));
            if (v_kh != null) {
                v_kh.l();
            }
            return true;
        }
        if (p_boolean) {
            p_boolean = false;
            cw[] cwArray = new cw[t_cwArr.length + 1];
            System.arraycopy(t_cwArr, 0, cwArray, 0, t_cwArr.length);
            cwArray[kh.t_cwArr.length] = new cw(n2, Y);
            t_cwArr = cwArray;
            kh.x();
            vo.I(mp.F[3] + kh.x(n2));
            if (v_kh != null) {
                v_kh.l();
            }
            return true;
        }
        if (n2 == m_int) {
            kh.k();
            return true;
        }
        return false;
    }

    public static void k(int n2) {
        if (!(n2 != m_int || c_boolean || e_boolean || p_boolean)) {
            X = false;
            new kh().l();
        }
    }

    public static void k() {
        if (t_cwArr.length == 0) {
            vo.I(mp.F[7]);
            return;
        }
        if (X = !X) {
            vo.I(mp.F[5]);
            new Thread(new kh()).start();
            return;
        }
        vo.I(mp.F[6]);
    }

    private static void B() {
        c_boolean = false;
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(vo.n_vo);
    }

    private static String L() {
        if (t_cwArr.length == 0) {
            return mp.F[9];
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < t_cwArr.length; ++i2) {
            stringBuffer.append(i2 + 1).append(". ").append(kh.x(kh.t_cwArr[i2].V));
            int n2 = kh.t_cwArr[i2].P;
            stringBuffer.append(" (").append(n2 + "ms").append(')');
            if (i2 >= t_cwArr.length - 1) continue;
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public final void l() {
        v_kh = this;
        c_boolean = true;
        this.O = new Form("C\u00e0i \u0111\u1eb7t " + mp.F[0]);
        this.O.append(new StringItem(mp.F[8], kh.L()));
        this.D = new TextField(mp.F[12], "300", 7, 2);
        this.O.append(this.D);
        this.O.append(new StringItem(mp.F[11], kh.x(m_int)));
        this.T = new Command(mp.F[13], 4, 1);
        this.O.addCommand(this.T);
        this.f_Command = new Command(mp.F[14], 8, 1);
        this.O.addCommand(this.f_Command);
        this.M = new Command(mp.F[15], 8, 1);
        this.O.addCommand(this.M);
        this.b_Command = new Command(mp.F[16], 8, 1);
        this.O.addCommand(this.b_Command);
        this.O.addCommand(new Command(mp.F[17], 2, 1));
        this.O.setCommandListener(this);
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(this.O);
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.T) {
            int n2;
            try {
                n2 = Integer.parseInt(this.D.getString().trim());
                if (n2 < 0) {
                    n2 = 0;
                }
            }
            catch (Exception exception) {
                vo.I(mp.F[21]);
                return;
            }
            Y = n2;
            p_boolean = true;
            kh.B();
            vo.I(mp.F[2] + (t_cwArr.length + 1));
            return;
        }
        if (command == this.f_Command) {
            kh.B();
            kh.k();
            return;
        }
        if (command == this.M) {
            t_cwArr = new cw[0];
            kh.x();
            kh.B();
            vo.I(mp.F[20]);
            return;
        }
        if (command == this.b_Command) {
            e_boolean = true;
            kh.B();
            vo.I(mp.F[18]);
            return;
        }
        kh.B();
    }

    public final void run() {
        cw[] cwArray = t_cwArr;
        while (X && cwArray.length > 0) {
            for (int i2 = 0; i2 < cwArray.length && X; ++i2) {
                vo.n_vo.keyPressed(cwArray[i2].V);
                _6.H(50);
                vo.n_vo.keyReleased(cwArray[i2].V);
                _6.H(cwArray[i2].P);
            }
            cwArray = t_cwArr;
        }
    }

    static {
        kh.clinit_();
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static void clinit_() {
        m_int = (int)2215437675664506870L;
        t_cwArr = new cw[0];
        Y = (int)-6366122327108746964L;
        try {
            String string = tn.R(mp.d_StringArr[2]);
            if (string == null || !string.startsWith("v2;")) {
                return;
            }
            int n2 = "v2;".length();
            int n3 = string.indexOf(59, n2);
            if (n3 < 0) {
                return;
            }
            m_int = Integer.parseInt(string.substring(n2, n3));
            Vector vector = new Vector();
            n2 = n3 + 1;
            while (n2 < string.length()) {
                int n4;
                n3 = string.indexOf(59, n2);
                if (n3 < 0) {
                    n3 = string.length();
                }
                if ((n4 = string.indexOf(44, n2)) < 0 || n4 > n3) {
                    return;
                }
                vector.addElement(new cw(Integer.parseInt(string.substring(n2, n4)), Math.abs(Integer.parseInt(string.substring(n4 + 1, n3)))));
                n2 = n3 + 1;
            }
            t_cwArr = new cw[vector.size()];
            vector.copyInto(t_cwArr);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }
}

