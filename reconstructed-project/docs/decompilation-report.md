# Báo cáo decompile

Toàn bộ quá trình tái lập được bằng `tools/decompilation-scripts/rebuild-sources.sh` (JAR gốc → `src/`). Các bước
nặng chạy **tuần tự** với heap giới hạn (`-Xmx1g`/`2g`, `nice`), vì máy build không có swap.

## 1. Pipeline

```
Avatar_LAPRO.jar ──unzip──► analysis/extracted/
   │  tools/deobf (ASM 9.8)            analysis/normalize-report/*  (inventory, strings, mapping, logs)
   ▼
analysis/normalized.jar  ──CFR / Vineflower / Procyon (+2 biến thể)──► analysis/decompiler-comparison/<tool>/
   │  ECJ compile-check từng cây (Java 1.4, CLDC 1.1 + MIDP 2.0 + WMA)
   ▼
select-best.py (chọn theo class) ─► splice-methods.py (ghép theo method) ─► manual-fixes.patch ─► src/main/java
```

## 2. Chuẩn hóa bytecode trước khi decompile (`tools/deobf/src`)

Mọi biến đổi đều giữ nguyên ngữ nghĩa. Mỗi biến đổi đều kiểm tra lại bằng ASM `BasicVerifier` trên mọi method
(0 lỗi), và mỗi class được xử lý theo kiểu "làm hết hoặc không làm gì".

| Bước | Kết quả | Cách chứng minh an toàn |
|---|---|---|
| Giải mã chuỗi ZKM (`ZkmStrings`) | 211/211 class, 2 394 chỗ đọc bảng → literal, 2 280 chuỗi | Emulator bytecode riêng (không nạp class của app vào JVM). Chỉ thay `table[CONST]` khi data-flow chứng minh mảng là bảng giải mã. Side effect nằm trước/giữa đoạn giải mã được giữ hoặc phát lại (`GameMidlet`: `E(40)`, `_9`: `S(null)`) |
| Giải mã hằng số int/long (`ZkmNumbers`) | 88/88 class, 1 419/1 419 lời gọi `a(idx,key)` → literal; 2 class dùng biến thể bảng `long[]` cục bộ | Tính giá trị bằng cách mô phỏng chính accessor; chỉ xóa bảng khi không còn tham chiếu |
| Inline hàm identity `a(Exception)` | 96 hàm, 2 063 lời gọi | Thân hàm `aload_0; areturn` |
| Gỡ handler `catch (X e) { throw e; }` | 2 063 entry | Với mọi lệnh và mọi kiểu Throwable đã biết, handler đích cuối cùng không đổi |
| Dời `<clinit>` có `return` giữa chừng vào `clinit_()` | 5 class (`_0`, `_x`, `co`, `f`, `kh`) | Bỏ `final` của field static được gán trong đó |
| Bỏ `final` ở field không phải hằng | 712 field | JVM không cần; javac đòi definite assignment. Giữ `final` cho field outer của inner class bị làm phẳng |
| Nới quyền override | 3 method (`sp.I/x` …) | JVM cho phép override hẹp quyền hơn, Java thì không |
| **Gập cờ flow obfuscation (`FlowFold`)** | 225 lần đọc cờ trong 223 method, **1 378 nhánh hằng** bị xóa | Xem §2.1 |
| Suy luận lại `throws` | 90 method | ZKM xóa attribute `Exceptions`. Suy luận theo điểm-cố-định, có tôn trọng các override thư viện (`run`, `paint`… không bị thêm `throws`) |
| Đổi tên tối thiểu | dời 518 class sang `vn.lapro`; 1 399 field `ten_Kieu`; 48 họ method | Chỉ đổi khi bắt buộc (trùng tên trong class, che field kế thừa, trùng tên class, overload chỉ khác kiểu trả về). Họ override được đổi tên cùng nhau; họ có method thư viện giữ nguyên. Mapping: `analysis/normalize-report/mapping.tsv` |

### 2.1 Chứng minh cờ flow obfuscation là hằng số

ZKM dùng 3 cờ tĩnh và chèn các nhánh "rác" phụ thuộc chúng. Những nhánh này làm luồng điều khiển không khử được
(irreducible), là nguyên nhân chính khiến decompiler thất bại.

