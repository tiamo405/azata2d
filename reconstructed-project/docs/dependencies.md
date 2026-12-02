# Dependencies

Mọi `import` của mã nguồn tái tạo thuộc một trong các nhóm dưới đây. Không có thư viện bên thứ ba nào được nhúng dạng JAR
trong file gốc; các thành phần "thư viện" (JSON, AES, MD5) đã được biên dịch thẳng vào app và nằm trong `vn.lapro`.

## 1. Nền tảng Java ME (chỉ là API để biên dịch, không đóng gói vào JAR)

| Jar trong `lib/` | Nội dung | Nguồn bản sao | Dùng bởi |
|---|---|---|---|
| `cldcapi11.jar` | CLDC 1.1 (`java.lang`, `java.io`, `java.util`, `javax.microedition.io.Connection*`) | `CLIENT_NSO_217/.../tools/cldcapi11.jar` (WTK API stub) | toàn bộ |
| `midpapi20.jar` | MIDP 2.0: LCDUI, RMS, `javax.microedition.io` (Http/Socket), MIDlet, MMAPI subset (`Manager`, `Player`, `VolumeControl`) | `CLIENT_NSO_217/.../tools/midpapi20.jar` | UI, mạng, RMS, âm thanh |
| `jsr120-wma-api.jar` | JSR-120 Wireless Messaging (`MessageConnection`, `TextMessage`, …) — 5 interface | trích từ `Teamobi2026/Microemulator.jar` | `ew` (gửi SMS) |

Đây là **API specification** (stub để compile), không phải runtime implementation. Runtime do điện thoại hoặc
MicroEmulator cung cấp.

### Vì sao CLDC 1.1 chứ không phải 1.0

Manifest khai báo `MicroEdition-Configuration: CLDC-1.0`, nhưng bytecode gốc có lệnh số thực (`i2f`, `fdiv`,
`dmul`, `d2i`…; ví dụ `ks.e`, `t6`), vốn chỉ có từ CLDC 1.1. Vì vậy dự án biên dịch theo CLDC 1.1. Manifest
được giữ nguyên như bản gốc.

## 2. API theo class

| API | Class (tên gốc) |
|---|---|
| `javax.microedition.midlet.MIDlet` | `GameMidlet` |
| `javax.microedition.lcdui.Canvas` | `vs` (→ `vo`), hằng số phím ở `q5` |
| `javax.microedition.lcdui.Form/List/TextField/Alert/Ticker/StringItem/ChoiceGroup/Command` | `tb`, `kh`, `q3`, `tg`, `_w`, `wq`, `_6`, `vo` |
| `javax.microedition.io.SocketConnection` | `qf`, `u0`, `w5`, `w9` |
| `javax.microedition.io.HttpConnection` | `GameMidlet`, `ka` |
| `javax.microedition.rms.RecordStore` | `qm`, `tn`, `k9`, `sa` |
| `javax.microedition.media.*` | `kj` |
| `javax.wireless.messaging.*` (JSR-120) | `ew` |

## 3. Thư viện "nhúng" trong mã nguồn

| Class | Tương đương | Bằng chứng |
|---|---|---|
| `t6`, `qk`, `lb`, `kd`, `ml`, `sh` | org.json bản cho J2ME (`JSONObject`, `JSONArray`, `JSONTokener`, `JSONException`, …) | thông báo lỗi trùng nguyên văn với org.json |
| `e5` | BouncyCastle `AESEngine` | thông báo lỗi giống BouncyCastle |
| `sz`, `sp` | `GeneralDigest`, `MD5Digest` | hằng MD5 `0x67452301`, `0xd76aa478` |

## 4. Công cụ dùng trong quá trình tái tạo (`tools/`)

| Công cụ | Phiên bản | Nguồn | Vai trò |
|---|---|---|---|
| ASM (`asm`, `asm-tree`, `asm-commons`, `asm-analysis`, `asm-util`) | 9.8 | `~/.m2` + Maven Central | khử obfuscation và kiểm chứng (`tools/deobf`) |
| ECJ (Eclipse Compiler) | 3.32.0 | `CLIENT_NSO_217/.../tools/ecj.jar` | compile-check Java 1.4, build `-target cldc1.1` (sinh StackMap/preverify) |
| CFR | 0.152 | Maven Central `org.benf:cfr` | decompiler |
| Vineflower | 1.10.1 | Maven Central `org.vineflower:vineflower` | decompiler chính |
| Procyon | 0.6.0 | GitHub release `mstrobel/procyon` | decompiler phụ |
| MicroEmulator | (bản trong `Teamobi2026/`) | có sẵn trên máy | smoke test (`tools/smoke`), không đóng gói |

FernFlower (bản trong IntelliJ) không được dùng riêng: Vineflower là fork mới hơn của nó. JADX không phù hợp
(dành cho DEX). Recaf chỉ có GUI, không cần cho pipeline tự động.

## 5. Dependency không xác định

Không có: mọi tham chiếu ngoài `vn.lapro` đều được ECJ phân giải bằng 3 jar API ở trên (0 lỗi biên dịch).
