> **Đã hoàn tác (2026-12-02):** theo yêu cầu, toàn bộ thay đổi Java bên dưới (gỡ `deCaptcha`, `config.conf`/`AppConfig`)
> đã được trả về bản gốc từ `reconstructed-project/analysis/auto-src/`. Source hiện tại giống bản gốc, vẫn gọi `http://upxu.net`.
> Tài liệu này và `java-client-decaptcha-removal.patch` chỉ còn giá trị tham khảo.
>
> **Đang có hiệu lực:** mục cuối "Giải captcha bằng captcha-ocr-service (thay upxu.net)". Client giờ gửi `deCaptcha`
> tới captcha-ocr-service, với địa chỉ lấy từ `config.properties`.

# Thay đổi Java client: gỡ `deCaptcha` (upxu.net)

Ngày: 2026-12-02. Phạm vi đã chốt: **chỉ gỡ endpoint `deCaptcha`**. Các endpoint `upxu.net` khác
(`getDefaultData`, `getFishing`, `getPeriodCaptcha`, `getAvData`, `saveAvData`) giữ nguyên.
Bối cảnh và lý do: [upxu-analysis.md](upxu-analysis.md) §6–§7.

## Các file thay đổi

Tất cả nằm trong `reconstructed-project/src/main/java/vn/lapro/`.

| File | Thay đổi | Lý do |
|---|---|---|
| `s9.java` (`case -60`) | Bỏ lời gọi `u3.m(img, ca)`; khi có ảnh thì luôn gọi `vo.J.U(img)` | Ảnh CAPTCHA luôn được vẽ, người chơi tự nhập. Sửa luôn lỗi cũ: ảnh không hiện khi bộ giải tự động chạy |
| `u3.java` | Xoá method static `m(Image, hm)`, field `b_long` + static init, `import Image` | Đây là phần duy nhất gửi `deCaptcha` (gửi kèm tên tài khoản và khoá tĩnh). Giữ `u3(_o)` và `l()` vì `_o.java:1236` dùng |
| `vh.java` | Xoá class | Callback riêng của `deCaptcha`, không còn ai tham chiếu |
| `m6.java` | `kz_boolean` mặc định `true` | Giữ hành vi nhập tay hiện có: vòng auto chờ 60 s (`r.java:208`), không tự gửi lại PIN (`v_.java`). Trước đây cờ này chỉ bật khi upxu thất bại, mà tài khoản chưa đăng ký nên upxu luôn thất bại |

Không đổi: `ka`, `dh`, `t6`, `vu`, `to`, `eg`, `uf`, `g`, `s6`, `qo`, `cz`, `ca`, `d_`, `sa`, các module fishing/farm.
Diff đầy đủ: [java-client-decaptcha-removal.patch](java-client-decaptcha-removal.patch) (khoá trong các dòng bị xoá đã thay bằng `<KEY-REDACTED>`,
nên **không** dùng `patch -R` để rollback).

## Rollback

Bản gốc của 4 file này giống hệt từng byte với `reconstructed-project/analysis/auto-src/` (đã kiểm bằng `cmp`):

```bash
cd reconstructed-project && cp analysis/auto-src/vn/lapro/{s9,u3,vh,m6}.java src/main/java/vn/lapro/ && ./build.sh
```

## Kiểm thử đã chạy

| Kiểm tra | Kết quả |
|---|---|
| `./build.sh` (ECJ `-source 1.3 -target cldc1.1`) | Build thành công `build/AvatarLAPRO.jar` (628 entry) |
| `./build.sh check` | `0 errors in 0 files` |
| Tìm `deCaptcha` trong class của JAR mới | 0 kết quả; không còn `vh.class` |
| `sha256sum -c` cho `Avatar_LAPRO_origin.jar` trước/sau build | `OK`, JAR gốc không bị đổi |

**Chưa kiểm:** chưa chạy JAR mới trong MicroEmulator với server thật, nên chưa thấy tận mắt hộp thoại CAPTCHA có ảnh,
và chưa xác nhận việc chờ 60 s đủ để nhập tay trong vòng auto.

---

# Thay đổi Java client: đưa tên miền/máy chủ ra `config.conf`

Ngày: 2026-12-02. Mọi tên miền, IP và port hardcode trong client giờ đọc từ một file
[`reconstructed-project/src/main/resources/config.conf`](../reconstructed-project/src/main/resources/config.conf).
`build.sh` đóng file này vào JAR. Sửa file rồi chạy `./build.sh` để áp dụng (J2ME không đọc được file ngoài JAR).

