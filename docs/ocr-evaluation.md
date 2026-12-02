# Báo cáo đánh giá OCR

Mọi số liệu dưới đây lấy từ các lần chạy thật ngày 2026-12-02. Kết quả gốc (JSON + Markdown) nằm trong
`captcha-ocr-service/reports/round1/` và `captcha-ocr-service/reports/round2/`. Không có con số nào được ước đoán.

## 1. Phương pháp

| Mục | Giá trị |
|---|---|
| Dữ liệu | Ảnh tổng hợp do `tools/synthetic.py` sinh: 6 ký tự ngẫu nhiên trong A–Z0–9, font DejaVu Sans (Bold / Mono Bold / thường), mỗi ký tự lệch vị trí nhẹ |
| Seed | Mỗi mẫu dùng seed `"<điều kiện>:<chỉ số>"` → chạy lại cho kết quả giống hệt |
| Cỡ mẫu | 200 ảnh mỗi ô (điều kiện × pipeline). Vòng 1: 12 × 9 = 108 ô (21 600 lượt OCR). Vòng 2: 12 × 6 = 72 ô (14 400 lượt) |
| Engine | Tesseract 5.5.0 (Debian trixie), `--oem 1 --psm 7`, whitelist A–Z0–9, `eng` |
| Đường xử lý | Đúng như API: PNG bytes → `load_image` → `preprocess` → `TesseractEngine` (hOCR) |
| Môi trường | Docker `captcha-ocr-service:base` (Python 3.12.16), 10 tiến trình song song, `OMP_THREAD_LIMIT=1` |
| Lệnh | `python -m tools.evaluate --samples 200 --workers 10 --out reports/...` |

**Chỉ số:**
- **Full-string accuracy**: tỷ lệ ảnh đọc đúng toàn bộ chuỗi.
- **Character accuracy**: 1 − khoảng cách Levenshtein / độ dài nhãn, không âm; tính cả ký tự thừa, thiếu, sai.
- **Confidence**: confidence trung bình theo ký tự do Tesseract báo, tách riêng nhóm đọc đúng và nhóm đọc sai.
- **Thời gian**: load + preprocess + OCR cho một ảnh, đo trong lúc 10 worker chạy song song.

**Các điều kiện ảnh** (nền 245, chữ 20, 200×64, font 36 px nếu không ghi khác):

| Điều kiện | Thay đổi |
|---|---|
| clean | không biến dạng |
| noise_0.3 / 0.6 / 1.0 | đường kẻ ngẫu nhiên (~2/4/6) + chấm nhiễu (0,9 % / 1,8 % / 3 % số pixel) |
| rotation_15 | mỗi ký tự xoay ngẫu nhiên ±15° |
| blur_1.0 | Gaussian blur bán kính 1,0 |
| size_small | 100×32, font 18 px |
| size_large | 400×128, font 72 px |
| contrast_low | chữ 90 / nền 170 |
| contrast_very_low | chữ 115 / nền 145 |
| inverted | chữ sáng 230 trên nền tối 25 |
| combined | nhiễu 0,6 + xoay ±10° + blur 0,6 + chữ 70 / nền 190 |

## 2. Vòng 1: so sánh nhóm pipeline

Trung bình trên 12 điều kiện (chi tiết theo từng điều kiện: `reports/round1/evaluation.md`):

| Pipeline | Bước | Full-string % | Char % | Conf. đúng | Conf. sai | ms TB | p95 ms |
|---|---|---|---|---|---|---|---|
| none | (không xử lý) | 52,0 | 83,1 | 95,5 | 81,0 | 202 | 264 |
| gray | `grayscale` | 52,0 | 83,1 | 95,5 | 81,0 | 200 | 260 |
| median_otsu | `grayscale,resize:2,denoise_median:3,otsu_threshold,dark_text` | 47,0 | 80,1 | 95,3 | 78,8 | 202 | 268 |
| median_otsu_close | … `,morph_close:2` | 46,5 | 79,1 | 95,3 | 77,5 | 201 | 260 |
| nlm_otsu | `grayscale,denoise_nlm:15,resize:2,otsu_threshold,dark_text` | 42,9 | 75,4 | 94,8 | 73,6 | 228 | 288 |
| clahe_otsu | `grayscale,contrast_clahe:2,resize:2,otsu_threshold,dark_text` | 40,7 | 68,0 | 94,8 | 65,7 | 201 | 261 |
| otsu_dark | `grayscale,resize:2,otsu_threshold,dark_text` | 40,3 | 66,9 | 94,5 | 64,7 | 202 | 263 |
| gray_otsu | `grayscale,resize:2,otsu_threshold` (mặc định ban đầu) | 40,3 | 66,9 | 94,5 | 64,7 | 200 | 258 |
| adaptive | `grayscale,resize:2,denoise_median:3,adaptive_threshold:31,dark_text` | 29,5 | 58,8 | 92,3 | 63,8 | 200 | 258 |

