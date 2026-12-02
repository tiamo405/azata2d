package vn.lapro;

final class w4 implements hm {
    private String q_String;
    private String t_String;

    w4(String var1, String var2) {
        this.q_String = var1;
        this.t_String = var2;
    }

    public final void l() {
        GameMidlet.a(this.q_String, this.t_String);
    }
}
