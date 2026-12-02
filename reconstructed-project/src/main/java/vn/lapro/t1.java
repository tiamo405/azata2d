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

public final class t1 {
    private static byte i_byte;
    private static short[] z_shortArr;
    private static int u_int;
    private static int R;
    public static kt[] m_ktArr;
    public static k7[] F;
    public static Image[] N;
    private static y[] E;
    public static Vector s_Vector = new Vector();
    public static Vector o_Vector = new Vector();
    public static Vector v_Vector = new Vector();
    public static Hashtable A = new Hashtable();
    public static int I = -1;

    public static void T() {
        I = -1;
    }

    public static void f(byte var0, short[] var1, int var2, int var3) {
        byte[] var4;
        if ((var4 = tn.X("avatarVSFarm")) != null) {
            ByteArrayInputStream var5 = new ByteArrayInputStream(var4);
            DataInputStream var10 = new DataInputStream(var5);

            try {
                R = var10.readInt();
                u_int = var10.readInt();
            } catch (IOException var7) {
                k9.t("avatarVSFarm");
            }
        }

        I = 0;
        N = new Image[var0];
        if (!a()) {
            i_byte = var0;
            z_shortArr = var1;
            u_int = -1;
            R = -1;

            for (int var13 = 0; var13 < var0; var13++) {
                ep.u().l((short)var13);
                I++;
            }
        } else if (i_byte > 0) {
            for (int var14 = 0; var14 < i_byte; var14++) {
                var4 = tn.X("avatarImgBigFarm" + var14);
                N[var14] = tn.N(var4);
            }
        }

        for (int var15 = 0; var15 < i_byte; var15++) {
            if (var1[var15] != z_shortArr[var15]) {
                ep.u().l((short)var15);
                I++;
            }
        }

        if (var0 - i_byte > 0) {
            short[] var12 = z_shortArr;
            z_shortArr = new short[var1.length];

            for (int var8 = 0; var8 < var12.length; var8++) {
                z_shortArr[var8] = var12[var8];
            }

            for (int var9 = i_byte; var9 < var0; var9++) {
                ep.u().l((short)var9);
                I++;
            }
        }

        if (!v()) {
            u_int = var2;
            ep.u().D();
            I++;
        } else if (u_int != var2) {
            u_int = var2;
            ep.u().D();
            I++;
        }

        if (!e()) {
            R = var3;
            ep.u().W();
            I++;
        } else if (R != var3) {
            R = var3;
            ep.u().W();
            I++;
        }

        if (I == 0) {
            ep.u().Y();
        }

        tn.h();
    }

    public static void p(short var0, short var1, byte[] var2) {
        I--;
        z_shortArr[var0] = var1;
        N[var0] = tn.N(var2);

        try {
            tn.v("avatarImgBigFarm" + var0, var2);
        } catch (Exception var3) {
        }

        d(i_byte, z_shortArr, u_int, R);
        if (I == 0) {
            ep.u().Y();
        }
    }

    public static void N() {
        ByteArrayOutputStream var0 = new ByteArrayOutputStream();
        DataOutputStream var1 = new DataOutputStream(var0);

        try {
            var1.writeInt(R);
            var1.writeInt(u_int);
            tn.v("avatarVSFarm", var0.toByteArray());
            var1.close();
        } catch (Exception var2) {
        }
    }