**Nhận xét vòng 1:**
- Tự nhị phân hoá (Otsu, adaptive) **làm kết quả kém đi** so với đưa ảnh xám thẳng cho Tesseract, vốn đã tự
  nhị phân hoá bên trong. Thiệt hại lớn nhất khi có nhiễu: noise_0.3 với `gray` đúng 61,0 % chuỗi, còn
  `gray_otsu` chỉ 20,0 %.
- `none` và `gray` cho kết quả giống hệt, vì Tesseract tự chuyển ảnh sang xám.
- `dark_text` (đảo màu khi nền tối) không cải thiện được ảnh inverted: Tesseract 5 đã tự xử lý chữ sáng trên nền
  tối (`gray` inverted đúng 71,0 % chuỗi).
- **Tesseract bị crash** (subprocess thoát với tín hiệu −8 = SIGFPE) trên 7/21 600 ảnh, tất cả ở pipeline
  `clahe_otsu` và `adaptive` khi có nhiễu. Một ca kèm thông báo "Image too small to scale!! (2x36 vs min width of 3)".
  API trả 503 `ocr_engine_error` cho các ảnh này. Vòng 2 không gặp crash nào.

## 3. Vòng 2: tinh chỉnh quanh ảnh xám

Chỉ thay đổi resize và lọc trung vị (chi tiết: `reports/round2/evaluation.md`):

| Pipeline | Bước | Full-string % | Char % | Conf. đúng | Conf. sai | ms TB | p95 ms |
|---|---|---|---|---|---|---|---|
| **gray_median** | `grayscale,denoise_median:3` | **54,3** | **89,2** | 95,6 | 88,3 | 199 | 274 |
| gray_resize2_median5 | `grayscale,resize:2,denoise_median:5` | 52,8 | 87,9 | 95,6 | 87,1 | 199 | 273 |
| gray | `grayscale` | 52,0 | 83,1 | 95,5 | 81,0 | 198 | 266 |
| gray_median_resize2 | `grayscale,denoise_median:3,resize:2` | 50,2 | 87,2 | 95,5 | 86,8 | 206 | 281 |
| gray_resize2_median | `grayscale,resize:2,denoise_median:3` | 48,9 | 80,8 | 95,4 | 78,4 | 201 | 276 |
| gray_resize2 | `grayscale,resize:2` | 42,2 | 67,4 | 94,6 | 64,5 | 203 | 279 |

Full-string accuracy (%) theo điều kiện, hai ứng viên đứng đầu:

| Điều kiện | gray | gray_median |
|---|---|---|
| clean | **67,0** | 61,5 |
| noise_0.3 | 61,0 | 61,0 |
| noise_0.6 | 34,0 | **52,0** |
| noise_1.0 | 9,0 | **40,0** |
| rotation_15 | 44,0 | **45,5** |
| blur_1.0 | **59,5** | 58,0 |
| size_small | **56,5** | 38,5 |
| size_large | 65,5 | **66,0** |
| contrast_low | 59,5 | **60,0** |
| contrast_very_low | **65,0** | 61,5 |
| inverted | **71,0** | 64,5 |
| combined | 31,5 | **43,5** |

## 4. Kết quả của pipeline được chọn: `grayscale,denoise_median:3`

Đây là giá trị mặc định mới của `OCR_PREPROCESS_STEPS`.

