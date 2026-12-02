package vn.lapro;

import java.util.Vector;

public final class qu {
    public static String[] X = new String[]{"Chăm sóc smart", "Cây trồng", "Vật nuôi", "Cửa hàng", "Nhà bếp"};
    public static String[] A = new String[]{
        "Smart auto", "Bật", "Tắt", "Cài đặt", "Thời gian về farm", "Báo danh hằng ngày: ", "Thu tim nhà đôi: ", "Thời gian về farm (phút)"
    };
    public static String[] Q = new String[]{
        "Bến xe công viên",
        "Khu mặt trời",
        "Khu thú nuôi",
        "Khu tiệc cưới",
        "Khu clan",
        "Khu cô giáo",
        "Khu hồ nước",
        "Khu ăn xin trái",
        "Khu ăn xin phải",
        "Khu saitama",
        "Khu bên phải mặt trời"
    };
    public static String[] m_StringArr = new String[]{"Công viên", "Khu sinh thái", "Khu mua sắm", "Khu giải trí", "Khu ngoại ô"};
    public static String[] Y = new String[]{"Khu mua mồi", "Khu cá rô", "Khu cá lóc", "Khu cá mập"};
    public static String[] O = new String[]{"Auto hôn", "Để dùng auto hôn, bạn cần chỉ vào người đó trước", "Đã bật auto hôn", "Đã tắt auto hôn"};
    public static String[] x_StringArr = new String[]{"Bán cá", "Bán gà", "Bán vịt", "Bán bò", "Bán heo", "Bán cừu", "Bán trâu", "Bán hết", "Bán rùa"};
    public static String[] W = new String[]{"Bán vật nuôi", "Thu nông phẩm"};
    public static String[] b_StringArr = new String[]{"Unikey: ", "Thường", "Telex", "VNI"};
    public static String[] Z = new String[]{"lai.buon", "pharaoh", "nu.hoang", "tho.kim.hoan"};
    public static String[] D = new String[]{"mời bạn chơi oẳn tù xì", "Chặn mời oẳn tù xì: ", "Chặn thông báo trắng: "};
    public static String[] L = new String[]{
        "Danh sách lệnh chat",
        "Lệnh chuyển khu:\nk + số khu VD: k1,k2,k3\n\n\nLệnh chuyển map:\nm + số map VD: m1,m2,m3\n\n\nRotate Command: \nr + mã rotate VD: r25"
    };
    public static String[] U = new String[]{
        "Số cá câu được: ",
        "cần sử dụng mồi câu để câu cá",
        "đã đầy, bạn không thể mua thêm",
        "Vì lý do nào đó mà không thể chuyển khu được\nCó thể do game lag hoặc khu đầy!",
        "ô trống trong rương để tiến hành câu cá",
        "Số kim cương: ",
        "Tự bỏ kim cương: ",
        "Đóng băng mũi tên: "
    };
    public static String[] V = new String[]{"Bỏ hết KCX", "Bỏ hết NHB", "Bỏ hết mồi", "Bỏ hết bột magic"};
    public static String[] F = new String[]{"Auto chơi: ", "Bán đá", "Rương đồ", "Auto chat", "Cài đặt auto"};
    public static String[] S = new String[]{"Tự bỏ KCX: ", "Tự bỏ NHB: "};
    public static String[] k_StringArr = new String[]{"của bạn đã đầy", "nhận được một kim cương xanh", "nhận được một ngọc huyền bí"};
    public static String[] c_StringArr = new String[]{
        "3 ô trống trong rương",
        "Bạn không đủ tiền",
        "Bạn cần thẻ quay số miễn phí",
        "chức năng nhận đồ ngày",
        "Tự động xoá đồ ngày: ",
        "Giữ cần câu VIP/Sắt: ",
        "Fishing Rod"
    };
    public static String[] G = new String[]{"Event Support"};

    public static String[] E(String var0, String var1) {
        Vector var2 = new Vector();
        String var3 = var1;
        if (!var0.endsWith(var1)) {
            var0 = var0 + var1;
        }

        int var4 = 0;

        for (int var5 = var0.indexOf(var1); var5 != -1; var5 = var0.indexOf(var3, var4)) {
            var2.addElement(var0.substring(var4, var5));
            var4 = var5 + var3.length();
        }

        String[] var6 = new String[var2.size()];
        var2.copyInto(var6);
        return var6;
    }

    public static String Z(String var0, String var1, String var2) {
        int var4 = 0;
        StringBuffer var6 = new StringBuffer();
        boolean var3 = false;

        int var5;
        while ((var5 = var0.indexOf(var1, var4)) != -1) {
            var6.append(var0.substring(var4, var5));
            var6.append(var2);
            var4 = var5 + var1.length();
        }

        var6.append(var0.substring(var4));
        return var6.toString();
    }

    public static String v(boolean var0) {
        return var0 ? "Bật" : "Tắt";
    }

    public static String R(String var0) {
        StringBuffer var2 = new StringBuffer();
        int var3 = 0;

        for (boolean var1 = true; var3 < var0.length(); var3++) {
            if (var0.charAt(var3) >= '0' && var0.charAt(var3) <= '9') {
                var2.append(var0.charAt(var3));
            }
        }

        return var2.toString();
    }

    public static void I() {
        new qu();
    }
}
