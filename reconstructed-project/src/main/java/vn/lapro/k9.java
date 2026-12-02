package vn.lapro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class k9 {
    private static int M;
    private static int t_int;
    private static int I;
    public static kt[] E;
    public static wn[] K;
    public static Vector B;
    private static Vector g_Vector = new Vector();
    private static Hashtable u_Hashtable = new Hashtable();
    private static Hashtable X;
    public static int U = -1;
    public static Vector z_Vector = new Vector();
    private static int p_int;
    private static int o_int;
    public static Vector Q = new Vector();
    public static Vector q_Vector;
    public static Hashtable L = new Hashtable();
    public static Hashtable J = new Hashtable();
    public static Hashtable T = new Hashtable();
    public static Vector k_Vector = new Vector();
    public static String h_String;
    private static String R;

    public static void T() {
        try {
            String[] var0;
            if ((var0 = RecordStore.listRecordStores()) != null) {
                for (int var1 = 0; var1 < var0.length; var1++) {
                    RecordStore.deleteRecordStore(var0[var1]);
                }
            }
        } catch (Exception var2) {
        }
    }

    public static void k(Vector var0, int var1, int var2, int var3, int var4, int var5) {
        tn.b("avatar", "LAPRO");

        try {
            U = 0;
            byte[] var7;
            if ((var7 = tn.X("avatarVs")) != null) {
                ByteArrayInputStream var13 = new ByteArrayInputStream(var7);
                DataInputStream var8;
                t_int = (var8 = new DataInputStream(var13)).readInt();
                p_int = var8.readInt();
                M = var8.readInt();
                I = var8.readInt();
                o_int = var8.readInt();
            }

            if (!c_boolean()) {
                g_Vector = var0;
                int var14 = var0.size();

                for (int var24 = 0; var24 < var14; var24++) {
                    vm var9 = (vm)var0.elementAt(var24);
                    sj.V().q(var9.o_short);
                    U++;
                }
            } else {
                int var15 = var0.size();

                for (int var25 = 0; var25 < var15; var25++) {
                    vm var10;
                    vm var26;
                    if ((var26 = o((var10 = (vm)var0.elementAt(var25)).o_short)) == null) {
                        g_Vector.addElement(var10);
                        sj.V().q(var10.o_short);
                        U++;
                    } else if (var10.h_short != var26.h_short) {
                        sj.V().q(var10.o_short);
                        U++;
                    }
                }
            }

            var7 = tn.X("avatarImgData");
            h_String = tn.R("partImageNormal");
            boolean var17;
            if (var7 == null) {
                var17 = false;
            } else {
                E = K(var7);
                var17 = true;
            }

            if (!var17) {
                M = var1;
                sj.V().F();
                U++;
            } else if (M != var1) {
                M = var1;
                sj.V().F();
                U++;
            }

            if (!K_boolean()) {
                t_int = var2;
                sj.V().s();
                U++;
            } else if (t_int != var2) {
                t_int = var2;
                sj.V().s();
                U++;
            } else {
                w();
            }

            boolean var19;
            if ((var7 = tn.X("avatarItemInfo")) == null) {
                var19 = false;
            } else {
                V(var7);
                var19 = true;
            }

            if (!var19) {
                I = var3;
                sj.V().p();
                U++;
            } else if (I != var3) {
                I = var3;
                sj.V().p();
                U++;
            }

            boolean var21;
            if ((var7 = tn.X("avatarMapItemType")) == null) {
                var21 = false;
            } else {
                z_Vector = u(var7);
                var21 = true;
            }

            if (!var21) {
                p_int = var4;
                sj.V().O();
                U++;
            } else if (p_int != var4) {
                p_int = var4;
                sj.V().O();
                U++;
            }

            boolean var23;
            if ((var7 = tn.X("avatarMapType")) == null) {
                var23 = false;
            } else {
                M(var7);
                var23 = true;
            }

            if (!var23) {
                o_int = var5;
                sj.V().Q();
                U++;
            } else if (o_int != var5) {
                o_int = var5;
                sj.V().Q();
                U++;
            }

            H();
        } catch (Exception var12) {
            var12.printStackTrace();
        }
    }

    public static void P(vm var0) {
        U--;
        int var1 = g_Vector.size();

        for (int var2 = 0; var2 < var1; var2++) {
            vm var3;
            if ((var3 = (vm)g_Vector.elementAt(var2)).o_short == var0.o_short) {
                var3.A = var0.A;
                var3.h_short = var0.h_short;
                var3.x_short = var0.x_short;
                break;
            }
        }

        H();
    }

    private static void K() {
        ByteArrayOutputStream var0 = new ByteArrayOutputStream();
        DataOutputStream var1 = new DataOutputStream(var0);

        try {
            var1.writeShort(g_Vector.size());

            for (int var2 = 0; var2 < g_Vector.size(); var2++) {
                vm var3 = (vm)g_Vector.elementAt(var2);
                var1.writeShort(var3.o_short);
                var1.writeShort(var3.x_short);
                var1.writeInt(var3.A.length);
                var1.write(var3.A);
                var1.writeShort(var3.h_short);
            }

            tn.v("avatarImgBig", var0.toByteArray());
            var1.close();
            tn.b("partImageNormal", h_String);
        } catch (Exception var4) {
        }
    }

    private static boolean c_boolean() {
        DataInputStream var0 = E("avatarImgBig");
        String var1;
        String var2 = String.valueOf((var1 = String.valueOf((int)(System.currentTimeMillis() / 86400000L - 15340L))).length());
        R = var2 + System.currentTimeMillis() + var1;
        if (var0 == null) {
            return false;
        } else {
            try {
                short var6 = var0.readShort();
                g_Vector = new Vector();

                for (int var7 = 0; var7 < var6; var7++) {
                    vm var3;
                    (var3 = new vm()).o_short = var0.readShort();
                    var3.x_short = var0.readShort();
                    int var4 = var0.readInt();
                    var3.A = new byte[var4];
                    var0.read(var3.A);
                    var3.h_short = var0.readShort();
                    g_Vector.addElement(var3);
                }

                var0.close();
            } catch (Exception var5) {
                t("avatarImgBig");
            }

            return true;
        }
    }

    private static wn[] H(Vector var0) {
        short var1 = 0;

        for (int var2 = 0; var2 < var0.size(); var2++) {
            wn var3;
            if ((var3 = (wn)var0.elementAt(var2)).n_short > var1) {
                var1 = var3.n_short;
            }
        }

        wn[] var5 = new wn[var1 + 1];

        for (int var6 = 0; var6 < var0.size(); var6++) {
            wn var4 = (wn)var0.elementAt(var6);
            var5[var4.n_short] = var4;
        }

        return var5;
    }

    public static Vector y(byte[] var0, boolean var1) {
        ByteArrayInputStream var10 = new ByteArrayInputStream(var0);
        DataInputStream var11 = new DataInputStream(var10);
        Vector var2 = new Vector();
        short var3 = 1;

        try {
            if (!var1) {
                var3 = var11.readShort();
            }

            for (int var12 = 0; var12 < var3; var12++) {
                short var4 = var11.readShort();
                int var5 = var11.readInt();
                short var6 = var11.readShort();
                short var7;
                Object var8;
                if ((var7 = var11.readShort()) == -2) {
                    ((w0)(var8 = new w0())).n_short = var4;
                    ((w0)var8).P[0] = var5;
                    ((w0)var8).P[1] = var6;
                    ((w0)var8).Y = var7;
                    ((w0)var8).m_String = var11.readUTF();
                    ((w0)var8).H = var11.readByte();
                    ((w0)var8).S = var11.readShort();
                } else if (var7 != -1) {
                    ((w6)(var8 = new w6())).n_short = var4;
                    ((w6)var8).P[0] = var5;
                    ((w6)var8).P[1] = var6;
                    ((w6)var8).Y = var7;
                    ((w6)var8).K = var11.readShort();
                } else {
                    ((wy)(var8 = new wy())).n_short = var4;
                    ((wy)var8).P[0] = var5;
                    ((wy)var8).P[1] = var6;
                    ((wy)var8).Y = var7;
                    ((wy)var8).m_String = var11.readUTF();
                    ((wy)var8).H = var11.readByte();
                    ((wy)var8).A = var11.readByte();
                    ((wy)var8).L = var11.readByte();
                    ((wy)var8).l_byte = var11.readByte();
                    ((wy)var8).S = var11.readShort();
                    ((wy)var8).d_shortArr = new short[15];
                    ((wy)var8).t_byteArr = new byte[15];
                    ((wy)var8).y_byteArr = new byte[15];

                    for (int var13 = 0; var13 < 15; var13++) {
                        ((wy)var8).d_shortArr[var13] = var11.readShort();
                        ((wy)var8).t_byteArr[var13] = var11.readByte();
                        ((wy)var8).y_byteArr[var13] = var11.readByte();
                    }
                }

                var2.addElement(var8);
            }
        } catch (Exception var9) {
            var9.getMessage();
        }

        return var2;
    }

    public static void b(byte[] var0) {
        U--;
        K = H(y(var0, false));
        tn.v("avatarPart", var0);
        w();
        H();
    }

    private static boolean K_boolean() {
        byte[] var0 = tn.X("avatarPart");
        if (h_String == null) {
            char[] var1 = R.toCharArray();
            int var2 = 0;

            for (byte var3 = 1; var3 < var1.length - 1; var3 += 2) {
                int var4 = Integer.parseInt(String.valueOf(var1[var3]));
                var2 += var4;
            }

            String var5 = String.valueOf(var2);
            h_String = var5.length() + R.substring(0, 5) + var2 + R.substring(5, R.length());
        }

        if (var0 == null) {
            return false;
        } else {
            K = H(y(var0, false));
            return true;
        }
    }

    private static void w() {
        for (int var0 = 0; var0 < K.length; var0++) {
            if (K[var0].Y >= 0) {
                wn var1 = K[K[var0].Y];
                wn var2;
                (var2 = K[var0]).m_String = var1.m_String;
                var2.H = var1.H;
                var2.A = var1.A;
                var2.S = var1.S;
            }
        }
    }

    private static void V(byte[] var0) {
        ByteArrayInputStream var5 = new ByteArrayInputStream(var0);

        try {
            DataInputStream var6;
            short var1 = (var6 = new DataInputStream(var5)).readShort();
            B = new Vector();

            for (int var2 = 0; var2 < var1; var2++) {
                y var3;
                (var3 = new y()).B = var6.readShort();
                var3.C = var6.readUTF();
                var6.readUTF();
                var3.f_intArr[0] = var6.readInt();
                var3.M = var6.readByte();
                var3.w_short = var6.readShort();
                B.addElement(var3);
            }
        } catch (Exception var4) {
            var4.getMessage();
        }
    }

    public static void a(byte[] var0) {
        U--;
        V(var0);
        tn.v("avatarItemInfo", var0);
        H();
    }

    private static kt[] K(byte[] var0) {
        ByteArrayInputStream var8 = new ByteArrayInputStream(var0);
        kt[] var1 = null;

        try {
            DataInputStream var9;
            short var2 = (var9 = new DataInputStream(var8)).readShort();
            Vector var3 = new Vector();
            short var4 = 0;

            for (int var5 = 0; var5 < var2; var5++) {
                kt var6;
                (var6 = new kt()).n_short = var9.readShort();
                if (var6.n_short > var4) {
                    var4 = var6.n_short;
                }

                var6.V = var9.readShort();
                var6.w_short = (short)var9.readUnsignedByte();
                var6.Z = (short)var9.readUnsignedByte();
                var6.p_short = (short)var9.readByte();
                var6.U = (short)var9.readByte();
                var3.addElement(var6);
            }

            var1 = new kt[var4 + 1];

            for (int var10 = 0; var10 < var3.size(); var10++) {
                kt var11 = (kt)var3.elementAt(var10);
                var1[var11.n_short] = var11;
            }
        } catch (IOException var7) {
            var7.getMessage();
        }

        return var1;
    }

    public static void A() {
        tn.b(w1.U, GameMidlet.c_String + _6._4_String);
        tn.b(GameMidlet.b_String, tn.S + d9.t_String);
        tn.b(tn.S, GameMidlet.b_int + _w.c_String);
    }

    public static void Q(byte[] var0) {
        U--;
        E = K(var0);
        tn.v("avatarImgData", var0);
        H();
    }

    private static Vector u(byte[] var0) {
        try {
            ByteArrayInputStream var9 = new ByteArrayInputStream(var0);
            DataInputStream var10;
            short var1 = (var10 = new DataInputStream(var9)).readShort();
            Vector var2 = new Vector();

            for (byte var3 = 0; var3 < var1; var3++) {
                v4 var4;
                (var4 = new v4()).S = var10.readShort();
                var4.E = var10.readUTF();
                var10.readUTF();
                var4.h_short = var10.readShort();
                var4.b_short = var10.readShort();
                var4.A = (short)var10.readByte();
                var4.c_short = (short)var10.readByte();
                var4.l_int = var10.readShort();
                if (var4.l_int == 32767) {
                    var4.l_int = -1;
                }

                if (var4.l_int >= 0) {
                    var4.l_int *= 1000;
                }

                var4.Y = var10.readShort();
                var4.o_byte = var10.readByte();
                var4.f_Vector = new Vector();
                byte var5 = var10.readByte();

                for (byte var6 = 0; var6 < var5; var6++) {
                    ta var7;
                    (var7 = new ta()).e_int = var10.readByte();
                    var7.X = var10.readByte();
                    var4.f_Vector.addElement(var7);
                }

                var2.addElement(var4);
            }

            return var2;
        } catch (IOException var8) {
            return new Vector();
        }
    }

    public static void k(byte[] var0) {
        U--;
        z_Vector.removeAllElements();
        z_Vector = u(var0);
        tn.v("avatarMapItemType", var0);
        H();
    }

    private static void M(byte[] var0) {
        try {
            ByteArrayInputStream var5 = new ByteArrayInputStream(var0);
            DataInputStream var6 = new DataInputStream(var5);
            Q = new Vector();
            short var1 = var6.readShort();
            new StringBuffer().append("readMapItem: ").append((int)var1).toString();

            for (byte var2 = 0; var2 < var1; var2++) {
                m5 var3;
                (var3 = new m5()).X = var6.readShort();
                var3.f_short = var6.readShort();
                var3.u_int = var6.readByte();
                var3.H = var6.readByte();
                var3.G = var6.readByte();
                Q.addElement(var3);
            }
        } catch (IOException var4) {
            var4.printStackTrace();
        }
    }

    public static void h(byte[] var0) {
        U--;
        Q.removeAllElements();
        M(var0);
        tn.v("avatarMapType", var0);
        H();
    }

    private static void H() {
        if (U == 0) {
            ByteArrayOutputStream var0 = new ByteArrayOutputStream();
            DataOutputStream var1 = new DataOutputStream(var0);

            try {
                var1.writeInt(t_int);
                var1.writeInt(p_int);
                var1.writeInt(M);
                var1.writeInt(I);
                var1.writeInt(o_int);
                tn.v("avatarVs", var0.toByteArray());
                var1.close();
            } catch (Exception var4) {
            }

            K();
            int var5 = g_Vector.size();

            for (int var6 = 0; var6 < var5; var6++) {
                vm var2;
                if ((var2 = (vm)g_Vector.elementAt(var6)).x_short != -1) {
                    byte[] var3 = o(var2.x_short).A;
                    System.arraycopy(var2.A, 0, var3, 0, var2.A.length);
                    var2.A = var3;
                }

                var2.Z = tn.N(var2.A);
            }

            if (vo.F || vo.C) {
                X = new Hashtable();
            }

            for (int var7 = 0; var7 < g_Vector.size(); var7++) {
                vm var9;
                (var9 = (vm)g_Vector.elementAt(var7)).A = null;
                u_Hashtable.put("" + var9.o_short, var9);
            }

            for (int var8 = 0; var8 < g_Vector.size(); var8++) {
                vm var10 = (vm)g_Vector.elementAt(var8);
                if (X != null) {
                    v(var10);
                }
            }

            g_Vector.removeAllElements();
            g_Vector = null;
            GameMidlet.a_m6.G();
            d9.P_d9().K();
        }
    }

    private static void v(vm var0) {
        Image var1;
        Graphics var2;
        (var2 = (var1 = Image.createImage(var0.Z.getWidth(), var0.Z.getHeight())).getGraphics()).setColor(16711935);
        var2.fillRect(0, 0, var1.getWidth(), var1.getHeight());

        for (int var3 = 0; var3 < E.length; var3++) {
            if (var0.o_short == E[var3].V) {
                var2.drawRegion(
                    var0.Z,
                    E[var3].w_short * _9.j_int,
                    E[var3].Z * _9.j_int,
                    E[var3].p_short * _9.j_int,
                    E[var3].U * _9.j_int,
                    2,
                    E[var3].w_short,
                    E[var3].Z,
                    0
                );
            }
        }

        for (int var12 = 0; var12 < K.length; var12++) {
            if (K[var12] != null && K[var12].Y >= 0 && K[var12].n_short < 2000) {
                wy var4 = (wy)J(K[var12].Y);

                for (int var5 = 0; var5 < var4.d_shortArr.length; var5++) {
                    kt var6 = E[var4.d_shortArr[var5]];
                    if (((w6)K[var12]).K == var0.o_short) {
                        int var7 = var6.w_short * _9.j_int;
                        int var8 = var6.Z * _9.j_int;
                        int var9 = var6.p_short * _9.j_int;
                        int var10 = var6.U * _9.j_int;
                        var2.drawRegion(j(var0.o_short).Z, var7, var8, var9, var10, 2, var6.w_short, var6.Z, 0);
                    }
                }
            }
        }

        var1 = tn.D(var1, -65281);
        vm var13;
        (var13 = new vm()).x_short = var0.x_short;
        var13.o_short = var0.o_short;
        var13.Z = var1;
        var13.h_short = var0.h_short;
        X.put("" + var13.o_short, var13);
    }

    public static void p(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (var8 != 0 && (vo.F || vo.C)) {
            var2 *= _9.j_int;
            var3 *= _9.j_int;
            var0.drawRegion(((vm)X.get("" + var1)).Z, var2, var3, var4 * _9.j_int, var5 * _9.j_int, 0, var6, var7, 0);
        } else {
            var2 *= _9.j_int;
            var3 *= _9.j_int;
            var4 *= _9.j_int;
            var5 *= _9.j_int;
            var0.drawRegion(j(var1).Z, var2, var3, var4, var5, var8, var6, var7, 0);
        }
    }

    public static DataInputStream E(String var0) {
        byte[] var1;
        if ((var1 = tn.X(var0)) == null) {
            return null;
        } else {
            ByteArrayInputStream var2 = new ByteArrayInputStream(var1);
            return new DataInputStream(var2);
        }
    }

    public static void U() {
        ByteArrayOutputStream var0 = new ByteArrayOutputStream();
        DataOutputStream var1 = new DataOutputStream(var0);

        try {
            var1.writeByte(GameMidlet.a_byte);
            var1.writeUTF(GameMidlet.a_String);
            tn.v("avatarSV", var0.toByteArray());
            var1.close();
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public static void o() {
        DataInputStream var0;
        if ((var0 = E("avatarSV")) != null) {
            try {
                GameMidlet.a_byte = var0.readByte();
                GameMidlet.a_String = var0.readUTF();
                var0.close();
                return;
            } catch (Exception var1) {
                var1.printStackTrace();
            }
        }
    }

    public static void c() {
        ByteArrayOutputStream var0 = new ByteArrayOutputStream();
        DataOutputStream var1 = new DataOutputStream(var0);

        try {
            var1.writeByte(_v.i__v().O[4]);
            var1.writeByte(GameMidlet.b_StringArr3[_v.i__v().O[4]].length);

            for (int var2 = 0; var2 < GameMidlet.b_StringArr3[_v.i__v().O[4]].length; var2++) {
                var1.writeByte(GameMidlet.b_StringArr3[_v.i__v().O[4]][var2].length);
                var1.writeUTF(GameMidlet.a_StringArr3[_v.i__v().O[4]][var2][0]);

                for (int var3 = 0; var3 < GameMidlet.b_StringArr3[_v.i__v().O[4]][var2].length; var3++) {
                    var1.writeUTF(GameMidlet.a_StringArr3[_v.i__v().O[4]][var2][var3 + 1]);
                    var1.writeUTF(GameMidlet.b_StringArr3[_v.i__v().O[4]][var2][var3]);
                    var1.writeInt(GameMidlet.a_intArr3[_v.i__v().O[4]][var2][var3]);
                }
            }

            tn.v("avatarSV", var0.toByteArray());
            var1.close();
        } catch (Exception var4) {
            var4.printStackTrace();
        }
    }

    public static void J() {
        DataInputStream var0;
        if ((var0 = E("avatarSV")) != null) {
            try {
                if (var0.readByte() == _v.i__v().O[4]) {
                    byte var1;
                    if ((var1 = var0.readByte()) == 0) {
                        t("avatarSV");
                        return;
                    }

                    GameMidlet.a_StringArr3 = new String[2][var1][];
                    GameMidlet.b_StringArr3 = new String[2][var1][];
                    GameMidlet.a_intArr3 = new int[2][var1][];

                    for (int var2 = 0; var2 < var1; var2++) {
                        byte var3 = var0.readByte();
                        GameMidlet.a_StringArr3[_v.i__v().O[4]][var2] = new String[var3 + 1];
                        GameMidlet.a_StringArr3[_v.i__v().O[4]][var2][0] = var0.readUTF();
                        GameMidlet.b_StringArr3[_v.i__v().O[4]][var2] = new String[var3];
                        GameMidlet.a_intArr3[_v.i__v().O[4]][var2] = new int[var3];

                        for (int var4 = 0; var4 < var3; var4++) {
                            GameMidlet.a_StringArr3[_v.i__v().O[4]][var2][var4 + 1] = var0.readUTF();
                            GameMidlet.b_StringArr3[_v.i__v().O[4]][var2][var4] = var0.readUTF();
                            GameMidlet.a_intArr3[_v.i__v().O[4]][var2][var4] = var0.readInt();
                        }
                    }

                    var0.close();
                }

                return;
            } catch (IOException var5) {
                var5.printStackTrace();
                t("avatarSV");
            }
        }
    }

    private static vm o(int var0) {
        int var1 = g_Vector.size();

        for (int var2 = 0; var2 < var1; var2++) {
            vm var3;
            if ((var3 = (vm)g_Vector.elementAt(var2)).o_short == var0) {
                return var3;
            }
        }

        return null;
    }

    public static vm j(int var0) {
        return (vm)u_Hashtable.get("" + var0);
    }

    public static v4 p(int var0) {
        int var1 = z_Vector.size();

        for (int var2 = 0; var2 < var1; var2++) {
            if (((v4)z_Vector.elementAt(var2)).S == var0) {
                return (v4)z_Vector.elementAt(var2);
            }
        }

        return null;
    }

    public static void f(Vector var0) {
        q_Vector = var0;
    }

    public static boolean Y(int var0) {
        return var0 == 10 || var0 == 20 || var0 == 30 || var0 == 40 || var0 == 50;
    }

    public static wy I(Vector var0, int var1) {
        if (var0 != null) {
            for (int var2 = 0; var2 < var0.size(); var2++) {
                e var3;
                wn var4 = J((var3 = (e)var0.elementAt(var2)).X);
                if (var3 != null && var4 instanceof wy && ((wy)var4).A == var1) {
                    return (wy)var4;
                }
            }
        }

        return null;
    }

    public static e e(Vector var0, int var1) {
        int var2 = var0.size();

        for (int var3 = 0; var3 < var2; var3++) {
            e var4;
            if ((var4 = (e)var0.elementAt(var3)).X == var1) {
                return var4;
            }
        }

        return null;
    }

    public static e g(int var0, Vector var1) {
        int var2 = var1.size();

        for (int var3 = 0; var3 < var2; var3++) {
            e var4;
            if (J((var4 = (e)var1.elementAt(var3)).X).A == var0) {
                return var4;
            }
        }

        return null;
    }

    public static wn J(short var0) {
        if (var0 >= 2000) {
            Object var1;
            if ((var1 = (wn)T.get("" + var0)) == null) {
                ((wn)(var1 = new wy())).n_short = -1;
                T.put("" + var0, var1);
                sa.r().v(var0);
            }

            return (wn)var1;
        } else {
            return K[var0];
        }
    }

    public static String W(wn var0) {
        return var0.Y >= 0 ? J(var0.Y).m_String : var0.m_String;
    }

    public static void J(Graphics var0, int var1, int var2, int var3, int var4) {
        if (I((short)var1).T != -1) {
            var0.drawImage(I((short)var1).g_Image, var2, var3, var4);
        }
    }

    public static qs m(short var0) {
        qs var1;
        if ((var1 = (qs)J.get("" + var0)) == null) {
            var1 = new qs();
            J.put("" + var0, var1);
            sa.r().h(var0);
        } else if (var1.T >= 0) {
            var1.T = (int)(System.currentTimeMillis() / 1000L);
        }

        return var1;
    }

    public static qs I(short var0) {
        qs var1;
        if ((var1 = (qs)L.get("" + var0)) == null) {
            var1 = new qs();
            L.put("" + var0, var1);
            sj.V().O(var0);
        } else if (var1.T >= 0) {
            var1.T = (int)(System.currentTimeMillis() / 1000L);
        }

        return var1;
    }

    public static void Z() {
        if (L.size() > 50) {
            Enumeration var0 = L.keys();

            while (var0.hasMoreElements()) {
                String var1 = (String)var0.nextElement();
                qs var2;
                if ((var2 = (qs)L.get(var1)).T != -1 && System.currentTimeMillis() / 1000L - (long)var2.T > (long)vo.i_int) {
                    L.remove(var1);
                }
            }
        }

        if (J.size() > 50) {
            Enumeration var3 = J.keys();

            while (var3.hasMoreElements()) {
                String var4 = (String)var3.nextElement();
                qs var5;
                if ((var5 = (qs)J.get(var4)).T != -1 && System.currentTimeMillis() / 1000L - (long)var5.T > (long)vo.i_int) {
                    J.remove(var4);
                }
            }
        }
    }

    public static int h(wn var0) {
        byte var1;
        if (var0.Y >= 0) {
            var1 = ((wy)J(var0.Y)).l_byte;
        } else {
            var1 = ((wy)var0).l_byte;
        }

        return var1;
    }

    public static ea t(short var0) {
        for (int var1 = 0; var1 < k_Vector.size(); var1++) {
            ea var2;
            if ((var2 = (ea)k_Vector.elementAt(var1)).R == var0) {
                return var2;
            }
        }

        return null;
    }

    public static void t(String var0) {
        try {
            RecordStore.deleteRecordStore("LAPRO" + var0);
        } catch (Exception var1) {
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