| Điều kiện | Full-string % | Char % | Conf. đúng | Conf. sai | ms TB | p95 ms |
|---|---|---|---|---|---|---|
| clean | 61,5 | 91,5 | 96,3 | 88,6 | 177 | 229 |
| noise_0.3 | 61,0 | 91,3 | 96,0 | 89,9 | 172 | 228 |
| noise_0.6 | 52,0 | 88,7 | 95,8 | 87,3 | 198 | 273 |
| noise_1.0 | 40,0 | 83,8 | 95,7 | 86,8 | 191 | 236 |
| rotation_15 | 45,5 | 86,3 | 95,7 | 89,3 | 195 | 246 |
| blur_1.0 | 58,0 | 91,0 | 96,7 | 86,3 | 202 | 295 |
| size_small | 38,5 | 83,6 | 94,6 | 85,1 | 209 | 289 |
| size_large | 66,0 | 92,8 | 95,9 | 90,1 | 204 | 276 |
| contrast_low | 60,0 | 91,4 | 95,1 | 90,0 | 215 | 339 |
| contrast_very_low | 61,5 | 92,0 | 95,8 | 87,8 | 215 | 298 |
| inverted | 64,5 | 92,5 | 95,2 | 89,4 | 209 | 299 |
| combined | 43,5 | 86,0 | 95,0 | 88,5 | 201 | 279 |

**Lý do chọn:** cao nhất tính trung bình (54,3 % chuỗi, 89,2 % ký tự), và giữ được độ chính xác khi nhiễu tăng:
noise_1.0 đúng 40,0 % chuỗi so với 9,0 % của `gray`.

**Đánh đổi:**
- Kém `gray` ở ảnh nhỏ (38,5 % so với 56,5 %): lọc trung vị 3×3 làm mất nét chữ cỡ 18 px.
- Kém `gray` ở ảnh sạch (61,5 % so với 67,0 %).
- Nếu ảnh thực tế nhỏ hoặc ít nhiễu, đặt `OCR_PREPROCESS_STEPS=grayscale`. Với ảnh nhỏ thì `grayscale,resize:2`
  (65,5 % trên size_small ở vòng 2).

## 5. Độ trễ qua HTTP (Docker Compose)

Đo bằng `curl` từ host vào container chạy `docker compose` (pipeline mặc định mới), 100 ảnh tổng hợp nhiễu 0,3:

| Kịch bản | Số request | Kết quả |
|---|---|---|
| Tuần tự | 100 | trung bình 84 ms, median 83 ms, p95 92 ms, max 99 ms |
| 8 client song song | 200 | toàn bộ HTTP 200, trung bình 142 ms, p95 213 ms, thông lượng 52,3 req/s |

Thời gian ~200 ms trong bảng đánh giá cao hơn số đo HTTP vì lúc đánh giá có 10 tiến trình OCR chạy song song
tranh CPU.

## 6. Phân tích lỗi và độ tin cậy

- **Lỗi phổ biến nhất là nhầm ký tự giống nhau** trong bảng chữ: `0↔O`, `1↔I`, `8↔B`, `5↔S`. Ví dụ thật ở clean
  (gray_median): `M0596V→MO596V`, `L098AM→LO98AM`, `0P4W46→OP4W46`. Ở contrast_low: `XOQSUW→X0QSUW`.
  Với font DejaVu Sans, `0` và `O` gần như cùng hình dạng. Đây là giới hạn của bộ dữ liệu và bảng chữ
  (A–Z0–9 chứa các cặp mơ hồ), không phải chỉ của tiền xử lý.
- **Lỗi thứ hai là mất ký tự**, khi nhiễu đè hoặc ký tự xoay mạnh: `DJ8MJS→D8MJS`, `YWAIFQ→YWAFQ`.
- **Confidence tách đúng/sai kém:** ảnh đọc đúng trung bình 95,6 %, ảnh đọc sai vẫn 88,3 % (gray_median). Một ngưỡng
  confidence đơn giản sẽ không lọc được phần lớn kết quả sai. Không nên dùng `confidence` như xác suất đúng.

## 7. Giới hạn của đánh giá

- Chỉ dùng dữ liệu tổng hợp, một họ font (DejaVu), độ dài cố định 6, bảng chữ A–Z0–9. Ảnh thực tế (font khác, méo
  phối cảnh, nền có hoa văn) có thể cho kết quả khác đáng kể.