| Khoá | Giá trị gốc | Dùng ở |
|---|---|---|
| `game.server.names` / `.hosts` / `.ports` | `Xu So Dieu Ky, Thanh Pho Hoan My, Thanh Pho Dieu Ky` / `112.213.85.102, 112.213.85.101` / `19128, 19128` | `GameMidlet` (danh sách server dự phòng, kết nối qua `vo.D()` `socket://host:port`) |
| `srvips.vn` / `srvips.inter` | `teamobi.com/srvips/avatar2.txt`, `trochoididong.us/srvips/avatar_C.txt` / bản `inter` | `GameMidlet.a_StringArr2` (tải danh sách server, `_r.java`) |
| `teamobi.faq.url`, `teamobi.checkupdate.url`, `teamobi.terms.url` | `wap.teamobi.com/...`, `teamobi.com/dieukhoan.htm` | `_t.java` (mở trình duyệt) |
| `upxu.url` | `http://upxu.net` | URL chung cho mọi lời gọi upxu, dùng khi khoá riêng bên dưới để trống |
| `upxu.getDefaultData.url` | (trống → `upxu.url`) | `to.java`: dữ liệu khởi động |
| `upxu.getFishing.url` | (trống → `upxu.url`) | `uf.java` qua `vu.k`: license auto câu cá |
| `upxu.getPeriodCaptcha.url` | (trống → `upxu.url`) | `s6.java` qua `vu.k`: hiển thị thời hạn gói |
| `upxu.getAvData.url` / `upxu.saveAvData.url` | (trống → `upxu.url`) | `eg.java`: tải/lưu từ điển hỏi–đáp |
| `ezway.generate.url` | `https://img.ezway.mobi/api/generate` | `vv.java` |

Hành vi:
- **Đọc file:** class mới `AppConfig.java` đọc file một lần, định dạng `key = value`, `#` là comment, UTF-8.
  Thiếu file, thiếu khoá hoặc giá trị rỗng thì dùng giá trị gốc, nên client vẫn chạy như cũ.
- **Danh sách server:** ba danh sách `names`/`hosts`/`ports` phải khớp số lượng (names = hosts + 1). Lệch số lượng
  thì dùng danh sách gốc, tránh crash khi client truy cập chỉ số.
- **Danh sách server chỉ là dự phòng:** client sẽ tải danh sách thật từ `srvips.*` và cache trong RMS (`k9`).
  Muốn đổi server thật thì sửa `srvips.*`, hoặc xoá dữ liệu RMS cũ của game.
- **Không đưa vào config:** `"socket://"` (`vo.java`) và kiểm tra `"http://"` (`_y.java`). Đây là scheme và logic,
  không phải tên miền.

Kiểm tra đã chạy:
- `./build.sh`: OK, JAR có `config.conf` và `AppConfig.class`.
- `./build.sh check`: `0 errors`.
- Self-check `upxu.<msgType>.url`: để trống thì dùng `upxu.url`; điền `upxu.getFishing.url` thì chỉ `getFishing` đổi địa chỉ, `getAvData` vẫn dùng `upxu.url`.
- Self-check `AppConfig` trên JVM với JAR mới: đọc đúng mọi khoá, parse đúng BOM/CRLF/comment/dòng lỗi.
  Khi bỏ `config.conf` thì trả giá trị mặc định, không crash.
- `Avatar_LAPRO_origin.jar` không đổi (sha256 OK).
- **Chưa chạy** trong MicroEmulator với server thật.

Rollback: xoá `AppConfig.java` và `config.conf`, rồi chép lại 6 file gốc:

```bash
cd reconstructed-project && rm src/main/java/vn/lapro/AppConfig.java src/main/resources/config.conf && cp analysis/auto-src/vn/lapro/{GameMidlet,vu,to,eg,vv,_t}.java src/main/java/vn/lapro/ && ./build.sh
```

## Giải captcha bằng captcha-ocr-service (thay upxu.net)

Client gửi request `deCaptcha` như cũ (`u3 → ka → vh`, cùng giao thức mã hoá), nhưng gửi tới captcha-ocr-service
thay vì `http://upxu.net`.

**Cấu hình địa chỉ API:** file [`config.properties`](../reconstructed-project/src/main/resources/config.properties),
được đóng gói ở gốc JAR là `/config.properties`:

```properties
decaptcha.url=http://127.0.0.1:8800/api/v1/decaptcha
```

- Sửa trong source rồi build lại: `reconstructed-project/build.sh`.
- Hoặc sửa thẳng trong JAR đã build, không cần build lại:

```bash
jar uf AvatarLAPRO.jar config.properties
```

- URL phải bắt đầu bằng `http://` hoặc `https://`. Nếu thiếu file hoặc giá trị không hợp lệ, client dùng mặc định
  `http://127.0.0.1:8800/api/v1/decaptcha` (`AppConfig.java`, `u3.java`).
- Client đọc file một lần khi gửi captcha đầu tiên, nên sửa xong phải khởi động lại game.

**Các file liên quan:**

| File | Thay đổi |
|---|---|
| `AppConfig.java` | Mới: đọc `key=value` từ `/config.properties` |
| `u3.java` | Lấy URL từ `decaptcha.url` |
| `vh.java` | Hiện ảnh captcha khi không giải được (`status 0`) hoặc lỗi kết nối; `status 2` (chế độ thu mẫu) thì không làm gì |
| `v_.java` | In `[OCR] verdict=...`; khi game báo "Mã pin không chính xác" thì chuyển sang nhập tay (`kz_boolean = true`) |
| `eh.java` | Sửa lỗi decompile của Base64 (trước đây mọi request upxu đều hỏng) |
| `vu.java`, `vl.java` | Không crash khi trường `time` trong response thiếu hoặc không phải số |
