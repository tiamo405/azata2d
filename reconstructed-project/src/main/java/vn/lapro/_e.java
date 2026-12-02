package vn.lapro;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _e extends _u {
    public static _e s7__e;
    private int[] s__intArr = new int[4];
    private di[][] sG = new di[4][4];
    private ta sX;
    private ta so_ta;
    public static ta[] sj_taArr;
    public static ta[] sV;
    public static ta[] s8_taArr;
    private ta sS;
    private int[] se_intArr = new int[10];
    private boolean s5_boolean;
    private di sY;
    private di[] sp_diArr = new di[10];
    private di[] s0_diArr = new di[3];
    private int[][] sP = new int[4][12];
    private int[][] sv_intArr2 = new int[4][3];
    private int[] sm_intArr = new int[4];
    private int[] sH = new int[4];
    private int[][] s3_intArr2 = new int[4][11];
    private byte[] sO = new byte[4];
    private byte[] sn_byteArr = new byte[4];
    private int sT;
    private int sN;
    private int sQ;
    private int sI;
    private int sW;
    private di sb_di;
    private int si_int;
    private boolean s6_boolean;
    private int sE;
    private boolean sw_boolean;
    private boolean sL;
    private int[] sc_intArr = new int[4];
    private int sF;
    private boolean sd_boolean;
    private boolean sl_boolean;
    private boolean s2_boolean;
    private ta sZ;
    private di sK;
    private di sD;
    private static int sx_int = 12;
    private static int sM = 12;
    private li su_li;
    private li ss_li;
    private li sy_li;
    private int sU;
    private int sg_int = 0;
    private boolean sA = false;
    private int s9_int = -2;
    private int sR;
    private di sk_di = null;
    private int[] sq_intArr = new int[5];
    private int s4_int = 0;

    public static _e e() {
        if (s7__e == null) {
            s7__e = new _e();
        }

        return s7__e;
    }

    public final void E() {
        this.t();
        super.E();
    }

    private void t() {
        for (int var1 = 0; var1 < 10; var1++) {
            this.sp_diArr[var1] = new di((byte)-1, true);
            this.se_intArr[var1] = -1;
            if (var1 < 3) {
                this.s0_diArr[var1] = new di((byte)-1, true);
            }
        }

        this.sG = new di[4][4];
        super.S = 0;
        this.sI = -1;
        this.so_ta = new ta();
        this.so_ta.e_int = this.sX.e_int;
        this.so_ta.X = this.sX.X;
        this.s5_boolean = false;

        for (int var3 = 0; var3 < 4; var3++) {
            for (int var2 = 0; var2 < 4; var2++) {
                if (var2 < 3) {
                    this.sv_intArr2[var3][var2] = -1;
                }
            }

            for (int var4 = 0; var4 < 12; var4++) {
                this.sP[var3][var4] = -1;
                if (var4 < 11) {
                    this.s3_intArr2[var3][var4] = -1;
                }
            }

            this.sc_intArr[var3] = -1;
            this.s__intArr[var3] = 0;
            this.sm_intArr[var3] = 0;
            this.sH[var3] = 0;
            this.sO[var3] = 0;
            this.sn_byteArr[var3] = 0;
        }

        this.sT = 0;
        this.sN = 3;
        this.sb_di = new di((byte)-1, true);
        this.si_int = -1;
        this.sF = 1;
        this.s6_boolean = false;
        this.sE = -1;
        this.sw_boolean = false;
        this.sL = false;
        this.s9_int = -2;
        this.sd_boolean = false;
        this.sW = -1;
        this.sl_boolean = false;
        this.s2_boolean = false;
        this.sZ = new ta(vo.f_int, vo.V, 3);
        this.sK = new di((byte)-1, true);
        this.sD = new di((byte)-1, true);
    }

    public final void K() {
        super.K();
        this.T();
        if (_u.a_boolean) {
            this.s(false);
        }

        this.sZ = new ta(vo.f_int, vo.V, 3);
        if (_u.P == null) {
            try {
                _u.P = Image.createImage(cx.s() + "/on/star.on");
                return;
            } catch (IOException var2) {
                var2.printStackTrace();
            }
        }
    }

    private void T() {
        this.sX = new ta();
        this.sS = new ta();
        this.sX.e_int = vo.f_int - 27;
        this.sX.X = vo.m_int - vo.y_int;
        if (vo.N < 200) {
            this.sX.X += 10;
        }

        this.sS.e_int = this.sX.e_int - 24;
        this.sS.X = this.sX.X - _u.w_int / 2 - 4;
        vo.GU.Z();
    }

    public final void K(int var1, int var2) {
        label115:
        switch (var1) {
            case 30:
                _e var3 = this;
                this.o_void();
                this.W();

                for (int var8 = 0; var8 < var3.sq_intArr.length; var8++) {
                    var3.sq_intArr[var8] = -1;
                }

                int var9 = 0;

                for (int var12 = 0; var12 < 10; var12++) {
                    if (var3.se_intArr[var12] == 0) {
                        if (var9 == 5) {
                            vo.I(cx.dA);
                            break label115;
                        }

                        var3.sq_intArr[var9] = var3.sp_diArr[var12].D;
                        var9++;
                    }
                }

                if (var9 < 2) {
                    vo.I(cx.di_String);
                } else {
                    int[] var13 = new int[6];

                    for (int var10 = 0; var10 < 5; var10++) {
                        if (var3.sq_intArr[var10] != -1) {
                            var13[var10] = var3.sq_intArr[var10];
                        } else {
                            var13[var10] = -1;
                        }
                    }

                    var13[5] = var3.sI;
                    byte var11 = -1;
                    if (E(var13)) {
                        var11 = 1;
                    }

                    if (c(var13)) {
                        var11 = 0;
                    }

                    if (var11 == -1) {
                        vo.I(cx.dv_String);
                    } else {
                        for (int var14 = 0; var14 < var13.length; var14++) {
                            if (var13[var14] != -1) {
                                for (int var15 = 0; var15 < 10; var15++) {
                                    if (var13[var14] == var3.sp_diArr[var15].D) {
                                        if (!var3.e(var15)) {
                                            vo.I(cx.dv_String);
                                            break label115;
                                        }
                                        break;
                                    }
                                }
                            }
                        }

                        var3.e_void();
                        _u.b();
                        sx.D().V(var3.sq_intArr, var11);
                    }
                }
                break;
            case 31:
                this.y();
                break;
            case 32:
                _e var5 = this;
                this.o_void();
                if (GameMidlet.a_m6.Y != super.f_int) {
                    vo.I(cx.GM);
                } else {
                    this.W();
                    int[] var4 = new int[12];
                    byte var6 = -1;

                    for (int var7 = 0; var7 < 10; var7++) {
                        if (var5.sp_diArr[var7].q_byte != 0 && (var6 == -1 || var6 == var5.sp_diArr[var7].q_byte)) {
                            var6 = var5.sp_diArr[var7].q_byte;
                            var4[var7] = var5.sp_diArr[var7].D;
                        } else {
                            var4[var7] = -1;
                        }
                    }

                    var5.e_void();
                    _u.b();
                    sx.D().Q(var5.sp_diArr);
                }
        }

        super.K(var1, var2);
    }

    public _e() {
        this.t();
        this.su_li = new li(cx.B, 30);
        this.ss_li = new li(cx.dM, 31);
        this.sy_li = new li(cx.G3, 32);
        vo.GU.Z();
    }

    private void M() {
        super.g_li = this.su_li;
        super.J = this.ss_li;
    }

    private void G() {
        super.g_li = _u.QP;
        super.J = null;
    }

    private void e_void() {
        super.g_li = null;
        super.J = null;
    }

    private void H() {
        super.g_li = this.sy_li;
        super.J = null;
    }

    private void k() {
        super.g_li = _u.O;
        super.J = null;
    }

    public final void L() {
        this.s6_boolean = false;
        this.E();
        super.L();
    }

    private void W() {
        if (this.si_int != -1 && this.sb_di.D != -1) {
            if (vo.K) {
                this.K(super.S);
                this.m(this.si_int);
                this.sp_diArr[this.si_int] = this.sb_di;
                this.sb_di = new di((byte)-1, true);
                return;
            }

            this.K(super.S);
            this.m(this.si_int);
            this.sp_diArr[this.si_int] = this.sb_di;
            this.sb_di = new di((byte)-1, true);
        }
    }

    private void R(int var1) {
        this.sp_diArr[var1] = new di((byte)-1, true);
    }

    private void o_void() {
        if (this.sA && this.sg_int == 2) {
            this.sg_int = 0;
            this.sA = false;
            if (this.sb_di.D != -1) {
                this.z();
            }

            this.se_intArr[super.S] = -1;
            vo.W = false;
        }
    }

    private void q() {
        for (int var1 = 0; var1 < 3; var1++) {
            if (this.s0_diArr[var1].D == this.sp_diArr[super.S].D && this.s0_diArr[var1].D != -1) {
                return;
            }
        }

        if (this.sF < 2) {
            this.sF++;
        }

        if (this.sF > 0 && this.sb_di.D != -1) {
            this.z();
        }

        if (this.sF == 2) {
            this.se_intArr[super.S] = 0;
        }
    }

    public final void l() {
        super.l();
        if (!this.sd_boolean && !_u.Q3 && _u.a_boolean && super.g_li != _u.x_li && !this.s5_boolean) {
            int var1;
            if ((var1 = this.o()) == -1) {
                var1 = 10;
            }

            if (vo.r_boolean && this.sb_di.D != -1) {
                vo.r_boolean = false;
                this.sA = true;
            }

            if (vo.r_boolean && vo.S(this.sU - _u.QH / 2, this.sX.X - _u.w_int / 2 - 20, var1 * sx_int, _u.w_int)) {
                vo.r_boolean = false;
                if (this.sb_di.D != -1) {
                    this.q();
                    this.sA = false;
                    return;
                }

                if ((var1 = this.o()) == -1) {
                    var1 = 9;
                } else {
                    var1--;
                }

                int var2 = (vo.u_int - (this.sU - _u.QH / 2)) / sx_int;
                this.sA = true;
                if (var2 <= var1) {
                    super.S = var2;
                }
            }

            if (this.sA) {
                var1 = vo.u();
                int var12 = vo.Z();
                if (vo.W) {
                    int var3 = (vo.u_int - (this.sU - _u.QH / 2)) / sx_int;
                    if (this.sg_int != 2 && var12 > 10) {
                        vo.Gw[2] = true;
                        if (this.se_intArr[super.S] != -1) {
                            this.sg_int = 1;
                        }
                    } else if (this.sg_int == 2 || var12 >= -10) {
                        if (tn.h(var1) > 10) {
                            if (this.sg_int != 2) {
                                for (int var4 = 0; var4 < 3; var4++) {
                                    if (this.s0_diArr[var4].D == this.sp_diArr[super.S].D) {
                                        return;
                                    }
                                }

                                this.sb_di = this.sp_diArr[super.S];
                                this.R(super.S);
                                this.si_int = super.S;
                            }

                            this.sg_int = 2;
                            if (super.S - var3 > 0) {
                                if (this.sb_di.D != -1 && var3 >= 0) {
                                    this.sp_diArr[super.S] = this.sp_diArr[var3];
                                    this.R(var3);
                                    super.S = var3;
                                }
                            } else {
                                int var14;
                                if ((var14 = this.o()) == -1) {
                                    var14 = 9;
                                } else {
                                    var14--;
                                }

                                if (this.sb_di.D != -1 && var3 <= var14) {
                                    this.sp_diArr[super.S] = this.sp_diArr[var3];
                                    this.R(var3);
                                    super.S = var3;
                                }
                            }
                        }
                    } else if (this.sg_int == 1) {
                        this.sA = false;
                        this.sg_int = 0;
                        vo.Gw[8] = true;
                    }

                    this.s(true);
                }

                if (vo.G8) {
                    if (this.sb_di.D != -1) {
                        this.o_void();
                    } else if (tn.h(var1) <= 10 && tn.h(var12) <= 10) {
                        if (this.sF == 1) {
                            this.sF = 2;
                            this.se_intArr[super.S] = -1;
                        } else if (this.sF == 2) {
                            this.sF = 1;
                            this.se_intArr[super.S] = 0;
                        }
                    }

                    this.s(false);
                }
            }

            if (vo.g(2)) {
                this.q();
            } else {
                if (vo.g(8)) {
                    if (this.sF > 0) {
                        this.sF--;
                    }

                    if (this.sF < 2) {
                        this.se_intArr[super.S] = -1;
                    }

                    if (this.sF == 0 && this.sb_di.D == -1) {
                        for (int var13 = 0; var13 < 3; var13++) {
                            if (this.s0_diArr[var13].D == this.sp_diArr[super.S].D) {
                                return;
                            }
                        }

                        this.sb_di = this.sp_diArr[super.S];
                        this.R(super.S);
                        this.si_int = super.S;
                    }

                    this.s(false);
                    return;
                }

                if (vo.g(4)) {
                    if ((var1 = this.o()) == -1) {
                        var1 = 9;
                    } else {
                        var1--;
                    }

                    if (this.sb_di.D != -1) {
                        if (super.S > 0) {
                            this.sp_diArr[super.S] = this.sp_diArr[super.S - 1];
                            this.R(super.S - 1);
                        } else {
                            this.K(0);
                        }
                    }

                    if (super.S > 0) {
                        super.S--;
                    } else {
                        super.S = var1;
                    }

                    this.s(false);
                    return;
                }

                if (!vo.g(6)) {
                    return;
                }

                if ((var1 = this.o()) == -1) {
                    var1 = 9;
                } else {
                    var1--;
                }

                if (this.sb_di.D != -1) {
                    if (super.S < var1) {
                        this.sp_diArr[super.S] = this.sp_diArr[super.S + 1];
                        this.R(super.S + 1);
                    } else {
                        this.m(0);
                    }
                }

                if (super.S < var1) {
                    super.S++;
                } else {
                    super.S = 0;
                }
            }

            this.s(false);
        }
    }

    public final void i() {
        super.i();
        if (!_u.a_boolean && !_u.Q3) {
            this.f();
        } else {
            if (_u.a_boolean && _u.a_boolean && this.sp_diArr != null) {
                for (int var1 = this.sp_diArr.length - 1; var1 >= 0; var1--) {
                    if (this.sp_diArr[var1].Y() == -1) {
                        this.sp_diArr[var1].Q = false;
                    }
                }
            }

            _e var7 = this;
            int var2;
            if (this.s5_boolean && (var2 = _u.Q(this.sQ)) != -1) {
                var2 = _u.I[var2];
                int var3 = sV[var2].e_int;
                var2 = sV[var2].X;
                this.so_ta.e_int = this.so_ta.e_int + (var3 - this.so_ta.e_int) / 2;
                this.so_ta.X = this.so_ta.X + (var2 - this.so_ta.X) / 2;
                if (Math.abs(var3 - this.so_ta.e_int) <= 1 && Math.abs(var2 - this.so_ta.X) <= 1) {
                    var3 = _u.Q(this.sQ);
                    this.sG[var3][this.sn_byteArr[var3]] = new di((byte)this.sI, true);
                    if (this.sQ == GameMidlet.a_m6.Y) {
                        for (int var12 = 0; var12 < 10; var12++) {
                            if (var7.sp_diArr[var12].D == var7.sI) {
                                var7.K(var12);
                                break;
                            }
                        }

                        if (var7.sp_diArr[var7.S].D == -1) {
                            var7.S = var7.o() - 1;
                        }
                    }

                    var7.s5_boolean = false;
                    var7.Z();
                }

                var7.s(false);
            }

            if (this.sl_boolean) {
                var2 = this.sX.e_int + this.s4_int * sx_int;
                int var19 = this.sX.X;
                this.sZ.e_int = this.sZ.e_int + (var2 - this.sZ.e_int) / 2;
                this.sZ.X = this.sZ.X + (var19 - this.sZ.X) / 2;
                if (Math.abs((var2 - this.sZ.e_int) / 2) <= 1 && Math.abs((var19 - this.sZ.X) / 2) <= 1) {
                    this.sp_diArr[this.s4_int] = this.sK;
                    if (S(this.sG[_u.s_byte]) == 3) {
                        if (GameMidlet.a_m6.Y == super.f_int) {
                            this.H();
                        }
                    } else if (GameMidlet.a_m6.Y == super.f_int) {
                        this.G();
                    }

                    if (!this.sL) {
                        this.s();
                        this.A();
                    } else {
                        byte var14 = this.sp_diArr[this.s4_int].D;
                        var7 = this;
                        int[] var20 = new int[6];

                        for (int var4 = 0; var4 < 5; var4++) {
                            var20[var4] = -1;
                        }

                        int var23 = 0;

                        for (int var5 = 0; var5 < 12; var5++) {
                            if (var7.sP[_u.s_byte][var5] != -1) {
                                var20[var23] = var7.sP[_u.s_byte][var5];
                                var23++;
                            } else {
                                var23 = 0;
                                var20[5] = var14;
                                D(var20);
                                if (E(var20) || c(var20)) {
                                    var7.o_void();
                                    sx.D().P(var20);
                                    break;
                                }

                                for (int var6 = 0; var6 < 6; var6++) {
                                    var20[var6] = -1;
                                }
                            }
                        }
                    }

                    this.s4_int = 0;
                    this.sl_boolean = false;
                    this.sZ = new ta(vo.f_int, vo.V, 3);
                    this.s(false);
                }
            }

            if (this.s2_boolean) {
                var2 = _u.Q(super.f_int);
                int var21 = (_u.l_taArr[_u.I[var2]].e_int - this.sD.Y) / 2;
                var2 = (_u.l_taArr[_u.I[var2]].X - this.sD.k_int) / 2;
                this.sD.Y += var21;
                this.sD.k_int += var2;
                if (Math.abs(var21) <= 1 && Math.abs(var2) <= 1) {
                    this.s2_boolean = false;
                }
            }

            var7 = this;
            _u.W = (long)((int)((long)vo.I() - _u.r_long));
            if ((long)_u.QL - _u.W < 0L) {
                if (super.g_li == this.su_li && super.J == this.ss_li) {
                    this.y();
                    this.e_void();
                } else if (super.g_li != _u.QP) {
                    if (super.g_li == this.sy_li) {
                        this.W();
                        this.sy_li.r();
                    }
                } else {
                    int var17 = 0;

                    for (int var22 = 1; var22 < 10; var22++) {
                        if (var7.sp_diArr[var22].q_byte == 0 && var7.sp_diArr[var22].D > var7.sp_diArr[var17].D) {
                            var17 = var22;
                        }
                    }

                    var7.W();
                    sx.D().c(var7.sp_diArr[var17].D);
                }
            }
        }
    }

    private void s(boolean var1) {
        if (!var1) {
            int var2;
            if ((var2 = this.o()) == -1) {
                var2 = 10;
            }

            if (vo.K && _u.a_boolean && var2 != 0 && (sx_int = (vo.N - _u.QH / 2) / var2) > _u.QH / 3 << 1) {
                sx_int = _u.QH / 3 << 1;
            }

            if ((sM = sx_int) > _u.QH / 4) {
                sM = _u.QH / 4;
            }

            if (vo.N < 160) {
                sM = 10;
            }

            this.sU = (vo.N - (sx_int * var2 + (_u.QH - sx_int)) >> 1) + _u.QH / 2;
            if (this.sU < _u.QH / 2) {
                this.sU = _u.QH / 2;
            }
        }

        for (int var4 = 0; var4 < 10; var4++) {
            int var3 = 0;
            if (this.se_intArr[var4] == 0) {
                var3 = 10 * (vo.O + 1);
            }

            this.sp_diArr[var4].N = this.sU + var4 * sx_int;
            this.sp_diArr[var4].J = this.sX.X - var3;
            if (var1) {
                this.sp_diArr[var4].Y = this.sp_diArr[var4].N;
                this.sp_diArr[var4].k_int = this.sp_diArr[var4].J;
            }
        }
    }

    private void z() {
        byte var1 = -1;

        for (int var2 = 0; var2 < 3; var2++) {
            if (this.sb_di.q_byte == this.s0_diArr[var2].q_byte) {
                var1 = this.s0_diArr[var2].D;
            }
        }

        this.sp_diArr[super.S] = this.sb_di;
        if (var1 != -1) {
            if (!this.e(super.S)) {
                this.sb_di = this.sp_diArr[super.S];
                this.R(super.S);
                this.W();
                return;
            }

            this.R(super.S);
        }

        if (this.sb_di.q_byte == 0
            || (super.S <= 0 || this.sp_diArr[super.S - 1].q_byte != this.sb_di.q_byte)
                && (super.S >= 9 || this.sp_diArr[super.S + 1].q_byte != this.sb_di.q_byte)) {
            if (var1 != -1 && this.sb_di.q_byte != 0) {
                if (var1 != -1) {
                    this.s9_int = -1;
                    if (this.si_int != super.S) {
                        this.H(this.sb_di, var1);
                        return;
                    }
                }
            } else {
                if (super.S < 9) {
                    for (int var7 = 0; var7 < 3; var7++) {
                        if (this.s0_diArr[var7].q_byte != 0 && this.sp_diArr[super.S + 1].q_byte == this.s0_diArr[var7].q_byte) {
                            int[] var5 = new int[10];
                            boolean var3 = false;

                            for (int var4 = 0; var4 < 10; var4++) {
                                if (this.sp_diArr[var4].q_byte == this.s0_diArr[var7].q_byte) {
                                    var5[var4] = this.sp_diArr[var4].D;
                                } else {
                                    var5[var4] = -1;
                                    if (!var3) {
                                        var3 = true;
                                        var5[var4] = this.sb_di.D;
                                    }
                                }
                            }

                            int[] var10;
                            if (!c(var10 = D(var5)) && !E(var10)) {
                                this.W();
                                return;
                            }

                            this.s9_int = this.sb_di.q_byte;
                            this.sb_di.q_byte = this.s0_diArr[var7].q_byte;
                            this.sp_diArr[super.S] = this.sb_di;
                            if (this.si_int != super.S) {
                                this.H(this.s0_diArr[var7], this.s0_diArr[var7].D);
                            }

                            return;
                        }
                    }
                }

                _e var8 = this;
                int var6 = 0;

                int var9;
                while (true) {
                    if (var6 >= 10) {
                        var9 = -1;
                        break;
                    }

                    if (var8.sp_diArr[var6].D == -1) {
                        var9 = var6;
                        break;
                    }

                    if (var8.H_boolean(var8.sp_diArr[var6].q_byte)) {
                        var9 = var6;
                        break;
                    }

                    var6++;
                }

                if (super.S < var9 || var9 == -1) {
                    this.sp_diArr[super.S] = this.sb_di;
                    this.sb_di = new di((byte)-1, true);
                    if (this.si_int != super.S) {
                        this.sp_diArr[super.S].q_byte = 0;
                        this.s();
                        this.A();
                    }

                    return;
                }

                this.W();
            }
        } else {
            this.sp_diArr[super.S] = this.sb_di;
            this.sb_di = new di((byte)-1, true);
        }
    }

    private void H(di var1, int var2) {
        this.o_void();
        this.sd_boolean = true;
        int[] var3 = new int[5];

        for (int var4 = 0; var4 < 5; var4++) {
            var3[var4] = -1;
        }

        int[] var12 = new int[6];

        for (int var5 = 0; var5 < 6; var5++) {
            var12[var5] = -1;
        }

        int var13 = 0;

        for (int var6 = 0; var6 < 10; var6++) {
            if (this.sp_diArr[var6].q_byte == var1.q_byte) {
                var12[var13] = this.sp_diArr[var6].D;
                var13++;
            }
        }

        if (var12[5] != -1) {
            D(var12);
            int var15 = 0;

            for (int var7 = 0; var7 < var12.length; var7++) {
                if (var12[var7] == var2) {
                    var15 = var7;
                }
            }

            int var14 = 0;
            if (var15 < 3) {
                for (int var19 = 0; var19 < var12.length; var19++) {
                    if (var19 > 2) {
                        for (int var9 = 0; var9 < 10; var9++) {
                            if (var12[var19] == this.sp_diArr[var9].D) {
                                this.sp_diArr[var9].q_byte = 0;
                            }
                        }
                    } else {
                        var3[var14] = var12[var19];
                        var14++;

                        for (int var8 = 0; var8 < 10; var8++) {
                            if (var12[var19] == this.sp_diArr[var8].D) {
                                di var16 = this.sp_diArr[var8];
                                this.K(var8);
                                this.sp_diArr[this.o()] = var16;
                            }
                        }
                    }
                }
            } else {
                for (int var20 = 0; var20 < var12.length; var20++) {
                    if (var20 < 3) {
                        for (int var11 = 0; var11 < 10; var11++) {
                            if (var12[var20] == this.sp_diArr[var11].D) {
                                this.sp_diArr[var11].q_byte = 0;
                            }
                        }
                    } else {
                        var3[var14] = var12[var20];
                        var14++;

                        for (int var10 = 0; var10 < 10; var10++) {
                            if (var12[var20] == this.sp_diArr[var10].D) {
                                di var17 = this.sp_diArr[var10];
                                this.K(var10);
                                this.sp_diArr[this.o()] = var17;
                            }
                        }
                    }
                }
            }
        } else {
            int var18 = 0;

            for (int var21 = 0; var21 < 10; var21++) {
                if (this.sp_diArr[var21].q_byte == var1.q_byte) {
                    var3[var18] = this.sp_diArr[var21].D;
                    var18++;
                }
            }
        }

        D(var3);
        sx.D().M(var3, var2);
    }

    public final void c(byte var1) {
        this.o_void();
        this.sd_boolean = false;
        if (var1 == 0) {
            if (this.s9_int == -1) {
                this.sp_diArr[super.S] = this.sb_di;
                this.sp_diArr[super.S].q_byte = 0;
                this.sb_di = new di((byte)-1, true);
                if (this.si_int != super.S) {
                    this.s();
                    this.A();
                }

                this.si_int = -1;
            } else if (this.s9_int >= 0) {
                this.sb_di = new di((byte)-1, true);
                if (this.si_int != super.S) {
                    this.sp_diArr[super.S].q_byte = 0;
                    this.s();
                    this.A();
                }
            }
        } else if (this.s9_int == -1) {
            this.R(super.S);
            this.W();
        } else if (this.s9_int >= 0) {
            this.R(super.S);
            this.W();
            this.sp_diArr[this.si_int].q_byte = (byte)this.s9_int;
        }

        this.s9_int = -2;
        this.s(false);
    }

    private void m(int var1) {
        for (int var2 = 9; var2 > var1; var2--) {
            this.sp_diArr[var2] = this.sp_diArr[var2 - 1];
        }

        this.R(var1);
    }

    private void K(int var1) {
        for (int var2 = var1; var2 < 9; var2++) {
            this.sp_diArr[var2] = this.sp_diArr[var2 + 1];
        }

        this.R(9);
        this.se_intArr[var1] = -1;
    }

    public final void y(Graphics var1) {
        this.v(var1);
        super.y(var1);
    }

    public final void R(Graphics var1) {
        int var2 = _9.j_int;
        if (_u.a_boolean || _u.Q3) {
            var2 = 1;
        }

        for (int var3 = 0; var3 < _u.q_int; var3++) {
            m6 var4;
            if ((var4 = (m6)_u.QS.elementAt(var3)).Y != -1) {
                if (var4.Y != GameMidlet.a_m6.Y || !_u.a_boolean) {
                    var4.B(var1, var4.H * var2, var4.G * var2, false);
                }

                var4.d(var1, var4.H * var2, var4.G * var2);
                _u.F(var1, var4.H * var2, (var4.G - 50) * var2 - 10 * (var2 - 1), var4);
            }
        }
    }

    public final void v(Graphics var1) {
        super.v(var1);
        this.R(var1);
        long var2;
        if (_u.a_boolean && !_u.Qh && (var2 = (long)_u.QL - _u.W) > 0L && sj_taArr != null && sj_taArr[0] != null) {
            vo.h_mr.R(var1, String.valueOf(var2), vo.f_int, sj_taArr[0].X + _9.N + 10, 2);
        }

        if (_u.a_boolean) {
            Graphics var3 = var1;
            _e var7 = this;

            for (int var4 = 0; var4 < 4; var4++) {
                m6 var5;
                if ((var5 = (m6)_u.QS.elementAt(var4)).Y != -1 && (vo.N >= 160 || var5.Y == var7.f_int)) {
                    int var6 = _u.Q(var7.f_int);
                    if (var4 != var6 || vo.v_int % 20 > 5 && var4 == var6 || var7.s6_boolean) {
                        vo.p_mr.R(var3, var5.R() + " " + cx.C(), sj_taArr[_u.I[var4]].e_int, sj_taArr[_u.I[var4]].X, sj_taArr[_u.I[var4]].A);
                    }
                }
            }

            this.G(var1);
            if (this.sl_boolean) {
                this.sK.Y = this.sZ.e_int;
                this.sK.k_int = this.sZ.X;
                if (vo.N > 176) {
                    this.sK.C(var1);
                } else {
                    this.sK.J(var1, false);
                }
            }

            if (this.s2_boolean) {
                if (vo.N > 176) {
                    this.sD.C(var1);
                } else {
                    this.sD.J(var1, false);
                }
            }

            if (this.s5_boolean) {
                di var8;
                (var8 = new di((byte)this.sI, true)).Y = this.so_ta.e_int;
                var8.k_int = this.so_ta.X;
                if (vo.N > 176) {
                    var8.C(var1);
                } else {
                    var8.J(var1, false);
                }
            }

            if (vo.O == 0 && super.S != -1 && !_u.Q3 && !this.s6_boolean) {
                if (this.sR == 4) {
                    this.sS.X += 2;
                }

                if (this.sR == 8) {
                    this.sS.X -= 2;
                    this.sR = 0;
                }

                this.sR++;
                int var9 = 0;
                if (this.se_intArr[super.S] == 0) {
                    var9 = 10 * (vo.O + 1);
                }

                if (this.sb_di.D != -1) {
                    var9 = -10;
                }

                if (this.sp_diArr[super.S] != null) {
                    _w.S().wt_t.H(0, this.sU - _u.QH / 2 + super.S * sx_int + _w.S().wt_t.G / 2, this.sX.X - _u.w_int / 2 - 4 - var9, 0, 33, var1);
                }
            }

            if (!this.s6_boolean) {
                int var10 = _u.Q(this.sW);
                var1.drawImage(_u.P, sj_taArr[_u.I[var10]].e_int, sj_taArr[_u.I[var10]].X - 8, 3);
            }
        }

        _u.f(var1);
    }

    private void G(Graphics var1) {
        this.sY = new di((byte)-1, true);
        int var3 = sM;
        boolean var2 = false;
        if (sM <= 12 && vo.N > 200) {
            var3 = 20;
        }

        byte var4 = 2;
        if (vo.O == 0 && vo.N > 200) {
            var4 = 1;
        }

        Graphics var5 = var1;
        _e var6 = this;
        int var7 = sM;
        if (sM <= 12 && vo.N > 200) {
            var7 = 20;
        }

        if (!this.s6_boolean) {
            for (int var8 = 0; var8 < 4; var8++) {
                m6 var9;
                if ((var9 = (m6)_u.QS.elementAt(var8)) != null && var9.Y != -1) {
                    int var20 = 3;
                    if (var6.sG[var8] != null) {
                        for (int var10 = 0; var10 < 4; var10++) {
                            if (var6.sG[var8][var10] == null) {
                                var20 = var10;
                                break;
                            }
                        }
                    }

                    if (_u.I[var8] != 0 && _u.I[var8] != 2) {
                        for (int var36 = 0; var36 < 4 && var6.sG[var8][var36] != null; var36++) {
                            var6.sG[var8][var36].Y = sV[_u.I[var8]].e_int;
                            var6.sG[var8][var36].k_int = sV[_u.I[var8]].X + (var36 * var7 << 1) - (var20 * var7 << 1) / 2;
                            if (vo.N > 176) {
                                var6.sG[var8][var36].C(var5);
                            } else {
                                var6.sG[var8][var36].J(var5, true);
                            }
                        }
                    } else {
                        for (int var35 = 0; var35 < 4 && var6.sG[var8] != null && var6.sG[var8][var35] != null; var35++) {
                            var6.sG[var8][var35].Y = sV[_u.I[var8]].e_int + var35 * sM - (var20 * sM + (_u.QH - sM)) / 2 + _u.QH / 2;
                            var6.sG[var8][var35].k_int = sV[_u.I[var8]].X;
                            if (_u.I[var8] == 2) {
                                if (vo.N > 176) {
                                    if (var35 >= 3 || var6.sG[var8][var35 + 1] == null) {
                                        var6.sG[var8][var35].C(var5);
                                    } else if (sx_int > 13) {
                                        var6.sG[var8][var35].C(var5);
                                    } else {
                                        var6.sG[var8][var35].C(var5);
                                    }
                                } else {
                                    var6.sG[var8][var35].J(var5, false);
                                }
                            } else if (vo.N > 176) {
                                var6.sG[var8][var35].Y = sV[_u.I[var8]].e_int - var35 * sM + (var6.s__intArr[var8] * sM + (_u.QH - sM)) / 2 - _u.QH / 2;
                                var6.sG[var8][var35].C(var5);
                            } else {
                                var6.sG[var8][var35].J(var5, false);
                            }
                        }
                    }
                }
            }
        }

        for (int var13 = 0; var13 < 4; var13++) {
            m6 var21;
            if ((var21 = (m6)_u.QS.elementAt(var13)) != null && var21.Y != -1) {
                if (_u.I[var13] == 1 || _u.I[var13] == 3) {
                    for (int var22 = 0; var22 < 11 && this.s3_intArr2[var13][var22] != -1; var22++) {
                        this.sY = new di((byte)this.s3_intArr2[var13][var22], true);
                        this.sY.Y = sV[_u.I[var13]].e_int;
                        this.sY.k_int = sV[_u.I[var13]].X + var22 * (var3 << 1) - this.sO[var13] * (var3 << 1) / 2;
                        if (vo.N > 176) {
                            this.sY.C(var1);
                        } else {
                            this.sY.J(var1, true);
                        }
                    }
                }

                if (_u.I[var13] == 0) {
                    for (int var23 = 0; var23 < 11 && this.s3_intArr2[var13][var23] != -1; var23++) {
                        this.sY = new di((byte)this.s3_intArr2[var13][var23], true);
                        this.sY.Y = sV[_u.I[var13]].e_int - var23 * sM + (this.sO[var13] * sM + (_u.QH - sM)) / 2 - _u.QH / 2;
                        this.sY.k_int = sV[_u.I[var13]].X;
                        if (vo.N > 176) {
                            this.sY.C(var1);
                        } else {
                            this.sY.Y = sV[_u.I[var13]].e_int + var23 * sM - (this.sO[var13] * sM + (_u.QH - sM)) / 2 + _u.QH / 2;
                            this.sY.J(var1, false);
                        }
                    }
                }
            }
        }

        for (int var14 = 0; var14 < 4; var14++) {
            m6 var24;
            if ((var24 = (m6)_u.QS.elementAt(var14)) != null && var24.Y != -1) {
                if (_u.I[var14] == 1) {
                    for (int var26 = 0; var26 < 3 && this.sv_intArr2[var14][var26] != -1; var26++) {
                        di var38;
                        (var38 = new di((byte)this.sv_intArr2[var14][var26], true)).Y = s8_taArr[_u.I[var14]].e_int;
                        var38.k_int = s8_taArr[_u.I[var14]].X + var26 * (var3 << 1) - this.sm_intArr[var14] * (var3 << 1) / 2;
                        var38.q_byte = 1;
                        if (vo.N > 176) {
                            var38.C(var1);
                        } else {
                            var38.J(var1, true);
                        }

                        this.v(1, var38.Y, var38.k_int, var1);
                    }
                } else if (_u.I[var14] == 0) {
                    for (int var25 = 0; var25 < 3 && this.sv_intArr2[var14][var25] != -1; var25++) {
                        di var37;
                        (var37 = new di((byte)this.sv_intArr2[var14][var25], true)).k_int = s8_taArr[_u.I[var14]].X;
                        var37.Y = s8_taArr[_u.I[var14]].e_int + var25 * sM - (this.sm_intArr[var14] * sM + (_u.QH - sM)) / 2 + _u.QH / 2;
                        var37.q_byte = 1;
                        if (vo.N > 176) {
                            var37.C(var1);
                        } else {
                            var37.J(var1, false);
                        }

                        this.v(1, var37.Y, var37.k_int, var1);
                    }
                }
            }
        }

        for (int var15 = 0; var15 < 4; var15++) {
            if (_u.I[var15] == 1) {
                for (int var27 = 0; var27 < 12 && this.sP[var15][0] != -1; var27++) {
                    if (this.sP[var15][var27] != -1) {
                        this.sY = new di((byte)this.sP[var15][var27], true);
                        this.sY.Y = s8_taArr[_u.I[var15]].e_int;
                        if (vo.N > 176) {
                            this.sY.k_int = s8_taArr[_u.I[var15]].X + var27 * var3 * var4 - this.sH[var15] * var3 * var4 / 2;
                            this.sY.C(var1);
                        } else {
                            this.sY.k_int = s8_taArr[_u.I[var15]].X + var27 * var3 - this.sH[var15] * var3 / 2;
                            this.sY.J(var1, true);
                        }
                    }
                }
            } else if (_u.I[var15] == 0) {
                if (this.sP[var15][0] == -1) {
                    break;
                }

                for (int var28 = 0; var28 < 12; var28++) {
                    if (this.sP[var15][var28] != -1) {
                        this.sY = new di((byte)this.sP[var15][var28], true);
                        this.sY.Y = s8_taArr[_u.I[var15]].e_int - var28 * sM + (this.sH[var15] * sM + (_u.QH - sM)) / 2 - _u.QH / 2;
                        this.sY.k_int = s8_taArr[_u.I[var15]].X;
                        if (vo.N > 176) {
                            this.sY.C(var1);
                        }
                    }
                }
            }
        }

        for (int var16 = 0; var16 < 4; var16++) {
            m6 var29;
            if ((var29 = (m6)_u.QS.elementAt(var16)) != null && var29.Y != -1 && _u.I[var16] == 3) {
                for (int var30 = 0; var30 < 3 && this.sv_intArr2[var16][var30] != -1; var30++) {
                    di var39;
                    (var39 = new di((byte)this.sv_intArr2[var16][var30], true)).q_byte = 1;
                    var39.Y = s8_taArr[_u.I[var16]].e_int;
                    var39.k_int = s8_taArr[_u.I[var16]].X + var30 * (var3 << 1) - this.sm_intArr[var16] * (var3 << 1) / 2;
                    if (vo.N > 176) {
                        var39.C(var1);
                    } else {
                        var39.J(var1, true);
                    }

                    this.v(1, var39.Y, var39.k_int, var1);
                }
            }
        }

        for (int var17 = 0; var17 < 4; var17++) {
            m6 var31;
            if ((var31 = (m6)_u.QS.elementAt(var17)) != null && var31.Y != -1 && _u.I[var17] == 3) {
                for (int var32 = 0; var32 < 12 && this.sP[var17][0] != -1; var32++) {
                    if (this.sP[var17][var32] != -1) {
                        this.sY = new di((byte)this.sP[var17][var32], true);
                        this.sY.Y = s8_taArr[_u.I[var17]].e_int;
                        if (vo.N > 176) {
                            this.sY.k_int = s8_taArr[_u.I[var17]].X + var32 * var3 * var4 - this.sH[var17] * var3 * var4 / 2;
                            this.sY.C(var1);
                        } else {
                            this.sY.k_int = s8_taArr[_u.I[var17]].X + var32 * var3 - this.sH[var17] * var3 / 2;
                            this.sY.J(var1, true);
                        }
                    }
                }
            }
        }

        for (int var18 = 0; var18 < 4; var18++) {
            if (_u.I[var18] == 2) {
                for (int var33 = 0; var33 < 12 && this.sP[var18][0] != -1; var33++) {
                    if (this.sP[var18][var33] != -1) {
                        this.sY = new di((byte)this.sP[var18][var33], true);
                        this.sY.Y = s8_taArr[_u.I[var18]].e_int + var33 * sM - (this.sH[var18] * sM + (_u.QH - sM)) / 2 + _u.QH / 2;
                        this.sY.k_int = s8_taArr[_u.I[var18]].X;
                        if (vo.N > 176) {
                            if (var33 >= 11 || this.sP[var18][var33 + 1] == -1) {
                                this.sY.C(var1);
                            } else if (sx_int > 13) {
                                this.sY.C(var1);
                            } else {
                                this.sY.C(var1);
                            }
                        } else {
                            this.sY.J(var1, false);
                        }
                    }
                }
            }
        }

        var5 = var1;
        var6 = this;

        for (int var19 = 0; var19 < 10; var19++) {
            byte var34 = 0;
            if (var6.sp_diArr[var19] != null && var6.sp_diArr[var19].D != -1) {
                if (var6.se_intArr[var19] == 0) {
                    var34 = 5;
                }

                var6.sk_di = new di((byte)-1, true);
                var6.sk_di.Y = var6.sp_diArr[var19].Y;
                var6.sk_di.k_int = var6.sp_diArr[var19].k_int;
                if (!var6.sp_diArr[var19].Q) {
                    var6.sk_di = var6.sp_diArr[var19];
                }

                if (vo.N > 176) {
                    if (var34 == 0 && var19 < 9 && var6.sp_diArr[var19 + 1].D != -1 && var19 != var6.S) {
                        if (sx_int <= 14 && var6.sp_diArr[var19 + 1].Y == var6.sp_diArr[var19 + 1].N) {
                            var6.sk_di.c(var5);
                        } else {
                            var6.sk_di.u(var5);
                        }

                        if (var6.sp_diArr[var19].q_byte != 0) {
                            var6.v(var6.sp_diArr[var19].q_byte, var6.sp_diArr[var19].Y, var6.sp_diArr[var19].k_int, var5);
                        }
                    } else {
                        var6.sk_di.C(var5);
                        if (var6.sp_diArr[var19].q_byte != 0) {
                            var6.v(var6.sp_diArr[var19].q_byte, var6.sp_diArr[var19].Y, var6.sp_diArr[var19].k_int, var5);
                        }
                    }
                } else {
                    var6.sk_di.J(var5, false);
                    if (var6.sp_diArr[var19].q_byte != 0) {
                        var6.v(var6.sp_diArr[var19].q_byte, var6.sp_diArr[var19].Y, var6.sp_diArr[var19].k_int, var5);
                    }
                }
            }

            if (var19 == var6.S && var6.sb_di.D != -1) {
                var6.sb_di.Y = var6.sU + var6.S * sx_int;
                var6.sb_di.k_int = var6.sX.X + (var6.sA ? -5 : 10);
                if (vo.N > 176) {
                    if (var6.S < 9) {
                        if (var6.sp_diArr[var6.S + 1].D != -1 && !vo.K) {
                            var6.sb_di.c(var5);
                        } else {
                            var6.sb_di.C(var5);
                        }
                    } else {
                        var6.sb_di.C(var5);
                    }
                } else {
                    var6.sb_di.J(var5, false);
                }

                if (vo.v_int % 10 > 6 && _9.j_int == 1 && vo.O == 0) {
                    w1.j_t.L(0, var6.sb_di.Y - 40, var6.sb_di.k_int - 30, 0, var5);
                    w1.j_t.L(0, var6.sb_di.Y - 10, var6.sb_di.k_int - 30, 3, var5);
                }
            }
        }
    }

    private void v(int var1, int var2, int var3, Graphics var4) {
        int var5 = 0;
        switch (var1) {
            case 1:
            case 4:
                var5 = 473848;
                break;
            case 2:
            case 5:
                var5 = 517368;
                break;
            case 3:
            case 6:
                var5 = 522270;
        }

        var4.setColor(var5);
        var4.fillRect(var2 - _u.QH / 2 + 2, var3 - _u.w_int / 2 + 22, 7, 2);
    }

    private void A() {
        this.sN = 3;
        _e var1 = this;

        label147:
        for (int var2 = 0; var2 < 8 && !var1.H_boolean(var1.sp_diArr[var2].q_byte); var2++) {
            int[] var3 = new int[6];

            for (int var4 = 0; var4 < 6; var4++) {
                var3[var4] = -1;
            }

            for (int var11 = 0; var11 < 3; var11++) {
                if (var1.sp_diArr[var2 + var11].q_byte != 0) {
                    break label147;
                }

                var3[var11] = var1.sp_diArr[var2 + var11].D;
            }

            if (E(var3) || c(var3)) {
                var1.sN++;

                for (int var12 = 0; var12 < 3; var12++) {
                    var1.sp_diArr[var2 + var12].q_byte = (byte)var1.sN;
                }

                var2 += 2;
            }
        }

        for (int var9 = 0; var9 < 10; var9++) {
            if (!this.H_boolean(this.sp_diArr[var9].q_byte) && this.sp_diArr[var9].q_byte == 0 && this.sp_diArr[var9].D != -1) {
                int var10 = var9;
                var1 = this;
                if (this.sp_diArr[var9].q_byte == 0 && this.sp_diArr[var9].D != -1) {
                    int var13 = 0;
                    int var5 = 0;
                    if (var9 > 0 && this.sp_diArr[var9 - 1].q_byte != 0 && this.sp_diArr[var9 - 1].D != -1) {
                        int[] var6 = new int[10];

                        for (int var7 = 0; var7 < 10; var7++) {
                            if (var1.sp_diArr[var7].q_byte == var1.sp_diArr[var10 - 1].q_byte) {
                                var6[var7] = var1.sp_diArr[var7].D;
                                var13 += var6[var7] / 4 + 1;
                            } else {
                                var6[var7] = -1;
                            }
                        }

                        int[] var17;
                        (var17 = D(var6))[9] = var1.sp_diArr[var10].D;
                        if (!E(var6 = D(var17)) && !c(var6)) {
                            var13 = 0;
                        }
                    }

                    if (var10 < 9
                        && (var10 == 0 || var10 != 0 && var1.sp_diArr[var10 + 1].q_byte != var1.sp_diArr[var10 - 1].q_byte)
                        && var1.sp_diArr[var10 + 1].q_byte != 0
                        && var1.sp_diArr[var10 + 1].D != -1) {
                        int[] var15 = new int[10];

                        for (int var18 = 0; var18 < 10; var18++) {
                            if (var1.sp_diArr[var18].q_byte == var1.sp_diArr[var10 + 1].q_byte) {
                                var15[var18] = var1.sp_diArr[var18].D;
                                var5 += var15[var18] / 4 + 1;
                            } else {
                                var15[var18] = -1;
                            }
                        }

                        int[] var19;
                        (var19 = D(var15))[9] = var1.sp_diArr[var10].D;
                        if (!E(var15 = D(var19)) && !c(var15)) {
                            var5 = 0;
                        }
                    }

                    if (var13 < var5) {
                        var1.sp_diArr[var10].q_byte = var1.sp_diArr[var10 + 1].q_byte;
                    } else if (var13 > 0) {
                        var1.sp_diArr[var10].q_byte = var1.sp_diArr[var10 - 1].q_byte;
                    }
                }
            }
        }

        if (this.sT + (this.sN - 3) == 3) {
            super.g_li = this.sy_li;
        }
    }

    private void s() {
        byte var1 = 0;

        for (int var2 = 0; var2 < 10; var2++) {
            if (this.H_boolean(this.sp_diArr[var2].q_byte)) {
                return;
            }

            if (this.sp_diArr[var2].q_byte != 0 && var1 != this.sp_diArr[var2].q_byte) {
                var1 = this.sp_diArr[var2].q_byte;
                this.sN--;
            }

            this.sp_diArr[var2].q_byte = 0;
        }
    }

    private boolean H_boolean(int var1) {
        for (int var2 = 0; var2 < 3; var2++) {
            if (this.s0_diArr[var2].q_byte == 0) {
                return false;
            }

            if (this.s0_diArr[var2].q_byte == var1) {
                return true;
            }
        }

        return false;
    }

    public final void z(byte var1, Vector var2, int var3, int var4) {
        super.C();
        this.T();
        this.t();
        _u.r_long = (long)vo.I();
        super.f_int = var3;
        this.sQ = super.f_int;
        _u.QL = var1;
        this.sW = var4;
        _u.a_boolean = true;
        int var1i = var2.size(); // bytecode reuses the byte parameter slot as an int

        for (int var6 = 0; var6 < var1i; var6++) {
            di var7 = (di)var2.elementAt(var6);
            this.sp_diArr[var6] = new di(var7.D, true);
            this.sp_diArr[var6].Y = vo.f_int;
            this.sp_diArr[var6].k_int = vo.V;
            this.sp_diArr[var6].Q = true;
        }

        D(this.sp_diArr);
        this.A();
        if (super.f_int != GameMidlet.a_m6.Y) {
            this.e_void();
        }

        this.O();
        this.s(false);
    }

    public final void U() {
        this.o_void();
        super.U();
        this.W();
        int var1 = 0;
        int var2 = -1;

        for (int var3 = 0; var3 < 10; var3++) {
            if (this.se_intArr[var3] == 0) {
                var1++;
                var2 = var3;
            }
        }

        if (var1 > 1) {
            vo.I(cx.de_String);
        } else if (var2 == -1) {
            vo.I(cx.BY);
        } else {
            boolean var4;
            if (this.sp_diArr[var2].q_byte != 0 && !this.e(var2)) {
                vo.I(cx.Bg);
                var4 = false;
            } else {
                var4 = true;
            }

            if (var4) {
                this.e_void();
                _u.b();
                sx.D().c(this.sp_diArr[var2].D);
            }
        }
    }

    public final void D(int var1, int var2, int var3, byte var4) {
        if (var3 == -1) {
            this.G();
            vo.I(cx.d__String);
        } else {
            if (var1 == GameMidlet.a_m6.Y) {
                this.o_void();
            }

            this.e_void();
            _u.r_long = (long)vo.I();
            int var5;
            if ((var5 = _u.Q(var2)) != -1) {
                this.so_ta.e_int = _u.l_taArr[_u.I[var5]].e_int;
                if (var2 == GameMidlet.a_m6.Y) {
                    this.so_ta.e_int = this.sX.e_int + super.S * sx_int;
                }

                if (var1 == GameMidlet.a_m6.Y) {
                    if (S(this.sG[_u.s_byte]) != -1 && S(this.sG[_u.s_byte]) <= 3) {
                        this.M();
                    }

                    this.s();
                    this.A();
                }

                this.so_ta.X = _u.l_taArr[_u.I[var5]].X;
                this.sI = var3;
                super.f_int = var1;
                this.sQ = var2;
                this.sn_byteArr[var5] = var4;
                this.s5_boolean = true;
                this.s__intArr[var5]++;
            }
        }
    }

    public final void v(int var1, int var2) {
        if (_u.Q(var1) != -1) {
            this.sW = var2;
            if (var1 == GameMidlet.a_m6.Y && super.f_int != var1) {
                this.M();
                this.s(false);
            }

            super.f_int = var1;
            _u.r_long = (long)vo.I();
        }
    }

    private void Z() {
        for (int var1 = 0; var1 < this.se_intArr.length; var1++) {
            this.se_intArr[var1] = -1;
        }
    }

    public final void Y(boolean var1, int[] var2, boolean var3, int var4) {
        int var5 = _u.Q(var4);
        if (!var1) {
            vo.I(cx.Jm);
        } else {
            if (var4 == GameMidlet.a_m6.Y) {
                this.o_void();
            }

            this.Z();
            this.sw_boolean = var3;
            int var6 = 1;

            for (int var8 = 0; var8 < this.sP[var5].length; var8++) {
                if (this.sP[var5][var8] == -1) {
                    if (var6 == 1) {
                        var6 = var8;
                        break;
                    }

                    var6 = 1;
                } else {
                    var6 = 0;
                }
            }

            for (int var9 = var6; var9 < var2.length; var9++) {
                if (var2[var9 - var6] != -1) {
                    this.sP[var5][var9] = var2[var9 - var6];
                }
            }

            if (GameMidlet.a_m6.Y == var4) {
                this.sL = true;

                for (int var10 = 0; var10 < 10; var10++) {
                    for (int var7 = 0; var7 < var2.length; var7++) {
                        if (this.sp_diArr[var10].D == var2[var7]) {
                            this.R(var10);
                            break;
                        }
                    }
                }

                this.G();
                this.sp_diArr = D(this.sp_diArr);
                if (this.sp_diArr[super.S].D == -1) {
                    super.S = this.o() - 1;
                }

                this.s(false);
            }

            if (this.sw_boolean) {
                this.s6_boolean = true;
                this.k();
            }

            this.sH[var5] = 0;

            for (int var11 = 0; var11 < this.sP[var5].length; var11++) {
                if (this.sP[var5][var11] != -1) {
                    this.sH[var5]++;
                }
            }
        }
    }

    public final void l(int[] var1, int[][] var2) {
        this.o_void();
        int var3 = 1000;

        for (int var4 = 0; var4 < 4; var4++) {
            if (var1[var4] >= 0 && var1[var4] < var3) {
                var3 = var1[var4];
                this.sE = var4;
            }

            this.sc_intArr[var4] = var1[var4];
        }

        this.s3_intArr2 = var2;

        for (int var6 = 0; var6 < 4; var6++) {
            this.sO[var6] = (byte)Y(var2[var6]);
        }

        this.s6_boolean = true;
        this.k();

        for (int var7 = 0; var7 < 4; var7++) {
            m6 var5;
            if ((var5 = (m6)_u.QS.elementAt(var7)) != null && var5.Y != -1 && this.sc_intArr[var7] != -1) {
                if (this.sc_intArr[var7] == -2) {
                    _u.p(var5.Y, cx.J6);
                } else if (var7 == this.sE) {
                    _u.p(var5.Y, cx.BE);
                } else {
                    _u.p(var5.Y, cx.Ge);
                }

                var5.g_boolean = false;
            }
        }

        GameMidlet.a_m6.g_boolean = false;
        this.s(false);
    }

    public final void u() {
        this.s6_boolean = true;
        this.k();
        if (!_u.Q3) {
            this.sE = _u.s_byte;
            _u.p(((m6)_u.QS.elementAt(this.sE)).Y, cx.BE);
        }

        _u.a_boolean = true;
    }

    public final void t(int var1) {
        this.s6_boolean = true;
        this.k();
        this.sE = var1;
        this.sw_boolean = true;
        _u.p(this.sE, cx.BG);
        _u.p(this.sQ, cx.Jj);
    }

    private boolean e(int var1) {
        int var2 = -1;

        for (int var3 = 0; var3 < 3; var3++) {
            if (this.s0_diArr[var3].q_byte != 0 && this.s0_diArr[var3].q_byte == this.sp_diArr[var1].q_byte) {
                var2 = var3;
                break;
            }
        }

        if (var2 == -1) {
            if (this.sp_diArr[var1].q_byte != 0) {
                int[] var15 = new int[10];

                for (int var18 = 0; var18 < 10; var18++) {
                    if (this.sp_diArr[var18].q_byte == this.sp_diArr[var1].q_byte && this.se_intArr[var18] == -1 && var18 != var1) {
                        var15[var18] = this.sp_diArr[var18].D;
                    } else {
                        var15[var18] = -1;
                    }
                }

                if (!E(var15 = D(var15)) && !c(var15)) {
                    for (int var19 = 0; var19 < 10; var19++) {
                        if (var19 != var1 && this.sp_diArr[var19].q_byte == this.sp_diArr[var1].q_byte) {
                            this.sp_diArr[var19].q_byte = 0;
                        }
                    }

                    this.sp_diArr[var1].q_byte = 0;
                }
            }

            return true;
        } else {
            int[] var12 = new int[10];

            for (int var4 = 0; var4 < 10; var4++) {
                if (this.sp_diArr[var4].q_byte == this.s0_diArr[var2].q_byte && this.se_intArr[var4] == -1 && var4 != var1) {
                    var12[var4] = this.sp_diArr[var4].D;
                } else {
                    var12[var4] = -1;
                }
            }

            int[] var13 = D(var12);
            int var17 = -1;
            int var6 = 0;

            for (int var5 = 0; var5 < 10; var5++) {
                if (var13[var5] == this.s0_diArr[var2].D) {
                    var17 = var5;
                }
            }

            for (int var20 = 0;
                var20 < 9
                    && var13[var20 + 1] != -1
                    && (var13[var20 + 1] / 4 == var13[var20] / 4 || var13[var20 + 1] / 4 - var13[var20] / 4 == 1 && var13[var20] % 4 == var13[var20 + 1] % 4);
                var20++
            ) {
                var6 = var20 + 1;
            }

            if (var17 > var6 && var6 > 1) {
                return false;
            } else if (var6 > 1) {
                for (int var22 = var6 + 1; var22 < 10; var22++) {
                    for (int var11 = 0; var11 < 10; var11++) {
                        if (var13[var22] == this.sp_diArr[var11].D) {
                            this.sp_diArr[var11].q_byte = 0;
                        }
                    }
                }

                return true;
            } else {
                int[] var21 = new int[3];

                for (int var8 = 0; var8 < 3; var8++) {
                    var21[var8] = -1;
                }

                for (int var9 = 0; var9 <= var6; var9++) {
                    var21[var9] = var13[var9];
                    var13[var9] = -1;
                }

                if (!E(var12 = D(var13)) && !c(var12)) {
                    return false;
                } else {
                    for (int var10 = 0; var10 < 3; var10++) {
                        for (int var7 = 0; var7 < 10; var7++) {
                            if (var21[var10] == this.sp_diArr[var7].D) {
                                this.sp_diArr[var7].q_byte = 0;
                            }
                        }
                    }

                    return true;
                }
            }
        }
    }

    public final void F(boolean var1, int var2, int var3, byte var4) {
        int var1i; // bytecode reuses the boolean parameter slot for int values
        int var5;
        if ((var5 = _u.Q(super.f_int)) != -1) {
            if (super.f_int == GameMidlet.a_m6.Y) {
                this.o_void();
            }

            if (var1) {
                this.s2_boolean = true;
                this.sD = new di((byte)this.sI, true);
                var1i = _u.Q(this.sQ);
                this.sD.Y = _u.l_taArr[_u.I[var1i]].e_int;
                this.sD.k_int = _u.l_taArr[_u.I[var1i]].X;
                int var6;
                if ((var6 = _u.Q(this.sQ)) != -1) {
                    var1i = _u.Q(this.sW);
                    if (var6 != var1i) {
                        this.sG[var6][this.sn_byteArr[var6]] = this.sG[var1i][this.sn_byteArr[var1i]];
                    }

                    this.sG[var1i][this.sn_byteArr[var1i]] = null;
                    this.sW = var3;
                    this.sn_byteArr[var1i] = var4;
                    this.s__intArr[var5] = this.sn_byteArr[var5];
                    this.s__intArr[var1i] = this.sn_byteArr[var1i];
                }

                this.sm_intArr[var5]++;
                if (super.f_int == GameMidlet.a_m6.Y) {
                    this.sT++;
                    if (S(this.sG[_u.s_byte]) == 3) {
                        this.H();
                    } else {
                        this.G();
                    }

                    var2--;

                    while (var2 >= 0) {
                        for (int var9 = 0; var9 < 10; var9++) {
                            if (this.sp_diArr[var9].D == this.sq_intArr[var2]) {
                                this.sp_diArr[var9].q_byte = (byte)this.sT;
                                this.sp_diArr[this.o()] = this.sp_diArr[var9];
                                this.K(var9);
                            }
                        }

                        var2--;
                    }

                    var1i = this.o();
                    this.sp_diArr[var1i] = new di((byte)this.sI, true);
                    this.sp_diArr[var1i].q_byte = (byte)this.sT;

                    for (int var12 = 0; var12 < 3; var12++) {
                        if (this.s0_diArr[var12].D == -1) {
                            this.s0_diArr[var12] = this.sp_diArr[var1i];
                            break;
                        }
                    }

                    this.s();
                    this.A();
                }

                this.sv_intArr2[var5][Y(this.sv_intArr2[var5])] = this.sI;
                this.Z();
            } else if (super.f_int == GameMidlet.a_m6.Y) {
                vo.I(cx.dv_String);
                this.M();
            }

            if (GameMidlet.a_m6.Y == super.f_int || GameMidlet.a_m6.Y == this.sQ) {
                this.s(false);
            }
        }
    }

    private void y() {
        this.o_void();
        this.W();
        this.e_void();
        _u.b();
        sx.D().a();
    }

    public final void q(int var1) {
        this.o_void();
        _e var2 = this;
        int var3 = 0;
        int var5;

        while (true) {
            if (var3 >= 10) {
                var5 = -1;
                break;
            }

            if (var2.sp_diArr[var3].D == -1) {
                var5 = var3;
                break;
            }

            if (var2.H_boolean(var2.sp_diArr[var3].q_byte)) {
                for (int var4 = 9; var4 > var3; var4--) {
                    var2.sp_diArr[var4] = var2.sp_diArr[var4 - 1];
                }

                var5 = var3;
                break;
            }

            var3++;
        }

        this.s4_int = var5;
        this.sl_boolean = true;
        this.sK = new di((byte)var1, true);
    }

    public final void y(boolean var1, byte var2) {
        int var3;
        if ((var3 = _u.Q(super.f_int)) != -1) {
            if (super.f_int == GameMidlet.a_m6.Y) {
                this.o_void();
            }

            if (var1) {
                if (GameMidlet.a_m6.Y == super.f_int) {
                    for (int var7 = 0; var7 < 10 && this.sp_diArr[var7].D != -1; var7++) {
                        if (var2 == this.sp_diArr[var7].D) {
                            this.R(var7);
                            break;
                        }
                    }

                    this.s(false);
                }

                int var8 = 0;
                int[] var4 = new int[6];

                for (int var5 = 0; var5 < 6; var5++) {
                    var4[var5] = -1;
                }

                for (int var9 = 0; var9 < this.sP[var3].length; var9++) {
                    if (this.sP[var3][var9] != -1) {
                        var4[var8] = this.sP[var3][var9];
                        var8++;
                    } else {
                        var8 = 0;
                        var4[5] = var2;
                        D(var4);
                        if (E(var4) || c(var4)) {
                            for (int var6 = 11; var6 > var9; var6--) {
                                if (var6 - 1 >= 0) {
                                    this.sP[var3][var6] = this.sP[var3][var6 - 1];
                                }
                            }

                            this.sP[var3][var9] = var2;
                        }

                        for (int var10 = 0; var10 < 6; var10++) {
                            var4[var10] = -1;
                        }
                    }
                }
            }
        }
    }

    private int o() {
        for (int var1 = 0; var1 < 10; var1++) {
            if ((this.sb_di.D == -1 || var1 != super.S) && this.sp_diArr[var1].D == -1) {
                return var1;
            }
        }

        return -1;
    }

    private static int S(di[] var0) {
        for (int var1 = 0; var1 < var0.length; var1++) {
            if (var0[var1] == null) {
                return var1;
            }
        }

        return -1;
    }

    private static int Y(int[] var0) {
        for (int var1 = 0; var1 < var0.length; var1++) {
            if (var0[var1] == -1) {
                return var1;
            }
        }

        return -1;
    }

    public final void Q(byte var1, byte var2, int var3, int var4, Vector var5) {
        super.Q(var1, var2, var3, var4, var5);
        GameMidlet.a_m6.g_boolean = false;
        _u.Qq = 0;
    }

    private static int[] D(int[] var0) {
        for (int var1 = 0; var1 < var0.length - 1; var1++) {
            for (int var2 = var1 + 1; var2 < var0.length; var2++) {
                int var3;
                if (var0[var2] != -1 && ((var3 = var0[var1]) > var0[var2] || var3 == -1)) {
                    var0[var1] = var0[var2];
                    var0[var2] = var3;
                }
            }
        }

        return var0;
    }

    private static di[] D(di[] var0) {
        for (int var1 = 0; var1 < var0.length - 1; var1++) {
            for (int var2 = var1 + 1; var2 < var0.length; var2++) {
                di var3;
                if (var0[var2].D != -1 && ((var3 = var0[var1]).D > var0[var2].D || var3.D == -1)) {
                    var0[var1] = var0[var2];
                    var0[var2] = var3;
                }
            }
        }

        return var0;
    }

    private static boolean E(int[] var0) {
        var0 = D(var0);
        int var1 = 0;

        for (int var2 = 0; var2 < var0.length - 1 && var0[var2 + 1] != -1; var2++) {
            if (var0[var2] - var0[var2 + 1] == 0 || var0[var2 + 1] / 4 - var0[var2] / 4 != 1 || var0[var2] % 4 - var0[var2 + 1] % 4 != 0) {
                return false;
            }

            var1++;
        }

        return var1 > 1;
    }

    private static boolean c(int[] var0) {
        var0 = D(var0);
        int var1 = 0;

        for (int var2 = 0; var2 < var0.length - 1 && var0[var2 + 1] != -1; var2++) {
            if (var0[var2] / 4 - var0[var2 + 1] / 4 != 0 || var0[var2] - var0[var2 + 1] == 0) {
                return false;
            }

            var1++;
        }

        return var1 > 1;
    }

    public final void S(int var1, int var2, int var3, int[][] var4, int[][] var5, int var6) {
        this.t();
        _u.Q3 = true;
        _u.r_long = (long)vo.I();

        for (int var7 = 0; var7 < var4.length; var7++) {
            for (int var8 = 0; var8 < var5[var7].length; var8++) {
                if (var4[var7][var8] != -1) {
                    this.sG[var7][var8] = new di((byte)var4[var7][var8], true);
                }
            }
        }

        this.sv_intArr2 = var5;
        _u.QL = var1;
        super.f_int = var2;
        this.sQ = var3;
        this.sW = var6;
        _u.a_boolean = true;

        for (int var9 = 0; var9 < 4; var9++) {
            this.sG[_u.s_byte][var9] = null;
        }

        for (int var10 = 0; var10 < 3; var10++) {
            this.sv_intArr2[_u.s_byte][var10] = -1;
        }

        for (int var11 = 0; var11 < this.sP.length; var11++) {
            this.sP[_u.s_byte][var11] = -1;
        }

        for (int var12 = 0; var12 < this.s3_intArr2.length; var12++) {
            this.s3_intArr2[_u.s_byte][var12] = -1;
        }

        this.O();
        _j.V();
        if (vo.K && (sx_int = (vo.N - _u.QH / 2) / 10) > _u.QH / 3 << 1) {
            sx_int = _u.QH / 3 << 1;
        }
    }

    private static IOException a(IOException var0) {
        return var0;
    }
}