- Chưa thử engine khác (PaddleOCR, EasyOCR) và chưa huấn luyện model Tesseract riêng (`OCR_TESSDATA_DIR`).
- Chưa thử các chế độ PSM khác ngoài 7.
- Mỗi ô 200 mẫu: khoảng tin cậy 95 % cho tỷ lệ quanh 50 % là khoảng ±7 điểm phần trăm. Chênh lệch dưới mức đó
  giữa hai pipeline (ví dụ gray_median 54,3 % so với gray_resize2_median5 52,8 %) không đủ kết luận cái nào hơn.

## 8. Cách chạy lại

```bash
cd captcha-ocr-service && docker build --target base -t captcha-ocr-service:base .
```

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD":/src -w /src captcha-ocr-service:base python -m tools.evaluate --samples 200 --workers 10 --out reports/rerun
```

Thêm hoặc sửa điều kiện và pipeline trong `CONDITIONS` / `PIPELINES` của `tools/evaluate.py`. Dùng
`--conditions` / `--pipelines` để chạy một phần.

## 9. Captcha game Avatar: chữ số + số viết bằng chữ

Đánh giá thêm ngày 2026-12-02, sau khi thử với một captcha thật bắt được từ client game.

**Mẫu thật:** client nhị phân hoá ảnh trước khi gửi lên upxu.net (`u3.java`). Mình dựng lại ảnh 100×20 từ request đó.
Ảnh ghi `485một`, upxu.net trả `4851`. Mẫu này được lưu tại `captcha-ocr-service/tests/data/vi_game_4851.png`.
Với cấu hình cũ (`eng`, whitelist `A–Z0–9`), API đọc ra `48S0`. Tesseract tiếng Anh không có dấu, và whitelist
không cho phép chữ thường, nên không thể đọc ra chữ số viết bằng chữ.

**Dữ liệu tổng hợp:** `tools.synthetic --vi-game` sinh ảnh 100×20, chữ DejaVu Sans Bold, 2–3 chữ số cộng một số viết
bằng chữ (thường ở cuối), thêm khoảng 36 đốm 1–3 px, rồi nhị phân hoá giống client. Font của game khác font này.

**Chọn cấu hình** (300 mẫu, seed `vi:0..299`; sau `vi_digits`, khớp chính xác cả chuỗi):

| Pipeline | lang | psm | whitelist | Tổng hợp | Mẫu thật |
|---|---|---|---|---|---|
| `…remove_specks:4,resize:3,denoise_median:3,pad:10` | vie | 7 | có | 87,0% | sai |
| **`grayscale,dark_text,remove_specks:4,resize:2,pad:10`** | **vie** | **7** | **có** | **85,3%** | **đúng** |
| `…remove_specks:4,resize:3,pad:10` | vie | 7 | có | 84,7% | sai |
| `…resize:2` (không whitelist) | vie | 7 | không | 82,0% | đúng |

Model `eng` không lọt vào top 20. Không có `remove_specks`, Tesseract đọc mẫu thật rất sai (ví dụ `3mốt`, `18giốt`).
Chọn cấu hình in đậm vì đây là cấu hình tốt nhất đọc đúng mẫu thật.

**Kiểm tra đầu cuối qua HTTP** (Docker Compose, 200 mẫu mới với seed 99, khác bộ dùng để chọn cấu hình):
178/200 khớp chính xác (89%), khoảng 70–90 ms mỗi request. Lỗi chủ yếu là mất hoặc thừa một chữ số (`973→73`,
`0554→05854`).

**Giới hạn:** chỉ có **1 mẫu thật**. Độ chính xác trên captcha thật của game chưa đo được, và có thể khác 89%
vì font và kiểu nhiễu khác. Muốn đo đúng thì cần thu thêm mẫu thật kèm đáp án, ví dụ ghi lại các cặp
request/response `deCaptcha` qua proxy.

### 9.1. Chạy thật trong game (client gửi ảnh gốc tới API local)

Client reconstructed gửi ảnh PNG gốc tới `http://127.0.0.1:8800/api/v1/ocr` thay cho upxu.net (`OcrCaptcha.java`).
Chạy Auto KC thu được 9 captcha thật. Ảnh và nhãn (gán bằng mắt) nằm trong `captcha-ocr-service/samples/real/`.

