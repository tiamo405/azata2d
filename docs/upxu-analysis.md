# Phân tích cơ chế CAPTCHA và dependency `upxu.net`

Giai đoạn 1 — chỉ đọc, không sửa code. Mọi tên class/method/dòng dưới đây đã được đối chiếu với source thực tế
trong `reconstructed-project/src/main/java/vn/lapro/` (bản tái tạo, ECJ biên dịch được 519/519 class).
Tên class là tên obfuscated (ZKM) — chỉ dùng để định vị, không mang nghĩa.

> **Lưu ý nguồn:** repo này được tái tạo từ `Avatar_LAPRO_origin.jar` (README gọi là `Avatar_LAPRO.jar`),
> **không phải** `avatar_angelchip_build11_onlyFishing.jar` như mô tả dự án. Không tìm thấy file đó trong repo.
> Nếu đó là một bản khác, cần decompile và đối chiếu lại trước Giai đoạn 7.

> **Bảo mật:** source chứa khoá mã hoá tĩnh dùng cho payload gửi `upxu.net` (`u3.java:66`, `vh.java:13`,
> `to.java:11`). Tài liệu này cố ý không chép giá trị khoá.

## 1. Tóm tắt

- `upxu.net` **không chỉ** là dịch vụ CAPTCHA. Đây là backend của nhà cung cấp bản mod "LAPRO": cấu hình khởi động,
  kiểm tra thời hạn sử dụng (license) auto câu cá, thời hạn giải captcha, từ điển hỏi–đáp và giải captcha.
  Tổng cộng **6 endpoint (`msgType`)**, tất cả đi qua một class HTTP chung `ka`.
- Chỉ **2 endpoint** liên quan CAPTCHA: `deCaptcha` (giải tự động) và `getPeriodCaptcha` (xem thời hạn gói).
- Luồng CAPTCHA của game (server gửi ảnh → người chơi nhập → gửi lại server qua lệnh `-60`) **không phụ thuộc**
  `upxu.net`. `upxu.net` chỉ được chèn vào giữa để tự điền đáp án.
- Gỡ `deCaptcha` thì luồng nhập tay vẫn còn nguyên, và còn sửa được một lỗi hiện tại: khi bộ giải tự động chạy,
  ảnh CAPTCHA **không bao giờ được vẽ** lên hộp thoại (xem §4.3).
- **Không được** gỡ toàn bộ `upxu.net`: `getFishing` bật/tắt auto câu cá (`m6.kK`), `getDefaultData` nạp cấu hình
  khởi động (`r.I = farmCodeData`, danh sách map/NPC sự kiện...). Gỡ hai endpoint đó sẽ phá module fishing.

## 2. Bản đồ dependency `upxu.net`

Tìm `upxu` trên toàn bộ source: 5 vị trí gọi, tất cả là `new Thread(new ka(payload, "http://upxu.net", msgType, callback)).start()`.

| `msgType` | Nơi gọi | Kích hoạt bởi | Callback | Tác dụng | Liên quan CAPTCHA |
|---|---|---|---|---|---|
| `deCaptcha` | `u3.m()` — `u3.java:66` | Server gửi lệnh `-60` có ảnh (`s9.java:843`) | `vh` | Tự điền đáp án vào ô nhập và gửi | **Có** |
| `getPeriodCaptcha` | `s6.l()` → `vu.k()` — `s6.java:9`, `vu.java:67` | Menu "Thời hạn giải captcha" (`cz.java:11`) | `qo` | Hiện thông báo thời hạn gói | **Có** (chỉ hiển thị) |
| `getFishing` | `uf.l()` → `vu.k()` — `uf.java:9` | Menu "Thời hạn auto câu cá" (`cz.java:12`) và đầu vòng auto `r.java:79` | `g` | Đặt `m6.kK` (cho phép auto câu cá) và `m6.B` (màu) | Không — **fishing phụ thuộc** |
| `getDefaultData` | `to.m()` — `to.java:14` | Khởi động, `_0.java:65` ("Đang chờ lấy dữ liệu hệ thống") | `sy` → `to.X()` | Cấu hình sự kiện, `r.I` (farmCodeData), thông báo phiên bản; lỗi → "auto không thể dùng được" | Không — **auto phụ thuộc** |
| `getAvData` | `eg.b()` — `eg.java:109` | `d9.java:913` (`Td == 6`) | `vl` | Tải từ điển hỏi–đáp | Không |
| `saveAvData` | `eg.x()` — `eg.java:86` | Lưu câu hỏi/đáp án | `l7` | Gửi câu hỏi–đáp lên server | Không |

