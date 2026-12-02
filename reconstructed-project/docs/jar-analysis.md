# Phân tích JAR đầu vào

## Thông tin file

| Mục | Giá trị |
|---|---|
| File | `Avatar_LAPRO.jar` (bản sao làm việc: `analysis/original-jar/`, file gốc không bị sửa) |
| SHA-256 | `c30930a7892e5b88222bb53320f4188a6132e1d8cabd277013209902485df675` |
| Kích thước | 1 137 288 byte nén, 1 820 759 byte giải nén, 618 entry |
| Class file version | 48.0 (Java 1.4) cho toàn bộ 519 class |
| Obfuscator | **Zelix KlassMaster 27.0.2** (chuỗi `ZKM27.0.2E` trong constant pool) |

## MANIFEST.MF

```
MIDlet-1: Avatar LAPRO,/icon.png, vn.lapro.GameMidlet
MIDlet-Name: Avatar LAPRO
MIDlet-Vendor: TeaMobi
MIDlet-Version: 26.11.8
Mod-Version: Avatar26118
MicroEdition-Configuration: CLDC-1.0
MicroEdition-Profile: MIDP-2.0
MIDlet-Permissions: javax.microedition.io.Connector.socket, javax.microedition.io.Connector.http,
                    javax.microedition.io.Connector.sms, javax.wireless.messaging.sms.send
MIDlet-Jar-URL: AvatarLAPRO.jar
Nokia-MIDlet-On-Screen-Keypad: no
```

- Entry point: `vn.lapro.GameMidlet extends javax.microedition.midlet.MIDlet`.
- `Mod-Version` và tên "LAPRO" cho thấy đây là **bản mod** của game Avatar (TeaMobi), không phải bản phát hành gốc.
- Manifest khai báo CLDC-1.0 nhưng bytecode có dùng `float`/`double` (`i2f`, `fdiv`, `dmul`, `d2i`… trong 14 lệnh) → thực tế cần **CLDC 1.1**.

## Số liệu

| Mục | Số lượng |
|---|---|
| Class | 519 (499 class thường, 9 abstract, 11 interface) |
| Package | 2: default package (518 class) + `vn.lapro` (chỉ `GameMidlet`) |
| Field / method | 3 453 / 3 377 |
| Lệnh bytecode | 279 108 |
| Resource (không phải .class) | 99 file |

Class lớn nhất (byte): `_6` 59 176, `m9` 55 713, `d9` 55 587, `s9` 33 604, `_e` 31 422, `e5` 29 418, `vo` 28 447, `cx` 25 923.
Danh sách đầy đủ: `analysis/normalize-report/inventory.tsv`.

## Resource

| Thư mục | File | Ghi chú |
|---|---|---|
| `/` | 8 | `icon.png`, `hello16.png`, `agent.txt`, `provider.txt` (đọc bằng `getResourceAsStream("/agent.txt")`, `"/provider.txt"`), `DataVQBD` (văn bản UTF-8 dạng `câu hỏi|đáp án`), `vietnamese.cm.dict` + `LICENSE.vietnamese.cm.dict` (từ điển), `a.clazz` (12 KB dữ liệu nhị phân, **không phải class file**; được `m9` nạp qua `new cs("/a.clazz")`) |
| `normal/` | 16 | `*.av` (gói dữ liệu đồ họa riêng của game), `data.png`, `bg.av`, `citiMap`… |
| `normal/card/` | 19 | ảnh lá bài |
| `normal/data/` | 3 | `data`, `h0`, `h1` |
| `normal/font/` | 8 | font bitmap |
| `normal/on/` | 29 | `*.on` (ảnh/khung UI đóng gói) |
| `normal/race/` | 15 | tài nguyên minigame đua xe |

Mọi đường dẫn resource tìm thấy trong chuỗi đã giải mã là **tuyệt đối** (`/agent.txt`, `/main.av`, `/provider.txt`, …) nên việc chuyển class sang package `vn.lapro` không làm hỏng việc nạp resource.

## API phụ thuộc