    private static void g(byte[] var0) throws IOException {
        ByteArrayInputStream var11 = new ByteArrayInputStream(var0);
        DataInputStream var2;
        short var12;
        k7[] var3 = new k7[var12 = (var2 = new DataInputStream(var11)).readShort()];
        int var4 = 0;

        for (boolean var1 = false; var4 < var12; var4++) {
            var3[var4] = new k7();
            var3[var4].V = (short)var2.readByte();
            var3[var4].H = var2.readUTF();
            var3[var4].z_String = var3[var4].H.toLowerCase();
            var3[var4].P = new byte[2];
            var3[var4].P[0] = var2.readByte();
            var3[var4].P[1] = var2.readByte();
            var3[var4].i_short = var2.readShort();
            var3[var4].v_short = var2.readShort();
            var3[var4].K[0] = var2.readShort();
            var3[var4].L = var2.readShort();
            var3[var4].E = var2.readShort();
            var3[var4].y_shortArr = new short[8];

            for (int var5 = 0; var5 < var3[var4].y_shortArr.length; var5++) {
                var3[var4].y_shortArr[var5] = var2.readShort();
            }
        }

        short var13;
        E = new y[var13 = var2.readShort()];

        for (int var18 = 0; var18 < var13; var18++) {
            E[var18] = new y();
            E[var18].B = (short)var2.readByte();
            E[var18].f_intArr[0] = var2.readShort();
        }

        for (int var19 = 0; var19 < var12; var19++) {
            var3[var19].K[1] = var2.readShort();
        }

        for (int var20 = 0; var20 < var13; var20++) {
            E[var20].f_intArr[1] = var2.readShort();
        }

        short var21 = var2.readShort();
        s_Vector = new Vector();

        for (int var14 = 0; var14 < var21; var14++) {
            ul var6;
            (var6 = new ul()).p_byte = var2.readByte();
            var6.V = var2.readUTF();
            var6.Z = var2.readUTF();
            var6.D[0] = var2.readInt();
            var6.D[1] = var2.readShort();
            var6.Y = var2.readShort();
            var6.H = var2.readShort();

            for (int var7 = 0; var7 < 3; var7++) {
                var6.A[var7] = var2.readShort();
            }

            var6.X = var2.readByte();

            for (int var31 = 0; var31 < 3; var31++) {
                for (int var8 = 0; var8 < 12; var8++) {
                    var6.K[var31][var8] = var2.readByte();
                }
            }

            var6.Q = var2.readByte();
            var6.h_short = var2.readShort();
            var6.O = var2.readShort();
            var6.k_short = var2.readShort();
            s_Vector.addElement(var6);
        }

        o_Vector = new Vector();
        var13 = (short)var2.readByte();

        for (int var25 = 0; var25 < var13; var25++) {
            e6 var32;
            (var32 = new e6()).B = true;
            var32.J = var2.readShort();
            var32.a_short = var2.readShort();
            var32.Y = var2.readByte();
            var32.l_byte = var2.readByte();
            var32.w_String = var2.readUTF();
            var32.j_int = var2.readShort();
            var32.o_int = var2.readShort();
            o_Vector.addElement(var32);
        }

        byte var26 = var2.readByte();

        for (int var33 = 0; var33 < var26; var33++) {
            e6 var35;
            (var35 = new e6()).B = false;
            var35.J = var2.readShort();
            var35.a_short = var2.readShort();
            var35.w_String = var2.readUTF();
            var35.j_int = var2.readShort();
            var35.o_int = var2.readShort();
        }

        byte var34;
        k7[] var36 = new k7[var34 = var2.readByte()];

        for (int var16 = 0; var16 < var34; var16++) {
            var36[var16] = new k7();
            var36[var16].A = true;
            var36[var16].V = var2.readShort();
            var36[var16].H = var2.readUTF();
            var36[var16].z_String = var36[var16].H.toLowerCase();
            var36[var16].i_short = var2.readShort();
            var36[var16].K[0] = var2.readShort();
            var36[var16].K[1] = var2.readShort();
            var36[var16].N = var2.readShort();
            var36[var16].E = var2.readShort();
            var36[var16].m_byte = var2.readByte();
            var36[var16].y_shortArr = new short[8];

            for (int var22 = 0; var22 < var36[var16].y_shortArr.length; var22++) {
                var36[var16].y_shortArr[var22] = var2.readShort();
            }
        }

        var13 = var2.readShort();

        for (int var23 = 0; var23 < var13; var23++) {
            l var27;
            (var27 = new l()).X = var2.readShort();
            var27.x_String = var2.readUTF();
            var27.T = var2.readShort();
            var27.w_short = var2.readShort();
            short var9 = var2.readShort();
            var27.z_shortArr = new short[var9];
            var27.B = new short[var9];

            for (int var10 = 0; var10 < var9; var10++) {
                var27.z_shortArr[var10] = var2.readShort();
                var27.B[var10] = var2.readShort();
            }

            v_Vector.addElement(var27);
        }

        byte var24 = var2.readByte();

        for (int var28 = 0; var28 < var24; var28++) {
            e6 var37;
            (var37 = new e6()).B = false;
            var37.J = var2.readShort();
            var37.a_short = var2.readShort();
            var37.w_String = var2.readUTF();
            var37.j_int = var2.readInt();
            var37.o_int = var2.readInt();
            o_Vector.addElement(var37);
        }

        F = new k7[var12 + var34];

        for (int var29 = 0; var29 < var12; var29++) {
            F[var29] = var3[var29];
        }

        for (int var30 = var12; var30 < var34 + var12; var30++) {
            F[var30] = var36[var30 - var12];
        }
    }

