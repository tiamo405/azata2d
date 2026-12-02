package vn.lapro;

public final class ki {
    public String b_String;
    public String j_String;
    public long r_long;

    public ki(String var1, String var2) {
        this.b_String = var1 == null ? "" : var1.trim().toLowerCase();
        this.j_String = var2 == null ? "" : var2.trim();
        this.r_long = 0L;
    }

    public final boolean C(String var1) {
        return var1 != null && this.b_String.equalsIgnoreCase(var1.trim());
    }
}
