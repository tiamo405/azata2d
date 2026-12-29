# Web remote: xem và điều khiển game từ trình duyệt

Java agent chạy ngay trong JVM của MicroEmulator: lấy khung hình game gửi lên web và đưa chuột/phím từ web vào game.
Chỉ dùng JDK 17, không sửa client game. Người điều khiển chỉ chạm được vào khung game, không thấy desktop hay menu emulator.

```bash
./web-remote.sh hub [port] [port-đã-attach...]  # một trang nhiều tab, mỗi tab một tài khoản (mặc định 8780)
./web-remote.sh start [port] [game.jar]   # mở emulator mới (mặc định 8790, AvatarLAPRO.jar)
./web-remote.sh attach <pid> [port]       # gắn vào emulator đang chạy, không cần restart/đăng nhập lại
./test.sh                                 # tự kiểm tra trên emulator tạm, không mạng
```

**Máy mới clone về** (Ubuntu/Debian), thiếu một trong các thứ này thì `hub` báo lỗi ngay khi chạy:

```bash
sudo apt install openjdk-17-jdk xvfb   # không dùng bản openjdk-17-jdk-headless: game không mở được cửa sổ
./reconstructed-project/build.sh
./web-remote/web-remote.sh hub 8780
```

Tab mới hiện màn "Launcher" nền trắng, bấm **Start** để vào game. Tab tự tắt hoặc không có hình: xem `web-remote/tabs/<tên>/log.txt`.

- Mỗi emulator một port. Agent gắn vào sẽ ở đó tới khi tắt emulator; đổi code thì phải mở lại emulator.
- **Trang hub** đăng nhập bằng tài khoản trong `login.txt` (một dòng `tài_khoản mật_khẩu`, mật khẩu tối thiểu 8 ký tự, không commit).
  Đổi xong phải chạy lại hub. Đăng nhập giữ 7 ngày hoặc tới khi hub khởi động lại; sai 5 lần thì địa chỉ đó bị khoá 15 phút.
- **`start`/`attach`** (và kết nối nội bộ giữa hub với emulator) dùng `password.txt`. Mật khẩu này tự sinh lần đầu, không commit; tên đăng nhập gõ gì cũng được. Đổi mật khẩu: sửa file
  (tối thiểu 12 ký tự) rồi mở lại emulator.
- Máy không có màn hình: `xvfb-run -a ./web-remote.sh start`.

## Nhiều tab

`./web-remote.sh hub`, mở http://127.0.0.1:8780, gõ tên tab rồi bấm **+ Thêm**. Mỗi tab là một emulator riêng.

- Dữ liệu từng tab (đăng nhập đã lưu, cài đặt auto) nằm trong `tabs/<tên>/`, không commit. Tắt tab không xoá dữ liệu;
  bấm vào tab đã tắt để mở lại. Muốn xoá hẳn thì xoá thư mục đó.
- Mọi game đang chạy hiện cùng lúc trên một trang, thanh **Cỡ** chỉnh kích thước. Bấm vào màn nào thì phím và chữ vào màn đó.
- Tab chạy trên màn hình ảo (cần `Xvfb`), không hiện cửa sổ. **Tắt hub không tắt game**: hub chạy lại sẽ tự nhận các tab đang chạy.
  Muốn dừng game thì bấm ✕ trên web.
- Game tự chạy 20 hình/giây (mỗi nhịp 50 ms), đó là mức trần của web.
- Emulator mở ngoài hub: `attach` trước, rồi thêm port vào lệnh, ví dụ `./web-remote.sh hub 8780 8790`. Hub không tắt được tab loại này.
- Tối đa 10 tab chạy cùng lúc, khoảng 300 MB RAM mỗi tab (`MAX_RUNNING` trong `Hub.java`).
- Tab không tự mở lại sau khi emulator thoát hoặc máy khởi động lại.

## Cho người ở nơi khác truy cập

Đang mở ở **https://avatar.khanhmd.online** (hub port 8780) qua Cloudflare Tunnel, cấu hình trong `~/.cloudflared/khanhmd.yml`.
Trang chỉ vào được khi cả tmux `avt-hub` và `tunnel` đang chạy. Vào bằng `http://` sẽ bị chuyển sang HTTPS trước khi hỏi mật khẩu.

Server chỉ nghe ở `127.0.0.1` vì mật khẩu cần đi qua HTTPS. Đặt một tunnel phía trước:

| Cách | Lệnh |
|---|---|
| Tailscale (chỉ người trong tailnet) | `tailscale serve 8780` |
| Cloudflare Tunnel có sẵn | thêm `hostname` + `service: http://127.0.0.1:8780` vào `ingress` |

Ai có mật khẩu là toàn quyền với tài khoản game đang đăng nhập (chat, bán đồ, tiêu xu). Không có chế độ chỉ xem.

## Giao thức

Agent (một game):

- `GET /frame?<version>`: đợi tới khi màn hình khác `version` rồi trả PNG và header `X-Version`; 204 sau 5 giây không đổi.
- `POST /input` (header `X-Web-Remote: 1`), mỗi dòng một sự kiện: `down|move|up x y`, `keydown|keyup <phím>`, `text <chữ>`.

Hub (nhiều game):

- `GET /stream?<tab>,<tab>`: một luồng liên tục chứa hình của các tab, định dạng ghi ở `Hub.stream`.
- `POST /t/<tab>/input`: như `/input` ở trên.
- `GET /tabs` liệt kê tab, `POST /tabs` nhận `open <tab>` hoặc `close <tab>`.

Hub cần cookie `session`, lấy bằng `POST /login` với nội dung `tài_khoản\nmật_khẩu`; agent dùng Basic auth.
