package vn.lapro;

public final class de {
    public static boolean N;
    public static boolean O;
    public static boolean Q;
    public static int U;
    public static int c_int;
    public static boolean i_boolean;
    public static boolean T;
    public static boolean A;
    public static boolean Y;

    public static void z(int var0) {
        boolean var10000;
        switch (var0) {
            case -98:
            case -97:
            case -80:
            case 51:
            case 53:
            case 54:
            case 55:
            case 57:
                var10000 = false;
                break;
            default:
                var10000 = true;
        }

        if (var10000) {
            new StringBuffer().append("revcmd=").append(var0).toString();
        }

        switch (var0) {
            case 8:
                _d.s2_boolean = false;
                return;
            case 62:
                N = false;
                return;
            case 64:
                Q = false;
                if (c_int > 0) {
                    c_int--;
                }

                return;
            case 65:
                Y = false;
                return;
            case 66:
                O = false;
                if (U > 0) {
                    U--;
                }

                return;
            case 71:
                T = false;
                return;
            case 73:
                i_boolean = false;
                return;
        }
    }
}
