package vn.lapro;

import java.util.Vector;

public final class a implements tt {
    public static a z_a;

    public final void C(hj var1) {
        try {
            switch (var1.Q) {
                case 1:
                    if (var1.A.readByte() == 0) {
                        mn[] var20 = new mn[6];

                        for (int var27 = 0; var27 < 6; var27++) {
                            var20[var27] = new mn();
                            var20[var27].g_int = 0;
                            var20[var27].Y = var1.A.readByte();
                            var20[var27].B = var1.A.readByte();
                            var20[var27].j_short = var1.A.readShort();
                            var20[var27].x_short = var1.A.readShort();
                        }

                        short var28 = var1.A.readShort();
                        _q.x().f(var20, var28, false, true);
                        return;
                    } else if (!var1.A.readBoolean()) {
                        mn[] var19 = new mn[6];

                        for (int var25 = 0; var25 < 6; var25++) {
                            var19[var25] = new mn();
                            var19[var25].g_int = 0;
                            var19[var25].Y = var1.A.readByte();
                            var19[var25].j_short = var1.A.readShort();
                            byte var32 = var1.A.readByte();
                            var19[var25].A = new short[var32];
                            var19[var25].v_shortArr = new short[var32];

                            for (int var37 = 0; var37 < var32; var37++) {
                                var19[var25].A[var37] = var1.A.readShort();
                                var19[var25].v_shortArr[var37] = var1.A.readShort();
                            }
                        }

                        short var26 = var1.A.readShort();
                        _q.x().Iq = var1.A.readShort();
                        _q.x().Iz = System.currentTimeMillis();
                        _q.x().f(var19, var26, false, false);
                        return;
                    } else {
                        for (int var17 = 0; var17 < 6; var17++) {
                            byte var24 = var1.A.readByte();
                            _q.x().P[var17].A = new short[var24];
                            _q.x().P[var17].v_shortArr = new short[var24];

                            for (int var31 = 0; var31 < var24; var31++) {
                                _q.x().P[var17].A[var31] = var1.A.readShort();
                                _q.x().P[var17].v_shortArr[var31] = var1.A.readShort();
                                _q.x();
                            }
                        }

                        short var18 = var1.A.readShort();
                        _q.x().Iq = var1.A.readShort();
                        _q.x().Iz = System.currentTimeMillis();
                        _q.x().f(null, var18, true, false);
                        return;
                    }
                case 2:
                    short var16 = var1.A.readShort();
                    String var23 = var1.A.readUTF();
                    short var30 = var1.A.readShort();
                    byte var36 = var1.A.readByte();
                    byte var38 = var1.A.readByte();
                    byte var12 = var1.A.readByte();
                    _q var13;
                    (var13 = _q.x()).Im = true;
                    var13.IW = var16;
                    var13.x_String = var23;
                    var13.o_short = var30;
                    var13.b_byte = var36;
                    var13.I5 = var38;
                    var13.q_byte = var12;
                    return;
                case 5:
                    byte var15 = var1.A.readByte();
                    int var11 = var1.A.readInt();

                    for (int var22 = 0; var22 < _q.x().P.length; var22++) {
                        if (var15 == _q.x().P[var22].Y) {
                            _q.x().P[var22].g_int = var11;
                            _q.x().I7 = (byte)var22;
                            break;
                        }
                    }

                    vo.p();
                    return;
                case 8:
                    byte var21;
                    short[] var14 = new short[var21 = var1.A.readByte()];
                    String[] var29 = new String[var21];

                    for (int var35 = 0; var35 < var21; var35++) {
                        var14[var35] = var1.A.readShort();
                        var29[var35] = var1.A.readUTF();
                    }

                    if (var21 > 0) {
                        vo.Gs = new d7(var14, var29);
                        return;
                    }

                    vo.p();
                    return;
                case 9:
                    String var6 = var1.A.readUTF();
                    _q var10 = _q.x();
                    Vector var4 = new Vector();
                    int var5 = qq.W().j_int;
                    if (var10.I0 || !var10.IU) {
                        var5 += vo.N / 3;
                    }

                    for (int var33 = 0; var33 < m9.K.size(); var33++) {
                        m8 var7;
                        if ((var7 = (m8)m9.K.elementAt(var33)).b_byte == 9 && var7.H * _9.j_int > var5 && var7.H * _9.j_int < var5 + vo.N) {
                            var4.addElement(var7);
                        }
                    }

                    if (var4.size() > 0) {
                        int var34 = tn.W(var4.size());
                        ((m6)var4.elementAt(var34)).m_qe = new qe(50, var6, (byte)0);
                    }

                    return;
                case 10:
                    _q.x().IB = new _7();
                    _q.x().IB.e_byte = var1.A.readByte();
                    _q.x().IB.R = var1.A.readUTF();
                    _q.x();
                    var1.A.readByte();
                    _q.x().IB.v_int = var1.A.readInt();
                    _q.x().IB.h_int = var1.A.readInt();
                    _q.x().IB.y_int = var1.A.readInt();
                    _q.x().IB.L = var1.A.readInt();
                case 3:
                case 4:
                case 6:
                case 7:
            }
        } catch (Exception var9) {
            var9.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
