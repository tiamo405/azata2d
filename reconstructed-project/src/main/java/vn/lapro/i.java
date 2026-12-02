package vn.lapro;

import java.util.Vector;

public final class i implements tt {
    public static i M;

    public final void C(hj var1) {
        try {
            int var3 = var1.A.readByte();
            int var4 = var1.A.readByte();
            if (_u.W((byte)var3, (byte)var4)) {
                switch (var1.Q) {
                    case 20:
                        var3 = var1.A.readByte();
                        _5.Nz.N6 = (byte)var3;
                        _5.Nz.c((byte)var3);
                        return;
                    case 21:
                        byte var27;
                        if ((var27 = var1.A.readByte()) == -1) {
                            _5.Nz.o();
                            _5.Nz.Nm = false;
                            return;
                        }

                        if (var27 != -1) {
                            for (int var39 = 0; var39 < 6; var39++) {
                                _5.Nz.NR[var27][var39] = var1.A.readByte();
                            }

                            _5 var16 = _5.Nz;
                            _5.Nz.N5 = var27;
                            var16.NW[var16.N5] = true;
                            var16.T();
                            return;
                        }
                        break;
                    case 37:
                        byte[] var37 = new byte[3];

                        for (int var25 = 0; var25 < 3; var25++) {
                            var37[var25] = var1.A.readByte();
                        }

                        _5 var15 = _5.Nz;
                        _5.Nz.NF = var37;
                        Vector var38 = new Vector();

                        for (int var43 = 0; var43 < 6; var43++) {
                            vj var26 = new vj();
                            if (var43 == var15.NF[0]) {
                                var26.i_int = 6;
                            }

                            var38.addElement(var26);
                        }

                        sx.D().k(var38);
                        var15.c_void();
                        _u.b();
                        return;
                    case 49:
                        return;
                    case 51:
                        int[] var24 = new int[_u.QS.size()];

                        for (int var36 = 0; var36 < var24.length; var36++) {
                            var24[var36] = var1.A.readInt();
                        }

                        _5.Nz.B(var24);
                        return;
                    case 60:
                        byte var32 = var1.A.readByte();
                        var3 = var1.A.readByte();
                        int var13 = var1.A.readInt();
                        _5 var14 = _5.Nz;
                        if (var13 != 0) {
                            m6 var22 = (m6)_u.QS.elementAt(var32);
                            m6 var6 = (m6)_u.QS.elementAt(var3);
                            mg var7;
                            (var7 = new mg(var22.H, var22.G)).u_short = (short)var13;
                            var7.f_int = tn.W(3);
                            var32 = (byte)tn.q(var6.H - var22.H, -(var6.H - var22.G));
                            var7.Y = var32;
                            var7.b_byte = (byte)tn.p(-1, 1);
                            var7.v_int = tn.G(var7.Y + var7.b_byte * 90);
                            var32 = (byte)(10 * tn.L(var7.v_int) >> 10);
                            var3 = -(10 * tn.V(var7.v_int)) >> 10;
                            var7.q_short = (short)var6.H;
                            var7.X = (short)var6.G;
                            var7.H += var32;
                            var7.G += var3;
                            var7.f_int = 0;
                            var7.o_byte = (byte)(tn.W(4) + 2);
                            var7.p_short = (short)(8 + tn.W(5));
                            var14.Nd.addElement(var7);
                        }

                        return;
                    case 62:
                        byte var19 = var1.A.readByte();
                        _5.Nz.N6 = var19;

                        for (int var31 = 0; var31 < _u.QS.size(); var31++) {
                            for (int var41 = 0; var41 < 6; var41++) {
                                _5.Nz.NR[var31][var41] = var1.A.readByte();
                            }
                        }

                        _5.Nz.m();
                    default:
                        return;
                    case 65:
                        byte var18 = var1.A.readByte();
                        byte var30 = var1.A.readByte();
                        byte var40 = var1.A.readByte();
                        byte var11 = var1.A.readByte();
                        if (var30 != var40 && var11 > 0) {
                            _5.Nz.NR[var18][var40] = var11;
                            _5 var12 = _5.Nz;
                            if (var30 != var40) {
                                var12.N5 = var18;
                                var12.Nb = var30;
                                var12.Ns = var40;
                                var12.Nv = true;
                                var12.NJ = 3;
                            }

                            return;
                        }
                        break;
                    case 100:
                        byte var9 = var1.A.readByte();
                        _5 var10 = _5.Nz;
                        var4 = _u.Q(GameMidlet.a_m6.Y);
                        m6 var5 = (m6)_u.QS.elementAt(var9);
                        if (var4 == var9) {
                            var10.NW[var4] = false;
                            var10.Na = true;
                            var10.J = null;
                            var10.NJ = 2;
                            var10.Nm = false;
                        }

                        var10.f_int = var5.Y;
                        _u.QL = var10.N6;
                        _u.r_long = (long)vo.I();
                        if (!var10.NE) {
                            var10.NE = true;
                        }

                        if (GameMidlet.a_m6.Y != _u.Qp && var4 == var9) {
                            var10.g_li = _u.QP;
                            var10.g_li.R = "Chọn";
                            var10.J = var10.No;
                        }

                        return;
                }
            }
        } catch (Exception var8) {
            var8.printStackTrace();
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
