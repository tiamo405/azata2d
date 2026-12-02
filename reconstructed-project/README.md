# Avatar LAPRO: dự án tái tạo mã nguồn

Mã nguồn Java tái tạo từ `Avatar_LAPRO.jar` (MIDlet Java ME, MIDP 2.0, bản mod "LAPRO" của game Avatar do TeaMobi
phát hành), vốn bị obfuscate bằng **Zelix KlassMaster 27**.

| | |
|---|---|
| Class | **519/519 có source biên dịch được (0 lỗi)**, không còn class nào phải dùng bytecode |
| Obfuscation | chuỗi (2 394 chỗ đọc) và hằng số (1 419) đã giải mã; flow obfuscation đã gập (3 cờ được chứng minh là hằng, 1 378 nhánh rác bị xóa) |
| Resource | 99 file, giống từng byte với bản gốc |
| Kiểm chứng | cấu trúc 519/519 class, vân tay 3 138 method, smoke test offline trùng bản gốc (log + ảnh chụp) |
| Tái lập | `tools/decompilation-scripts/rebuild-sources.sh` sinh lại `src/` giống hệt |

Chi tiết và giới hạn: [docs/decompilation-report.md](docs/decompilation-report.md),
[docs/unresolved-issues.md](docs/unresolved-issues.md), [docs/verification-report.md](docs/verification-report.md).

> Bản mod có tính năng tự động hóa (macro, bot cược Tài Xỉu, đa tài khoản) và tự lấy cấu hình từ `upxu.net`.
> Dự án này chỉ tái tạo nguyên trạng để nghiên cứu; không thêm hay mở rộng tính năng nào.

## 1. Yêu cầu

- **JDK 17** (đã kiểm tra với OpenJDK 17.0.21). Chạy công cụ và build cần JDK; còn thiết bị đích là CLDC 1.1 / MIDP 2.0.
  ```bash
  sudo apt install openjdk-17-jdk
  ```
- Mọi công cụ khác đã có sẵn trong `tools/` (ECJ, ASM, CFR, Vineflower, Procyon) và `lib/` (API Java ME).
- Tùy chọn: Maven 3.9 (cho IDE), MicroEmulator (chạy thử), `xvfb` (smoke test không màn hình).

> **Bộ nhớ:** máy build không có swap. Mọi script đều chạy JVM tuần tự với `-Xmx1g`–`2g` và `nice`. Đừng chạy
> nhiều bước nặng song song.

## 2. Mở bằng IntelliJ IDEA

1. *File → Open…* → chọn thư mục `reconstructed-project` → *Open as Project* (IntelliJ nhận `pom.xml`).
2. *Project Structure → Project SDK*: JDK 17; *Language level*: 8.
3. Thư viện được khai báo sẵn trong `pom.xml` (scope `system`): `lib/cldcapi11.jar`, `lib/midpapi20.jar`,
   `lib/jsr120-wma-api.jar`.

Mọi class nằm trong một package `vn.lapro` (lý do: `docs/architecture.md`). Tra vai trò class trong
[docs/class-mapping.md](docs/class-mapping.md), ví dụ `vo` = GameCanvas, `t6` = JSONObject, `s9` = MessageHandler.

## 3. Build

### Bản chạy trên thiết bị (CLDC 1.1, có StackMap)
```bash
./build.sh
```
Kết quả: `build/AvatarLAPRO.jar`. ECJ biên dịch `-source 1.3 -target cldc1.1` trên `lib/cldcapi11.jar`,
`lib/midpapi20.jar`, `lib/jsr120-wma-api.jar`, rồi đóng gói cùng `src/main/resources`. Cả 519 class đều có
StackMap (đã preverify), nên dùng được cho thiết bị CLDC.

### Chỉ kiểm tra biên dịch (Java 1.4)
```bash
./build.sh check
```

### Bản cho IDE và MicroEmulator (javac, class file Java 8)
```bash
MAVEN_OPTS=-Xmx1g mvn -o package
```
Kết quả: `target/avatar-lapro-reconstructed-26.11.8.jar`.

## 4. Chạy thử

