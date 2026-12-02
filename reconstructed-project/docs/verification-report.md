# Báo cáo kiểm chứng

Ba mức so sánh. Không mức nào khẳng định **tương đương hành vi toàn bộ**; phạm vi đã và chưa kiểm chứng được ghi rõ.

## 1. Cấu trúc: bản build lại so với bytecode đã chuẩn hóa

Công cụ: `tools/deobf/src/Verify.java` (ASM). Đối tượng so sánh là `analysis/normalized/classes` (bytecode gốc sau
khi khử obfuscation và gập cờ) với `build/classes` (biên dịch từ `src/main/java`). Báo cáo chi tiết:
`analysis/verification/structure-vs-normalized.tsv`.

```
./build.sh
java -cp "tools/deobf/build:tools/lib/*" Verify analysis/normalized/classes build/classes \
     analysis/verification/structure-vs-normalized.tsv lib/cldcapi11.jar lib/midpapi20.jar lib/jsr120-wma-api.jar
```

| Hạng mục | Kết quả |
|---|---|
| Số class | 519 = 519, cùng tên, cùng package; **cả 519 đều biên dịch từ source** |
| Access flags, superclass, interface | khớp 100% |
| Field (tên, descriptor, access) | khớp 100% (field synthetic của compiler được bỏ qua) |
| Method (tên, descriptor, access, `throws`) | khớp 100%; khác biệt duy nhất: có thêm constructor mặc định `dv.<init>()` mà Java bắt buộc sinh |
| `<clinit>` | 135 class không còn `<clinit>` vì chỉ gán hằng số; mỗi giá trị đã được kiểm tra khớp attribute `ConstantValue` của bản build lại |
| Vân tay method (tập method gọi, field đọc/ghi, kiểu `new/instanceof/anewarray`, chuỗi, `athrow/monitorenter`; owner được chuẩn hóa về class khai báo) | 3 138 method: **3 012 trùng hoàn toàn**, 103 chỉ khác số lần, **23 khác tập tham chiếu** (đã phân loại bên dưới) |

Năm method trước đây không decompile được (`s9.q`, `m9.v`, `e3.L`, `_e.G`, `_p.G`) giờ đều có tập tham chiếu khớp bytecode.

### 23 method khác tập tham chiếu (đều đã xác minh vô hại)

| Mẫu | Method | Giải thích |
|---|---|---|
| javac sinh `x.getClass()` để kiểm tra null, decompiler bỏ đi | `_2.y`, `_7.y`, `_e.v`, `_l.i`, `_o.j`, `_o.k`, `_v.<init>/E/L/Z/e/l/v`, `d9.g/i/v/y`, `lq.y`, `m0.V` (19) | đã kiểm tra bằng chương trình: receiver là `aload_0` (`this`, không bao giờ null), hoặc `aload_2` đã bị `getfield` ngay trước đó (`d9.g`). Trường hợp duy nhất receiver có thể null (`qy.l`, `this.W`) đã được khôi phục trong source |
| Phép gán lồng `dup; putfield` thành gán rồi đọc lại | `kh.l` | cùng giá trị khi một luồng |
| Đọc field vào biến không dùng, receiver là `this` | `r.run`, `s9.m` | không thể ném NPE nên bỏ được |
| Khác kiểu tĩnh của receiver khi gọi virtual (`sz.e` thành `sp.e`; `sp` override `sz`) | `tv.j` | cùng đích dispatch |

### Lỗi ngữ nghĩa do kiểm chứng này phát hiện (phiên 1)

`_c.y` (gọi đệ quy thay vì `super`), `vo.run` (mất `synchronized`), 5 method rỗng "Couldn't be decompiled".
Sau khi gập cờ, decompile lại không còn các lỗi này: chúng không xuất hiện trong danh sách lệch.

### Giới hạn

Vân tay chỉ so sánh **tập** tham chiếu. Lỗi chỉ đổi luồng dữ liệu (ví dụ dùng sai biến, sai hằng) sẽ không bị phát
hiện, như lỗi của Procyon ở `ks.e` phiên 1 (đã sửa nhờ đọc bytecode). Hiện source không còn code Procyon.

### Kiểm chứng riêng cho bước gập cờ

Bước gập cờ là biến đổi bytecode → bytecode, được chứng minh trong `FlowFold.java`:
- tiền điều kiện kiểm tra trên bytecode;
- bất biến quy nạp được kiểm tra lại sau khi gập;
- `BasicVerifier` chạy trên từng method đã sửa.

