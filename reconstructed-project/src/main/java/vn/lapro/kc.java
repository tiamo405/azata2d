package vn.lapro;

final class kc implements hm {
    kc(qp var1) {
    }

    public final void l() {
        o.D();
        _b var1;
        (var1 = _b.v("Cài đặt Auto farm")).o("Trồng cây", "plant", o.E, null);
        var1.o("Mua vật nuôi", "buyAnimals", o.k_boolean, null);
        var1.o("Hồ cá", "buyFish", o.M, null);
        var1.o("Nấu ăn", "cook", o.j_boolean, null);
        var1.o("Tích nông sản", "stockpile", o.G, new kx(var1));
        var1.o("Cây trồng (id:số lượng,...)", "plantList", o.g_String, false);
        var1.o("Vật nuôi (id:số lượng,...)", "animalList", o.Q, false);
        var1.o("Cá (id:số lượng,...)", "fishList", o.P, false);
        var1.o("Món ăn (id:số lượng...)", "cookList", o.b_String, false);
        var1.Y("Ngưỡng tích trữ (áp dụng tất cả)", "threshold", o.F, null);
        var1.m("plantList", "plant");
        var1.m("animalList", "buyAnimals");
        var1.m("fishList", "buyFish");
        var1.m("cookList", "cook");
        String var3 = "Đã lưu cài đặt";
        var1.c_String = var3;
        si var4 = new si(var1);
        var1.l_hm = var4;
        var1.y();
    }
}
