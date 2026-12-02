package vn.lapro;

public final class kx implements hm {
    private final _b X;

    public kx(_b var1) {
        this.X = var1;
    }

    public final void l() {
        if (this.X.c("stockpile", false)) {
            String[] var2 = new String[]{"plant", "buyAnimals", "buyFish", "cook"};

            for (int var3 = 0; var3 < var2.length; var3++) {
                wg var4;
                if ((var4 = this.X.C(var2[var3])) instanceof wk) {
                    ((wk)var4).M(false);
                }
            }
        }
    }
}