Smoke test ở §3 chạy cả bytecode đã gập (`analysis/normalized.jar`) lẫn bản build lại.

## 2. Bản build lại so với JAR gốc

| Hạng mục | Gốc | Build lại | Ghi chú |
|---|---|---|---|
| Class | 519 | 519 | ánh xạ 1-1 qua `analysis/normalize-report/mapping.tsv` |
| Resource | 99 | 99 | **giống từng byte** (so bằng `cmp`) |
| Manifest | 10 thuộc tính | giống + `Created-By` | do công cụ `jar` thêm |
| Field | 3 453 | 3 453 − field bảng ZKM đã gỡ (chuỗi, hằng số, cache) | danh sách ở dòng `removed-field` trong `mapping.tsv` |
| Method | 3 377 | − accessor hằng số đã gỡ + 5 `clinit_()` + `dv.<init>` | 96 helper `a(Exception)` vẫn giữ (không còn ai gọi) |
| Class file version | 48.0, không StackMap | 45.3 + StackMap CLDC cho cả 519 class | build bằng ECJ `-target cldc1.1` |

So sánh bytecode từng byte là không khả thi (khác compiler, chuỗi/hằng đã giải mã). So sánh ở mức cấu trúc nằm ở mục 1.

## 3. Smoke test (chạy thật)

Công cụ: `tools/smoke/run-emulator.sh <jar> <out> [giây]`. Chạy MicroEmulator trên màn hình ảo Xvfb, trong user
namespace **không có mạng** (`unshare -rn`), với thư mục home tạm, nên không đụng dữ liệu RMS thật và không kết nối
máy chủ nào.

| | JAR gốc | Bytecode đã chuẩn hóa | Build lại (ECJ) | Build Maven (javac) |
|---|---|---|---|---|
| Khởi động, tạo `vo`, nạp resource | ✓ | ✓ | ✓ (×3) | ✓ |
| `to.m` → `ka` → `upxu.net` thất bại → "Không thể lấy dữ liệu, auto không thể dùng được!" → `notifyDestroyed` | ✓ | ✓ | ✓ (×3) | ✓ |
| "all 2 thread(s) finished", không có exception | ✓ | ✓ | ✓ (×3) | ✓ |
| Ảnh màn hình so với bản gốc (ImageMagick `compare -metric AE`) | — | — | **0 pixel** (×3) | **0 pixel** |

Có khác biệt nhỏ về thời điểm: dòng "wait thread [MIDletThread-1] end" lúc teardown có khi xuất hiện, có khi
không. Chính bytecode đã chuẩn hóa (chưa qua decompile) cũng dao động như vậy giữa các lần chạy, nên đây là race
trong emulator, không phải khác biệt logic.

Log và ảnh: `analysis/verification/smoke/` (`original.*`, `rebuilt*.*`, `normalized-run*.*`, `maven.*`).

**Chưa kiểm chứng:** mọi luồng sau khi kết nối mạng (đăng nhập, gameplay, minigame, bot). Việc đó cần kết nối tới
máy chủ của bên thứ ba và cần sự đồng ý của bạn.

## 4. Tái lập

`tools/decompilation-scripts/rebuild-sources.sh` chạy lại toàn bộ trên một bản sao sạch (chỉ gồm JAR gốc, `lib/`,
`tools/`), rồi so sánh với `src/main/java` hiện tại. Kết quả ghi ở mục 5.

## 5. Kết quả chạy tái lập

Chạy ngày 2026-12-01 trên bản sao sạch, tuần tự, heap giới hạn, mất khoảng 7 phút. Mọi bước trung gian cho cùng con
số với lần làm gốc:
- giải mã ZKM 211/2 394 và 88/1 419;
- gập 225 lần đọc cờ, bất biến được chứng minh;
- 496 class sạch sau bước chọn;
- 36 lỗi sau bước ghép;
- 0 lỗi sau patch.

```
src/main/java  IDENTICAL   (không có file .orig/.rej)
```

Các lần kiểm thử tái lập trước đó đã phát hiện và sửa 2 lỗi của script:
- thiếu thư mục `build/` trên checkout sạch;
- `patch` để lại file `.orig`, nay dùng `--no-backup-if-mismatch`.