    public static void R() {
        GameMidlet.b_int = (int)(System.currentTimeMillis() % 6L);
        _z.W();
        w1.V();
        _w.s();
        String var0 = vo.i(_6._4_String, 8);
        _6._4_String = "xac" + var0;
        d9.t_String = _6._4_String + GameMidlet.c_String + _w.c_String + vo.i(GameMidlet.b_String, -3);

        for (int var5 = 0; var5 < GameMidlet.b_String.length() + GameMidlet.c_String.length(); var5++) {
            StringBuffer var1 = new StringBuffer(String.valueOf(d9.t_String));
            String var2 = vo.i(GameMidlet.b_String, -3) + vo.i(GameMidlet.c_String, 2) + vo.i(w1.U + (var5 - 7) + "l", -3);
            int var3 = var5 - GameMidlet.b_int;
            if ((var2 = System.getProperty(var2 + _6._4_String.substring(3) + "ei")) == null) {
                if (var3 % 2 == 0) {
                    var2 = GameMidlet.c_String + "tr" + GameMidlet.b_String + "3555d" + GameMidlet.b_int * 82 + "824d87" + var3 + "t250";
                } else if (var3 % 3 == 0) {
                    var2 = GameMidlet.c_String + "xs" + GameMidlet.b_int + GameMidlet.b_String + "11233r3yr7839" + GameMidlet.b_int * 93 + var3 + "t251";
                } else {
                    var2 = GameMidlet.c_String + "fv" + GameMidlet.b_String + GameMidlet.b_int + "11233r8ddd" + GameMidlet.b_int * 121 + "srg" + var3 + "t252";
                }

                _t.f_String = _t.f_String + GameMidlet.b_String;
                var2 = var2;
            } else {
                _t.f_String = _t.f_String + w1.U;
                var2 = "ig_" + GameMidlet.b_String + "y" + vo.i(var2, GameMidlet.b_int) + var3 + "t251";
            }

            d9.t_String = var1.append(var2).toString();
            _w.c_String = _w.c_String + d9.t_String.substring(0, 2);
        }

        w1.V();
    }

    public static void f(byte[] var0) throws IOException {
        I--;
        g(var0);
        tn.v("avatarTreeInfoFarm", var0);
        if (I == 0) {
            ep.u().Y();
        }
    }

    private static boolean e() {
        byte[] var0;
        if ((var0 = tn.X("avatarTreeInfoFarm")) == null) {
            return false;
        } else {
            try {
                g(var0);
            } catch (Exception var1) {
                k9.t("avatarTreeInfoFarm");
            }

            return true;
        }
    }

    private static void W(byte[] var0) throws IOException {
        ByteArrayInputStream var6 = new ByteArrayInputStream(var0);
        DataInputStream var7;
        short var1 = (var7 = new DataInputStream(var6)).readShort();
        Vector var2 = new Vector();
        short var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            kt var5;
            (var5 = new kt()).n_short = var7.readShort();
            if (var5.n_short > var3) {
                var3 = var5.n_short;
            }

            var5.V = var7.readShort();
            var5.w_short = (short)var7.readByte();
            var5.Z = (short)var7.readByte();
            var5.p_short = (short)var7.readByte();
            var5.U = (short)var7.readByte();
            var2.addElement(var5);
        }