| Tầng | Cờ | Đọc qua | Ghi qua | Kết luận |
|---|---|---|---|---|
| 1 | `GameMidlet.V:int` | `r()`, `j()` | `E(int)`, gọi đúng 1 lần, vô điều kiện, là `E(40)` ở đầu `GameMidlet.<clinit>` | `r() == 40`, `j() == 0` |
| 2 | `_9.V:_9[]` | `J()` | `S(_9[])` tại: `_9.<clinit>` (`S(null)`), `GameMidlet.<init>` (nhánh chết sau tầng 1), `sp.y` (chỉ khi `_j.c()` sai) | `J() == null` |
| 3 | `_j.h:boolean` | `R() = !h`, `c() = h` | `B(boolean)` tại: `_j.<clinit>` (`if (R()) B(true)`), `cx.<init>` (chỉ khi `_9.J() != null`) | `R() == false`, `c() == true` |

Tầng 2 và 3 canh lẫn nhau: `sp.y` ghi `_9.V` khi `h` sai, còn `cx.<init>` ghi `h` khi `_9.V` khác null. Hai tầng
này được chứng minh chung bằng **bất biến quy nạp** *I = (h == true ∧ _9.V == null)*:
1. I đúng ngay khi `_9` và `_j` khởi tạo xong. Static initializer của `_9`/`_j` chỉ chạm thành viên của chính
   chúng (kiểm tra bằng chương trình), nên không code nào thấy được trạng thái trước đó.
2. Giả định I, tool thay lời gọi đọc cờ bằng hằng số rồi gập nhánh và xóa code không tới được.
3. Sau đó tool **kiểm tra lại** rằng `_9.S` và `_j.B` chỉ còn tới được từ `<clinit>` của chính chúng. Vì vậy dưới I,
   không lệnh nào có thể phá I, tức I luôn đúng.

Nếu bước 3 thất bại, toàn bộ thay đổi bị hoàn tác. Mọi tiền điều kiện (thân các hàm phụ, nơi ghi duy nhất, dạng
mở đầu của `<clinit>`) đều được kiểm tra trên bytecode, xem `FlowFold.java`.

Lần thử đầu (phiên trước) đã bỏ cuộc vì chưa gập tầng 1 trước, nên `GameMidlet.<init>` trông như vẫn có thể ghi `_9.V`.

**Lỗi tự phát hiện và đã sửa trong lúc làm:** phiên bản đầu của bước giải mã chuỗi nhảy qua cả đoạn code thật nằm
trước phần giải mã trong `_j.<clinit>` (`if (R()) B(true)`). Đã sửa bằng cách chỉ nhảy qua đúng đoạn giải mã.

## 3. Decompile đa công cụ

Kết quả compile-check từng cây (ECJ, mức nguồn 1.4, trên bytecode đã chuẩn hóa và đã gập cờ):

| Công cụ | Lỗi | File lỗi | File có marker thất bại | (trước khi gập cờ) |
|---|---|---|---|---|
| Vineflower 1.10.1 | 172 | 34 | **0** | 399 / 76 / 5 |
| Vineflower `--verify-merges` | 132 | 34 | 0 | 377 / 75 / 5 |
| CFR 0.152 | 830 | 97 | 6 | 1 069 / 120 / 35 |
| CFR aggressive | 838 | 99 | 12 | 1 069 / 121 / 36 |
| Procyon 0.6.0 | 757 | 135 | 2 | 792 / 137 / 2 |

Để so sánh: trên bytecode chưa chuẩn hóa (chỉ dời package), Vineflower cho 1 077 lỗi / 145 file.

**Chọn theo class** (`selection.tsv`): ít lỗi ECJ nhất → ít marker → ưu tiên Vineflower > CFR > Procyon.
File không có khai báo class bị loại. Kết quả: Vineflower 504, CFR 11, Procyon 3, Vineflower-vm 1. **496/519**
class sạch ngay ở bước này.

**Ghép theo method** (`splices.tsv`): member nào còn lỗi được thay bằng cùng member của decompiler khác nếu bản
đó biên dịch sạch. 26 member được ghép (CFR 12, Vineflower 7, Procyon 7). Còn 36 lỗi / 11 file.

## 4. Sửa tay (`tools/manual-fixes/manual-fixes.patch`, 16 file)

