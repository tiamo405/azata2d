package vn.lapro;

public final class dr {
    private static cn c_cn = cn.y();

    private dr() {
    }

    public static cn u() {
        return c_cn;
    }

    public static cn c() {
        return c_cn = cn.y();
    }
}
