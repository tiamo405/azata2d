# captcha-ocr-service

Dịch vụ OCR tự triển khai cho ảnh chữ ngắn (FastAPI + OpenCV + Tesseract).

- Chạy độc lập, không phụ thuộc Java client hay API OCR bên thứ ba.
- Mọi kiểm thử và đánh giá dùng ảnh tổng hợp do `tools/synthetic.py` sinh ra.

Tài liệu liên quan:
- Kiến trúc: [../docs/architecture.md](../docs/architecture.md)
- Đánh giá OCR: [../docs/ocr-evaluation.md](../docs/ocr-evaluation.md)
- Kiểm thử: [../docs/test-report.md](../docs/test-report.md)

## Cấu trúc

```
app/
  main.py                      app factory, ánh xạ lỗi, middleware log + giới hạn body
  api/routes.py                /health, /api/v1/info, /api/v1/ocr
  core/config.py               cấu hình (biến môi trường OCR_* hoặc .env)
  core/logging.py              log JSON
  schemas/request.py           model Pydantic cho response/lỗi
  services/image_validator.py  tiếp nhận: dung lượng, magic bytes, decode đầy đủ, giới hạn pixel
  services/image_processor.py  pipeline tiền xử lý OpenCV cấu hình được
  services/ocr_engine.py       protocol OCREngine + TesseractEngine
  services/evaluation.py       character / full-string accuracy, thống kê
tools/synthetic.py             sinh ảnh tổng hợp có nhãn
tools/evaluate.py              đánh giá ma trận pipeline × điều kiện ảnh
tools/docker_smoke.sh          smoke test Docker Compose
tests/                         pytest (72 test)
reports/                       kết quả đánh giá thật (round1, round2)
samples/synthetic/             dữ liệu sinh ra (git-ignored)
models/                        *.traineddata tự huấn luyện (tuỳ chọn)
```

## Triển khai bằng Docker Compose

Yêu cầu: Docker + Docker Compose v2. Không cần cài gì khác trên host.

```bash
cp .env.example .env
```

```bash
docker compose up -d --build
```

- API: http://localhost:8800
- Swagger: http://localhost:8800/docs
- Health: http://localhost:8800/health

Cổng mặc định là 8800 (cả host lẫn container). Muốn publish ra cổng host khác thì đặt `OCR_HOST_PORT` trong `.env`.

Vận hành:

| Việc | Lệnh |
|---|---|
| Xem trạng thái + health | `docker compose ps` |
| Xem log (JSON) | `docker compose logs -f ocr` |
| Khởi động lại | `docker compose restart ocr` |
| Cập nhật code/cấu hình | `docker compose up -d --build` |
| Dừng | `docker compose down` |
| Smoke test toàn bộ | `tools/docker_smoke.sh` |

Compose đã cấu hình sẵn:
- `restart: unless-stopped`.
- Healthcheck 30 giây/lần.
- Log `json-file` xoay vòng 3×10 MB.
- Filesystem `read_only` + `tmpfs /tmp`.
- `cap_drop: ALL`, `no-new-privileges`.
- Chạy bằng user không phải root (uid 10001).

**Bảo mật:** service không có xác thực hay rate limit. Chỉ mở trong mạng nội bộ, hoặc đặt sau reverse proxy có auth.

## Build và test

`Dockerfile` gồm 3 stage:
- `base`: Python 3.12.16 + Tesseract 5.5 + font DejaVu.
- `test`: chạy pytest khi build.
- `runtime`: image để chạy service.

```bash
docker build --target test -t captcha-ocr-service:test .
```

```bash
docker build --target runtime -t captcha-ocr-service:dev .
```

Không dùng Docker thì cần binary `tesseract` trên PATH và `pip install -r requirements-dev.txt`, sau đó chạy
`python -m pytest`.

## API

| Method | Path | Mô tả |
|---|---|---|
| `POST` | `/api/v1/ocr` | multipart field `file` (PNG/JPEG) → `{success, text, confidence, processing_time_ms}` |
| `GET` | `/health` | 200 khi engine sẵn sàng, 503 nếu không |
| `GET` | `/api/v1/info` | phiên bản, engine, pipeline, giới hạn |
| `GET` | `/docs` | Swagger UI |

```bash
curl -s -F "file=@samples/synthetic/clean/00000.png" http://localhost:8800/api/v1/ocr
```

```json
{"success": true, "text": "UBBB8A", "confidence": 0.9874, "processing_time_ms": 94}
```

