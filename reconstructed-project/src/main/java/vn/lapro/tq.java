package vn.lapro;

public final class tq {
    public int f_int;
    public int H;

    public tq(int var1, int var2) {
        this.f_int = var1;
        this.H = var2;
    }

    public final String toString() {
        return this.getClass().getName() + "{\n\tposX: " + this.f_int + "\n\tposY: " + this.H + "\n}";
    }
}
