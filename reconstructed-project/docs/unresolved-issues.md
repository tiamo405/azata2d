# Vấn đề còn tồn đọng

## Đã giải quyết trong phiên 2

| Vấn đề cũ | Cách giải quyết |
|---|---|
| 5 method không có source hợp lệ (`s9.q`, `m9.v`, `e3.L`, `_e.G`, `_p.G`); 5 class phải dùng bytecode | Chứng minh 3 cờ flow-obfuscation của ZKM là hằng số (bất biến quy nạp, `decompilation-report.md` §2.1) rồi gập 1 378 nhánh rác. Sau đó Vineflower decompile được cả 5 method. Tập tham chiếu của chúng khớp bytecode (`verification-report.md`) |
| 5 class bytecode-only không có StackMap (cần `preverify` cho thiết bị thật) | Không còn class bytecode-only; ECJ sinh StackMap cho cả 519 class |
| Nhánh rác `if (_j.R()) …` khắp source, kèm code vô nghĩa như `(v4)(Object)this` | Đã gập; source không còn lời gọi `_j.R()`/`_j.c()` nào |
| Code lấy từ Procyon (đã 2 lần sai ngữ nghĩa) | Thay toàn bộ bằng Vineflower rồi sửa cơ học |

## 1. Tên class và member

Tên vẫn là tên đã obfuscate (`vo`, `t6`…). Tên gợi ý có bằng chứng nằm trong `class-mapping.md` nhưng **chưa áp
dụng vào code**. Lý do: đổi tên trong source cần công cụ refactor hiểu Java, vì nhiều tên 1–2 ký tự trùng với tên
biến và method, và patch sửa tay phụ thuộc vào tên hiện tại.
Cách làm khuyến nghị: dùng IntelliJ *Rename* (Shift+F6) từng class, sau đó chạy `./build.sh check` và `Verify`.
Sau khi đổi tên, `rebuild-sources.sh` không còn tái tạo được `src/` (patch gắn với tên cũ). Nên đổi tên như bước
cuối, sau khi đã ổn định pipeline.

## 2. Khác biệt có chủ đích hoặc vô hại so với bytecode gốc

| Khác biệt | Ảnh hưởng |
|---|---|
| Package `(default)` → `vn.lapro` | `Class.getName()` trả `vn.lapro.e5` thay vì `e5`. Chỉ dùng trong thông báo lỗi `e5.B` ("invalid parameter passed to AES init - …") và `tq.toString()` |
| Lời gọi `_j.R()`/`_j.c()`/`_9.J()`/`GameMidlet.r()` được thay bằng hằng số | Đã chứng minh tương đương. Lời gọi cũ còn có tác dụng phụ là kích hoạt khởi tạo class `_j`/`_9`, nhưng static initializer của chúng chỉ gán field của chính chúng (đã kiểm tra) |
| Field `final` bị bỏ (712), quyền override được nới (3), có thêm constructor mặc định `dv()` | không ảnh hưởng hành vi trên CLDC (không có reflection) |
| `static final` hằng số nằm trong `ConstantValue` thay vì `<clinit>` (135 class) | tương đương; giá trị được kiểm tra khớp |
| `this.getClass()` (kiểm tra null do javac sinh) bị decompiler bỏ (19 method), và 4 lần `x.getClass()` ngay sau khi `x` đã bị dereference (`d9.g`) | không bao giờ ném lỗi. Trường hợp duy nhất có thể null (`qy.l`: `this.W`) đã được khôi phục trong source |
| Phép gán dây chuyền `a = b = x` đọc lại field thay vì `dup` (`kh.l`…) | tương đương khi một luồng |
| `g(uf,long)`: `super()` đứng trước phép gán field | bytecode gán field trước `Object.<init>`; `Object()` không gọi method nào nên tương đương |
| Chuỗi giải mã là literal (interned) thay vì `new String(char[])` | chỉ khác nếu code so sánh bằng `==` với chuỗi đó |

## 3. Phạm vi kiểm chứng hành vi

Đã kiểm chứng:
- Cấu trúc (class, field, method, descriptor, `throws`, kế thừa) và vân tay tham chiếu của từng method.
- Resource giống từng byte.
- Smoke test **khởi động** ở chế độ offline: thông báo, hủy MIDlet và ảnh chụp màn hình trùng bản gốc qua nhiều lần chạy.

**Chưa** kiểm chứng: gameplay online. Bản mod tự thoát nếu không lấy được cấu hình từ `upxu.net`, và chơi thật cần
kết nối tới máy chủ game của bên thứ ba. Việc này chưa làm vì cần sự đồng ý của bạn.

Vân tay chỉ so sánh **tập** tham chiếu. Lỗi chỉ đổi luồng dữ liệu sẽ không bị phát hiện (ví dụ lỗi Procyon ở
`ks.e` phiên trước). Code CFR được ghép vào (`splices.tsv`) nên được coi là có độ tin cậy thấp hơn Vineflower một chút.

**Race lúc teardown:** khi app tự hủy, MicroEmulator đôi khi in thêm "wait thread [MIDletThread-1] end" (luồng HTTP
vừa kết thúc hoặc chưa). Bytecode đã chuẩn hóa, chưa qua decompile, cũng cho cả hai kết quả qua các lần chạy, nên
đây là khác biệt về thời điểm chứ không phải logic.

## 4. Khác

- `a.clazz` (12 KB ở gốc JAR) không phải class file, dù có đuôi `.clazz`. Nó được đọc như một gói dữ liệu:
  `m9` gọi `new cs("/a.clazz")`, `cs` mở resource bằng `DataInputStream`. Định dạng bên trong chưa giải mã;
  file được giữ nguyên.
- Manifest khai báo `CLDC-1.0` nhưng code cần CLDC 1.1 (dùng số thực). Manifest được giữ nguyên như bản gốc.
- Code của bản mod có tính năng tự động hóa (macro, bot Tài Xỉu, đa tài khoản). Chúng chỉ được tái tạo nguyên
  trạng và ghi vào tài liệu, không được chỉnh sửa hay mở rộng.
