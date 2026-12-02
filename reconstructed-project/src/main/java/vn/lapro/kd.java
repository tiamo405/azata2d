package vn.lapro;

public final class kd extends Exception {
    public kd(String var1) {
        super(var1);
    }

    public kd(Throwable var1) {
        super(var1.getMessage());
    }
}
