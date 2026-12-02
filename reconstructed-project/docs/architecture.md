# Kiến trúc (tái tạo từ bytecode)

Mọi nhận định dưới đây đều dựa trên bằng chứng: chuỗi đã giải mã, lời gọi API, cây kế thừa. Tên trong ngoặc là
**tên gợi ý** (xem mức tin cậy ở `class-mapping.md`). Code vẫn dùng tên gốc đã bị obfuscate.

## Tổng quan

```mermaid
flowchart TD
    M[GameMidlet<br/>MIDlet entry] -->|constructor| R[(resources<br/>/provider.txt /agent.txt *.av *.on)]
    M -->|startApp: Display.setCurrent| VO[vo GameCanvas<br/>main loop Runnable]
    VO --> SCR[_9 / _j screens<br/>_0 Loading, _t Login, _6, d9, _u minigames...]
    SCR -->|li Command + hm IAction| SCR
    VO -->|connect| QF[qf ConnectThread<br/>SocketConnection]
    QF --> W9[w9 Session<br/>send cmd+len+payload]
    QF --> W5[w5 MessageReader<br/>recv cmd+len+payload]
    W5 -->|hj Message| H[tt handlers: a, ec, e2, ez, s1, s4, s7, s_, sm, i]
    SVC[el services: sa, sr, s9] -->|hj Message| W9
    SCR --> SVC
    M -->|HTTP GET server list| HTTP[(teamobi.com / trochoididong.us srvips)]
    TO[to ModConfigLoader] -->|ka HttpJsonTask| UP[(upxu.net getDefaultData)]
    SCR --> RMS[(RMS: qm, tn, k9, sa)]
    MOD[mod features: mp macro, ks/d5 Tài Xỉu auto, tb accounts] --> SCR
```

## Các tầng

### 1. Ứng dụng: `GameMidlet`
- Constructor đọc `/provider.txt` (một số byte) và `/agent.txt`, khởi tạo trạng thái tĩnh và tạo canvas `vo`.
- `startApp()` gọi `Display.setCurrent(vo)`.
- `a(String url)`: tải văn bản qua HTTP GET, dùng cho danh sách IP máy chủ (`http://teamobi.com/srvips/avatar2.txt`,
  `http://trochoididong.us/srvips/avatar_C.txt`…; IP dự phòng `112.213.85.101/102`).
- `a(String, String)`: chạy `ew` (gửi SMS) trên luồng riêng.
- `a_void(String)` (tên gốc `a(String)`, bị overload nên đổi tên): `platformRequest(msg)` rồi `notifyDestroyed()`.
  Bản mod dùng hàm này để báo lỗi và thoát.

### 2. Hiển thị và vòng lặp: `vs` (BaseCanvas) → `vo` (GameCanvas)
- `vo.run()`: vòng lặp `repaint()` → `serviceRepaints()` → `Thread.sleep` theo khung hình (`co.r_int`). Có đoạn
  `synchronized (z_Object) { z_Object.wait(1000) }` để chờ khi cần.
- Màn hình kế thừa từ `_9` (Screen) → `_j` (AbstractScreen, 30 subclass) và `d1` (5 subclass).
  `_u` (abstract, extends `_j`) là gốc của `_3`, `_5`, `_d`, `_e`: các bàn chơi minigame, nạp `/on/owner.on`, `/on/ready.on`.
- Menu và nút: `li` (Command: caption + `hm`) và interface `hm` (một method `l()`). Có **209** implementer, phần lớn
  là anonymous/inner class đã bị ZKM làm phẳng thành class cấp cao nhất. Constructor của chúng nhận instance
  "outer" làm tham số đầu.
- Form chuẩn của LCDUI: `tb` (quản lý tài khoản), `kh` (cài đặt), `q3`, `tg`, `_w`, `wq`.

### 3. Mạng TCP (giao thức game)
- `qf` (ConnectThread): `Connector.open("socket://…")`, mở `DataInput/OutputStream`, khởi động các luồng.
- `w9` (Session, implements `v0`): ghi một message dạng `cmd(byte) + length(short) + payload`.
- `w5` (MessageReader): đọc `cmd(byte) + length(unsigned short) + payload` rồi tạo `hj`.
- `u0`: luồng ngủ rồi đóng `SocketConnection` (watchdog/timeout).
- `hj` (Message): command id `Q` + luồng dữ liệu. Các class implement `tt.C(hj)` xử lý message theo từng phân hệ.
- Gửi yêu cầu: `el` (Service, chuỗi `sendcmd=`) và các lớp con `sa` (`doCommunicate`, `requestShop`,
  `doUpgradeInventory`…), `sr` (`doJoinPark`, `doGiftGiving`…), `s9` (xử lý phần lớn message chơi game,
  method `q(hj)` dài 3 000+ lệnh).