Mọi chỉnh sửa đều được đối chiếu với bytecode (`javap`).

| Class | Nội dung |
|---|---|
| `t6` (CFR) | thêm `.doubleValue()/.intValue()/.longValue()` (bytecode có các lời gọi này); cast `(String)`; tách biến `Object` dùng lại thành `Enumeration`; `b(key, def)`; `this.Y.remove(key)` |
| `ks` | **cả class dùng bản Vineflower** (bản Procyon từng parse sai "Tổng:" ở phiên trước); `.intValue()`; slot int dùng làm cờ (`var35 != 0`); tham số boolean bị dùng lại làm int trong `q(boolean)` |
| `_o` | dùng bản Vineflower-vm thay các member Procyon; `var1 != 0`; khai báo `boolean var5`; tham số boolean dùng lại làm int trong `f(boolean,String)` |
| `g` | dùng bản Vineflower thay member Procyon; `.intValue()`; đặt `super()` lên đầu constructor (bytecode gán field trước `Object.<init>`, mà `Object()` không gọi gì nên tương đương) |
| `_6` | xóa `var1 = var1; this = this;` (bytecode `aload_0; aload_1; astore_1; astore_0`); slot tham số `short` dùng lại làm int → biến `int var6Int` |
| `m9` | `int var57 = var4; var4 = (byte)(var4 + 1)` theo đúng bytecode (`iadd; i2b`, không phải `i2s` như `var4++`) |
| `qy` | khôi phục kiểm tra null `this.W.getClass()` trước `new qy(...)`, đúng thứ tự đánh giá của bytecode |
| `_x` | `((boolean[])null)[i]`: bytecode đọc mảng `null` (field mảng bị obfuscator xóa) nên luôn ném NPE |
| `c4`, `e3`, `i` | `.intValue()`; cast `(byte)` cho giá trị `readByte()` lưu trong int |
| `_5` | `qs var20 = null` (luôn được gán trong điều kiện trước khi dùng) |
| `_e`, `e1`, `tn.X`, `qm.m` | **thay bản Procyon bằng Vineflower** (`_e` dùng biến thể `--verify-merges`). Khai báo biến bị Vineflower đặt sai phạm vi; tham số `boolean`/`byte` bị dùng lại làm int trong `_e.F`, `_e.z` được tách thành biến `var1i` |

### Lỗi ngữ nghĩa của decompiler mà trình biên dịch không phát hiện (phiên trước)

Các lỗi này đã được tìm ra nhờ đọc bytecode, kiểm chứng vân tay và smoke test. Chúng **không tái xuất hiện** sau
khi gập cờ: kiểm chứng ở `verification-report.md` §1 không còn báo lệch cho `_c.y`, `vo.run`, `m9.v`.

| Class.method | Decompiler | Lỗi |
|---|---|---|
| `ks.e(String)` | Procyon | ký tự đầu khác khoảng trắng → gán `n = char` thay vì `0` |
| `_c.y(Graphics)` | Vineflower | `invokespecial _j.y` (super) thành lời gọi virtual → đệ quy vô hạn |
| `vo.run()` | CFR | mất `monitorenter/monitorexit` → `wait()` ném `IllegalMonitorStateException` |
| `m9.v(InputStream,int,boolean)` | Procyon | vòng lặp vô hạn khi nạp dữ liệu |
| `e3.L`, `_p.G`, `s9.q`, `_e.G`, `m9.v` | Vineflower | thân rỗng "Couldn't be decompiled" nhưng vẫn biên dịch được |

## 5. Kết quả

| Hạng mục | Giá trị |
|---|---|
| Class có source biên dịch được | **519 / 519**, **0 lỗi** ECJ, không còn class nào phải dùng bytecode |
| Nguồn code | Vineflower cho 504 class, cộng các member ghép từ CFR (`selection.tsv`, `splices.tsv`). **Không còn dòng nào lấy từ Procyon**: mọi chỗ Procyon từng được chọn đều đã thay bằng Vineflower rồi sửa cơ học, vì Procyon đã 2 lần cho kết quả biên dịch được nhưng sai ngữ nghĩa |
| Build | `build/AvatarLAPRO.jar`, class 45.3 + StackMap (`-target cldc1.1`) cho **toàn bộ** 519 class, 99 resource giống từng byte |