        m_ktArr = new kt[var3 + 1];

        for (int var8 = 0; var8 < var1; var8++) {
            kt var9 = (kt)var2.elementAt(var8);
            m_ktArr[var9.n_short] = var9;
        }
    }

    public static void P(byte[] var0) throws IOException {
        I--;
        W(var0);
        tn.v("avatarImgFarm", var0);
        if (I == 0) {
            ep.u().Y();
        }
    }

    private static boolean v() {
        byte[] var0;
        if ((var0 = tn.X("avatarImgFarm")) == null) {
            return false;
        } else {
            try {
                W(var0);
            } catch (Exception var1) {
                k9.t("avatarImgFarm");
            }

            return true;
        }
    }

    private static void d(byte var0, short[] var1, int var2, int var3) {
        ByteArrayOutputStream var4 = new ByteArrayOutputStream();
        DataOutputStream var5 = new DataOutputStream(var4);

        try {
            var5.writeByte(var0);
            var5.writeInt(var2);
            var5.writeInt(var3);

            for (int var7 = 0; var7 < var0; var7++) {
                var5.writeShort(var1[var7]);
            }

            byte[] var8 = var4.toByteArray();
            tn.v("avatarDataFarm", var8);
            var5.close();
        } catch (Exception var6) {
        }
    }

    private static boolean a() {
        DataInputStream var0;
        if ((var0 = k9.E("avatarDataFarm")) == null) {
            return false;
        } else {
            try {
                i_byte = var0.readByte();
                u_int = var0.readInt();
                R = var0.readInt();
                z_shortArr = new short[i_byte];

                for (int var1 = 0; var1 < i_byte; var1++) {
                    z_shortArr[var1] = var0.readShort();
                }

                var0.close();
            } catch (IOException var2) {
                k9.t("avatarDataFarm");
            }

            return true;
        }
    }

    public static y O(int var0) {
        for (int var1 = 0; var1 < E.length; var1++) {
            if (E[var1].B == var0) {
                return E[var1];
            }
        }

        return null;
    }

    public static k7 q(int var0) {
        for (int var1 = 0; var1 < F.length; var1++) {
            if (var0 == F[var1].V) {
                return F[var1];
            }
        }

        return null;
    }

    public static ul L(int var0) {
        int var1 = s_Vector.size();

        for (int var2 = 0; var2 < var1; var2++) {
            ul var3;
            if ((var3 = (ul)s_Vector.elementAt(var2)).p_byte == var0) {
                return var3;
            }
        }

        return null;
    }

    public static k7 I(int var0) {
        for (int var1 = 0; var1 < F.length; var1++) {
            if (F[var1].V == var0) {
                return F[var1];
            }
        }

        return null;
    }

    public static void o(Graphics var0, int var1, int var2, int var3, int var4) {
        if (m((short)var1).T != -1) {
            var0.drawImage(m((short)var1).g_Image, var2, var3, var4);
        }
    }

    public static qs m(short var0) {
        qs var1;
        if ((var1 = (qs)A.get("" + var0)) == null) {
            var1 = new qs();
            A.put("" + var0, var1);
            ep.u().v(var0);
        } else if (var1.T >= 0) {
            var1.T = (int)(System.currentTimeMillis() / 1000L);
        }

        return var1;
    }

    public static void H() {
        if (A.size() > 50) {
            Enumeration var0 = A.keys();

            while (var0.hasMoreElements()) {
                String var1 = (String)var0.nextElement();
                qs var2;
                if ((var2 = (qs)A.get(var1)).T != -1 && System.currentTimeMillis() / 1000L - (long)var2.T > (long)vo.i_int) {
                    A.remove(var1);
                }
            }
        }
    }

    public static l C(short var0) {
        for (int var1 = 0; var1 < v_Vector.size(); var1++) {
            l var2;
            if ((var2 = (l)v_Vector.elementAt(var1)).X == var0) {
                return var2;
            }
        }

        return null;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
