package vn.lapro;

import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class ew implements Runnable {
    private String p_String;
    private String i_String;

    public ew(String var1, String var2) {
        this.p_String = var1;
        this.i_String = var2;
    }

    public final void run() {
        try {
            MessageConnection var1;
            TextMessage var2;
            (var2 = (TextMessage)(var1 = (MessageConnection)Connector.open(this.p_String)).newMessage("text")).setAddress(this.p_String);
            var2.setPayloadText(this.i_String);
            var1.send(var2);
            vo.I(cx.s_String);
        } catch (Exception var3) {
            vo.I(cx.GF);
        }
    }
}
