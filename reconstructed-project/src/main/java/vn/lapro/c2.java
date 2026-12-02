package vn.lapro;

import java.util.Random;

public final class c2 {
    private static c2 F;
    private Random t_Random = new Random();

    public static c2 X() {
        if (F == null) {
            F = new c2();
        }

        return F;
    }

    public final int e(int var1, int var2) {
        return var1 + this.t_Random.nextInt(var2 - var1 + 1);
    }
}