| API | Class dùng |
|---|---|
| MIDP 2.0 LCDUI (`Canvas`, `Form`, `List`, `TextField`, `Alert`, …) | `vs`, `vo`, `tb`, `kh`, `q3`, `tg`, `_w`, `wq`, `_6` |
| `javax.microedition.io` (`SocketConnection`, `HttpConnection`, `Connector`) | `qf`, `u0`, `w5`, `w9`, `ka`, `GameMidlet`, `ew` |
| RMS (`RecordStore`) | `qm`, `tn`, `k9`, `sa` |
| MMAPI subset của MIDP 2.0 (`Manager`, `Player`, `VolumeControl`) | `kj` |
| **JSR-120 WMA** (`MessageConnection`, `TextMessage`) | `ew` |
| CLDC 1.1 (`java.lang`, `java.io`, `java.util`) | toàn bộ |

Không có thư viện bên thứ ba nhúng dạng JAR. `e5` là một bản AES engine (thông báo lỗi giống BouncyCastle `AESEngine`) được biên dịch thẳng vào app.

## Kiến trúc sơ bộ (từ chuỗi đã giải mã + cây kế thừa)

- `GameMidlet` → khởi tạo, tải danh sách IP máy chủ qua HTTP (`teamobi.com/srvips/…`, `trochoididong.us/srvips/…`), IP dự phòng `112.213.85.101/102`.
- `vs extends Canvas`, `vo extends vs implements Runnable, CommandListener` → canvas/vòng lặp game chính.
- `hm` (1 method `l()`, **209 class implement**) → interface callback kiểu "action"; đa số implementer là inner/anonymous class đã bị ZKM làm phẳng (mất attribute `InnerClasses`).
- `li(String, hm)` (45 subclass) → mục menu/lệnh gắn callback.
- `hj` (Data streams) + `tt.C(hj)` → message mạng và interface xử lý message.
- `el` → nhóm service gửi lệnh (`sa`, `sr`: `doCommunicate`, `requestShop`, `doJoinPark`, …).
- `mp` → cài đặt macro / phím nóng / "speed" — tính năng tự động hóa do bản mod thêm vào.

Chi tiết: `docs/architecture.md`, `docs/class-mapping.md`.

## Dấu hiệu obfuscation (ZKM 27)

| Kỹ thuật | Quy mô | Xử lý |
|---|---|---|
| Đổi tên class/member thành 1–2 ký tự, class ở default package | 518 class | giữ tên gốc; chỉ đổi tên khi bắt buộc để hợp lệ trong Java |
| Overload mạnh: nhiều field cùng tên khác kiểu, method chỉ khác kiểu trả về | 1 399 field, 48 họ method | đổi tên tối thiểu `ten_Kieu` |
| Mã hóa chuỗi (XOR 7 khóa, giải mã trong `<clinit>`) | 211 class, 2 394 chỗ đọc | giải mã bằng emulator, thay bằng literal |
| Mã hóa hằng số int/long (bảng `long[]` + accessor `a(int,long)`) | 88 class, 1 419 lời gọi | giải mã, thay bằng literal |
| Exception obfuscation: `catch (Exception e) { throw a(e); }` | 2 063 handler | gỡ khi chứng minh được tương đương |
| Xóa `throws` (attribute `Exceptions`) | toàn bộ | suy luận lại cho 90 method |
| Flow obfuscation (cờ tĩnh `GameMidlet.V`, `_9.V`, `_j.h`; stack juggling `dup_x2/swap`) | 223 method | chứng minh 3 cờ là hằng (bất biến quy nạp), gập 1 378 nhánh |

## Vấn đề phát hiện

1. Class ở default package không thể được tham chiếu từ `vn.lapro.GameMidlet` trong mã nguồn Java → phải dời toàn bộ sang `vn.lapro` (cùng package với `GameMidlet`, giữ nguyên quyền truy cập package-private).
2. `e5.B(...)` và `tq.toString()` gọi `Class.getName()`: sau khi dời package, tên trả về đổi từ `xx` thành `vn.lapro.xx` (xem `docs/unresolved-issues.md`).
3. Manifest ghi CLDC-1.0 nhưng code dùng số thực → build theo CLDC 1.1.
4. `a.clazz` không phải class Java mà là gói dữ liệu do `cs` đọc (`new cs("/a.clazz")` trong `m9`); định dạng bên trong chưa giải mã.