Với MicroEmulator (ví dụ `/home/namtp/Desktop/code/Teamobi2026/Microemulator.jar`):
```bash
java -cp /path/to/Microemulator.jar:build/AvatarLAPRO.jar org.microemu.app.Main vn.lapro.GameMidlet
```
Ứng dụng sẽ kết nối mạng: `upxu.net` (cấu hình mod), danh sách server của TeaMobi, máy chủ game.

Smoke test **không mạng**, trên màn hình ảo, với thư mục home tạm (không đụng dữ liệu RMS thật):
```bash
tools/smoke/run-emulator.sh build/AvatarLAPRO.jar analysis/verification/smoke/rebuilt 30
```
Kết quả mong đợi (giống bản gốc): thông báo "Không thể lấy dữ liệu, auto không thể dùng được!" rồi thoát.

## 5. Debug

1. Build bản có đủ debug info (javac mặc định `-g`): `mvn -o package`.
2. Chạy MicroEmulator với JDWP:
   ```bash
   java -agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=5005 -cp /path/to/Microemulator.jar:target/avatar-lapro-reconstructed-26.11.8.jar org.microemu.app.Main vn.lapro.GameMidlet
   ```
3. Trong IntelliJ: *Run → Edit Configurations → Remote JVM Debug*, cổng 5005, rồi đặt breakpoint trong `src/main/java`.

Phân tích bytecode: `javap -c -p -cp analysis/normalized/classes vn.lapro.<Class>`, hoặc xem
`analysis/bytecode/javap-normalized.txt`.

## 6. Cấu trúc thư mục

```
reconstructed-project/
├── README.md, build.sh, pom.xml, .gitignore
├── docs/                    jar-analysis, architecture, class-mapping, dependencies,
│                            decompilation-report, unresolved-issues, verification-report
├── lib/                     API Java ME (compile-only)
├── src/main/java/vn/lapro/  519 class source (biên dịch được)
├── src/main/resources/      99 resource gốc + META-INF/MANIFEST.MF
├── tools/
│   ├── deobf/src/           pipeline ASM: ZkmStrings, ZkmNumbers, Cleanups, FlowFold, Renamer, Deobf, Verify
│   ├── decompilation-scripts/  normalize, decompile-all, compile-check, select-best, splice-methods,
│   │                        replace-member, rebuild-sources
│   ├── manual-fixes/        manual-fixes.patch (16 file)
│   ├── smoke/               run-emulator.sh
│   ├── docs/                gen-class-mapping.py
│   ├── decompilers/         cfr, vineflower, procyon
│   └── lib/                 asm-*, ecj
├── analysis/
│   ├── original-jar/        bản sao JAR gốc (file gốc ở thư mục cha không bị sửa)
│   ├── extracted/           nội dung JAR
│   ├── normalized/, normalized.jar   bytecode đã khử obfuscation
│   ├── normalize-report/    inventory, chuỗi giải mã, mapping.tsv, log từng bước
│   ├── bytecode/            javap toàn bộ (gốc và đã chuẩn hóa)
│   ├── decompiler-comparison/  output 5 decompiler, lỗi ECJ, selection.tsv, splices.tsv
│   ├── auto-src/            source trước khi áp manual patch
│   └── verification/        structure-vs-normalized.tsv, smoke/ (log + ảnh)
└── build/, target/          output build (tạo lại được)
```

## 7. Tái lập từ đầu

```bash
tools/decompilation-scripts/rebuild-sources.sh
```
Chạy khoảng 7 phút, tuần tự, giới hạn bộ nhớ. Script làm lần lượt: giải nén JAR, chuẩn hóa bytecode, decompile 5
lần, chọn theo class, ghép theo method, áp `manual-fixes.patch`. Kết quả đã được kiểm tra
là giống hệt `src/` hiện tại.

Khi sửa source tay, tạo lại patch như sau:
```bash
rm -rf analysis/final && mkdir analysis/final && cp -r src/main/java/. analysis/final/
(cd analysis && diff -ruN auto-src final > ../tools/manual-fixes/manual-fixes.patch; rm -rf final)
```