Lỗi luôn có dạng `{"success": false, "error": "<code>", "detail": "..."}`:

| HTTP | `error` | Nguyên nhân |
|---|---|---|
| 400 | `invalid_image` | rỗng, cắt cụt, không decode được |
| 411 | `length_required` | thiếu `Content-Length` |
| 413 | `file_too_large` | vượt `OCR_MAX_UPLOAD_BYTES` hoặc `OCR_MAX_IMAGE_PIXELS` |
| 415 | `unsupported_format` | không phải PNG/JPEG (kiểm nội dung file, không tin tên file hay content-type) |
| 422 | `validation_error` | thiếu field `file` |
| 500 | `internal_error` | lỗi bất ngờ (chi tiết chỉ có trong log) |
| 503 | `ocr_engine_error` | Tesseract lỗi hoặc không có |
| 504 | `ocr_timeout` | quá `OCR_OCR_TIMEOUT_SECONDS` (subprocess bị kill) |

Ảnh upload chỉ nằm trong RAM, không được lưu hay ghi log. pytesseract có tạo file tạm trong `/tmp` (tmpfs) trong
lúc gọi `tesseract` rồi xoá ngay.

`confidence` là trung bình confidence theo ký tự của Tesseract. Theo kết quả đánh giá, nó **không** phân biệt tốt
kết quả đúng với sai, nên đừng dùng như xác suất đúng.

## Cấu hình

Xem [.env.example](.env.example). Mọi biến có tiền tố `OCR_` và đều tuỳ chọn.

Pipeline tiền xử lý (`OCR_PREPROCESS_STEPS`) là danh sách bước cách nhau bởi dấu phẩy, mỗi bước là `tên` hoặc
`tên:giá_trị`:

`grayscale`, `resize:<tỉ lệ>`, `denoise_median:<k>`, `denoise_gaussian:<k>`, `denoise_nlm:<h>`,
`contrast_clahe:<clip>`, `contrast_stretch`, `otsu_threshold`, `fixed_threshold:<mức>`,
`adaptive_threshold:<block>`, `invert`, `dark_text`, `client_binarize`, `remove_specks:<diện tích>`, `pad:<px>`, `morph_open:<k>`,
`morph_close:<k>`, `dilate:<k>`, `erode:<k>`.

Mặc định là `grayscale,denoise_median:3`, pipeline tốt nhất tính trung bình trong đánh giá. Ảnh nhỏ hoặc ít nhiễu
thì `grayscale` tốt hơn. Các bước nhị phân hoá (Otsu/adaptive) làm kết quả kém đi với Tesseract 5. Chi tiết trong
[ocr-evaluation.md](../docs/ocr-evaluation.md). Tên bước sai thì service dừng ngay khi khởi động.

### Endpoint thay thế upxu.net: `POST /api/v1/decaptcha`

Endpoint này nhận đúng request `deCaptcha` mà client game gửi upxu.net, và trả đúng format upxu trả về. Client chỉ
cần đổi URL (`u3.DECAPTCHA_URL`).

- **Request:** body là `Base64(AES-256-CBC(JSON))`, khoá tĩnh 32 ký tự trong JAR (`OCR_UPXU_KEY`), IV toàn 0, PKCS7.
  JSON gồm `captchaText`: ảnh nhị phân theo hàng, `1` là điểm trắng/trong suốt, `0` là điểm khác; chiều rộng
  `OCR_UPXU_WIDTH=100`. Các trường `userName`, `memory`, `platform`, `providerAndClientType` bị bỏ qua và không lưu.
- **Response:** cùng kiểu mã hoá, nội dung `{"status":1,"captcha":"4851","message":""}`. Nếu đáp án không khớp
  `OCR_UPXU_ANSWER_PATTERN` (mặc định `^\d{4}$`), trả `status 0`. Khi đó client hiện ảnh để người chơi tự nhập,
  không gửi đáp án sai (game khoá tài khoản tạm thời nếu nhập sai nhiều lần).
- Body không giải mã được hoặc `captchaText` sai định dạng: HTTP 400, body vẫn mã hoá với `status 0`.

### Bộ nhận dạng captcha game (so khớp mẫu)

`/api/v1/decaptcha` dùng model `models/game_captcha.npz` (`OCR_GAME_MODEL_PATH`) khi file tồn tại. Chỉ khi không có
file này thì endpoint mới dùng Tesseract.

