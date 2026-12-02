# Kiến trúc hệ thống mới

> **Cập nhật 2026-12-02:** thay đổi trên Java client đã được hoàn tác. Client hiện giữ nguyên code gốc (kể cả `deCaptcha` gọi
> `http://upxu.net`). Phần mô tả Java client bên dưới phản ánh trạng thái trước khi hoàn tác. OCR service không đổi và vẫn độc lập.

## 1. Tổng quan

Hai thành phần **tách biệt hoàn toàn**, không gọi nhau:

```
┌──────────────────────────────────────┐        ┌──────────────────────────────────────────────┐
│ Java ME client (reconstructed-project)│        │ captcha-ocr-service (Python, Docker)          │
│                                      │        │                                              │
│ server -60 ─▶ s9 ─▶ d_ (vẽ ảnh)       │  không │  HTTP :8800                                  │
│ người chơi gõ ─▶ ca ─▶ sa.U ─▶ -60    │◀──────▶│  POST /api/v1/ocr   GET /health  /api/v1/info │
│                                      │ kết nối│  validate ─▶ preprocess ─▶ Tesseract ─▶ JSON  │
│ upxu.net: chỉ còn getDefaultData,    │        │  đánh giá offline trên ảnh tổng hợp           │
│ getFishing, getPeriodCaptcha, AvData │        │                                              │
└──────────────────────────────────────┘        └──────────────────────────────────────────────┘
```

- **Java client:** đã gỡ `deCaptcha`. CAPTCHA của game luôn hiển thị ảnh và người chơi tự nhập theo luồng gốc
  (lệnh `-60`). Chi tiết: [java-client-changes.md](java-client-changes.md), [upxu-analysis.md](upxu-analysis.md).
- **OCR service:** dịch vụ OCR tổng quát cho ảnh chữ ngắn. Không có endpoint tương thích giao thức `deCaptcha`,
  không nhận định dạng chuỗi 0/1 của client, không huấn luyện hay đánh giá trên ảnh lấy từ game. Mọi kiểm thử dùng
  ảnh do `tools/synthetic.py` sinh ra.

## 2. Các module của OCR service

| Module | File | Trách nhiệm |
|---|---|---|
| Cấu hình | `app/core/config.py` | `Settings` (pydantic-settings), đọc biến môi trường `OCR_*` hoặc `.env`. Không có secret nào trong code |
| Logging | `app/core/logging.py` | Log JSON một dòng/sự kiện ra stdout (`ts`, `level`, `logger`, `msg` + trường `extra`) |
| Tiếp nhận ảnh | `app/services/image_validator.py` | Giới hạn byte, magic bytes PNG/JPEG, đối chiếu định dạng Pillow, giới hạn pixel (chống decompression bomb), decode đầy đủ, ép trong suốt lên nền trắng → mảng RGB |
| Tiền xử lý | `app/services/image_processor.py` | 16 bước OpenCV, ghép thành pipeline bằng chuỗi cấu hình `step[:value],...` |
| OCR | `app/services/ocr_engine.py` | Protocol `OCREngine` + `TesseractEngine` (hOCR, confidence theo ký tự, timeout kill subprocess) |
| Đánh giá | `app/services/evaluation.py`, `tools/evaluate.py` | Levenshtein, Character/Full-string Accuracy, confidence đúng/sai, thời gian; ma trận pipeline × điều kiện |
| Dữ liệu tổng hợp | `tools/synthetic.py` | Sinh ảnh chữ ngẫu nhiên có nhãn, seed cố định: xoay, nhiễu, blur, kích thước, độ tương phản |
| API | `app/api/routes.py`, `app/main.py`, `app/schemas/request.py` | Endpoint, model Pydantic, ánh xạ lỗi, middleware log + giới hạn body |

Đổi engine (ví dụ PaddleOCR) chỉ cần thêm một class thoả `OCREngine` (`name`, `version()`, `recognize(ndarray)`)
và truyền vào `create_app(engine=...)`.

## 3. Luồng xử lý một request

```
POST /api/v1/ocr (multipart "file")
 │ middleware: thiếu Content-Length → 411; body > max_upload_bytes + 16 KB → 413   (trước khi parse multipart)
 │ đọc tối đa max_upload_bytes + 1 byte
 ├─ load_image: rỗng/hỏng → 400 · sai định dạng → 415 · quá byte/pixel → 413
 ├─ preprocess(pipeline)          (thread pool, không chặn event loop)
 ├─ TesseractEngine.recognize     timeout → 504 · lỗi/thiếu engine → 503
 └─ 200 {success, text, confidence, processing_time_ms} + header x-request-id
```

Ảnh chỉ nằm trong RAM. Ngoại lệ duy nhất: pytesseract ghi file tạm vào `/tmp` trong lúc gọi `tesseract` rồi xoá
ngay. Trong Docker Compose, `/tmp` là `tmpfs` (RAM) và filesystem container là `read_only`.

