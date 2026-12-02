package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

public final class ka implements Runnable {
    private String u_String;
    private q4 B;
    private String q_String;
    private String r_String;

    public ka(String var1, String var2, String var3, q4 var4) {
        this.B = var4;
        this.q_String = var1;
        this.u_String = var2;
        this.r_String = var3;
    }

    public final void run() {
        HttpConnection var2 = null;
        DataOutputStream var3 = null;
        DataInputStream var4 = null;
        boolean var1 = true;

        try {
            String var6 = this.u_String;
            HttpConnection var7;
            (var7 = (HttpConnection)Connector.open(var6, 3)).setRequestProperty("Connection", "keep-alive");
            var7.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            var7.setRequestProperty("msgType", this.r_String);
            int var5 = this.q_String.getBytes("UTF-8").length;
            var7.setRequestProperty("Content-length", String.valueOf(var5));
            var7.setRequestMethod("POST");
            var2 = var7;
            (var3 = var7.openDataOutputStream()).write(this.q_String.getBytes("UTF-8"));
            if (var7.getResponseCode() != 200) {
                q4 var17 = this.B;
                new StringBuffer().append("HTTP Error: ").append(var7.getResponseCode()).toString();
                var17.J();
            } else {
                var4 = var7.openDataInputStream();
                DataInputStream var15 = var4;
                ByteArrayOutputStream var16 = new ByteArrayOutputStream();

                while ((var5 = var15.read()) != -1) {
                    var16.write(var5);
                }

                String var14 = new String(var16.toByteArray(), "UTF-8");
                k(var16);
                this.B.T(var14);
            }

            return;
        } catch (Exception var11) {
            q4 var10000 = this.B;
            var11.getMessage();
            var10000.J();
        } finally {
            k(var3);
            k(var4);
            k(var2);
        }
    }

    private static void k(Object var0) {
        if (var0 != null) {
            try {
                if (var0 instanceof HttpConnection) {
                    ((HttpConnection)var0).close();
                } else if (var0 instanceof DataInputStream) {
                    ((DataInputStream)var0).close();
                } else {
                    if (!(var0 instanceof DataOutputStream)) {
                        if (var0 instanceof ByteArrayOutputStream) {
                            ((ByteArrayOutputStream)var0).close();
                        }

                        return;
                    }

                    ((DataOutputStream)var0).close();
                }
            } catch (IOException var2) {
            }
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