Captcha game luôn có dạng 3 chữ số + 1 số viết bằng chữ, vẽ bằng một font bitmap cố định (2 màu, không khử răng
cưa), lệch vị trí ngẫu nhiên và có khoảng 5% điểm ảnh nhiễu. Model lưu một mẫu nhị phân cho mỗi chữ số và mỗi từ,
rồi tìm cách ghép (ký tự, vị trí) sao cho số điểm ảnh lệch so với captcha là ít nhất (beam search). Nếu số điểm lệch
lớn hơn `OCR_GAME_MAX_MISMATCH=180`, endpoint trả `status 0` để người chơi tự nhập.

Thu thêm mẫu và học lại:

1. Đặt `OCR_UPXU_MODE=collect` và `OCR_UPXU_COLLECT_DIR=/app/collected`, rồi chạy Auto KC. Client không trả lời
   captcha, game tự cấp captcha mới khoảng 10 giây một lần, ảnh được lưu vào `samples/collected/`.
2. Gán nhãn vào `samples/game/labels.csv` (`file,shown,answer`, ví dụ `x.png,485một,4851`).
3. Học lại model và xem kết quả kiểm định chéo:

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD":/src -w /src captcha-ocr-service:latest python -m tools.train_game_captcha --cv 5
```

### Captcha game Avatar qua Tesseract (dự phòng, cấu hình trong `.env.example`)

Captcha của game là ảnh 100×20, gồm chữ số trộn với số viết bằng chữ tiếng Việt, ví dụ `485một` có đáp án `4851`
hoặc `28không` có đáp án `280`. Cấu hình:

| Biến | Giá trị |
|---|---|
| `OCR_TESSERACT_LANG` | `vie` (image cài sẵn `tesseract-ocr-vie`) |
| `OCR_TESSERACT_PSM` | `7` |
| `OCR_CHAR_WHITELIST` | `0123456789abcghikmnstuyáíăảôốộ` (chữ số + các chữ cái của "không"…"chín") |
| `OCR_PREPROCESS_STEPS` | `client_binarize,dark_text,remove_specks:4,resize:2,pad:10` (`client_binarize`: trắng/trong suốt → nền, còn lại → chữ, giống client game) |
| `OCR_POSTPROCESS` | `vi_digits`: đổi từng cụm chữ sang chữ số gần nhất theo edit distance (OCR đọc `485nôt` vẫn ra `4851`) |

API trả về `text` đã đổi sang chữ số. Gửi ảnh đúng kích thước gốc 100×20. Ảnh đã phóng to sẽ có đốm nhiễu lớn hơn
ngưỡng của `remove_specks:4`. Kết quả đánh giá nằm trong [ocr-evaluation.md](../docs/ocr-evaluation.md#9-captcha-game-avatar-chữ-số--số-viết-bằng-chữ).

Model riêng: đặt `*.traineddata` vào `models/`, cấu hình `OCR_TESSDATA_DIR=/app/models` và
`OCR_TESSERACT_LANG=<tên model>`. Compose mount `./models` read-only. Khi đặt `OCR_TESSDATA_DIR`, Tesseract chỉ tìm
model trong thư mục đó, nên thư mục phải chứa đủ mọi model cần dùng.

## Dữ liệu tổng hợp và đánh giá

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD/samples:/app/samples" captcha-ocr-service:dev python -m tools.synthetic --out samples/synthetic/clean --count 200 --seed 1
```

Captcha kiểu game Avatar: thêm `--vi-game` (ảnh 100×20, nhãn là đáp án chữ số).
Tuỳ chọn khác: `--noise 0.6 --rotation 15 --blur 0.8 --length 6 --font-size 36 --width 200 --height 64 --fg 20 --bg 245`.
Mỗi thư mục gồm các file PNG và `labels.csv` (`file,text`).

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD":/src -w /src captcha-ocr-service:base python -m tools.evaluate --samples 200 --workers 10 --out reports/rerun
```

Lệnh trên dùng image `captcha-ocr-service:base` (`docker build --target base -t captcha-ocr-service:base .`) và
ghi `evaluation.json` + `evaluation.md`. Dùng `--conditions` / `--pipelines` để chạy một phần.

## Đổi engine OCR

Viết một class có `name`, `version()` và `recognize(image: np.ndarray) -> OCRResult` (xem
`app/services/ocr_engine.py`), rồi truyền vào `create_app(engine=...)` trong `app/main.py`.