`GameMidlet.a(String)` (`GameMidlet.java:114`) cũng mở `HttpConnection` (GET) nhưng không dùng `upxu.net` — ngoài phạm vi.

## 3. Các class liên quan CAPTCHA (đã xác minh)

| Class | Vai trò thực tế | Ghi chú |
|---|---|---|
| `s9` | Bộ phân phối gói tin server. `case -60` (`s9.java:819-848`) nhận thông điệp + ảnh tuỳ chọn | **Tiếp nhận ảnh** |
| `d_` | Hộp thoại nhập liệu (`vo.J`). `c()` dòng 69 dựng hộp thoại + callback; `U(Image)` dòng 28 gắn ảnh; `v_q5` là ô nhập | **Hiển thị + nhập tay** |
| `ca` | Callback xác nhận (`hm`). `l()` dòng 12 đọc `vo.J.v_q5.L()` và gọi `sa.U(id, flag, text)` | **Gửi đáp án** |
| `sa` | Gửi gói tin. `U(int, byte, String)` dòng 267 ghi lệnh `-60`: `int id`, `byte flag`, `UTF text` | Luồng gốc của game |
| `u3` | `static m(Image, hm)` dòng 24: chuyển ảnh thành chuỗi 0/1, gửi `deCaptcha` | **Xử lý ảnh + gửi upxu** |
| `ka` | `Runnable` HTTP POST chung cho mọi endpoint `upxu.net` | **Gửi HTTP** — dùng chung |
| `vh` | Callback (`q4`) của `deCaptcha`: giải mã, điền đáp án, gọi `ca.l()` | **Nhận response** |
| `dh` | Mã hoá/giải mã payload (dùng chung cho mọi endpoint) | Không sửa |
| `t6` | Đối tượng JSON tự viết (`g`/`t` = put, `Q`/`O` = get) | Không sửa |
| `m6.kz_boolean` | Cờ "giải tự động thất bại" | Xem §6 |
| `s6`, `qo` | Menu + callback `getPeriodCaptcha` | Chỉ hiển thị |

Lưu ý tên: `u3` còn có constructor `u3(_o)` và `l()` dùng làm callback "huỷ" cho `vo.B(...)` ở `_o.java:1236` —
**không liên quan** CAPTCHA. Chỉ method static `u3.m()` là phần CAPTCHA. Không được xoá cả class `u3`.

## 4. Luồng CAPTCHA hiện tại

```
Server ──(-60: id, flag, msg, flag2, [ảnh PNG])──▶ s9 case -60
  │ f.r(msg) khớp câu hỏi "Witch" (m9.r_int==58)? → tự trả lời, return       (ngoài phạm vi)
  │ ca = new ca(id, flag)
  │ vo.J.c(msg, ca, ...)            ── dựng hộp thoại d_ + ô nhập v_q5
  │ có ảnh?
  │   ├─ u3.m(img, ca) == true ─▶ return  (ảnh KHÔNG được vẽ)
  │   │     └─ Thread: ka POST http://upxu.net msgType=deCaptcha
  │   │            └─ vh.T(resp): status==1 → v_q5.M(đáp án); sleep 3s; ca.l()
  │   │                           status!=1 → kz_boolean=true; sleep 3s; vo.I(message)
  │   │            └─ vh.J(): vo.I("Không thể lấy dữ liệu captcha")
  │   └─ u3.m(img, ca) == false ─▶ vo.J.U(img)   (vẽ ảnh, người chơi tự nhập)
  │
Người chơi bấm xác nhận ─▶ ca.l() ─▶ sa.U(id, flag, text) ─▶ Server (-60)
```

### 4.1. Điều kiện chạy bộ giải tự động (`u3.java:25`)

`GameMidlet.a_int == 3 && !GameMidlet.a_m6.kz_boolean`. Trạng thái `a_int == 3` chỉ xuất hiện khi vòng auto
(`r.run()`) đang chạy — tức CAPTCHA tự động chỉ áp dụng khi đang treo auto. Ngoài trạng thái 3, `u3.m()` trả `false`
và luồng nhập tay chạy bình thường.