### 4. HTTP/JSON
- `ka` (HttpJsonTask, Runnable): GET/POST JSON, `application/json; charset=utf-8`, trả kết quả qua callback.
- `t6`/`qk`/`lb`/`kd`: thư viện org.json cho J2ME.
- `to` (ModConfigLoader): lúc khởi động, lấy cấu hình bản mod từ `http://upxu.net` (`getDefaultData`): thông báo,
  danh sách NPC/menu/map, cờ tính năng. Nếu thất bại thì gọi `to.h()` → báo "auto không thể dùng được" và thoát.
  Smoke test offline xác nhận đúng hành vi này ở cả bản gốc lẫn bản build lại.

### 5. Lưu trữ
- RMS: `qm` (helper đọc/ghi record 1), `tn` (tiện ích chung + RMS), `k9` (dữ liệu avatar: `avatarPart`,
  `avatarImgData`, `avatarMapItemType`…), `sa`.
- Resource trong JAR: gói `*.av` (`main.av`, `effect.av`, `farm.av`, `home.av`, `dialLucky.av`, `bg.av`, `font.av`),
  ảnh UI `*.on`, ảnh PNG (`normal/card/*`, `normal/race/*`). Mọi đường dẫn đều tuyệt đối (`/…`).

### 6. Âm thanh, SMS, mật mã
- `kj`: MMAPI `Player` (`audio/midi`) + `VolumeControl`.
- `ew`: JSR-120 gửi SMS.
- `e5` (AES), `sz`/`sp` (MD5, ví dụ `tv.j(String)` băm một chuỗi).

### 7. Tính năng do bản mod "LAPRO" thêm vào
Chỉ được nhận diện và ghi lại, **không** được sửa hay mở rộng:
- `mp`: macro, phím nóng, "speed".
- `d5` + `ks`: bot đặt cược tự động cho minigame Tài/Xỉu (các chiến thuật gấp thếp, Fibonacci, D'Alembert,
  Paroli, Labouchere, Oscar's Grind), đọc kết quả từ dòng chat.
- `tb`: quản lý nhiều tài khoản đã lưu.
- `to`: cấu hình và "giấy phép" từ máy chủ riêng của bản mod.

## Flow obfuscation của ZKM (đã gập)

ZKM chèn các nhánh phụ thuộc 3 cờ tĩnh:
- `GameMidlet.V`, qua `E(int)`, `r()`, `j()`;
- `_9.V`, qua `S(_9[])`, `J()`;
- `_j.h`, qua `B(boolean)`, `R() = !h`, `c() = h`.

Bytecode gốc có `boolean flag = _j.R(); … if (flag) …` ở 223 method, và các nhánh "rác" khi cờ bật có code vô nghĩa
(ví dụ ép `this` sang kiểu không liên quan, đọc mảng `null`).

Lúc chạy, cả 3 cờ **là hằng số**: `V = 40`, `_9.V = null`, `h = true`. Kết luận này được chứng minh bằng bất biến
quy nạp (`decompilation-report.md` §2.1), nên tool đã gập chúng ở tầng bytecode trước khi decompile.
- Các hàm cờ vẫn còn trong source (`_j.R()`, `_j.c()`, `_j.B()`…) và `_j.<clinit>` vẫn chạy `if (R()) B(true)`.
- Không còn code nào khác gọi chúng.

Phiên 1 từng kết luận nhầm rằng cờ có thể bị đảo, vì chưa thấy lời gọi `_9.S(new _9[4])` trong `GameMidlet()`
nằm ở nhánh chết.

## Vì sao chỉ có một package

518 class gốc nằm ở default package và truy cập lẫn nhau qua quyền package-private. `vn.lapro.GameMidlet` không
thể `import` class ở default package trong mã nguồn Java, nên toàn bộ được dời vào **cùng** package `vn.lapro`.
Chia nhỏ theo chức năng (`network/`, `ui/`…) sẽ phá quyền package-private ở hàng trăm chỗ, nên không làm (đúng
quy tắc §5.3). Nhóm chức năng được ghi lại trong tài liệu này và trong `class-mapping.md`.
