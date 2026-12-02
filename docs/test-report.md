# Báo cáo kiểm thử

Ngày chạy: 2026-12-02. Mọi kết quả dưới đây là output thật của các lệnh ghi kèm.

## 1. Python (pytest, chạy trong Docker)

Lệnh: `docker build --target test -t captcha-ocr-service:test .`. Stage `test` chạy pytest ngay trong lúc build,
nên test fail thì build fail. Môi trường: Python 3.12.16, Tesseract 5.5.0.

**Kết quả: 72 passed, 0 failed** (1 DeprecationWarning từ thư viện starlette, không liên quan code).

| File | Số test | Nội dung |
|---|---|---|
| `test_image_validator.py` | 11 | PNG/JPEG hợp lệ; file rỗng; vượt giới hạn byte; vượt giới hạn pixel; GIF/text/PDF bị từ chối; GIF thật bị từ chối; PNG bị cắt cụt; magic PNG + rác; pixel trong suốt → trắng |
| `test_image_processor.py` | 25 | parse pipeline + lỗi tên/giá trị; cả 16 bước chạy được trên ảnh RGB và xám; resize đúng kích thước; 3 kiểu threshold ra ảnh nhị phân; `dark_text`; morphology xoá chấm nhiễu |
| `test_ocr_engine.py` | 10 | parse hOCR + confidence trung bình; không có chữ → confidence 0; cấu hình psm/whitelist/tessdata; timeout → `OCRTimeoutError`; 3 kiểu lỗi engine → `OCREngineError`; thiếu binary; **Tesseract thật** đọc đúng `AB12CD`; **timeout thật** (0,001 s) kill subprocess |
| `test_api.py` | 16 | thành công (schema, x-request-id, ảnh đã qua pipeline); JPEG; 415 định dạng sai; content-type giả mạo; 400 PNG hỏng; 400 file rỗng; 413 vượt giới hạn; 413 body quá lớn (trước khi parse); 411 thiếu Content-Length; 422 thiếu field; 504 timeout; 503 lỗi engine (không lộ chi tiết); 500 lỗi bất ngờ; `/health` 200/503; `/api/v1/info`; `/docs` + OpenAPI |
| `test_evaluation_and_synthetic.py` | 10 | Levenshtein (6 case); character accuracy; summarize (gồm confidence đúng/sai); generator cho kết quả lặp lại và có nhãn; CLI evaluate ghi report |

Các yêu cầu kiểm thử của Giai đoạn 8:

| Yêu cầu | Test |
|---|---|
| Unit test xử lý ảnh | `test_image_processor.py`, `test_image_validator.py` |
| Unit test OCR engine | `test_ocr_engine.py` |
| API integration test | `test_api.py` (FastAPI TestClient, engine giả để cô lập API) |
| File ảnh không hợp lệ | `test_unsupported_format`, `test_spoofed_content_type_is_ignored`, `test_corrupt_png`, `test_empty_file` |
| File vượt giới hạn | `test_file_too_large`, `test_oversized_body_rejected_before_parsing`, `test_pixel_limit` |
| Timeout | `test_ocr_timeout` (API → 504), `test_timeout_maps_to_timeout_error`, `test_real_tesseract_timeout_kills_process` |
| Lỗi OCR engine | `test_engine_failure_hides_details`, `test_engine_failures_map_to_engine_error`, `test_missing_binary_reported_by_version`, `/health` 503 |

## 2. Docker

Lệnh: `tools/docker_smoke.sh`, chạy trên cổng mặc định 8800.

```
PASS  docker compose up -d --build
PASS  container healthcheck = healthy
PASS  GET /health from host -> 200
PASS  GET /docs from host -> 200
PASS  GET /api/v1/info reports tesseract
PASS  POST /api/v1/ocr -> {"success":true,"text":"P8IX4E","confidence":0.9703,"processing_time_ms":98}
PASS  non-image upload -> 415
PASS  docker compose restart -> healthy again
PASS  exited process restarted by policy (RestartCount 0 -> 1)
PASS  healthy after automatic restart
ALL PASSED
```

| Yêu cầu | Kết quả |
|---|---|
| Container khởi động | PASS |
| Health check | PASS: Docker báo `healthy`, `/health` trả 200 |
| API từ ngoài container | PASS: `/health`, `/docs`, `/api/v1/info`, `/api/v1/ocr` gọi bằng curl từ host |
| Khởi động lại service | PASS: `docker compose restart`, và tiến trình thoát thì được `restart: unless-stopped` tự khởi động lại |
| Log có cấu trúc | Đã kiểm: mỗi request ghi một dòng JSON (`request_id`, `method`, `path`, `status`, `duration_ms`) và `ocr_done` |

Benchmark HTTP trên compose: [ocr-evaluation.md §5](ocr-evaluation.md#5-độ-trễ-qua-http-docker-compose)
(tuần tự p95 92 ms; 8 client song song: 200/200 thành công, 52,3 req/s).

## 3. Java client

> Các kiểm thử dưới đây chạy trên bản đã sửa. Bản sửa sau đó đã được hoàn tác về code gốc; code gốc build lại OK (`0 errors`).

| Kiểm tra | Lệnh | Kết quả |
|---|---|---|
| Biên dịch sau khi gỡ `deCaptcha` | `reconstructed-project/build.sh` | OK, tạo `build/AvatarLAPRO.jar` |
| Compile check toàn bộ source | `build.sh check` | `0 errors in 0 files` |
| Không còn code `deCaptcha` | tìm chuỗi trong các class của JAR mới | 0 kết quả, không còn `vh.class` |
| Không ghi đè JAR gốc | `sha256sum -c` trước/sau | `Avatar_LAPRO_origin.jar: OK` |
| Hiển thị CAPTCHA thủ công | đọc code `s9` case `-60` → `vo.J.U(img)` luôn được gọi khi có ảnh | **chỉ kiểm bằng đọc code** |

**Chưa kiểm:** chưa chạy JAR mới với server game thật. Lệnh `-60` có ảnh chỉ đến từ server, nên chưa thấy tận mắt
hộp thoại CAPTCHA hiện ảnh, và chưa xác nhận 60 giây chờ trong vòng auto là đủ để nhập tay.

## 4. Phát hiện trong quá trình kiểm thử (đã xử lý)

| Vấn đề | Xử lý |
|---|---|
| Tesseract 5.5 trả word confidence = 0 mỗi khi bật whitelist | Đọc confidence theo ký tự từ hOCR (`x_conf`) |
| Multipart parser ghi file > 1 MB ra file tạm trước khi API kịp kiểm tra | Middleware chặn body theo `Content-Length` trước khi parse (411/413) |
| Tesseract crash SIGFPE trên 7/21 600 ảnh nhiễu (pipeline CLAHE/adaptive) | API trả 503; công cụ đánh giá ghi nhận theo từng ô thay vì dừng cả lượt chạy; pipeline mặc định không gặp |
| `docker cp` không đọc được `tmpfs` | Smoke script lấy file qua `docker compose exec cat` |
| Pipeline mặc định ban đầu (Otsu) kém hơn không xử lý | Đổi sang `grayscale,denoise_median:3` dựa trên số liệu đánh giá |