- Pipeline `client_binarize,dark_text,remove_specks:4,resize:2,pad:10`: **0/9 bị game chấp nhận**, và tài khoản
  bị **khoá tạm** vì nhập sai liên tiếp. Chấm lại offline cũng chỉ đúng 1/9.
- Thử offline 60 tổ hợp (Otsu / ngưỡng cố định / phóng x2–x4 / median; psm 7, 8, 13; có/không whitelist):
  tốt nhất chỉ **2/9**.
- Lý do: ảnh thật có chữ xanh đậm với viền khử răng cưa, font đậm, các ký tự chạm hoặc đè nhau. Tesseract đọc
  dính chữ số hoặc mất cả cụm (`454năm` → `455`, `202sáu` → `06`). Ảnh nhị phân hoá dựng lại từ request upxu
  và captcha tổng hợp đều không giống ảnh gốc, nên con số 89% ở trên **không áp dụng cho game**.
- Mọi captcha thật đã thấy (10/10) đều có dạng **3 chữ số + 1 số viết bằng chữ**, nên đáp án luôn là 4 chữ số.

Client hiện có hai lớp an toàn: chỉ tự gửi khi OCR trả đúng 4 chữ số, và chuyển sang nhập tay ngay khi game báo
"Mã pin không chính xác". Muốn tự giải được thì cần một bộ nhận dạng riêng cho font của game (template hoặc mô hình
nhỏ), huấn luyện trên vài trăm captcha thật đã gán nhãn.

### 9.2. Endpoint tương thích upxu.net

Client gửi đúng request `deCaptcha` như với upxu.net, chỉ đổi URL sang `http://127.0.0.1:8800/api/v1/decaptcha`.

- Gửi nguyên văn request thật mà client từng gửi upxu.net: API trả `4851`, trùng đáp án upxu. Client giải mã được
  response bằng `dh`.
- 9 captcha thật, nhị phân hoá đúng như `u3.m()`: 1 đúng (`2144`), 1 sai nhưng vẫn gửi (`4462` thay vì `4492`),
  7 trả `status 0` để người chơi tự nhập. Cùng đầu vào thì độ chính xác vẫn do bộ nhận dạng quyết định.

## 10. Bộ nhận dạng riêng cho captcha game (so khớp mẫu)

Thay Tesseract cho `/api/v1/decaptcha` (`app/services/game_captcha.py`, `tools/train_game_captcha.py`).

**Vì sao:** ảnh captcha gốc chỉ có 2 màu (xanh `(6,81,94)` và trong suốt), không khử răng cưa. Mỗi ký tự giống
nhau luôn có cùng hình dạng điểm ảnh, chỉ khác vị trí. Chữ số có bước 12 px và hơi đè lên nhau, có khoảng 5% điểm
ảnh nhiễu. Không có font nào trên máy khớp (IoU tốt nhất 0,55), nên mẫu chữ được học trực tiếp từ ảnh thật.

**Dữ liệu:** 221 captcha thật thu bằng chế độ `collect` (Auto KC, không gửi đáp án nào), gán nhãn bằng mắt, lưu tại
`captcha-ocr-service/samples/game/`. Mỗi từ có 13–30 mẫu, mỗi chữ số xuất hiện 47–78 lần.

**Kết quả:**

| Kiểm tra | Kết quả |
|---|---|
| Kiểm định chéo 5 phần trên 221 ảnh | **220/221 = 99,5%**. Ảnh đúng lệch tối đa 170 điểm ảnh; ảnh sai duy nhất (`1953`→`4953`) lệch 186 |
| 9 ảnh thật độc lập (`samples/real`, không dùng để học) | **9/9** |
| Request thật client từng gửi upxu.net | `4851`, trùng đáp án upxu |
| Thời gian qua HTTP | khoảng 0,25 s mỗi request |

Ngưỡng `game_max_mismatch=180`: trên dữ liệu kiểm định chéo, ngưỡng này chặn được đáp án sai duy nhất và giữ lại
mọi đáp án đúng. So với Tesseract (2/9 ảnh thật), đây là bước nhảy lớn. Giới hạn: kết quả mới đo trên 230 ảnh của
một phiên chơi. Nếu game đổi font hoặc kiểu nhiễu thì phải thu mẫu và học lại.
