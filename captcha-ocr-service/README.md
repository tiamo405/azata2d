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
`adaptive_threshold:<block>`, `invert`, `dark_text`, `morph_open:<k>`, `morph_close:<k>`, `dilate:<k>`, `erode:<k>`.

Mặc định là `grayscale,denoise_median:3`, pipeline tốt nhất tính trung bình trong đánh giá. Ảnh nhỏ hoặc ít nhiễu
thì `grayscale` tốt hơn. Các bước nhị phân hoá (Otsu/adaptive) làm kết quả kém đi với Tesseract 5. Chi tiết trong
[ocr-evaluation.md](../docs/ocr-evaluation.md). Tên bước sai thì service dừng ngay khi khởi động.

Model riêng: đặt `*.traineddata` vào `models/`, cấu hình `OCR_TESSDATA_DIR=/app/models` và
`OCR_TESSERACT_LANG=<tên model>`. Compose mount `./models` read-only. Khi đặt `OCR_TESSDATA_DIR`, Tesseract chỉ tìm
model trong thư mục đó, nên thư mục phải chứa đủ mọi model cần dùng.

## Dữ liệu tổng hợp và đánh giá

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD/samples:/app/samples" captcha-ocr-service:dev python -m tools.synthetic --out samples/synthetic/clean --count 200 --seed 1
```

Tuỳ chọn: `--noise 0.6 --rotation 15 --blur 0.8 --length 6 --font-size 36 --width 200 --height 64 --fg 20 --bg 245`.
Mỗi thư mục gồm các file PNG và `labels.csv` (`file,text`).

```bash
docker run --rm --user "$(id -u):$(id -g)" -v "$PWD":/src -w /src captcha-ocr-service:base python -m tools.evaluate --samples 200 --workers 10 --out reports/rerun
```

Lệnh trên dùng image `captcha-ocr-service:base` (`docker build --target base -t captcha-ocr-service:base .`) và
ghi `evaluation.json` + `evaluation.md`. Dùng `--conditions` / `--pipelines` để chạy một phần.

## Đổi engine OCR

Viết một class có `name`, `version()` và `recognize(image: np.ndarray) -> OCRResult` (xem
`app/services/ocr_engine.py`), rồi truyền vào `create_app(engine=...)` trong `app/main.py`.
