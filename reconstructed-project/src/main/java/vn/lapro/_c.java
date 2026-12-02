package vn.lapro;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _c extends _j {
    public static _c b__c;
    public _j I;
    private int s_int;
    public static Vector w_Vector = new Vector();
    private li u_li;
    public static Vector x_Vector;
    private int o_int;
    public static byte G = 0;
    public static boolean L = false;
    public int q_int;
    public static Hashtable d_Hashtable = new Hashtable();
    private boolean l_boolean = false;
    private String f_String;
    private boolean W = false;
    private int c_int = -20;
    private li Q;

    public static _c R__c() {
        if (b__c == null) {
            b__c = new _c();
        }

        return b__c;
    }

    public final void P() {
        this.q_int = 0;
        this.u_li = new li(cx.dp_String, 1);
        super.J = this.u_li;
        this.I = null;
        if (vo.GB != _k.D() && vo.GB != _z.C() && vo.GB != R__c()) {
            this.I = vo.GB;
        }

        this.t();
        super.P();
        if (vo.O > 0) {
            this.W = true;
        }
    }

    public final void y() {
        vo.G0
            .C(
                20,
                w1.W().R + w1.o_byte + _9.M,
                vo.N - 40,
                this.o_int,
                vo.N - 40,
                w_Vector.size() * this.o_int,
                vo.N - 40,
                w1.W().V - 5 - (w1.o_byte + 2 * _9.M),
                w_Vector.size()
            );
        if (w_Vector.size() > 0) {
            wh.C().N(w_Vector.size() * this.o_int, w1.W().V - 5 - (w1.o_byte + 2 * _9.M));
        }
    }

    public final void t() {
        if (vo.O == 0) {
            w1.W().e(this.f_String, vo.N - 20, vo.T - vo.y_int - 20, 1);
        } else {
            w1.W().e(this.f_String, vo.N - 20 * _9.j_int, vo.m_int - vo.H - vo.y_int - 10 + (_l.l_boolean ? 7 * _9.j_int : 0), 1);
        }

        w1.W().R = 10 + vo.H;
        if (w_Vector != null) {
            this.y();
        }
    }

    public _c() {
        this.s_int = 0;
        this.o_int = 40 * _9.j_int;
    }

    public final void Z(int var1, boolean var2) {
        if (var2 && var1 == this.q_int) {
            this.A(this.Q);
        }

        this.c_int = -20;
        if (var1 >= 0 && var1 < w_Vector.size()) {
            this.q_int = var1;
        }
    }

    public final void o(boolean var1) {
        this.W = var1;
    }

    public final void y(Graphics var1) {
        var1.setClip(0, 0, vo.N, vo.m_int);
        if (this.I != null) {
            this.I.v(var1);
        } else {
            d9.P_d9().v(var1);
        }

        w1.W().F(var1);
        var1.translate(0, w1.W().R + w1.o_byte + _9.M);
        var1.setClip(0, 0, vo.N, vo.m_int);
        int var3;
        if ((var3 = uc.I / this.o_int) < 0) {
            var3 = 0;
        }

        int var4;
        if ((var4 = var3 + (vo.m_int - 40) / this.o_int + 1) > w_Vector.size()) {
            var4 = w_Vector.size();
        }

        if (this.s_int == 5) {
            var4 = var4;
            Graphics var5 = var1;
            _c var6 = this;
            int var7 = 0 + this.o_int * var3;

            for (int var8 = var3; var8 < var4; var8++) {
                var5.setClip(10 * _9.j_int + 4 + _9.j_int, 0, w1.W().e_int - 8 - (_9.j_int << 1), w1.W().V - 5 - (w1.o_byte + 2 * _9.M));
                var5.translate(0, -uc.I);
                mh var14 = (mh)w_Vector.elementAt(var8);
                int var9 = 0;
                if (!var6.W && var8 == var6.q_int) {
                    vo.GU.u(var5, 10 * _9.j_int + 3 + 2 * _9.j_int, var7 + 2, vo.N - 20 * _9.j_int - 6 - 4 * _9.j_int, var6.o_int - 4);
                    if (var14.N > w1.W().e_int - 40) {
                        var6.c_int += 2;
                        if (var6.c_int > var14.N - (w1.W().e_int - 40)) {
                            var6.c_int = -20;
                        }
                    }

                    var9 = var6.c_int;
                    if (var6.c_int < 0) {
                        var9 = 0;
                    }
                }

                int var10 = k9.I((short)var14.t_int).s_short + 4;
                k9.J(var5, var14.t_int, 10 * _9.j_int + 10 + var10 / 2, var7 + var6.o_int / 2 - 12 * _9.j_int + _9.U / 2, 3);
                vo.S.R(var5, var14.i_String, 10 * _9.j_int + 10 + var10, var7 + var6.o_int / 2 - 12 * _9.j_int, 0);
                vo.GO.R(var5, var14.W, 10 * _9.j_int + 10 - var9, var7 + var6.o_int / 2 + 3 * _9.j_int, 0);
                var7 += var6.o_int;
                var5.translate(0, uc.I);
            }
        } else if (this.s_int == 6 || this.s_int == 0) {
            var4 = var4;
            Graphics var18 = var1;
            _c var19 = this;
            int var20 = 0;
            int var21 = 0 + this.o_int * var3;

            for (int var15 = var3; var15 < var4; var15++) {
                var18.setClip(10 * _9.j_int + 4, 0, w1.W().e_int - 8, w1.W().V - 5 - (w1.o_byte + 2 * _9.M));
                var18.translate(0, -uc.I);
                m6 var22 = (m6)w_Vector.elementAt(var15);
                int var23 = 0;
                if (!var19.W && var15 == var19.q_int) {
                    vo.GU.u(var18, 10 * _9.j_int + 3 + 2 * _9.j_int, var21 + 2, vo.N - 20 * _9.j_int - 6 - 4 * _9.j_int, var19.o_int - 4);
                    int var11;
                    int var12 = var11 = vo.GO.Q(var22.kC);
                    int var13 = _9.j_int - 1;
                    if (var12 > w1.W().e_int - (57 + var13 * 30)) {
                        var19.c_int += 2;
                        var23 = _9.j_int - 1;
                        if (var19.c_int > var11 - (w1.W().e_int - (57 + var23 * 30))) {
                            var19.c_int = -20;
                        }
                    }

                    var23 = var19.c_int;
                    if (var19.c_int < 0) {
                        var23 = 0;
                    }
                }

                var22.B(var18, 10 * _9.j_int + 25 + (_9.j_int - 1) * 20, var21 + var19.o_int - 5 * _9.j_int, false);
                int var25 = 0;
                if (var22.s_short != -1) {
                    var25 = 6 * _9.j_int;
                    k9.J(var18, var22.s_short, 60 + (_9.j_int - 1) * 30 + var25, var21 + var19.o_int / 2 - 12 * _9.j_int + _9.U / 2, 3);
                }

                int var26 = 60 + (_9.j_int - 1) * 30;
                int var27 = _9.j_int - 1;
                var18.setClip(var26, uc.I, w1.W().e_int - (47 + var27 * 30), w1.W().V - 5 - (w1.o_byte + 2 * _9.M));
                vo.S.R(var18, var22.S, 60 + (var25 << 1) + (_9.j_int - 1) * 30, var21 + var19.o_int / 2 - 12 * _9.j_int, 0);
                if (var22.k4_short != -1) {
                    k9.J(
                        var18,
                        var22.k4_short,
                        60 + 6 * _9.j_int + (var25 << 1) + (_9.j_int - 1) * 30 + vo.S.Q(var22.S),
                        var21 + var19.o_int / 2 - 12 * _9.j_int + _9.U / 2,
                        3
                    );
                }

                if (var22.ku_short != -1) {
                    var20 = 12 * _9.j_int;
                    k9.J(var18, var22.ku_short, 60 - var23 + (_9.j_int - 1) * 30 + 6 * _9.j_int, var21 + var19.o_int / 2 + 3 * _9.j_int + _9.z_byte / 2, 3);
                }

                vo.GO.R(var18, var22.kC, 60 - var23 + (_9.j_int - 1) * 30 + var20, var21 + var19.o_int / 2 + 3 * _9.j_int, 0);
                var21 += var19.o_int;
                var18.translate(0, uc.I);
            }
        }

        wh.C().o(var1, vo.N - 10 * _9.j_int - 9 - _9.j_int);
        vo.U(var1);
        if (_l.l_boolean) {
            _l.R(var1, super.X, super.g_li, super.J);
        } else {
            super.y(var1);
        }
    }

    public final void l() {
        if (_l.l_boolean && vo.O != 0) {
            vo.GU.A(super.X, super.g_li, super.J);
        } else {
            super.l();
        }
    }

    public final void i() {
        if (this.I != null) {
            this.I.i();
        }

        wh.C().r(uc.I, uc.G);
    }

    private void X(Vector var1, _j var2) {
        if (vo.GB != R__c()) {
            this.I = var2;
        }

        switch (this.s_int) {
            case 0:
                L = true;
                x_Vector = var1;
                if (G == 1) {
                    d9.P_d9();
                    d9.G(d9.TM);
                } else if (G == 2) {
                    L = false;
                    vo.e();
                    sj.V().w(1);
                } else if (vo.GB != this) {
                    this.P();
                }

                G = 0;
            case 1:
            case 2:
            case 3:
            case 4:
        }

        w_Vector = null;
        w_Vector = var1;
        if (this.s_int != 5) {
            for (int var3 = 0; var3 < w_Vector.size(); var3++) {
                m6 var4;
                (var4 = (m6)w_Vector.elementAt(var3)).p();
                var4.G();
            }
        }

        this.q_int = 0;
        super.J = this.u_li;
        this.y();
    }

    public final void A(boolean var1) {
        this.s_int = 0;
        if (x_Vector == null) {
            vo.e();
            sx.D().H();
        } else {
            this.I = vo.GB;
            this.Z("friendlist");
            if (vo.GB != this) {
                this.P();
            }
        }

        if (var1) {
            this.l_boolean = true;
            this.Q = new li(cx.dZ, 4);
            if (vo.O == 0) {
                super.g_li = this.Q;
            }
        }
    }

    public static m6 V(int var0) {
        int var1 = x_Vector.size();

        for (int var2 = 0; var2 < var1; var2++) {
            m6 var3;
            if ((var3 = (m6)x_Vector.elementAt(var2)).Y == var0) {
                return var3;
            }
        }

        return null;
    }

    public final boolean Z(String var1) {
        byte[] var2 = (byte[])d_Hashtable.get(var1);
        vo.p();
        if (var2 == null) {
            return false;
        } else {
            this.J(var2, var1);
            return true;
        }
    }

    public final void J(byte[] var1, String var2) {
        String[] var3 = null;
        byte[] var4 = null;
        ByteArrayInputStream var15 = new ByteArrayInputStream(var1);
        DataInputStream var16 = new DataInputStream(var15);

        try {
            String var5 = var16.readUTF();
            int var6 = var16.readInt();
            byte var7 = var16.readByte();
            byte var8 = var16.readByte();
            short var9 = var16.readShort();
            Vector var10 = new Vector();
            if (var7 == 0) {
                this.s_int = 5;

                for (int var11 = 0; var11 < var9; var11++) {
                    mh var17;
                    (var17 = new mh()).t_int = var16.readShort();
                    var17.i_String = var16.readUTF();
                    var17.W = var16.readUTF();
                    var17.N = vo.GO.Q(var17.W);
                    var10.addElement(var17);
                }
            } else {
                this.s_int = 6;

                for (int var20 = 0; var20 < var9; var20++) {
                    m6 var18;
                    (var18 = new m6()).r_byte = 0;
                    byte var12 = var16.readByte();
                    var18.kS = new Vector();

                    for (int var13 = 0; var13 < var12; var13++) {
                        var18.Q(new e(var16.readShort()));
                    }

                    var18.Y = var16.readInt();
                    var18.s_short = var16.readShort();
                    if (var2.equals("friendlist")) {
                        var18.k4_short = var16.readShort();
                        var18.ku_short = var16.readShort();
                    }

                    var18.S = var16.readUTF();
                    var18.kC = var16.readUTF();
                    var10.addElement(var18);
                }
            }

            if ((var7 = var16.readByte()) > 0) {
                var3 = new String[var7];
                var4 = new byte[var7];

                for (int var21 = 0; var21 < var7; var21++) {
                    var4[var21] = var16.readByte();
                    var3[var21] = var16.readUTF();
                }
            }

            if (var2.equals("friendlist")) {
                this.s_int = 0;
            }

            R__c().X(var10, vo.GB);
            this.f_String = var5;
            this.t();
            if (vo.GB != this) {
                this.P();
            }

            super.X = null;
            if (var7 > 0) {
                super.X = new li(cx.Gi, new ev(this, var2, var3, var6, var8, var4));
            }

            if (!this.l_boolean) {
                if (var2.equals("friendlist")) {
                    this.Q = new li(cx.B_, 0);
                    if (vo.O == 0) {
                        super.g_li = this.Q;
                    }
                } else if (!this.l_boolean) {
                    this.Q = new li(cx.dZ, new s2(this, var6, var8));
                    if (vo.O == 0) {
                        super.g_li = this.Q;
                    }
                }
            }

            this.l_boolean = false;
        } catch (IOException var14) {
            var14.printStackTrace();
        }
    }

    public final void K(int var1, int var2) {
        switch (var1) {
            case 0:
                if (this.q_int >= 0 && this.q_int < w_Vector.size()) {
                    m6 var4 = (m6)w_Vector.elementAt(this.q_int);
                    _f.l__f().K(var4.Y, var4.H);
                    _f.l__f().x(this.I);
                    return;
                }
                break;
            case 1:
                super.g_li = null;
                super.J = null;
                super.X = null;
                w_Vector = null;
                vo.G0.k_boolean = false;
                if (this.I != null) {
                    this.I.P();
                    return;
                }

                d9.P_d9().P();
                return;
            case 2:
                return;
            case 3:
                m6 var3 = (m6)w_Vector.elementAt(R__c().q_int);
                sj.V().y(var3.Y);
                vo.e();
                return;
            case 4:
                vo.e();
                _6.w().R(((m6)x_Vector.elementAt(this.q_int)).Y, true);
        }
    }

    public final void s() {
        this.Q = new li(cx.dZ, 3);
        if (vo.O == 0) {
            super.g_li = this.Q;
        }
    }

    public final void j(int var1, int var2) {
        switch (var1) {
            case 50:
                sx.D().H();
        }
    }

    public static void Y() {
        d_Hashtable.remove("friendlist");
        x_Vector = null;
    }

    static boolean G(_c var0) {
        return var0.l_boolean;
    }

    private static IOException a(IOException var0) {
        return var0;
    }
}