### 4.2. Request `deCaptcha`

`ka.run()` (`ka.java:25-60`):

- `POST http://upxu.net` (HTTP thường, **không TLS**), header `Content-Type: application/json; charset=utf-8`,
  `msgType: deCaptcha`, `Connection: keep-alive`, `Content-length`.
- Body: chuỗi `dh(khoá tĩnh).G(json)` — JSON đã mã hoá. JSON gốc (`u3.java:56-60`):

| Trường | Giá trị |
|---|---|
| `captchaText` | Ảnh nhị phân hoá: mỗi pixel ARGB `-1` (trắng) hoặc `0` (trong suốt) → `1`, còn lại → `0`; nối theo hàng thành chuỗi `W×H` ký tự |
| `userName` | Tên tài khoản game (`_t.o().HD.L().trim()`) |
| `memory` | `Runtime.totalMemory() / 1024` (KB) |
| `providerAndClientType` | `_z.Q + ":" + _w.c_String + ":" + d9.t_String` |
| `platform` | `microedition.platform` hoặc `"null"` |

### 4.3. Response và callback

- `ka`: HTTP 200 → đọc toàn bộ body UTF-8 → `q4.T(body)`; mã khác 200 hoặc exception → `q4.J()`.
- `vh.T()` giải mã bằng cùng khoá tĩnh, đọc `status` (int), `captcha` (đáp án), `message`.
- **Bất đồng bộ:** `u3.m()` trả `true` ngay khi `Thread.start()` thành công, trước khi có response. Hệ quả:
  - Ảnh không bao giờ được vẽ (`s9` return trước `vo.J.U(img)`).
  - Nếu upxu thất bại, người chơi thấy hộp thoại trống ảnh, chỉ có thông báo lỗi → không thể tự nhập.
  - Không có timeout riêng; phụ thuộc timeout mặc định của `HttpConnection`.
  - `vh` gọi `Thread.sleep(3000)` và UI (`vo.J.v_q5.M`, `ca.l()`) từ thread mạng, không đồng bộ với thread UI.

### 4.4. Rủi ro của dependency hiện tại

- Gửi **tên tài khoản** + thông tin thiết bị tới bên thứ ba qua HTTP không mã hoá đường truyền.
- Khoá mã hoá payload nằm trong JAR → ai có JAR đều giải mã được.
- Gói `deCaptcha` trả phí; không đăng ký thì `status != 1` → kz_boolean=true → về nhập tay (nhưng thiếu ảnh, xem trên).

## 5. Cấu trúc gói tin CAPTCHA gốc của game (giữ nguyên)

| Chiều | Lệnh | Nội dung |
|---|---|---|
| Server → Client | `-60` | `int id`, `byte flag`, `UTF message`, `byte flag2`, [`short len`, `byte[len]` ảnh] |
| Client → Server | `-60` | `int id`, `byte flag`, `UTF text` (`sa.java:267-280`) |

Lệnh `-60` dùng chung cho CAPTCHA và nhập mã PIN (`msg` chứa "nhập mã pin" → hộp thoại kiểu 1).

## 6. Biến trạng thái ảnh hưởng hiển thị

| Biến | Ghi | Đọc | Ảnh hưởng |
|---|---|---|---|
| `GameMidlet.a_int` | `dy.java:7` (=8), `s9.java:36` (=8), `qb.java:143` | `u3.java:25`, `r.java`, `v_.java` | `== 3` (đang auto) mới gọi upxu |
| `m6.kz_boolean` | **Chỉ** `vh.java:14` (=true khi upxu thất bại). Không có chỗ nào reset về false | `u3.java:25`, `r.java:208`, `v_.java:50,57,68` | Xem dưới |
| `vo.Gs` | `d_.c()`, `d_.x()`, `vo.p()`, `d_` case 120 | toàn UI | Hộp thoại đang hiển thị |
| `d_.I` (Image) | `d_.U()`, `d_.g()` (=null) | `d_.y()` | Có vẽ ảnh CAPTCHA hay không |

`kz_boolean` thực chất là cờ **"đang ở chế độ nhập tay"**:

- `r.java:208`: vòng auto chờ hộp thoại — `kz ? 60 000 ms : 10 000 ms` trước khi gửi lại yêu cầu
  (`vo.e()` + `sx.D().Y()` + `e7.O()`). 60 s là thời gian cho người chơi tự gõ.
- `v_.java:49-77`: khi `kz == true`, không tự gửi lại mã PIN, sai PIN thì hiện hộp thoại `k3` để người chơi xử lý.

**Hệ quả quan trọng cho Giai đoạn 7:** nếu chỉ xoá `vh`, `kz_boolean` sẽ luôn `false` → vòng auto gửi lại yêu cầu
sau 10 s, có thể đè hộp thoại CAPTCHA trước khi người chơi gõ xong. Muốn giữ hành vi nhập tay hiện có thì phải giữ
`kz_boolean = true` ở trạng thái mặc định khi không còn bộ giải tự động (hành vi tương đương "upxu luôn thất bại").

## 7. Code có thể gỡ / phải giữ

**Có thể gỡ (chỉ phục vụ `deCaptcha`):**

| Vị trí | Thay đổi đề xuất |
|---|---|
| `s9.java:842-847` | Bỏ lời gọi `u3.m()`; luôn gọi `vo.J.U(img)` khi có ảnh |
| `u3.m()` (`u3.java:24-75`) và `b_long` | Xoá method static; **giữ** constructor `u3(_o)` và `l()` (dùng ở `_o.java:1236`) |
| `vh.java` | Xoá cả class (chỉ được `u3.m()` dùng) |
| `m6.kz_boolean` | Không xoá field; đặt mặc định `true` (xem §6) |

**Tuỳ chọn (cần bạn quyết):** `s6`, `qo` và mục menu "Thời hạn giải captcha" (`cz.java:11`) — chỉ hiển thị thời hạn
gói giải captcha trên `upxu.net`. Sau khi gỡ `deCaptcha` thì vô nghĩa, nhưng không gây hại.

**Phải giữ:** `ka`, `dh`, `t6`, `tv.j`, `vu.k/Q/d/b` (dùng chung cho `getFishing`, `getDefaultData`, `getAvData`);
`to`, `sy`, `uf`, `g`, `eg`, `vl`, `l7`; `ca`, `d_`, `sa.U` (luồng nhập tay gốc).

## 8. Kiến trúc thay thế đề xuất

```
┌─────────────────────────────┐          ┌───────────────────────────────────┐
│ Java ME client (LAPRO)      │          │ captcha-ocr-service (Python)      │
│                             │  không   │                                   │
│ s9 -60 → d_ (vẽ ảnh) →      │  kết nối │ FastAPI  POST /api/v1/ocr         │
│ người chơi gõ → ca → sa -60 │ ◀──────▶ │ validate → preprocess → OCR       │
│                             │          │ đánh giá trên CAPTCHA tổng hợp    │
│ (upxu: chỉ còn getFishing,  │          │ Docker, /health, /api/v1/info     │
│  getDefaultData, AvData)    │          │                                   │
└─────────────────────────────┘          └───────────────────────────────────┘
```

- Java client: gỡ `deCaptcha`, CAPTCHA quay về nhập tay hoàn toàn (đồng thời sửa lỗi không hiện ảnh).
  Không có HTTP client nào gọi OCR service.
- OCR service: project Python độc lập, kiểm thử bằng CAPTCHA tổng hợp do chính project sinh ra.
  Không có endpoint tương thích giao thức `deCaptcha`, không dùng định dạng chuỗi 0/1 của client, không huấn luyện
  hay tinh chỉnh trên ảnh CAPTCHA lấy từ game.

## 9. Câu hỏi mở trước khi sang Giai đoạn 2/7

1. ~~Phạm vi gỡ `upxu.net`~~ — **Đã chốt (2026-12-02): chỉ gỡ `deCaptcha`.** Đã thực hiện, sau đó **đã hoàn tác** theo yêu cầu, xem
   [java-client-changes.md](java-client-changes.md).
2. JAR nguồn: xác nhận repo này (`Avatar_LAPRO_origin.jar`) là bản cần sửa, hay cần decompile
   `avatar_angelchip_build11_onlyFishing.jar`.
3. ~~Vị trí~~ — Đã thực hiện: tài liệu ở `docs/`, service ở `captcha-ocr-service/` tại gốc repo, tách khỏi `reconstructed-project/`.
