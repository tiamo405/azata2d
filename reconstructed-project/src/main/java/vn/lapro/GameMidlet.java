package vn.lapro;

import vn.lapro._0;
import vn.lapro.cv;
import vn.lapro.ew;
import vn.lapro.k9;
import vn.lapro.m6;
import vn.lapro.s9;
import vn.lapro.tn;
import vn.lapro.vo;
import vn.lapro.w9;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMidlet extends MIDlet {
    // Fallback server list and srvips URLs come from /config.conf (see AppConfig); built-in values are the originals.
    public static String[][][] a_StringArr3;
    public static String[][][] b_StringArr3;
    public static int[][][] a_intArr3;
    public static String[][] a_StringArr2 = new String[][]{
        AppConfig.list("srvips.vn", new String[]{"http://teamobi.com/srvips/avatar2.txt", "http://trochoididong.us/srvips/avatar_C.txt"}),
        AppConfig.list("srvips.inter", new String[]{"http://teamobi.com/srvips/avatarinterd2.txt", "http://trochoididong.us/srvips/avatarinter_C.txt"})
    };

    static {
        String[] names = AppConfig.list("game.server.names", null);
        String[] hosts = AppConfig.list("game.server.hosts", null);
        int[] ports = AppConfig.ints("game.server.ports", null);
        // The client indexes names[i + 1], hosts[i] and ports[i] together, so mismatched lists would crash it.
        if (names == null || hosts == null || ports == null || hosts.length == 0
            || hosts.length != ports.length || names.length != hosts.length + 1) {
            names = new String[]{"Xu So Dieu Ky", "Thanh Pho Hoan My", "Thanh Pho Dieu Ky"};
            hosts = new String[]{"112.213.85.102", "112.213.85.101"};
            ports = new int[]{19128, 19128};
        }
        a_StringArr3 = new String[][][]{{names}};
        b_StringArr3 = new String[][][]{{hosts}};
        a_intArr3 = new int[][][]{{ports}};
    }
    public static int a_int;
    public static byte a_byte = -1;
    public static String a_String;
    private static vo a_vo;
    public static GameMidlet a_GameMidlet;
    public static m6 a_m6;
    public static cv a_cv;
    public static Vector a_Vector;
    public static Display a_Display;
    public static int b_int;
    public static String b_String;
    public static String c_String;
    public Thread a_Thread;
    private static int V;

    public GameMidlet() {
        block7: {
            a_GameMidlet = this;
            Object object = this.getClass().getResourceAsStream("/provider.txt");
            StringBuffer stringBuffer = new StringBuffer();
            int n2 = 40;
            try {
                int n3;
                while ((n3 = ((InputStream)object).read()) != -1) {
                    stringBuffer.append((char)n3);
                }
                a_byte = Byte.parseByte(stringBuffer.toString());
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
            if (a_byte == -1) {
                k9.o();
            }
            InputStream inputStream = tn.J("/agent.txt");
            object = new StringBuffer();
            try {
                int n4;
                while ((n4 = inputStream.read()) != -1) {
                    ((StringBuffer)object).append((char)n4);
                }
                a_String = ((StringBuffer)object).toString();
            }
            catch (Exception exception) {}
            a_vo = new vo();
            a_vo.J();
            a_m6 = new m6();
            a_cv = new cv();
            _0.c__0().P();
            a_vo.sizeChanged(0, 0);
            a_vo.f();
            Display.getDisplay(this).setCurrent(a_vo);
            w9.g().m(s9.j());
            String string = tn.R("avatar");
            if (string != null && string.equals("LAPRO")) break block7;
            k9.T();
        }
    }

    public void destroyApp(boolean var1) {
        a_GameMidlet.notifyDestroyed();
    }

    public static void a() {
        try {
            a_GameMidlet.destroyApp(true);
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    protected void pauseApp() {
    }

    protected void startApp() {
        (a_Display = Display.getDisplay(this)).setCurrent(a_vo);
    }

    public static void a(String var0, String var1) {
        new Thread(new ew(var1, var0)).start();
    }

    public static String a(String var0) {
        try {
            HttpConnection var4;
            (var4 = (HttpConnection)Connector.open(var0)).setRequestMethod("GET");
            var4.setRequestProperty("Content-Type", "//textMiniMap plain");
            var4.setRequestProperty("Connection", "close");
            if (var4.getResponseCode() != 200) {
                return null;
            } else {
                InputStream var5 = var4.openInputStream();
                ByteArrayOutputStream var1 = new ByteArrayOutputStream();

                int var2;
                while ((var2 = var5.read()) != -1) {
                    var1.write(var2);
                }

                var0 = new String(var1.toByteArray(), "UTF-8");
                var1.close();
                return var0;
            }
        } catch (IOException var3) {
            return null;
        }
    }

    public static void a_void(String var0) {
        try {
            a_GameMidlet.platformRequest(var0);
            a_GameMidlet.notifyDestroyed();
        } catch (ConnectionNotFoundException var1) {
            var1.printStackTrace();
        }
    }

    static {
        E(40);
        long var2 = 8366034171078363199L;
        long var10002 = 800444911192623159L ^ var2;
        byte var10001 = -1;
        long var0 = var10002;
        a_int = (int)var0;
    }

    public static void E(int var0) {
        V = var0;
    }

    public static int r() {
        return V;
    }

    public static int j() {
        int var0 = r();
        return var0 == 0 ? 122 : 0;
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
