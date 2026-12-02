package vn.lapro;

final class j implements hm {
    final int V;
    final cm I;

    j(cm var1, int var2) {
        this.I = var1;
        this.V = var2;
    }

    public final void l() {
        try {
            d_ var2 = vo.J;
            int var4;
            if ((var4 = Integer.parseInt(vo.J.v_q5.L())) <= _6._h_Vector.size()) {
                new kl(this, var4).start();
                return;
            }

            vo.I("Bạn phải nhập nhỏ hơn số ô đất hiện đang có");
        } catch (Exception var3) {
            vo.I("Bạn phải nhập vào một số");
        }
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
