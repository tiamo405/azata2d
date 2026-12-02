package vn.lapro;

final class vl implements q4 {
    private final long D;

    vl(long var1) {
        this.D = var1;
    }

    public final void T(String var1) {
        try {
            t6 var8;
            if ((var8 = new t6(new dh(tv.j("_getAvData")).H(var1))).f("time") != this.D) {
                vo.I("Có lỗi xảy ra!");
            } else {
                qk var3 = var8.V("english");

                for (int var4 = 0; var4 < var3.Q.size(); var4++) {
                    eg.w_Hashtable.put(new String(eh.O(var3.V(var4).Q("question")), "UTF-8"), var3.V(var4).Q("answer"));
                }

                qk var10 = var8.V("vietnam");

                for (int var9 = 0; var9 < var10.Q.size(); var9++) {
                    eg.K.put(new String(eh.O(var10.V(var9).Q("question")), "UTF-8"), new String(eh.O(var10.V(var9).Q("answer")), "UTF-8"));
                }

                eg.c_boolean = true;
                vo.I("Đã lấy xong dữ liệu cô giáo");
            }
        } catch (Exception var7) {
            var7.printStackTrace();
        }
    }

    public final void J() {
        vo.I("Kết nối thất bại hãy kiểm tra lại internet");
    }

    private static Exception a(Exception var0) {
        return var0;
    }
}
