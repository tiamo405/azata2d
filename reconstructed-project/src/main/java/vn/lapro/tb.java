package vn.lapro;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import javax.microedition.lcdui.Ticker;

public final class tb implements CommandListener, hm {
    private TextField C = new TextField(cx.JU, null, 20, 0);
    private TextField s_TextField;
    private StringItem f_StringItem;
    private StringItem N;
    private List W;
    private Form T;
    private Alert v_Alert;
    private Command m_Command;
    private Command z_Command;
    private Command b_Command;
    private Command M;
    private Command Q;
    private Command Z;
    private Command U;
    private Command a_Command;
    private Command t_Command;
    private ki d_ki;
    private ki h_ki;
    private int P;
    private static long e_long;

    public tb() {
        this.s_TextField = new TextField(cx.Br, null, 20, (int)e_long);
        this.f_StringItem = new StringItem(null, "");
        this.N = new StringItem(null, "");
        this.m_Command = new Command("Lưu", 4, 1);
        this.z_Command = new Command("Đăng nhập", 4, 1);
        this.b_Command = new Command("Quay lại", 2, 2);
        this.M = new Command("Xóa", 8, 2);
        this.Q = new Command("Sửa", 8, 2);
        this.Z = new Command("Thêm", 8, 2);
        this.U = new Command("Đóng", 3, 2);
        this.a_Command = new Command("Xóa luôn", 4, 1);
        this.t_Command = new Command("Thôi", 3, 2);
        this.T = new Form("");
        this.T.append(this.f_StringItem);
        this.T.append(this.C);
        this.T.append(this.s_TextField);
        this.T.addCommand(this.m_Command);
        this.T.addCommand(this.U);
        this.T.setCommandListener(this);
        this.T.setTicker(new Ticker("Tài khoản được lưu trên máy"));
        this.v_Alert = new Alert("Xóa tài khoản", "", null, AlertType.CONFIRMATION);
        this.v_Alert.addCommand(this.a_Command);
        this.v_Alert.addCommand(this.t_Command);
        this.v_Alert.setCommandListener(this);
    }

    private static void E(Displayable var0) {
        Display.getDisplay(GameMidlet.a_GameMidlet).setCurrent(var0);
    }

    public final void l() {
        uu.D();
        this.d_ki = null;
        boolean var1 = true;
        this.c();
        if (uu.J() > 0) {
            String var7 = _t.o().HD.L();
            this.W = new List("Tài khoản (" + uu.J() + ")", 3);
            this.P = 0;

            for (int var3 = 0; var3 < uu.J(); var3++) {
                ki var4;
                boolean var5 = (var4 = uu.m(var3)).C(var7);
                this.W.append(var5 ? "» " + var4.b_String : var4.b_String, null);
                if (var5) {
                    this.P = var3;
                }
            }

            this.W.addCommand(this.z_Command);
            this.W.addCommand(this.b_Command);
            this.W.addCommand(this.Q);
            this.W.addCommand(this.M);
            this.W.addCommand(this.Z);
            this.W.setSelectedIndex(this.P, true);
            this.W.setCommandListener(this);
            E(this.W);
        } else {
            Form var2;
            (var2 = new Form("Thêm tài khoản")).append(new StringItem(null, "Chưa có tài khoản nào được lưu."));
            var2.addCommand(this.b_Command);
            var2.addCommand(this.Z);
            var2.setCommandListener(this);
            E(var2);
        }
    }

    public final void commandAction(Command var1, Displayable var2) {
        if (var2 == this.W) {
            this.P = this.W.getSelectedIndex();
            boolean var10000;
            if (var1 != this.z_Command && var1 != List.SELECT_COMMAND) {
                if (var1 == this.M) {
                    this.h_ki = uu.m(this.P);
                    this.v_Alert.setString("Xóa tài khoản " + this.h_ki.b_String + " khỏi máy?");
                    E(this.v_Alert);
                    var10000 = true;
                } else if (var1 == this.Q) {
                    this.N(uu.m(this.P));
                    var10000 = true;
                } else {
                    var10000 = false;
                }
            } else {
                if (r.V) {
                    r.c().A(false);
                }

                d9.X();
                ki var5;
                (var5 = uu.m(this.P)).r_long = System.currentTimeMillis();
                uu.t();
                _t.o().HD.M(var5.b_String);
                _t.o().Hb.M(var5.j_String);
                _t.o().P();
                vo.k(cx.dN);
                _t.o().Hu = System.currentTimeMillis();
                _t.o().N();
                E(vo.n_vo);
                var10000 = true;
            }

            if (var10000) {
                return;
            }
        }

        if (var2 == this.T) {
            boolean var9;
            if (var1 == this.m_Command) {
                String var8 = this.C.getString().trim();
                String var6 = this.s_TextField.getString().trim();
                if (var8.length() != 0 && var6.length() != 0) {
                    ki var7;
                    if ((var7 = uu.D(var8)) != null && var7 != this.d_ki) {
                        this.q("Tài khoản đã tồn tại.");
                        var9 = true;
                    } else {
                        if (this.d_ki == null) {
                            uu.q(new ki(var8, var6));
                        } else {
                            this.d_ki.b_String = var8.toLowerCase();
                            this.d_ki.j_String = var6;
                            uu.t();
                        }

                        this.l();
                        var9 = true;
                    }
                } else {
                    this.q("Bạn chưa nhập tài khoản hoặc mật khẩu.");
                    var9 = true;
                }
            } else if (var1 == this.U) {
                this.l();
                var9 = true;
            } else {
                var9 = false;
            }

            if (var9) {
                return;
            }
        }

        if (var2 == this.v_Alert) {
            if (var1 == this.a_Command && this.h_ki != null) {
                uu.s(this.h_ki);
                this.h_ki = null;
            }

            this.l();
        } else if (var1 == this.Z) {
            this.N(null);
        } else {
            E(vo.n_vo);
        }
    }

    private void N(ki var1) {
        this.d_ki = var1;
        this.c();
        if (var1 == null) {
            this.T.setTitle("Thêm tài khoản");
            this.f_StringItem.setText("Nhập thông tin tài khoản mới");
            this.C.setString("");
            this.s_TextField.setString("");
        } else {
            this.T.setTitle("Sửa tài khoản");
            this.f_StringItem.setText("Đang sửa: " + var1.b_String);
            this.C.setString(var1.b_String);
            this.s_TextField.setString(var1.j_String);
        }

        E(this.T);
    }

    private void q(String var1) {
        this.N.setText("! " + var1);
        if (this.w(this.N) < 0) {
            this.T.insert(0, this.N);
        }
    }

    private void c() {
        int var1;
        if ((var1 = this.w(this.N)) >= 0) {
            this.T.delete(var1);
        }
    }

    private int w(StringItem var1) {
        for (int var2 = 0; var2 < this.T.size(); var2++) {
            if (this.T.get(var2) == var1) {
                return var2;
            }
        }

        return -1;
    }

    static {
        long var0 = 3698742263985014933L;
        long var10002 = 4365933766624675989L ^ var0;
        byte var10001 = -1;
        e_long = var10002;
    }
}