## 4. API

| Method | Path | Mô tả |
|---|---|---|
| `POST` | `/api/v1/ocr` | `multipart/form-data`, field `file` (PNG/JPEG) |
| `GET` | `/health` | `{"status":"ok","engine":"tesseract","engine_available":true}`; 503 khi engine không chạy |
| `GET` | `/api/v1/info` | tên, phiên bản, engine + version, pipeline, định dạng, giới hạn |
| `GET` | `/docs`, `/openapi.json` | Swagger / OpenAPI |

Response thành công:

```json
{"success": true, "text": "UBBB8A", "confidence": 0.9874, "processing_time_ms": 94}
```

Lỗi luôn cùng một dạng `{"success": false, "error": "<code>", "detail": "..."}`:

| HTTP | `error` | Nguyên nhân |
|---|---|---|
| 400 | `invalid_image` | rỗng, cắt cụt, không decode được |
| 411 | `length_required` | thiếu `Content-Length` |
| 413 | `file_too_large` | vượt giới hạn byte hoặc pixel |
| 415 | `unsupported_format` | không phải PNG/JPEG (xét nội dung file, không tin tên file hay content-type) |
| 422 | `validation_error` | thiếu field `file` |
| 500 | `internal_error` | lỗi không lường trước (chi tiết chỉ có trong log) |
| 503 | `ocr_engine_error` | Tesseract lỗi hoặc không có (chi tiết chỉ có trong log) |
| 504 | `ocr_timeout` | quá `OCR_OCR_TIMEOUT_SECONDS` |

`confidence` là trung bình confidence từng ký tự mà Tesseract báo. Tesseract 5 báo word confidence = 0 mỗi khi
bật whitelist ký tự, nên service đọc hOCR (`x_conf` theo ký tự) thay vì `image_to_data`.

## 5. Cấu hình

Tất cả qua biến môi trường (xem `captcha-ocr-service/.env.example`):

| Biến | Mặc định | Ý nghĩa |
|---|---|---|
| `OCR_MAX_UPLOAD_BYTES` | 1048576 | giới hạn kích thước file |
| `OCR_MAX_IMAGE_PIXELS` | 4000000 | giới hạn W×H |
| `OCR_OCR_TIMEOUT_SECONDS` | 10 | timeout Tesseract (kill subprocess) |
| `OCR_TESSERACT_LANG` / `_PSM` / `_OEM` | eng / 7 / 1 | ngôn ngữ, chế độ phân đoạn (7 = một dòng), LSTM |
| `OCR_TESSDATA_DIR` | (trống) | thư mục `*.traineddata` tự huấn luyện, ví dụ `/app/models` |
| `OCR_CHAR_WHITELIST` | A-Z0-9 | tập ký tự cho phép |
| `OCR_PREPROCESS_STEPS` | xem `ocr-evaluation.md` | pipeline tiền xử lý |
| `OCR_LOG_LEVEL` / `OCR_LOG_JSON` | INFO / true | logging |
| `OCR_HOST_PORT` | 8800 | cổng publish trên host (chỉ docker compose dùng) |

Pipeline sai tên bước → service dừng ngay khi khởi động (fail fast), không chạy với cấu hình hỏng.

## 6. Triển khai

- `Dockerfile` gồm 3 stage:
  - `base`: python:3.12-slim + `tesseract-ocr` + font DejaVu, `OMP_THREAD_LIMIT=1`.
  - `test`: chạy pytest trong lúc build.
  - `runtime`: user `ocr` (uid 10001), `HEALTHCHECK`, `uvicorn --no-access-log`.
- `docker-compose.yml`: cổng `${OCR_HOST_PORT:-8800}:8800`, `.env` tuỳ chọn, mount `./models` read-only,
  `restart: unless-stopped`, `read_only` + `tmpfs /tmp`, `cap_drop: ALL`, `no-new-privileges`, healthcheck,
  log `json-file` xoay vòng 3×10 MB.
- Mô hình đồng thời: một tiến trình uvicorn, OCR chạy trong thread pool, mỗi request một subprocess `tesseract`.
  `OMP_THREAD_LIMIT=1` tránh tranh CPU khi nhiều request cùng lúc. Muốn tăng thông lượng thì chạy nhiều replica
  sau reverse proxy.

Vận hành chi tiết: `captcha-ocr-service/README.md`.

## 7. Giới hạn đã biết

- Không có xác thực hay rate limit: chỉ nên mở trong mạng nội bộ hoặc sau reverse proxy có auth.
- Không giới hạn số request OCR đồng thời ngoài thread pool mặc định của Starlette (40).
- Độ chính xác chỉ được đo trên dữ liệu tổng hợp (`ocr-evaluation.md`); ảnh thực tế có thể khác đáng kể.
