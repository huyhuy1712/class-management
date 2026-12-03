
# Tài liệu API

**Base URL local:** `http://localhost:8080`

**Xác thực hiện tại:** Đăng nhập qua `POST /api/auth/login` để nhận cookie HttpOnly `access_token`. Browser/Postman phải gửi lại cookie khi gọi API; dùng cURL có thể truyền `--cookie "access_token=<token>"`. Filter hiện đọc JWT từ cookie, không đọc header Bearer. Các ví dụ Bearer cũ bên dưới cần thay bằng cookie khi thử trên code hiện tại. Signup/login/logout được cấu hình public.

### Deploy frontend và đăng nhập Google

Trên Netlify, frontend gọi API và khởi tạo/nhận callback Google qua các proxy cùng domain được khai báo trong `frontend/public/_redirects`. Bản build production luôn dùng `/api` cùng domain, để cookie HttpOnly không bị Safari/iOS chặn như cookie bên thứ ba. Backend và frontend phải dùng đúng URL tương ứng trong các rule proxy.

Khi bật Google OAuth production, đặt `FRONTEND_URL` bằng URL Netlify và thêm chính xác `${FRONTEND_URL}/login/oauth2/code/google` làm Authorized redirect URI trong Google Cloud Console. Có thể đặt `GOOGLE_REDIRECT_URI` nếu muốn chỉ định URI khác; URI đó cũng phải được Google cho phép và route callback phải đi qua frontend proxy. Sau khi đổi cấu hình, build lại frontend và redeploy cả hai service.

## Danh sách API

`POST /api/auth/verify-email` và `POST /api/auth/resend-verification-code` cũng là API public. Signup được lưu tạm riêng; user chỉ được tạo trong `users` sau khi OTP hợp lệ.
Các API `/api/auth/password-reset/**` là public để phục vụ luồng khôi phục mật khẩu.

| STT | Method | Endpoint | Chức năng |
|---:|---|---|---|
| 1 | POST | `/api/auth/signup` | Đăng ký |
| 1a | POST | `/api/auth/verify-email` | Xác nhận email bằng mã OTP |
| 1b | POST | `/api/auth/resend-verification-code` | Gửi lại mã xác nhận |
| 1c | PUT | `/api/auth/signup/pending` | Cập nhật đăng ký chưa xác nhận |
| 1d | POST | `/api/auth/password-reset/request` | Yêu cầu OTP đặt lại mật khẩu |
| 1e | POST | `/api/auth/password-reset/verify` | Xác minh OTP đặt lại mật khẩu |
| 1f | POST | `/api/auth/password-reset/complete` | Đặt mật khẩu mới |
| 1g | GET | `/api/auth/password-reset/contact` | Lấy thông tin liên hệ hỗ trợ |
| 2 | POST | `/api/auth/login` | Đăng nhập |
| 3 | GET | `/api/classes` | Lấy tất cả lớp |
| 4 | GET | `/api/classes/my` | Lấy lớp của giáo viên hiện tại |
| 5 | POST | `/api/classes` | Tạo lớp |
| 6 | PUT | `/api/classes/{id}` | Cập nhật lớp |
| 7 | PATCH | `/api/classes/{id}/archive` | Lưu trữ lớp |
| 8 | PATCH | `/api/classes/{id}/activate` | Kích hoạt lại lớp đã lưu trữ |
| 9 | DELETE | `/api/classes/{id}` | Xóa lớp |
| 10 | GET | `/api/classes/students/import-template` | Tải file Excel mẫu để import học sinh |
| 11 | POST | `/api/classes/{classroomId}/students` | Thêm học sinh vào lớp |
| 12 | POST | `/api/classes/{classroomId}/students/import` | Import danh sách học sinh từ file Excel |
| 13 | GET | `/api/classes/{classroomId}/students` | Lấy học sinh trong lớp |
| 14 | POST | `/api/classes/{classroomId}/lessons` | Tạo buổi học cho lớp |
| 15 | GET | `/api/classes/{classroomId}/lessons?date=YYYY-MM-DD` | Lấy buổi học của lớp theo ngày |
| 16 | PUT | `/api/classes/{classroomId}/lessons/{lessonId}` | Cập nhật buổi học |
| 59 | GET | `/api/classes/{classroomId}/feed/posts?page=0&size=20` | Lấy bài đăng bảng tin lớp theo trang |
| 60 | POST | `/api/classes/{classroomId}/feed/posts` | Tạo bài đăng bảng tin lớp |
| 61 | PUT | `/api/classes/{classroomId}/feed/posts/{postId}` | Sửa bài đăng của chính mình |
| 62 | DELETE | `/api/classes/{classroomId}/feed/posts/{postId}` | Xóa mềm bài đăng của chính mình |
| 63 | GET | `/api/classes/{classroomId}/feed/posts/{postId}/comments?page=0&size=20` | Lấy bình luận của bài đăng |
| 64 | POST | `/api/classes/{classroomId}/feed/posts/{postId}/comments` | Tạo bình luận cho bài đăng |
| 65 | DELETE | `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}` | Xóa mềm bình luận của chính mình |
| 66 | PUT | `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}` | Sửa bình luận của chính mình |
| 67 | PUT | `/api/classes/{classroomId}/feed/posts/{postId}/vote` | Đặt hoặc đổi like/dislike |
| 68 | DELETE | `/api/classes/{classroomId}/feed/posts/{postId}/vote` | Bỏ like/dislike |
| 69 | PUT | `/api/classes/{classroomId}/feed/posts/{postId}/reactions/emoji` | Thêm hoặc đổi emoji reaction bài đăng |
| 70 | DELETE | `/api/classes/{classroomId}/feed/posts/{postId}/reactions/emoji` | Gỡ emoji reaction bài đăng |
| 71 | PUT | `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}/reactions/emoji` | Thêm hoặc đổi emoji reaction bình luận |
| 72 | DELETE | `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}/reactions/emoji` | Gỡ emoji reaction bình luận |
| 17 | GET | `/api/requests/join-class/received` | Lấy yêu cầu tham gia lớp đang chờ |
| 18 | PATCH | `/api/requests/{requestId}/approve` | Chấp nhận yêu cầu tham gia lớp |
| 19 | PATCH | `/api/requests/{requestId}/reject` | Từ chối yêu cầu tham gia lớp |
| 22 | DELETE | `/api/classes/{classroomId}/students/{studentId}` | Xóa học sinh khỏi lớp |
| 23 | POST | `/api/classes/{classroomId}/attendances` | Tạo điểm danh |
| 24 | GET | `/api/classes/{classroomId}/attendances` | Lấy lịch sử điểm danh của lớp |
| 25 | GET | `/api/classes/{classroomId}/attendances/export?date=YYYY-MM-DD` | Xuất điểm danh theo ngày ra Excel |
| 26 | DELETE | `/api/classes/{classroomId}/attendances/students/{studentId}?date=YYYY-MM-DD` | Xóa điểm danh của học sinh trong một ngày |
| 27 | PATCH | `/api/classes/{classroomId}/attendances/{attendanceId}` | Cập nhật bản ghi điểm danh |
| 28 | GET | `/api/subjects` | Lấy danh sách môn học |
| 29 | GET | `/api/users` | Lấy người dùng, có thể lọc theo role |
| 30 | GET | `/api/users/{userId}` | Lấy người dùng theo ID |
| 31 | GET | `/api/users/my-students` | Lấy học sinh của giáo viên hiện tại |
| 32 | GET | `/api/exams` | Lấy danh sách đề thi của giáo viên hiện tại |
| 33 | PUT | `/api/users/me` | Cập nhật hồ sơ hiện tại |
| 34 | PUT | `/api/users/me/password` | Đổi mật khẩu hiện tại |
| 35 | POST | `/api/users/me/avatar` | Tải avatar |
| 36 | DELETE | `/api/users/me/avatar` | Xóa avatar |
| 37 | POST | `/api/exam-media` | Upload ảnh/audio tạm cho bản nháp đề thi |
| 38 | DELETE | `/api/exam-media/{mediaId}` | Đưa media tạm vào hàng đợi xóa |
| 39 | POST | `/api/exams` | Lưu đề thi hoàn chỉnh trong một transaction |
| 40 | DELETE | `/api/exams/{examId}?force=false` | Xóa đề, dữ liệu con và lên lịch dọn toàn bộ media |
| 41 | GET | `/api/exams/{examId}/configuration` | Lấy cấu hình đề và các lần giao của giáo viên hiện tại |
| 42 | GET | `/api/exams/{examId}` | Lấy cấu hình và toàn bộ nội dung đề của giáo viên hiện tại |
| 43 | PUT | `/api/exams/{examId}` | Cập nhật đầy đủ cấu hình chính và một lần giao của đề |
| 44 | PUT | `/api/exams/{examId}/content` | Cập nhật toàn bộ cây nội dung, điểm và media của đề |
| 45 | PATCH | `/api/exams/{examId}/assignments/{assignmentId}/result-settings` | Cập nhật cài đặt hiển thị điểm/đáp án của một lần giao đã xuất bản |
| 46 | GET | `/api/users/me/classes` | Lấy các lớp học sinh hiện tại đã tham gia |
| 47 | GET | `/api/notifications` | Lấy toàn bộ thông báo của người dùng hiện tại |
| 48 | DELETE | `/api/notifications/{notificationId}` | Xóa thông báo của người dùng hiện tại |
| 48a | DELETE | `/api/notifications` | Xóa toàn bộ thông báo của người dùng hiện tại |
| 49 | PATCH | `/api/notifications/{notificationId}/read` | Đổi trạng thái đã đọc/chưa đọc |
| 50 | GET | `/api/users/me/exams` | Danh sách assignment của học sinh đăng nhập |
| 51 | GET | `/api/exam-assignments/{assignmentId}` | Thông tin assignment trước khi thi |
| 52 | PATCH | `/api/exams/{examId}/publish` | Xuất bản đề và kích hoạt phân công |
| 53 | PATCH | `/api/exams/{examId}/unpublish` | Đưa đề và phân công về nháp |
| 54 | GET | `/api/billing/me` | Lấy catalog, số dư point, VIP và 20 giao dịch gần nhất của giáo viên |
| 54a | GET | `/api/billing/missions` | Lấy danh sách nhiệm vụ Point và trạng thái đã nhận của giáo viên |
| 54b | POST | `/api/billing/missions/{missionCode}/claim` | Nhận Point cho nhiệm vụ đã hoàn thành |
| 54c | GET | `/api/admin/missions` | Admin lấy danh sách nhiệm vụ |
| 54d | POST | `/api/admin/missions` | Admin tạo nhiệm vụ |
| 54e | PUT | `/api/admin/missions/{missionId}` | Admin cập nhật nhiệm vụ |
| 54f | DELETE | `/api/admin/missions/{missionId}` | Admin xóa nhiệm vụ; Point đã nhận, claim và lịch sử ledger của giáo viên được giữ nguyên |
| 55 | POST | `/api/billing/orders` | Tạo order MoMo từ product code và request ID idempotent |
| 56 | GET | `/api/billing/orders/{orderId}` | Kiểm tra trạng thái order của giáo viên hiện tại |
| 57 | POST | `/api/billing/vip/redeem` | Đổi point lấy gói VIP |
| 58 | POST | `/api/billing/momo/ipn` | Webhook MoMo; chữ ký HMAC được xác minh trước khi cập nhật DB |

## MoMo, Point và VIP

Thanh toán MoMo mặc định bị tắt. Để chạy sandbox, tạo merchant sandbox với MoMo rồi cấu hình ở backend bằng environment variables; không commit credentials:

```text
MOMO_ENABLED=true
MOMO_ENDPOINT=https://test-payment.momo.vn/v2/gateway/api/create
MOMO_PARTNER_CODE=<sandbox partner code>
MOMO_ACCESS_KEY=<sandbox access key>
MOMO_SECRET_KEY=<sandbox secret key>
MOMO_IPN_URL=https://<public-backend-host>/api/billing/momo/ipn
FRONTEND_URL=https://<frontend-host>
```

`MOMO_IPN_URL` phải truy cập được công khai từ MoMo. Chỉ IPN có chữ ký hợp lệ, đúng partner/order/request ID và đúng số tiền đã lưu mới ghi nhận thanh toán. Redirect về trình duyệt không cộng point hoặc kích hoạt VIP. Sau khi sandbox kiểm thử thành công, đổi endpoint theo thông tin merchant production MoMo cấp.

Catalog do backend sở hữu; client chỉ gửi `productCode` và `requestId`, không gửi số tiền hoặc số point. Gói điểm: 50/500/1.000 point tương ứng 49.000/490.000/980.000 VND. Đổi VIP dùng quy đổi 1 point = 980 VND, làm tròn lên. Các gói VIP có tier Cá nhân/5 thiết bị/10 thiết bị và chu kỳ 1/3/12 tháng.

Hạn mức miễn phí hiện tại: tối đa 5 lớp, 5 đề và 5 bài tập; mỗi học sinh tối đa 10 lượt làm bài cho mỗi assignment. Export bảng điểm Excel trên 50 học sinh và import file cần VIP. Tạo lớp/đề và đổi point được xác thực từ danh tính đã đăng nhập ở backend.
| 54 | POST | `/api/homework-assignments` | Tạo và giao bài tập bằng text/tệp/âm thanh cho lớp hoặc học sinh |
| 55 | GET | `/api/homework-assignments` | Danh sách bài tập giáo viên hiện tại đã giao |
| 56 | GET | `/api/homework-assignments/{assignmentId}` | Chi tiết bài tập của giáo viên |
| 57 | GET | `/api/homework-assignments/{assignmentId}/submissions` | Danh sách người nhận và bài nộp |
| 58 | PUT | `/api/homework-assignments/{assignmentId}/deadline` | Gia hạn hoặc bỏ hạn nộp, đồng thời mở lại đợt bài tập |
| 59 | POST | `/api/homework-assignments/{assignmentId}/submissions/{studentId}/reopen` | Mở lại bài đã nộp/chấm để học sinh nộp lại |
| 60 | PUT | `/api/homework-assignments/{assignmentId}/submissions/{studentId}/grade` | Chấm điểm và trả nhận xét |
| 61 | GET | `/api/homework-assignments/me` | Danh sách bài tập của học sinh hiện tại |
| 62 | GET | `/api/homework-assignments/{assignmentId}/me` | Chi tiết và trạng thái nộp của học sinh hiện tại |
| 63 | PUT | `/api/homework-assignments/{assignmentId}/submission` | Nộp/sửa câu trả lời text, ảnh và/hoặc âm thanh |
| 64 | GET | `/api/homework-assignments/classes/{classId}` | Danh sách bài tập giao cho lớp của giáo viên hiện tại |
| 65 | GET | `/api/homework-assignments/{assignmentId}/submissions?classId={classId}` | Lọc danh sách người nhận/bài nộp theo lớp |

### Bài tập

Các endpoint `/api/homework-assignments` chỉ dành cho giáo viên hoặc học sinh đăng nhập; service kiểm tra vai trò, trạng thái tài khoản và quyền sở hữu/nhận bài. Khi tạo bài, multipart form gồm `title`, `instructions` (có thể rỗng nếu có tệp đề hoặc âm thanh), `subjectId` và `gradeLevel` (bắt buộc), `purpose` (tùy chọn, tối đa 50 ký tự), `assignmentType` (`ALL`, `CLASS`, `STUDENT`), `classIds` hoặc `studentIds`, `dueAt` (ISO local datetime, tùy chọn), `maxScore` (mặc định 10), `file` tùy chọn (PDF, DOC/DOCX, JPG/PNG, tối đa 10 MiB) và `audioFile` tùy chọn (MP3, WAV, M4A, AAC, OGG, WEBM, tối đa 10 MiB). Danh sách người nhận được snapshot lúc giao bài; học sinh tham gia lớp về sau không tự nhận bài cũ. Thời điểm tạo được lưu sẵn trong `homework_assignments.created_at` và trả về dưới dạng `createdAt`.

Học sinh gửi `answerText`, nhiều `images` và/hoặc một `audio` trong multipart request; phải có ít nhất một trong ba loại nội dung. Tối đa 5 ảnh JPG/PNG, mỗi ảnh tối đa 5 MiB; âm thanh hỗ trợ MP3, WAV, M4A, AAC, OGG, WEBM và tối đa 10 MiB. Khi nộp lại, ảnh/âm thanh hiện có được giữ nguyên nếu request không gửi tệp mới cùng loại; gửi tệp mới sẽ thay thế tệp cũ. Có thể sửa/nộp lại khi còn hạn. Sau khi giáo viên chấm và trả kết quả, học sinh chỉ được nộp lại nếu giáo viên mở lại bài. Hạn bài tập có thể bỏ trống; sau hạn hệ thống khóa nộp, giáo viên có thể gia hạn hoặc bỏ hạn qua endpoint deadline. Bài được chấm thủ công theo `maxScore`; điểm và nhận xét chỉ được trả về học sinh ở trạng thái `GRADED`. Không có cấu hình ẩn/hiện điểm riêng cho bài tập.

Các bảng mới: `homework_assignments`, `homework_assignment_classes`, `homework_assignment_students`, `homework_assignment_recipients`, `homework_submissions`, `homework_submission_images`, `homework_submission_audio`. Bảng `homework_assignments` lưu môn học (`subject_id`), khối/cấp độ (`grade_level`), mục đích (`purpose`) và thời điểm tạo (`created_at`) cùng các thuộc tính bài tập. Dữ liệu tệp lưu trong storage; database chỉ lưu đường dẫn và metadata. Âm thanh đề bài lưu metadata/đường dẫn ở `homework_assignments`; âm thanh bài nộp lưu ở `homework_submission_audio` (tối đa một tệp trên mỗi bài nộp). Người nhận theo lớp/toàn bộ lớp được snapshot vào `homework_assignment_recipients` để giữ nguyên roster của đợt giao.

`GET /api/homework-assignments/classes/{classId}` lấy danh sách bài tập thuộc lớp của giáo viên đăng nhập. `GET /api/homework-assignments/{assignmentId}/submissions?classId={classId}` lọc danh sách bài nộp theo lớp. `homework_assignment_recipient_classes` lưu snapshot quan hệ học sinh-người nhận-lớp để cùng một học sinh nhận bài ở nhiều lớp vẫn xuất hiện đúng trong từng tab lớp; migration V80 khởi tạo quan hệ này từ ngữ cảnh lớp đã lưu trước đó.

## Xác thực

### 1. POST `/api/auth/signup` | Đăng ký tài khoản

```http
Authorization: Bearer <accessToken>
```

**Headers:**

```http
Content-Type: application/json
```

**Request body mẫu:**

```json
{
	"username": "nguyenvana",
	"password": "matkhau123",
	"email": "nguyenvana@gmail.com",
	"fullName": "Nguyễn Văn A",
	"phone": "0901234567",
	"avatar": "avatar",
	"role": "STUDENT"
}
```

Trong đó:

- `username`: Tên đăng nhập, bắt buộc, từ 4 đến 50 ký tự và không được trùng.
- `password`: Mật khẩu, bắt buộc, từ 8 đến 100 ký tự.
- `email`: Bắt buộc, phải có định dạng `ten@gmail.com` và không được trùng.
- `fullName`: Họ và tên, bắt buộc, tối đa 100 ký tự.
- `phone`: Không bắt buộc; nếu có nhập phải gồm đúng 10 chữ số và không được trùng.
- `avatar`: Không bắt buộc, tối đa 500 ký tự.
- `role`: Vai trò, bắt buộc, chỉ nhận `TEACHER` hoặc `STUDENT`. Không thể đăng ký tài khoản `ADMIN`.

**Response thành công `201 Created`:**

```json
{
	"id": 3,
	"username": "nguyenvana",
	"email": "nguyenvana@gmail.com",
	"fullName": "Nguyễn Văn A",
	"role": "STUDENT",
    "avatar": "avatar",
	"studentCode": "ST-3",
	"teacherCode": null,
	"status": "ACTIVE"
}
```

Tài khoản có role `STUDENT` được tạo với status `ACTIVE` và mã `studentCode` theo dạng `ST-<UserID>`. Tài khoản có role `TEACHER` được tạo với status `PENDING` để chờ duyệt và mã `teacherCode` theo dạng `TC-<UserID>`. Backend tự sinh mã sau khi tạo user; không gửi `studentCode` hoặc `teacherCode` trong request. Response chỉ có mã tương ứng với role, mã còn lại là `null`.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu trường bắt buộc hoặc dữ liệu không hợp lệ.
- Username đã tồn tại: Đổi `username` sang tên khác rồi gửi lại.
- Email đã tồn tại: Sử dụng email khác.
- Phone đã tồn tại: Sử dụng số điện thoại khác hoặc bỏ qua trường `phone`.
- Role không hợp lệ hoặc là `ADMIN`: Chỉ sử dụng `TEACHER` hoặc `STUDENT`.

Sau khi đăng ký, backend chỉ lưu thông tin trong bảng `pending_signups` (mật khẩu đã hash) và gửi mã OTP 6 chữ số đến email. Chỉ khi xác nhận OTP hợp lệ, backend mới tạo tài khoản trong `users`; đăng ký chưa xác nhận không phải là user trong DB. OTP chỉ lưu dưới dạng hash, hết hạn sau 10 phút và tối đa 5 lần nhập sai.

### POST `/api/auth/verify-email` | Xác nhận email

**Request body:**

```json
{
  "email": "nguyenvana@gmail.com",
  "code": "123456"
}
```

Trả `200 OK` cùng thông tin tài khoản sau khi xác nhận. OTP chỉ dùng một lần; khi xác nhận thành công, backend tạo user và xóa đăng ký tạm. OTP hết hạn hoặc nhập sai trả `400 Bad Request`.

### POST `/api/auth/resend-verification-code` | Gửi lại OTP

**Request body:**

```json
{
  "email": "nguyenvana@gmail.com"
}
```

Endpoint trả cùng một thông báo dù email không tồn tại, đã xác nhận, hoặc đang trong thời gian chờ gửi lại (60 giây), tránh tiết lộ trạng thái tài khoản.

### PUT `/api/auth/signup/pending` | Cập nhật đăng ký chưa xác nhận

Chỉ dùng được khi email của đăng ký chưa được xác nhận. Request cần email cũ và mật khẩu hiện tại để xác minh quyền cập nhật; trường `signup` chứa thông tin đăng ký mới theo cùng cấu trúc với API signup. Vai trò không thể đổi sau khi đăng ký. Nếu đổi email, backend gửi mã OTP mới tới email mới; nếu giữ nguyên email, OTP hiện tại vẫn có hiệu lực.

### Khôi phục mật khẩu

1. `POST /api/auth/password-reset/request` nhận `{ "email": "user@gmail.com" }`. Phản hồi luôn giống nhau để tránh tiết lộ email có tài khoản hay không. Nếu email thuộc tài khoản, OTP được gửi đến email; mã hết hạn sau 10 phút, tối đa 5 lần nhập sai và có cooldown gửi lại 60 giây.
2. `POST /api/auth/password-reset/verify` nhận email và mã OTP, trả `{ "resetToken": "..." }` nếu hợp lệ. Token này chỉ lưu tạm trong UI, hết hạn sau 10 phút và chỉ dùng một lần.
3. `POST /api/auth/password-reset/complete` nhận email, reset token, mật khẩu mới và xác nhận mật khẩu; backend kiểm tra khớp rồi cập nhật hash mật khẩu. UI thông báo thành công và đưa user về đăng nhập.
4. `GET /api/auth/password-reset/contact` trả email admin từ `ADMIN_EMAIL` và số điện thoại từ `ADMIN_PHONE` cho lựa chọn “Thử cách khác”.

Migration V76 tạo bảng `password_reset_challenges`; dữ liệu OTP/reset token chỉ lưu dưới dạng hash.

### Cấu hình email theo môi trường

Luồng OTP dùng chung `AuthServiceImpl`; provider được chọn bằng `MAIL_PROVIDER`:

- **Local/dev:** `MAIL_PROVIDER=smtp`, Spring Boot `JavaMailSender` gửi qua SMTP. Ví dụ Gmail dùng `MAIL_HOST=smtp.gmail.com`, `MAIL_PORT=587`, `MAIL_USERNAME`, `MAIL_PASSWORD` là Google App Password, `MAIL_SMTP_AUTH=true`, `MAIL_SMTP_STARTTLS=true`, và `MAIL_FROM` là địa chỉ Gmail gửi.
- **Production trên Railway Free/Hobby:** `MAIL_PROVIDER=https`, gửi qua Mailjet HTTPS API để tránh outbound SMTP bị chặn. Cấu hình `MAILJET_API_KEY`, `MAILJET_API_SECRET`, `MAIL_FROM` (phải là sender đang active/đã xác minh trong Mailjet); `MAILJET_API_URL` là tùy chọn, mặc định `https://api.mailjet.com/v3.1/send`.
- `application-prod.properties` mặc định provider là `https`; profile `prod` cần được bật khi deploy production. `MAIL_PROVIDER` vẫn có thể override cấu hình.
- `ADMIN_PHONE`: số hỗ trợ hiển thị trong lựa chọn “Thử cách khác”; `ADMIN_EMAIL` được dùng làm email liên hệ.

Trước khi gửi, xác minh email kích hoạt tài khoản Mailjet, sau đó thêm và xác minh sender trong Mailjet. Trên Railway, đặt các biến cho backend service, bật profile `prod`, rồi redeploy. Không commit API key/secret hay mật khẩu SMTP.

Khi Mailjet từ chối request, backend ghi HTTP status, `ErrorIdentifier`, `ErrorCode`, `StatusCode`, `ErrorMessage` (nếu provider trả về) và request ID vào Railway runtime logs; API key/secret không được ghi log. Dùng các chi tiết này để chẩn đoán lỗi gửi email.

### 2. POST `/api/auth/login` | Đăng nhập

**Headers:**

```http
Content-Type: application/json
```

**Request body mẫu:**

```json
{
	"username": "nguyenvana",
	"password": "matkhau123"
}
```

Email đăng ký cần được xác nhận trước khi endpoint này cấp cookie đăng nhập. Các tài khoản đã tồn tại trước migration xác thực email được giữ trạng thái đã xác nhận.

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/auth/login \
	-H "Content-Type: application/json" \
	-d '{
		"username": "nguyenvana",
		"password": "matkhau123"
	}'
```

Trong đó:

- `username`: Tên đăng nhập, bắt buộc.
- `password`: Mật khẩu, bắt buộc.

**Response thành công `200 OK`:**

```json
{
	"accessToken": "eyJhbGciOiJIUzI1NiJ9...",
	"tokenType": "Bearer",
	"id": 3,
	"username": "nguyenvana",
	"email": "nguyenvana@example.com",
	"fullName": "Nguyễn Văn A",
	"phone": "0901234567",
	"avatar": "avatar",
	"studentCode": "ST-3",
	"teacherCode": null,
	"role": "STUDENT",
	"status": "ACTIVE"
}
```

Sau khi đăng nhập thành công, copy giá trị `accessToken` và gửi kèm header sau khi gọi các API cần xác thực:

```http
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `username` hoặc `password`.
- `401 Unauthorized`: Username hoặc password không chính xác.
- `403 Forbidden`: Tài khoản giáo viên đang chờ admin duyệt hoặc tài khoản đã bị khóa.

## Đề thi

### 32. GET `/api/exams` | Lấy danh sách đề thi của giáo viên hiện tại

Lấy toàn bộ đề thi do giáo viên đang đăng nhập tạo. API không nhận tham số query hoặc request body; danh sách được xác định dựa trên tài khoản trong JWT.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/exams \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 1,
		"subjectId": 2,
		"subjectName": "Lập trình Java",
		"title": "Kiểm tra giữa kỳ Java",
		"code": "JAVA-MIDTERM-2026",
		"description": "Đề kiểm tra kiến thức Java cơ bản",
		"gradeLevel": "K21",
		"purpose": "Giữa kỳ",
		"submittedCount": 18,
		"status": "PUBLISHED",
		"assignedClassCount": 2,
		"createdAt": "2026-10-06T20:30:00",
		"assignedTo": ["Lớp 12A"]
	}
]
```

Trong đó:

- `id`: ID đề thi.
- `subjectId`: ID môn học.
- `subjectName`: Tên môn học.
- `title`: Tên đề thi.
- `code`: Mã đề thi.
- `description`: Mô tả đề thi.
- `gradeLevel`: Khối/lớp.
- `purpose`: Mục đích đề thi.
- `submittedCount`: Số lượt làm bài đã ở trạng thái `SUBMITTED` hoặc `GRADED`.
- `status`: Trạng thái đề thi, nhận một trong `DRAFT`, `PUBLISHED` hoặc `CLOSED`.
- `assignedClassCount`: Số lớp được giao đề; mỗi lớp chỉ được tính một lần.
- `createdAt`: Thời điểm tạo đề thi, định dạng `YYYY-MM-DDTHH:mm:ss`.
- `assignedTo`: Danh sách tên đối tượng của assignment mới nhất; `ALL` trả về `["Tất cả"]`, `CLASS` trả tên lớp, `STUDENT` trả tên học sinh. Bảng giáo viên hiển thị danh sách này trong cột **Giao cho**.

Nếu giáo viên chưa có đề thi, API trả về `200 OK` với danh sách rỗng:

```json
[]
```

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.

### 33. DELETE `/api/exams/{examId}` | Xóa đề thi

Xóa đề thi do giáo viên hiện tại tạo. API mặc định không cho xóa đề thi đã có học sinh làm bài để tránh mất dữ liệu bài làm và kết quả. Có thể dùng `force=true` khi đã xác nhận muốn xóa cả dữ liệu liên quan.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Query parameters:**

- `force`: Không bắt buộc, mặc định là `false`.
  - `false`: Từ chối xóa nếu đề thi đã có bài làm.
  - `true`: Cho phép xóa đề thi dù đã có bài làm; toàn bộ bài làm và kết quả liên quan sẽ bị xóa theo.

**Cách test bằng cURL khi đề thi chưa có bài làm:**

```bash
curl -X DELETE "http://localhost:8080/api/exams/1" \
	-H "Authorization: Bearer <accessToken>"
```

**Cách test bằng cURL khi đã xác nhận xóa cả bài làm:**

```bash
curl -X DELETE "http://localhost:8080/api/exams/1?force=true" \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:**

API không trả về response body. Đề thi và các dữ liệu liên quan được xóa thành công.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy đề thi hoặc đề thi không thuộc giáo viên đang đăng nhập.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `409 Conflict`: Đề thi đã có học sinh làm bài và `force=false`. Gọi lại với `force=true` chỉ sau khi đã xác nhận muốn xóa toàn bộ bài làm và kết quả liên quan.

### 34. PUT `/api/exams/{examId}` | Cập nhật đề thi

Cập nhật môn học và thông tin mô tả của đề thi do giáo viên hiện tại tạo. API này chỉ cho phép sửa `subjectId`, `title`, `description`, `gradeLevel` và `purpose`; mã đề, thời gian làm bài và số lần làm bài không bị thay đổi.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"subjectId": 2,
	"title": "Kiểm tra giữa kỳ Java - Cập nhật",
	"description": "Đề kiểm tra kiến thức Java cơ bản",
	"gradeLevel": "K21",
	"purpose": "Giữa kỳ"
}
```

Trong đó:

- `subjectId`: ID môn học, bắt buộc. Môn học phải tồn tại.
- `title`: Tên đề thi, bắt buộc, tối đa 255 ký tự.
- `description`: Mô tả đề thi, không bắt buộc. Chuỗi rỗng sau khi trim được lưu thành `null`.
- `gradeLevel`: Khối/lớp, không bắt buộc, tối đa 30 ký tự.
- `purpose`: Mục đích đề thi, không bắt buộc, tối đa 50 ký tự.

Trạng thái `status` không được cập nhật qua API này; hệ thống giữ nguyên trạng thái hiện tại của đề thi.

**Cách test bằng cURL:**

```bash
curl -X PUT http://localhost:8080/api/exams/1 \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"subjectId": 2,
		"title": "Kiểm tra giữa kỳ Java - Cập nhật",
		"description": "Đề kiểm tra kiến thức Java cơ bản",
		"gradeLevel": "K21",
		"purpose": "Giữa kỳ"
	}'
```

**Response thành công `200 OK`:**

```json
{
	"id": 1,
	"subjectId": 2,
	"subjectName": "Lập trình Java",
	"title": "Kiểm tra giữa kỳ Java - Cập nhật",
	"description": "Đề kiểm tra kiến thức Java cơ bản",
	"gradeLevel": "K21",
	"purpose": "Giữa kỳ",
	"status": "PUBLISHED"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `subjectId` hoặc `title`, giá trị vượt quá giới hạn ký tự, môn học không tồn tại, hoặc dữ liệu không hợp lệ.
- `400 Bad Request`: Không tìm thấy đề thi với `examId` đã cung cấp hoặc đề thi không thuộc giáo viên đang đăng nhập.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.

## Lớp học

### 10. GET `/api/classes/students/import-template` | Tải file Excel mẫu import học sinh

Tải file `.xlsx` mẫu dùng cho API import học sinh. File có sheet đầu tiên với tiêu đề `Mã học sinh` tại ô A1; nhập mỗi mã học sinh vào một dòng bên dưới.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Response thành công `200 OK`:** File Excel `mau-import-hoc-sinh.xlsx`.

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.

### 5. POST `/api/classes` | Tạo lớp

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"name": "Lập trình Java K21",
	"code": "JAVA-K21",
	"subjectId": 1,
	"teacherId": 1,
	"description": "Lớp học Java cơ bản cho sinh viên khóa K21"
}
```

Trong đó:

- `name`: Tên lớp, bắt buộc, tối đa 100 ký tự.
- `code`: Mã lớp, bắt buộc, tối đa 50 ký tự và không được trùng.
- `subjectId`: ID môn học đã tồn tại trong database.
- `teacherId`: ID người dùng đã tồn tại và phải có role `TEACHER`.
- `description`: Mô tả lớp học, không bắt buộc.

**Response thành công `201 Created`:**

```json
{
	"id": 1,
	"name": "Lập trình Java K21",
	"code": "JAVA-K21",
	"subjectId": 1,
	"subjectName": "Lập trình Java",
	"teacherId": 2,
	"teacherName": "Nguyễn Văn An",
	"description": "Lớp học Java cơ bản cho sinh viên khóa K21",
	"status": "ACTIVE",
	"createdAt": "2026-09-28T10:30:00",
	"updatedAt": "2026-09-28T10:30:00"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu trường bắt buộc hoặc dữ liệu không hợp lệ.
- Mã lớp đã tồn tại: Đổi `code` sang một mã khác rồi gửi lại.
- Không tìm thấy môn học hoặc giáo viên: Kiểm tra lại `subjectId` và `teacherId`.
- `teacherId` không thuộc người dùng có role `TEACHER`: Chọn đúng tài khoản giáo viên.

### 6. PUT `/api/classes/{id}` | Cập nhật lớp

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"name": "Lập trình Java K21 - Cập nhật",
	"code": "JAVA-K21-UPDATED",
	"subjectId": 1,
	"teacherId": 2,
	"academicYear": "2026-2027",
	"description": "Mô tả lớp học sau khi cập nhật"
}
```

Trong đó:

- `name`: Tên lớp, bắt buộc, tối đa 100 ký tự.
- `code`: Mã lớp, bắt buộc, tối đa 50 ký tự và không được trùng với lớp khác.
- `subjectId`: ID môn học đã tồn tại trong database, bắt buộc.
- `teacherId`: ID người dùng có role `TEACHER` và status `ACTIVE`, bắt buộc.
- `academicYear`: Năm học, không bắt buộc, tối đa 9 ký tự.
- `description`: Mô tả lớp học, không bắt buộc.

**Response thành công `200 OK`:**

```json
{
	"id": 1,
	"name": "Lập trình Java K21 - Cập nhật",
	"code": "JAVA-K21-UPDATED",
	"subjectId": 1,
	"subjectName": "Lập trình Java",
	"teacherId": 2,
	"teacherName": "Nguyễn Văn An",
	"academicYear": "2026-2027",
	"description": "Mô tả lớp học sau khi cập nhật",
	"status": "ACTIVE",
	"createdAt": "2026-09-28T10:30:00",
	"updatedAt": "2026-09-29T10:30:00"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu trường bắt buộc hoặc dữ liệu không hợp lệ.
- Không tìm thấy lớp học: Kiểm tra lại `id` trên URL.
- Mã lớp đã tồn tại: Đổi `code` sang mã khác.
- Không tìm thấy môn học hoặc giáo viên: Kiểm tra lại `subjectId` và `teacherId`.
- Giáo viên không hợp lệ: Người dùng phải có role `TEACHER` và status `ACTIVE`.

### 7. PATCH `/api/classes/{id}/archive` | Lưu trữ lớp

**Headers:**

```http
Authorization: Bearer <accessToken>
```

Lớp được chuyển sang status `ARCHIVED`.

**Response thành công `200 OK`:**

```json
{
	"id": 1,
	"name": "Lập trình Java K21",
	"code": "JAVA-K21",
	"subjectId": 1,
	"teacherId": 2,
	"academicYear": "2026-2027",
	"description": "Lớp học Java cơ bản cho sinh viên khóa K21",
	"status": "ARCHIVED"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy lớp học với `id` đã cung cấp.
- `403 Forbidden`: Lớp học đã được lưu trữ trước đó.

### 8. PATCH `/api/classes/{id}/activate` | Kích hoạt lớp

Khôi phục lớp về status `ACTIVE`. Gọi lại với lớp đang hoạt động vẫn trả về thông tin lớp hiện tại.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Response thành công `200 OK`:** response có cùng cấu trúc với API lấy lớp, trong đó `status` là `ACTIVE`.

### 9. DELETE `/api/classes/{id}` | Xóa lớp

**Headers:**

```http
Authorization: Bearer <accessToken>
```

Xóa vĩnh viễn lớp học khỏi database.

Trong cùng transaction, nếu đề liên quan đến lớp bị xóa qua assignment `CLASS`, học sinh được giao trực tiếp trong lớp (`STUDENT`) hoặc assignment `ALL` của giáo viên sở hữu lớp, hệ thống xóa toàn bộ assignment của đề. Các attempts, đáp án, điểm, target và cohort liên quan bị xóa theo quan hệ cascade; bản thân exam được giữ lại và chuyển về `DRAFT` để giáo viên cấu hình/giao lại. Vì assignment `ALL` áp dụng các lớp của giáo viên, xóa một lớp cũng xóa toàn bộ các lần giao và lịch sử của exam `ALL` liên quan.

Migration V70 xóa toàn bộ assignment của đề có `CLASS` không còn target hoặc có target `STUDENT` không còn ngữ cảnh lớp (`class_id IS NULL`). V71 xử lý thêm đề `ALL` của giáo viên không còn lớp nào. Dữ liệu lịch sử liên quan bị xóa theo cascade, còn exam được giữ và chuyển về `DRAFT`. Không tạo assignment placeholder; giáo viên chọn lại phạm vi giao khi chỉnh sửa đề.

**Response thành công `204 No Content`:**

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy lớp học với `id` đã cung cấp.

### 11. POST `/api/classes/{classroomId}/students` | Thêm học sinh vào lớp

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"studentId": 5
}
```

Trong đó:

- `studentId`: ID người dùng cần thêm vào lớp, bắt buộc. Người dùng phải có role `STUDENT` và status `ACTIVE`.

**Response thành công `201 Created`:**

```json
{
	"id": 5,
	"studentCode": "SV2026005",
	"username": "nguyenvana",
	"fullName": "Nguyễn Văn A",
	"email": "nguyenvana@example.com",
	"phone": "0901234567",
	"avatar": "avatar",
	"joinedAt": "2026-09-30T10:30:00"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `studentId` hoặc không tìm thấy lớp học/học sinh.
- Học sinh không hợp lệ: Người dùng được chọn không có role `STUDENT` hoặc tài khoản không ở status `ACTIVE`.
- `403 Forbidden`: Học sinh đã có trong lớp học này.

**Thông báo khi thêm học sinh:** POST `/api/classes/{classroomId}/students` tự lưu notification cho học sinh sau khi thêm membership thành công, cùng transaction. Nội dung: `Bạn đã được giáo viên thêm vào lớp <tên lớp>`, type `CLASS_ADDED`, referenceType `CLASS`, referenceId classroomId, is_read=false (GET trả read=false). FE không gọi thêm API notification; request/response hiện có giữ nguyên. Học sinh đã có trong lớp (409) hoặc validation thất bại không tạo thông báo. Lỗi lưu notification làm rollback thao tác thêm. Import Excel dùng chung service nên từng học sinh import thành công cũng nhận thông báo này. Không cần migration hoặc query đọc thêm.

**Test:** thêm một học sinh hợp lệ; đăng nhập học sinh gọi GET `/api/notifications` xác nhận CLASS_ADDED/read=false và đúng tên lớp. Thêm lại cùng học sinh nhận 409, không có notification mới.
### 12. POST `/api/classes/{classroomId}/students/import` | Import học sinh từ file Excel

Thêm nhiều học sinh vào lớp bằng danh sách mã học sinh trong file Excel. Các tài khoản học sinh phải tồn tại trong hệ thống; thao tác thêm mỗi học sinh áp dụng cùng quy tắc như API thêm một học sinh.

**Headers:**

```http
Authorization: Bearer <accessToken>
Content-Type: multipart/form-data
```

**Tham số đường dẫn:**

- `classroomId`: ID lớp cần thêm học sinh.

**Form data:**

| Tên trường | Kiểu | Bắt buộc | Mô tả |
|---|---|---|---|
| `file` | File `.xlsx` | Có | File Excel danh sách học sinh. |

File chỉ cần một cột mã học sinh. Sheet đầu tiên phải có dòng tiêu đề ở dòng 1:

| Cột A |
|---|
| `Mã học sinh` |

Tên tiêu đề không phân biệt chữ hoa/chữ thường. Mã học sinh được đọc từ cột A; không cần cột STT hoặc họ tên. Mỗi dòng từ dòng 2 trở đi chứa một mã học sinh. Các dòng trống được bỏ qua.

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/classes/1/students/import \
	-H "Authorization: Bearer <accessToken>" \
	-F "file=@danh-sach-hoc-sinh.xlsx"
```

Không tự đặt `Content-Type` trong lệnh cURL; `-F` sẽ tạo `multipart/form-data` kèm boundary cần thiết.

**Response thành công `200 OK`:**

```json
{
	"total": 3,
	"success": 2,
	"failed": 1,
	"errors": [
		{
			"row": 3,
			"studentCode": "ST-999",
			"message": "Không tìm thấy học sinh với mã ST-999"
		}
	]
}
```

- `total`: Tổng số dòng dữ liệu không trống đã xử lý.
- `success`: Số học sinh được thêm thành công.
- `failed`: Số dòng không thêm được; bằng số phần tử trong `errors`.
- `errors`: Danh sách lỗi theo từng dòng Excel. `row` là số dòng tính từ 1, bao gồm dòng tiêu đề; `studentCode` và `message` cho biết mã học sinh và nguyên nhân lỗi.

Lỗi của một dòng không làm dừng import các dòng tiếp theo. Ví dụ, học sinh không tồn tại, mã học sinh để trống hoặc học sinh đã thuộc lớp sẽ được trả về trong `errors`.

**Một số trường hợp lỗi toàn bộ request:**

- `400 Bad Request`: Không có file, file rỗng, file không phải `.xlsx`, không đọc được Excel hoặc tiêu đề/sheet đầu tiên không đúng mẫu.
- `400 Bad Request`: Không tìm thấy lớp theo `classroomId`.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.

### 13. GET `/api/classes/{classroomId}/students` | Học sinh trong lớp

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/classes/1/students \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 5,
		"studentCode": "SV2026005",
		"username": "sinhvien01",
		"fullName": "Trần Văn Bình",
		"email": "sinhvien01@example.com",
		"phone": "0912345678",
		"avatar": "avatar",
		"joinedAt": "2026-09-30T10:30:00"
	}
]
```

Nếu lớp chưa có học sinh, API trả về:

```json
[]
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy lớp học với `classroomId` đã cung cấp.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 17. GET `/api/requests/join-class/received` | Lấy yêu cầu tham gia lớp đang chờ

Lấy các yêu cầu tham gia lớp có trạng thái `PENDING` được gửi đến tài khoản đang đăng nhập, sắp xếp theo thời gian tạo mới nhất trước. API không cần tham số path, query hoặc request body.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/requests/join-class/received \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"requestId": 12,
		"studentId": 5,
		"studentCode": "SV2026005",
		"fullName": "Nguyễn Văn A",
		"username": "nguyenvana",
		"avatar": "http://localhost:8080/uploads/avatars/avatar.png",
		"classroomId": 1,
		"classroomName": "Lập trình Java K21",
		"classroomCode": "JAVA-K21",
		"message": "Em muốn tham gia lớp học.",
		"status": "PENDING",
		"createdAt": "2026-10-02T10:30:00"
	}
]
```

Nếu tài khoản hiện tại không có yêu cầu đang chờ, API trả về `[]`. Trường `avatar` có thể là `null` nếu học sinh chưa có avatar; `message` cũng có thể là `null` nếu yêu cầu không có lời nhắn.

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 18. PATCH `/api/requests/{requestId}/approve` | Chấp nhận yêu cầu tham gia lớp

Chấp nhận yêu cầu tham gia lớp đang ở trạng thái `PENDING` và được gửi đến tài khoản hiện tại. `{requestId}` là ID lấy từ response của `GET /api/requests/join-class/received`. API không cần request body. BE thêm học sinh vào lớp nếu chưa có, tạo thông báo REQUEST_APPROVED (referenceType CLASS, referenceId classroomId, is_read=false), rồi xóa/flush detail trước và xóa request sau trong cùng transaction. FE chỉ gọi PATCH này; không gọi API thêm học sinh hoặc POST tạo thông báo sau đó. Lỗi DB rollback toàn bộ. Request không được giữ ở trạng thái APPROVED.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X PATCH http://localhost:8080/api/requests/12/approve \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:** Không có response body.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy yêu cầu, yêu cầu không thuộc loại tham gia lớp hoặc yêu cầu đã được xử lý.
- `403 Forbidden`: Yêu cầu không được gửi đến tài khoản đang đăng nhập.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

**Test accept:** giáo viên gọi PATCH, nhận 204; class_students có membership, requests và class_join_request_details không còn requestId, notifications có một REQUEST_APPROVED/read=false. Gọi lại cùng requestId: 400, không thêm thông báo. Học sinh đã có trong lớp: không tạo membership trùng. Lớp ARCHIVED: 400, không xóa request. Người không phải giáo viên nhận request: 403. Khóa request dùng chung với reject để tránh xử lý đồng thời. Không cần migration.

Endpoint cũ POST `/api/notifications/request-approved/{requestId}` đã được bỏ.
### 19. PATCH `/api/requests/{requestId}/reject` | Từ chối yêu cầu tham gia lớp

Từ chối yêu cầu đang ở trạng thái `PENDING` và được gửi đến tài khoản hiện tại. `{requestId}` là ID lấy từ response của `GET /api/requests/join-class/received`. API không cần request body. BE tự tạo một thông báo cho học sinh rồi xóa/flush detail trước, rồi xóa request trong cùng transaction. FE chỉ gọi PATCH này; không gọi API tạo thông báo riêng. Thông báo có `referenceType = CLASS`, `referenceId = classroomId`. Lỗi DB sẽ rollback cả thông báo và thao tác xóa. Request không được giữ ở trạng thái REJECTED.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X PATCH http://localhost:8080/api/requests/12/reject \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:** Không có response body.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy yêu cầu, yêu cầu không thuộc loại tham gia lớp hoặc yêu cầu đã được xử lý.
- `403 Forbidden`: Yêu cầu không được gửi đến tài khoản đang đăng nhập.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

#### Kiểm tra luồng từ chối yêu cầu

1. Học sinh gửi yêu cầu mới, giáo viên lấy `requestId` từ danh sách yêu cầu nhận được.
2. Giáo viên gọi `PATCH /api/requests/{requestId}/reject`: nhận 204; không gọi POST notification.
3. Kiểm tra `requests` và `class_join_request_details`: không còn bản ghi requestId đó. `notifications` có một thông báo REQUEST_REJECTED cho học sinh, tham chiếu CLASS/classroomId.
4. Gọi lại PATCH cùng ID: nhận 400, không tạo thêm thông báo. Giáo viên khác gọi: 403, dữ liệu không thay đổi.
5. Học sinh có thể gửi yêu cầu mới cho lớp đó. Approve và reject sử dụng chung khóa request để tránh xử lý đồng thời.

Endpoint cũ `POST /api/notifications/request-rejected/{requestId}` đã được bỏ; client phải chuyển sang PATCH reject duy nhất.

### 22. DELETE `/api/classes/{classroomId}/students/{studentId}` | Xóa học sinh khỏi lớp

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X DELETE http://localhost:8080/api/classes/1/students/5 \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:**

Học sinh bị gỡ khỏi lớp; tài khoản vẫn tồn tại. Cùng transaction, hệ thống xóa attempts và completion-cohort của học sinh trong các assignment `ALL`/`CLASS` áp dụng cho lớp đó; nếu được giao trực tiếp `STUDENT` theo ngữ cảnh lớp này thì xóa cả target tương ứng. Assignment, trạng thái đề và dữ liệu của học sinh khác được giữ nguyên. BE đồng thời tạo một notification cho học sinh trong cùng transaction: type `CLASS_REMOVED`, title `Bạn đã bị xóa khỏi lớp`, message `Bạn đã bị xóa khỏi lớp <tên lớp>`, referenceType `CLASS`, referenceId là classroomId, `is_read = false` (GET trả `read: false`). FE chỉ gọi DELETE hiện có, không gọi thêm API tạo thông báo. Nếu cleanup, xóa membership hoặc tạo notification lỗi, toàn bộ transaction rollback. Khóa membership ngăn hai lượt xóa đồng thời cùng tạo thông báo; cleanup bài thi là một bulk query, không có N+1.

**Một số trường hợp lỗi:**

- `400 Bad Request`: classroomId hoặc studentId không phải số nguyên dương.
- `404 Not Found`: Không tìm thấy học sinh trong lớp (bao gồm đã bị xóa).
- `403 Forbidden`: Không phải giáo viên sở hữu lớp.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

**Test:** giáo viên sở hữu lớp gọi DELETE và nhận 204; học sinh gọi GET /api/notifications thấy một thông báo CLASS_REMOVED/read=false với đúng tên lớp. Gọi DELETE lại nhận 404, không tạo thêm thông báo. Giáo viên khác gọi nhận 403, membership không đổi. Không cần migration. API xóa toàn bộ bên dưới cũng tạo thông báo tương tự cho từng học sinh bị gỡ.

### 14. POST `/api/classes/{classroomId}/lessons` | Tạo buổi học

Tạo một buổi học trong lớp. Chỉ giáo viên phụ trách lớp mới được tạo buổi học.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"title": "Buổi 1 - Giới thiệu Java",
	"lessonDate": "2026-10-05",
	"attendanceCode": "JAVA101",
	"startTime": "2026-10-05T08:00:00",
	"lateTime": "2026-10-05T08:15:00",
	"endTime": "2026-10-05T10:00:00"
}
```

Trong đó:

- `title`: Tên buổi học, bắt buộc và không được để trống.
- `lessonDate`: Ngày học, bắt buộc, định dạng `YYYY-MM-DD`.
- `attendanceCode`: Mã điểm danh, bắt buộc và không được để trống.
- `startTime`: Thời gian bắt đầu, bắt buộc, định dạng `YYYY-MM-DDTHH:mm:ss`.
- `lateTime`: Thời điểm bắt đầu tính đi trễ, bắt buộc, cùng định dạng.
- `endTime`: Thời gian kết thúc, bắt buộc, cùng định dạng.
- Ngày của `startTime`, `lateTime` và `endTime` phải trùng với `lessonDate`; thứ tự phải là `startTime <= lateTime <= endTime`.

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/classes/1/lessons \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"title": "Buổi 1 - Giới thiệu Java",
		"lessonDate": "2026-10-05",
		"attendanceCode": "JAVA101",
		"startTime": "2026-10-05T08:00:00",
		"lateTime": "2026-10-05T08:15:00",
		"endTime": "2026-10-05T10:00:00"
	}'
```

**Response thành công `201 Created`:**

```json
{
	"id": 1,
	"classroomId": 1,
	"classroomName": "Lập trình Java K21",
	"title": "Buổi 1 - Giới thiệu Java",
	"lessonDate": "2026-10-05",
	"attendanceCode": "JAVA101",
	"startTime": "2026-10-05T08:00:00",
	"lateTime": "2026-10-05T08:15:00",
	"endTime": "2026-10-05T10:00:00",
	"createdAt": "2026-10-03T19:30:00"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu hoặc để trống trường bắt buộc, sai định dạng ngày/giờ, hoặc thời gian không đúng thứ tự/ngày học.
- `400 Bad Request`: Không tìm thấy lớp học với `classroomId` đã cung cấp.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng hiện tại không phải giáo viên phụ trách lớp.

### 15. GET `/api/classes/{classroomId}/lessons?date=YYYY-MM-DD` | Lấy buổi học theo ngày

Lấy danh sách buổi học thuộc lớp và ngày được chỉ định. Giáo viên phụ trách lớp và học sinh hiện đang tham gia lớp được xem. Học sinh nhận attendanceCode=null để không lộ mã điểm danh; giáo viên vẫn nhận mã như trước. Học sinh ngoài lớp/đã bị gỡ nhận 403. Kết quả được sắp xếp theo `startTime` tăng dần. POST/PUT lesson vẫn chỉ dành cho giáo viên sở hữu lớp.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Query parameters:**

- `date`: Bắt buộc, ngày cần tra cứu, định dạng `YYYY-MM-DD`.
- `{classroomId}`: ID lớp cần tra cứu, truyền trong URL.

**Cách test bằng cURL:**

```bash
curl -X GET "http://localhost:8080/api/classes/1/lessons?date=2026-10-05" \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 1,
		"classroomId": 1,
		"classroomName": "Lập trình Java K21",
		"title": "Buổi 1 - Giới thiệu Java",
		"lessonDate": "2026-10-05",
		"attendanceCode": "JAVA101",
		"startTime": "2026-10-05T08:00:00",
		"lateTime": "2026-10-05T08:15:00",
		"endTime": "2026-10-05T10:00:00",
		"createdAt": "2026-10-03T19:30:00"
	}
]
```

Nếu ngày đó không có buổi học, API trả về `200 OK` với danh sách rỗng `[]`.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `date` hoặc ngày không đúng định dạng `YYYY-MM-DD`.
- `400 Bad Request`: Không tìm thấy lớp học với `classroomId` đã cung cấp.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng hiện tại không phải giáo viên phụ trách lớp.

### 16. PUT `/api/classes/{classroomId}/lessons/{lessonId}` | Cập nhật buổi học

Cập nhật thông tin buổi học trong lớp. Chỉ giáo viên phụ trách lớp mới được cập nhật. API yêu cầu gửi đầy đủ các trường trong request body; các trường không gửi hoặc để `null` không được xem là cập nhật một phần.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"title": "Buổi 1 - Java cơ bản (cập nhật)",
	"lessonDate": "2026-10-05",
	"attendanceCode": "JAVA101-UPDATED",
	"startTime": "2026-10-05T08:30:00",
	"lateTime": "2026-10-05T08:45:00",
	"endTime": "2026-10-05T10:30:00"
}
```

Trong đó, các trường `title`, `lessonDate`, `attendanceCode`, `startTime`, `lateTime` và `endTime` đều bắt buộc; định dạng và quy tắc thời gian giống API tạo buổi học. Ngày của cả ba mốc thời gian phải trùng với `lessonDate`, theo thứ tự `startTime <= lateTime <= endTime`.

**Cách test bằng cURL:**

```bash
curl -X PUT http://localhost:8080/api/classes/1/lessons/1 \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"title": "Buổi 1 - Java cơ bản (cập nhật)",
		"lessonDate": "2026-10-05",
		"attendanceCode": "JAVA101-UPDATED",
		"startTime": "2026-10-05T08:30:00",
		"lateTime": "2026-10-05T08:45:00",
		"endTime": "2026-10-05T10:30:00"
	}'
```

**Response thành công `200 OK`:**

```json
{
	"id": 1,
	"classroomId": 1,
	"classroomName": "Lập trình Java K21",
	"title": "Buổi 1 - Java cơ bản (cập nhật)",
	"lessonDate": "2026-10-05",
	"attendanceCode": "JAVA101-UPDATED",
	"startTime": "2026-10-05T08:30:00",
	"lateTime": "2026-10-05T08:45:00",
	"endTime": "2026-10-05T10:30:00",
	"createdAt": "2026-10-03T19:30:00"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu hoặc để trống trường bắt buộc, sai định dạng ngày/giờ hoặc thời gian không hợp lệ.
- `400 Bad Request`: Không tìm thấy lớp học, không tìm thấy buổi học, hoặc buổi học không thuộc lớp chỉ định.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng hiện tại không phải giáo viên phụ trách lớp.

## Bảng tin lớp

Các API bảng tin yêu cầu đăng nhập. Giáo viên phụ trách lớp và học sinh đang là thành viên lớp có thể xem, đăng bài và bình luận; chỉ tác giả mới được sửa hoặc xóa bài/bình luận của mình. Nội dung bài không được để trống và giới hạn 20.000 ký tự; nội dung bình luận tối đa 10.000 ký tự.

### 59. GET `/api/classes/{classroomId}/feed/posts` | Lấy bài đăng bảng tin theo trang

Trả danh sách bài đăng chưa bị xóa mềm, sắp xếp mới nhất trước. Thông tin tác giả được trả kèm mỗi bài. Phân trang dùng số trang bắt đầu từ 0; kích thước trang mặc định 20, tối đa 50.

**Query parameters:**

- `page`: Không bắt buộc, số trang từ `0` trở lên; mặc định `0`.
- `size`: Không bắt buộc, số phần tử từ `1` đến `50`; mặc định `20`.

**Cách test bằng cURL:**

```bash
curl -X GET "http://localhost:8080/api/classes/1/feed/posts?page=0&size=20" \
	--cookie "access_token=<token>"
```

**Response thành công `200 OK`:**

```json
{
	"items": [
		{
			"id": 12,
			"classId": 1,
			"authorId": 5,
			"authorName": "Nguyễn Minh Anh",
			"authorAvatar": "https://storage.example.com/class-management/avatars/5.png",
			"authorRole": "TEACHER",
			"content": "Chào cả lớp! Đây là thông báo mới.",
			"createdAt": "2026-10-27T08:30:00",
			"updatedAt": "2026-10-27T08:30:00",
			"commentCount": 2
		}
	],
	"page": 0,
	"size": 20,
	"totalElements": 1,
	"totalPages": 1
}
```

Không có bài đăng phù hợp thì `items` là `[]`, `totalElements` và `totalPages` bằng `0`.
`authorAvatar` là URL ảnh đại diện có thể dùng trực tiếp trên giao diện; `authorName` ưu tiên họ tên và dùng username nếu họ tên trống.

**Một số trường hợp lỗi:**

- `400 Bad Request`: `page` âm hoặc `size` ngoài khoảng `1..50`.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng không phải giáo viên phụ trách hoặc học sinh đang tham gia lớp.
- `404 Not Found`: Không tìm thấy lớp.

### 60. POST `/api/classes/{classroomId}/feed/posts` | Tạo bài đăng

Tạo bài mới trong bảng tin lớp. Tác giả được xác định từ tài khoản đăng nhập, không nhận `authorId` từ client. Trả `201 Created`.

**Headers:**

```http
Content-Type: application/json
Cookie: access_token=<token>
```

**Request body:**

```json
{
	"content": "Chào cả lớp! Đây là thông báo mới."
}
```

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/classes/1/feed/posts \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"content":"Chào cả lớp! Đây là thông báo mới."}'
```

**Response thành công `201 Created`:** Trả về một object bài đăng cùng cấu trúc phần tử trong `items` của API GET.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `content`, nội dung rỗng/chỉ có khoảng trắng hoặc vượt quá 20.000 ký tự.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng không phải giáo viên phụ trách hoặc học sinh đang tham gia lớp.
- `404 Not Found`: Không tìm thấy lớp.

### 61. PUT `/api/classes/{classroomId}/feed/posts/{postId}` | Sửa bài đăng

Cập nhật nội dung bài đăng chưa bị xóa mềm trong lớp. Chỉ tác giả bài đăng được sửa. Request body có cùng định dạng và giới hạn như API POST; trả về object bài đăng sau khi cập nhật.

**Request body:**

```json
{
	"content": "Nội dung thông báo đã được cập nhật."
}
```

**Cách test bằng cURL:**

```bash
curl -X PUT http://localhost:8080/api/classes/1/feed/posts/12 \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"content":"Nội dung thông báo đã được cập nhật."}'
```

**Response thành công `200 OK`:** Trả về một object bài đăng với `content` và `updatedAt` mới.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu `content`, nội dung rỗng/chỉ có khoảng trắng hoặc vượt quá 20.000 ký tự.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng không có quyền truy cập bảng tin lớp hoặc không phải tác giả bài đăng.
- `404 Not Found`: Không tìm thấy lớp hoặc bài đăng còn hoạt động thuộc lớp đó.

### 62. DELETE `/api/classes/{classroomId}/feed/posts/{postId}` | Xóa bài đăng của mình

Xóa mềm bài đăng bằng cách ghi `deleted_at`; bài đăng không còn xuất hiện trong bảng tin. Chỉ tác giả bài đăng được xóa. Trả `204 No Content`.

**Cách test bằng cURL:**

```bash
curl -X DELETE http://localhost:8080/api/classes/1/feed/posts/12 \
	--cookie "access_token=<token>"
```

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.
- `403 Forbidden`: Người dùng không có quyền truy cập bảng tin lớp hoặc không phải tác giả bài đăng.
- `404 Not Found`: Không tìm thấy lớp hoặc bài đăng còn hoạt động thuộc lớp đó.

### 63. GET `/api/classes/{classroomId}/feed/posts/{postId}/comments` | Lấy bình luận

Lấy bình luận chưa bị xóa mềm theo trang, mới nhất trước. Tác giả (tên, ảnh đại diện, vai trò) được trả kèm mỗi bình luận. Mặc định lấy 20 bình luận, tối đa 50 bình luận mỗi trang.

```bash
curl -X GET "http://localhost:8080/api/classes/1/feed/posts/12/comments?page=0&size=20" \
	--cookie "access_token=<token>"
```

Response `200 OK` có cấu trúc phân trang như danh sách bài đăng, trong đó mỗi phần tử gồm `id`, `postId`, `parentCommentId`, `authorId`, `authorName`, `authorAvatar`, `authorRole`, `content`, `createdAt` và `updatedAt`.

### 64. POST `/api/classes/{classroomId}/feed/posts/{postId}/comments` | Tạo bình luận

Tạo bình luận cho bài đăng đang hoạt động. Tác giả lấy từ tài khoản đăng nhập; nội dung bắt buộc và tối đa 10.000 ký tự. Trả `201 Created` cùng dữ liệu bình luận mới.

```bash
curl -X POST http://localhost:8080/api/classes/1/feed/posts/12/comments \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"content":"Cảm ơn thầy/cô!"}'
```

### 65. DELETE `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}` | Xóa bình luận của mình

Xóa mềm bình luận bằng cách ghi `deleted_at`; chỉ tác giả bình luận được xóa. Trả `204 No Content`.

```bash
curl -X DELETE http://localhost:8080/api/classes/1/feed/posts/12/comments/31 \
	--cookie "access_token=<token>"
```

Các API bình luận yêu cầu đăng nhập và quyền truy cập lớp học. Trả `403 Forbidden` nếu người dùng không phải giáo viên phụ trách/học sinh của lớp hoặc không phải tác giả khi xóa; trả `404 Not Found` nếu lớp, bài đăng hoặc bình luận không còn hoạt động.

### 66. PUT `/api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}` | Sửa bình luận của mình

Cập nhật nội dung bình luận đang hoạt động. Chỉ tác giả bình luận được sửa; request body giống API tạo bình luận và giới hạn 10.000 ký tự. Trả `200 OK` cùng thông tin bình luận sau khi cập nhật.

```bash
curl -X PUT http://localhost:8080/api/classes/1/feed/posts/12/comments/31 \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"content":"Nội dung bình luận đã chỉnh sửa."}'
```

Trả `400 Bad Request` nếu nội dung rỗng hoặc dài hơn 10.000 ký tự, `403 Forbidden` nếu người dùng không có quyền truy cập lớp hoặc không phải tác giả, và `404 Not Found` nếu lớp, bài đăng hoặc bình luận không còn hoạt động.

### 67. PUT `/api/classes/{classroomId}/feed/posts/{postId}/vote` | Đặt like/dislike

Đặt hoặc đổi lượt vote của người dùng hiện tại. Mỗi người chỉ có một vote (`LIKE` hoặc `DISLIKE`) trên mỗi bài đăng; gửi lại loại đang chọn sẽ giữ nguyên. Trả số lượng like/dislike mới cùng `myVote`.

```bash
curl -X PUT http://localhost:8080/api/classes/1/feed/posts/12/vote \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"vote":"LIKE"}'
```

### 68. DELETE `/api/classes/{classroomId}/feed/posts/{postId}/vote` | Bỏ like/dislike

Gỡ vote của người dùng hiện tại khỏi bài đăng. Trả số lượng like/dislike mới cùng `myVote` (là `null` nếu đã gỡ).

```bash
curl -X DELETE http://localhost:8080/api/classes/1/feed/posts/12/vote \
	--cookie "access_token=<token>"
```

Cả hai API yêu cầu đăng nhập và quyền truy cập lớp; trả `403 Forbidden` nếu không có quyền vào lớp, `404 Not Found` nếu bài đăng không còn hoạt động, và `400 Bad Request` nếu vote không phải `LIKE` hoặc `DISLIKE`. API GET danh sách bài đăng đã bao gồm `likeCount`, `dislikeCount` và `myVote` cho từng bài, không cần request riêng từng bài đăng.

### 69-70. Emoji reaction cho bài đăng

`PUT /api/classes/{classroomId}/feed/posts/{postId}/reactions/emoji` đặt hoặc đổi emoji của người dùng hiện tại. Mỗi người có tối đa một emoji reaction cho mỗi bài; mã emoji lấy từ trường `unified` của emoji picker và phải dài tối đa 32 ký tự.

```bash
curl -X PUT http://localhost:8080/api/classes/1/feed/posts/12/reactions/emoji \
	-H "Content-Type: application/json" \
	--cookie "access_token=<token>" \
	-d '{"emojiCode":"1f602"}'
```

`DELETE` cùng đường dẫn gỡ emoji reaction của người dùng hiện tại. Cả hai API trả danh sách `emojiCode`, `count`, `reactedByMe` mới; GET danh sách bài đăng cũng trả `emojiReactions` cho từng bài bằng một truy vấn tổng hợp theo trang.

### 71-72. Emoji reaction cho bình luận

`PUT /api/classes/{classroomId}/feed/posts/{postId}/comments/{commentId}/reactions/emoji` đặt hoặc đổi emoji cho bình luận; `DELETE` cùng đường dẫn gỡ reaction của người dùng hiện tại. Body PUT dùng `{"emojiCode":"1f602"}`; response là danh sách tổng hợp theo emoji. GET danh sách bình luận trả thêm `emojiReactions`, được tổng hợp theo trang để tránh N+1 query.

Các API reaction yêu cầu người dùng đăng nhập và có quyền truy cập lớp. Trả `404 Not Found` nếu bài đăng hoặc bình luận đã bị xóa/không tồn tại; trả `400 Bad Request` nếu mã emoji không đúng định dạng.

## Điểm danh

### 23. POST `/api/classes/{classroomId}/attendances` | Tạo điểm danh

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"date": "2026-09-30",
	"students": [
		{
			"studentId": 5,
			"status": "PRESENT",
			"note": "Có mặt đúng giờ"
		},
		{
			"studentId": 6,
			"status": "LATE",
			"note": "Đến muộn 10 phút"
		}
	]
}
```

Trong đó:

- `date`: Ngày điểm danh, bắt buộc, định dạng `YYYY-MM-DD`.
- `students`: Danh sách điểm danh, bắt buộc và không được rỗng.
- `studentId`: ID học sinh, bắt buộc. Học sinh phải thuộc lớp đang điểm danh.
- `status`: Trạng thái điểm danh, bắt buộc. Chỉ nhận `PRESENT`, `ABSENT` hoặc `LATE`.
- `note`: Ghi chú, không bắt buộc.

Backend tự tìm buổi học trong đúng lớp có `lessonDate` trùng với `date`:

- Nếu tìm thấy đúng một buổi học, bản ghi điểm danh được liên kết với buổi học đó (`lessonId`).
- Nếu không có buổi học phù hợp, `lessonId` là `null`.
- Nếu có nhiều buổi học cùng ngày trong lớp, API trả `400 Bad Request`; cần xử lý để ngày đó chỉ có một buổi học trước khi điểm danh.

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/classes/1/attendances \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"date": "2026-09-30",
		"students": [
			{
				"studentId": 5,
				"status": "PRESENT",
				"note": "Có mặt đúng giờ"
			}
		]
	}'
```

**Response thành công `201 Created`:**

```json
[
	{
		"id": 1,
		"studentId": 5,
		"studentCode": "SV2026005",
		"studentAvatar": "http://localhost:8080/uploads/avatars/avatar_user_5.jpg",
		"fullName": "Trần Văn Bình",
		"date": "2026-09-30",
		"lessonId": 2,
		"createdAt": "2026-10-03T20:00:00",
		"status": "PRESENT",
		"note": "Có mặt đúng giờ"
	}
]
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Thiếu ngày, danh sách học sinh hoặc trạng thái điểm danh không hợp lệ.
- `400 Bad Request`: classroomId hoặc studentId không phải số nguyên dương.
- `404 Not Found`: Không tìm thấy học sinh trong lớp (bao gồm đã bị xóa).
- `403 Forbidden`: Không phải giáo viên sở hữu lớp.
- `400 Bad Request`: Học sinh đã được điểm danh trong ngày đã chọn.
- `400 Bad Request`: Có nhiều buổi học trong lớp cùng ngày nên không thể tự động liên kết điểm danh.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 24. GET `/api/classes/{classroomId}/attendances` | Lịch sử điểm danh

`{classroomId}` là ID lớp cần xem. Kết quả được sắp xếp theo ngày mới nhất trước.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/classes/1/attendances \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 1,
		"studentId": 5,
		"studentCode": "SV2026005",
		"studentAvatar": "http://localhost:8080/uploads/avatars/avatar_user_5.jpg",
		"fullName": "Trần Văn Bình",
		"date": "2026-09-30",
		"lessonId": 2,
		"createdAt": "2026-10-03T20:00:00",
		"status": "PRESENT",
		"note": "Có mặt đúng giờ"
	}
]
```

`studentAvatar` là URL ảnh đại diện theo cấu hình storage hiện tại; nếu học sinh chưa có ảnh, giá trị là `null`. Nếu lớp chưa có dữ liệu điểm danh, API trả về `200 OK` với danh sách `[]`.

**Lỗi:**

- `400 Bad Request`: Không tìm thấy lớp học với `classroomId` đã cung cấp.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 25. GET `/api/classes/{classroomId}/attendances/export` | Xuất điểm danh ra Excel

Xuất danh sách học sinh hiện có trong lớp và trạng thái điểm danh của ngày được chọn thành file Excel `.xlsx`. Mỗi học sinh có một dòng; nếu học sinh chưa có bản ghi điểm danh trong ngày đó thì trạng thái xuất ra là `ABSENT`. File chỉ gồm mã học sinh, họ tên và trạng thái điểm danh; ghi chú điểm danh không được đưa vào file.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Query params:**

| Tên | Bắt buộc | Định dạng | Mô tả |
|---|---|---|---|
| `date` | Có | `YYYY-MM-DD` | Ngày cần xuất điểm danh, ví dụ `2026-09-30`. |

**Cách test bằng cURL:**

```bash
curl -L "http://localhost:8080/api/classes/1/attendances/export?date=2026-09-30" \
	-H "Authorization: Bearer <accessToken>" \
	-o "diemdanh_Lap_trinh_Java_K21_30-09-2026.xlsx"
```

`-o` lưu file response với tên do người gọi chỉ định. Để `curl` tự dùng tên file trong header `Content-Disposition`, thay `-o <ten-file>` bằng `-OJ`. API trả tên file theo dạng `diemdanh_<ten-lop>_<dd-MM-yyyy>.xlsx`; tên lớp được cắt khoảng trắng đầu/cuối, khoảng trắng ở giữa đổi thành `_`, và các ký tự `\ / : * ? " < > |` đổi thành `_`.

**Response thành công `200 OK`:** Nội dung file Excel, MIME type `application/vnd.openxmlformats-officedocument.spreadsheetml.sheet`.

Sheet `Điểm danh` có các cột:

| Cột | Nội dung |
|---|---|
| `Mã học sinh` | Mã học sinh trong lớp |
| `Họ và tên` | Họ tên học sinh |
| `Điểm danh` | `PRESENT`, `ABSENT` hoặc `LATE` |

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy lớp học với `classroomId` đã cung cấp, thiếu `date` hoặc `date` không đúng định dạng `YYYY-MM-DD`.
- `401 Unauthorized`: Thiếu hoặc token không hợp lệ.

### 26. DELETE `/api/classes/{classroomId}/attendances/students/{studentId}` | Xóa điểm danh

API xóa một bản ghi điểm danh theo `studentId` và ngày `date`. Dữ liệu điểm danh cần phải thuộc đúng lớp học và đúng ngày mới được xóa.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Query params:**

```http
date=2026-09-30
```

**Cách test bằng cURL:**

```bash
curl -X DELETE "http://localhost:8080/api/classes/1/attendances/students/5?date=2026-09-30" \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:**

Không có body trả về. Nếu bản ghi điểm danh tồn tại, backend sẽ xóa và trả về `204 No Content`.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy dữ liệu điểm danh của học sinh trong ngày đã chọn.
- `400 Bad Request`: Lớp học hoặc học sinh không hợp lệ.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 27. PATCH `/api/classes/{classroomId}/attendances/{attendanceId}` | Cập nhật điểm danh

API cập nhật một bản ghi điểm danh đã tồn tại. Chỉ các trường được gửi trong body mới được thay đổi; các trường còn lại giữ nguyên. Nếu thay đổi `date`, backend tự liên kết lại với buổi học duy nhất trong lớp vào ngày mới; `lessonId` được trả về trong response. Nếu ngày mới có nhiều buổi học, API trả `400 Bad Request`.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"date": "2026-09-30",
	"status": "LATE",
	"note": "Đến muộn 10 phút nhưng đã giải thích"
}
```

Trong đó:

- `date`: Ngày điểm danh mới, không bắt buộc. Nếu có, phải là ngày hợp lệ và không trùng với dữ liệu điểm danh của học sinh đó trong cùng lớp.
- `status`: Trạng thái mới, không bắt buộc. Chỉ nhận `PRESENT`, `ABSENT` hoặc `LATE`.
- `note`: Ghi chú mới, không bắt buộc. Nếu gửi `null`, backend giữ nguyên note cũ hoặc xóa note tùy theo logic hiện tại.

**Cách test bằng cURL:**

```bash
curl -X PATCH http://localhost:8080/api/classes/1/attendances/10 \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"date": "2026-09-30",
		"status": "LATE",
		"note": "Đến muộn 10 phút nhưng đã giải thích"
	}'
```

**Response thành công `200 OK`:**

```json
{
	"id": 10,
	"studentId": 5,
	"studentCode": "SV2026005",
	"studentAvatar": "http://localhost:8080/uploads/avatars/avatar_user_5.jpg",
	"fullName": "Trần Văn Bình",
	"date": "2026-09-30",
	"lessonId": 2,
	"createdAt": "2026-10-03T20:00:00",
	"status": "LATE",
	"note": "Đến muộn 10 phút nhưng đã giải thích"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy dữ liệu điểm danh với `attendanceId` đã cung cấp.
- `400 Bad Request`: Dữ liệu điểm danh không thuộc lớp học này.
- `400 Bad Request`: Học sinh đã có dữ liệu điểm danh trong ngày mới chọn.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

## Tra cứu lớp học

### 3. GET `/api/classes` | Tất cả lớp

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 1,
		"name": "Lập trình Java K21",
		"code": "JAVA-K21",
		"subjectId": 1,
		"subjectName": "Lập trình Java",
		"teacherId": 2,
		"teacherName": "Nguyễn Văn An",
		"description": "Lớp học Java cơ bản cho sinh viên khóa K21",
		"status": "ACTIVE",
		"createdAt": "2026-09-28T10:30:00",
		"updatedAt": "2026-09-28T10:30:00"
	}
]
```

Nếu database chưa có lớp học, API sẽ trả về danh sách rỗng:

```json
[]
```

### 4. GET `/api/classes/my` | Lớp của giáo viên hiện tại

API lấy giáo viên từ JWT, không cần truyền `teacherId`. Chỉ tài khoản có role `TEACHER` mới được gọi. Danh sách gồm các lớp được gán cho giáo viên, không lọc theo trạng thái lớp.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/classes/my \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 1,
		"name": "Lập trình Java K21",
		"code": "JAVA-K21",
		"subjectId": 1,
		"subjectName": "Lập trình Java",
		"teacherId": 2,
		"teacherName": "Nguyễn Văn An",
		"academicYear": "2026-2027",
		"description": "Lớp học Java cơ bản cho sinh viên khóa K21",
		"status": "ACTIVE",
		"createdAt": "2026-09-28T10:30:00",
		"updatedAt": "2026-09-28T10:30:00"
	}
]
```

Nếu giáo viên chưa được gán lớp nào, API trả về `200 OK` với danh sách rỗng `[]`.

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.
- `403 Forbidden`: Người dùng hiện tại không có role `TEACHER`.
- `400 Bad Request`: Không tìm thấy người dùng ứng với tài khoản hiện tại.

## Môn học

### 28. GET `/api/subjects` | Danh sách môn học

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Response mẫu `200 OK`:**
```json
[
  {
    "code": "MATH",
    "description": "Môn Toán học",
    "id": 1,
    "name": "Toán"
  },
  {
    "code": "ENGLISH",
    "description": "Môn Tiếng Anh",
    "id": 2,
    "name": "Tiếng Anh"
  },
  {
    "code": "PHYSICS",
    "description": "Môn Vật lý",
    "id": 3,
    "name": "Vật lý"
  }
]
```

## Người dùng

### 29. GET `/api/users` | Danh sách người dùng

Query parameter `role` nhận `STUDENT` hoặc `TEACHER`. Không truyền `role` để lấy tất cả người dùng trừ `ADMIN`.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/users \
	-H "Authorization: Bearer <accessToken>"
```

Ví dụ lấy danh sách học sinh:

```bash
curl -X GET "http://localhost:8080/api/users?role=STUDENT" \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 2,
		"username": "giaovien01",
		"email": "giaovien01@example.com",
		"fullName": "Nguyễn Văn An",
		"phone": "0901234567",
		"avatar": "avatar",
		"studentCode": null,
		"teacherCode": "GV000002",
		"role": "TEACHER",
		"status": "ACTIVE"
	},
	{
		"id": 5,
		"username": "sinhvien01",
		"email": "sinhvien01@example.com",
		"fullName": "Trần Văn Bình",
		"phone": "0912345678",
		"avatar": "avatar",
		"studentCode": "SV2026005",
		"teacherCode": null,
		"role": "STUDENT",
		"status": "ACTIVE"
	}
]
```

Nếu chưa có người dùng (ngoài tài khoản `ADMIN`), API trả về:

```json
[]
```

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.
- `403 Forbidden`: Token không có quyền truy cập tài nguyên.
- `400 Bad Request`: Giá trị `role` không hợp lệ. Chỉ sử dụng `STUDENT` hoặc `TEACHER`; không được sử dụng `ADMIN`.

### 31. GET `/api/users/my-students` | Học sinh của giáo viên hiện tại

API xác định giáo viên từ JWT, không cần truyền `teacherId`. Chỉ tài khoản có role `TEACHER` mới được gọi. Response gồm các học sinh thuộc lớp của giáo viên; mỗi học sinh chỉ xuất hiện một lần và có mảng `classes` liệt kê các lớp liên quan. Các lớp được trả về không lọc theo trạng thái.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/users/my-students \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
[
	{
		"id": 5,
		"username": "sinhvien01",
		"email": "sinhvien01@gmail.com",
		"fullName": "Trần Văn Bình",
		"phone": "0912345678",
		"avatar": "https://example.com/uploads/avatars/student-5.png",
		"studentCode": "SV2026005",
		"status": "ACTIVE",
		"classes": [
			{
				"id": 1,
				"name": "Lập trình Java K21",
				"code": "JAVA-K21",
				"academicYear": "2026-2027",
				"status": "ACTIVE"
			}
		]
	}
]
```

Nếu giáo viên chưa có học sinh thuộc lớp nào, API trả về danh sách rỗng `[]`.

**Một số trường hợp lỗi:**

- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.
- `403 Forbidden`: Người dùng hiện tại không có role `TEACHER`.
- `400 Bad Request`: Không tìm thấy người dùng ứng với tài khoản hiện tại.

### 30. GET `/api/users/{userId}` | Người dùng theo ID

Trong đó, `{userId}` là ID của người dùng cần xem.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X GET http://localhost:8080/api/users/5 \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `200 OK`:**

```json
{
	"id": 5,
	"username": "sinhvien01",
	"email": "sinhvien01@example.com",
	"fullName": "Trần Văn Bình",
	"phone": "0912345678",
	"avatar": "avatar",
	"studentCode": "SV2026005",
	"teacherCode": null,
	"role": "STUDENT",
	"status": "ACTIVE"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy người dùng với `userId` đã cung cấp.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 35. PUT `/api/users/me` | Cập nhật hồ sơ hiện tại

API tự xác định người dùng cần cập nhật từ JWT trong header, không cần truyền `userId`.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body mẫu:**

```json
{
	"fullName": "Nguyễn Văn An cập nhật",
	"email": "nguyenvanan.moi@example.com",
	"phone": "0901234567"
}
```

Tất cả các trường đều không bắt buộc. Chỉ các trường có giá trị khác `null` mới được cập nhật; bỏ qua field hoặc gửi `null` sẽ giữ nguyên giá trị hiện tại. Gửi `{}` sẽ không thay đổi thông tin:

- `fullName`: Họ tên, từ 2 đến 100 ký tự, không được chỉ chứa khoảng trắng. Giá trị được cắt khoảng trắng ở đầu và cuối trước khi lưu.
- `email`: Email đúng định dạng, tối đa 255 ký tự và không được trùng tài khoản khác. Giá trị được cắt khoảng trắng ở đầu và cuối, sau đó chuyển thành chữ thường trước khi lưu.
- `phone`: Để trống field hoặc gửi `null` sẽ giữ nguyên số hiện tại. Gửi chuỗi rỗng `""` để xóa số điện thoại. Số điện thoại Việt Nam hợp lệ gồm 10 chữ số, bắt đầu bằng `03`, `05`, `07`, `08` hoặc `09`, và không được trùng tài khoản khác.

API này chỉ cập nhật `fullName`, `email` và `phone`. Không thể thay đổi `username`, `role`, `status`, `studentCode` hoặc `avatar` bằng API này.

Để thay đổi avatar, sử dụng riêng `POST /api/users/me/avatar`. Để xóa avatar, sử dụng `DELETE /api/users/me/avatar`.

**Cách test bằng cURL:**

```bash
curl -X PUT http://localhost:8080/api/users/me \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"fullName": "Nguyễn Văn An cập nhật",
		"phone": "0901234567"
	}'
```

**Response thành công `200 OK`:**

```json
{
	"id": 2,
	"username": "giaovien01",
	"email": "nguyenvanan.moi@example.com",
	"fullName": "Nguyễn Văn An cập nhật",
	"phone": "0901234567",
	"avatar": "https://example.com/avatar-cu.png",
	"studentCode": null,
	"role": "TEACHER",
	"status": "ACTIVE"
}
```

**Một số trường hợp lỗi:**

- `400 Bad Request`: Dữ liệu không hợp lệ, email hoặc số điện thoại đã được tài khoản khác sử dụng.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.
- `400 Bad Request`: Không tìm thấy người dùng hiện tại.

### 36. PUT `/api/users/me/password` | Đổi mật khẩu

API xác định tài khoản hiện tại từ JWT. Mật khẩu mới phải dài từ 8 đến 100 ký tự và không được trùng mật khẩu hiện tại.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <accessToken>
```

**Request body:**

```json
{
	"currentPassword": "matkhaucu123",
	"newPassword": "matkhaumoi456"
}
```

**Cách test bằng cURL:**

```bash
curl -X PUT http://localhost:8080/api/users/me/password \
	-H "Content-Type: application/json" \
	-H "Authorization: Bearer <accessToken>" \
	-d '{
		"currentPassword": "matkhaucu123",
		"newPassword": "matkhaumoi456"
	}'
```

**Response thành công `204 No Content`:** Không có response body.

**Lỗi:**

- `400 Bad Request`: Thiếu mật khẩu, mật khẩu hiện tại không đúng, mật khẩu mới không dài 8–100 ký tự hoặc trùng mật khẩu hiện tại.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

## Avatar

### 37. POST `/api/users/me/avatar` | Tải avatar

API tự xác định người dùng hiện tại từ JWT, không cần truyền `userId`. Ảnh tải lên sẽ thay avatar hiện tại.

**Headers:**

```http
Authorization: Bearer <accessToken>
Content-Type: multipart/form-data
```

**Form-data:**

- Key: `file`
- Type: `File`
- Giá trị: Chọn một ảnh JPG, PNG hoặc WebP hợp lệ, dung lượng tối đa 2 MB. Server xác thực nội dung file, không chỉ dựa vào tên hoặc phần mở rộng.

**Cách test bằng cURL:**

```bash
curl -X POST http://localhost:8080/api/users/me/avatar \
	-H "Authorization: Bearer <accessToken>" \
	-F "file=@C:/path/to/avatar.png"
```

**Response thành công `200 OK`:**

```json
{
	"avatar": "http://localhost:8080/uploads/avatars/avatar_user_5.png?v=1727685000000"
}
```

Trường `avatar` trong response là URL của ảnh vừa tải lên và được lưu vào hồ sơ người dùng.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không chọn file, file rỗng hoặc nội dung không phải ảnh JPG/PNG/WebP hợp lệ.
- File vượt quá giới hạn 2 MB sẽ bị server từ chối.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

### 38. DELETE `/api/users/me/avatar` | Xóa avatar

API tự xác định người dùng hiện tại từ JWT, xóa file ảnh đại diện đang lưu và đặt trường `avatar` của hồ sơ thành `null`.

**Headers:**

```http
Authorization: Bearer <accessToken>
```

**Cách test bằng cURL:**

```bash
curl -X DELETE http://localhost:8080/api/users/me/avatar \
	-H "Authorization: Bearer <accessToken>"
```

**Response thành công `204 No Content`:**

Gọi API khi chưa có avatar vẫn trả về `204 No Content`.

**Một số trường hợp lỗi:**

- `400 Bad Request`: Không tìm thấy người dùng hiện tại.
- `401 Unauthorized`: Thiếu hoặc Bearer token không hợp lệ.

## Media đề thi

### 37. POST `/api/exam-media` | Upload ảnh/audio tạm

**Điều kiện:** Đã đăng nhập bằng cookie `access_token`; user có role TEACHER và status ACTIVE. DB đã chạy V48. API dùng lại StorageService, chưa tạo record Exam khi upload.

**Request:** `multipart/form-data`. Khi dùng Postman/cURL, để công cụ tự tạo Content-Type kèm boundary.

| Field | Kiểu | Bắt buộc | Ý nghĩa |
|---|---|---|---|
| `draftToken` | Text, UUID | Có | FE tạo một lần cho bản nháp, giữ cùng token khi upload các file của bản nháp đó |
| `type` | Text | Có | `IMAGE` hoặc `AUDIO` |
| `file` | File | Có | Một file ảnh hoặc MP3 |

**Giới hạn mặc định:**

- IMAGE: JPEG (`.jpg`/`.jpeg`, `image/jpeg`), PNG (`.png`, `image/png`), WebP (`.webp`, `image/webp`); tối đa 5 MiB và 16 triệu pixel. Không nhận WebP động.
- AUDIO: MP3 (`.mp3`, `audio/mpeg`), tối đa 8 MiB. M4A/AAC/WAV chưa hỗ trợ.
- File phải có extension/MIME/nội dung phù hợp; không nhận file rỗng, Base64, URL hay storage path do client chọn.
- Framework hiện giới hạn toàn request 10MB. Giới hạn media cấu hình qua `EXAM_MEDIA_MAX_IMAGE_BYTES`, `EXAM_MEDIA_MAX_AUDIO_BYTES`, `EXAM_MEDIA_MAX_IMAGE_PIXELS`.

**Thử bằng Swagger/Postman:**

1. Gọi login bằng tài khoản giáo viên và giữ cookie nhận được. Trên Swagger cùng origin, cookie được browser tự gửi lại.
2. Chọn POST exam-media, nhập UUID, chọn IMAGE và một file PNG/JPEG.
3. Gửi request, kiểm tra 201 và mở `url` để xem preview.
4. Dùng lại draftToken để upload các file khác; thử AUDIO với MP3.

**Ví dụ cURL trên Windows:** thay đường dẫn bằng file có thật. Dùng `curl.exe` để tránh alias PowerShell.

```powershell
curl.exe --request POST "http://localhost:8080/api/exam-media" --cookie "access_token=<token>" --form "draftToken=550e8400-e29b-41d4-a716-446655440001" --form "type=IMAGE" --form "file=@D:/class-management/sample.png;type=image/png"
```

**Response `201 Created`:**

```json
{
  "mediaId": "550e8400-e29b-41d4-a716-446655440000",
  "draftToken": "550e8400-e29b-41d4-a716-446655440001",
  "path": "exam-media/gv_14/550e8400-e29b-41d4-a716-446655440001/550e8400-e29b-41d4-a716-446655440000.png",
  "url": "http://localhost:8080/uploads/exam-media/gv_14/550e8400-e29b-41d4-a716-446655440001/550e8400-e29b-41d4-a716-446655440000.png",
  "type": "IMAGE",
  "contentType": "image/png",
  "sizeBytes": 1024,
  "expiresAt": "2026-10-09T10:00:00"
}
```

FE giữ mediaId/path/url, không lưu binary trong localStorage. Filename do BE sinh UUID. TEMP mặc định hết hạn sau 24h (`EXAM_MEDIA_TEMP_TTL_HOURS`); expiresAt hiện theo timezone server. API lưu complete Exam sẽ dùng mediaId để xác minh owner/draft và gắn file trong transaction, không di chuyển path; API lưu đề đã triển khai tại mục 39: POST /api/exams.

**Lỗi:** 400 khi UUID/type/file sai; 403 khi user không phải giáo viên ACTIVE; 413 khi vượt giới hạn file/request; 502 khi upload storage hoặc hoàn tất registry thất bại. Thiếu cookie hợp lệ bị Spring Security từ chối; mã chưa xác thực phụ thuộc entry point hiện tại, không mặc định khẳng định 401.

### 38. DELETE `/api/exam-media/{mediaId}` | Xóa media tạm

**Điều kiện:** Giáo viên ACTIVE, media thuộc giáo viên hiện tại. Không cần truyền path/draftToken trong body.

```powershell
curl.exe --request DELETE "http://localhost:8080/api/exam-media/550e8400-e29b-41d4-a716-446655440000" --cookie "access_token=<token>"
```

**Response `202 Accepted`, không có body:** Yêu cầu xóa đã được lưu vào registry. File chưa chắc bị xóa ngay. Worker mặc định chạy mỗi 60 giây (`EXAM_MEDIA_CLEANUP_DELAY_MS`), tối đa 10 file mỗi lượt; lỗi storage được retry, lịch retry vẫn còn sau restart.

**Thử:** upload thành công -> DELETE bằng mediaId -> chờ ít nhất một lượt worker -> kiểm tra file local/storage đã bị xóa. Không dùng cache trình duyệt để kết luận file còn tồn tại. Local tự tạo folder khi upload; Supabase dùng bucket đang cấu hình, API không tự tạo bucket.

**Lỗi và gọi lại:**

- 400: mediaId không phải UUID.
- 403: user không phải giáo viên ACTIVE.
- 404: media không tồn tại hoặc thuộc giáo viên khác; cũng xảy ra khi worker đã xóa registry.
- 409: media đang UPLOADING hoặc đã ATTACHED vào đề.
- DELETE lại khi còn DELETE_PENDING vẫn trả 202, không reset lịch retry.

Ảnh/audio preview hiện dùng URL public của storage implementation. Private bucket/signed URL chưa triển khai. Chi tiết kỹ thuật và giới hạn kiểm tra định dạng ở [EXAM_MEDIA_API.md](EXAM_MEDIA_API.md).

### 39. POST `/api/exams` | Lưu đề thi hoàn chỉnh

**Điều kiện:** Đăng nhập bằng cookie access_token; giáo viên TEACHER/ACTIVE. Reuse các API môn học, lớp của giáo viên, học sinh của giáo viên và upload media để chuẩn bị dữ liệu. Không cần migration mới ngoài V46–V48 đã có.

**Headers:** `Content-Type: application/json`. Cookie được gửi như hướng dẫn xác thực đầu tài liệu. Không truyền teacherId hoặc status; BE tự xác định và tạo Exam/Assignment ở DRAFT.

**Request mẫu:** đổi subjectId thành môn có thật. Không truyền code: BE tự sinh `EX-<TeacherID>-<6 chữ cái A–Z>`, ví dụ `EX-14-ABCDEF`. Một question có hai nhóm độc lập, tổng 3 điểm.

```json
{
  "basicInfo": {
    "title": "Đề kiểm tra thử",
    "subjectId": 1,
    "gradeLevel": "Cấp 3",
    "description": "Đề thử lưu toàn bộ cấu trúc",
    "purpose": "Kiểm tra",
    "timeLimit": 60,
    "maxAttempts": 0
  },
  "assignment": {
    "assignmentType": "ALL",
    "classIds": [],
    "studentIds": [],
    "scoreVisibility": "AFTER_SUBMIT",
    "answerVisibility": "AFTER_SUBMIT",
    "hideCorrectAnswerOnWrong": false
  },
  "sections": [
    {
      "title": "Phần 1",
      "questions": [
        {
          "content": "Trả lời phần lựa chọn và các ý đúng/sai dưới đây.",
          "points": 3,
          "answers": [
            {
              "answerType": "SINGLE_CHOICE",
              "content": "Hà Nội là thủ đô của nước nào?",
              "points": 1,
              "scoringType": "PER_ANSWER",
              "options": [
                { "content": "Việt Nam", "isCorrect": true },
                { "content": "Thái Lan", "isCorrect": false }
              ]
            },
            {
              "answerType": "TRUE_FALSE",
              "content": "Xác định Đúng/Sai cho từng ý",
              "points": 2,
              "scoringType": "CORRECT_COUNT",
              "options": [
                { "content": "2 + 2 = 4", "isCorrect": true },
                { "content": "3 là số chẵn", "isCorrect": false },
                { "content": "5 > 2", "isCorrect": true },
                { "content": "10 < 1", "isCorrect": false }
              ],
              "scoringRules": [
                { "correctCount": 0, "score": 0 },
                { "correctCount": 1, "score": 0.25 },
                { "correctCount": 2, "score": 0.75 },
                { "correctCount": 3, "score": 1.25 },
                { "correctCount": 4, "score": 2 }
              ]
            }
          ]
        }
      ]
    }
  ]
}
```

**Các field và quy tắc:**

- basicInfo: title/subjectId/gradeLevel/timeLimit/maxAttempts bắt buộc; title tối đa 255, gradeLevel 30, purpose 50 ký tự. timeLimit nguyên >=1, maxAttempts nguyên >=0; 0 không giới hạn. BE sinh code bằng SecureRandom, kiểm tra UNIQUE theo teacher trước insert và sinh lại nếu trùng (tối đa 10 lần). Constraint UNIQUE(teacher_id, code) của V44 vẫn bảo vệ khi concurrent. Không nhận code hoặc maxScore làm nguồn dữ liệu từ FE.
- assignment: type ALL/CLASS/STUDENT; ALL nhận targets rỗng và áp dụng phạm vi các lớp giáo viên phụ trách khi triển khai thi. CLASS nhận classIds của lớp ACTIVE thuộc giáo viên; STUDENT nhận studentIds của học sinh ACTIVE thuộc lớp ACTIVE giáo viên phụ trách. Không nhận targets trùng hoặc lẫn hai loại. Assignment timeLimit/maxAttempts để NULL kế thừa Exam.
- scoreVisibility: NEVER/AFTER_SUBMIT/AFTER_EXAM. answerVisibility thêm AFTER_SCORE; chế độ này bắt buộc answerVisibilityScore từ 0 đến tổng điểm đề. Chế độ khác không nhận threshold. openTime/closeTime tùy chọn, nếu cùng có thì closeTime phải sau openTime; thời gian hiện theo timezone server. AFTER_EXAM nghĩa là khi tất cả học sinh trong phạm vi giao đề đã thi xong; không dùng closeTime làm điều kiện thay thế. Việc kiểm tra hoàn thành sẽ được triển khai cùng luồng làm/nộp bài.
- section: title và questions không rỗng. question: content/points/answers bắt buộc; points phải dương và bằng tổng Answer.points. Section.points và Exam.maxScore được BE tính. Điểm dùng decimal tối đa 2 chữ số thập phân; tổng không vượt 9999.99.
- Mỗi Answer là một nhóm độc lập. SINGLE_CHOICE cần ít nhất hai options và đúng một option đúng; MULTIPLE_CHOICE cần ít nhất hai options và ít nhất một option đúng; quy tắc chấm tương lai là chọn đủ đúng và không chọn sai mới nhận điểm nhóm, không cộng điểm từng phương án. Trắc nghiệm dùng PER_ANSWER, không nhận scoringRules.
- TRUE_FALSE: mỗi option là một ý; isCorrect=true nghĩa đáp án chuẩn là Đúng, false nghĩa Sai. Cho phép toàn bộ ý có đáp án Sai. PER_ANSWER yêu cầu points từng option và tổng khớp Answer.points. CORRECT_COUNT không nhận điểm option dương; rules phải đủ count 0..N, không trùng, score tăng không giảm, score tại 0 là 0 và tại N bằng điểm nhóm.
- SHORT_ANSWER/FILL_BLANK: dùng PER_ANSWER, correctAnswerText bắt buộc, caseSensitive tùy chọn, không nhận options/rules. Bản đầu một đáp án chuẩn mỗi Answer; nhiều ô trống biểu diễn bằng nhiều Answer.
- ESSAY: PER_ANSWER, điểm tối đa của nhóm, không có đáp án chuẩn/caseSensitive/options/rules; chấm tay sau này. content có thể chứa mô tả yêu cầu.
- Description/content/correctAnswerText tối đa 20000 ký tự. Danh sách không nhận phần tử null. Thứ tự lấy từ thứ tự array và lưu 1..N trong từng parent; FE phải sắp xếp array trước khi gửi, không gửi orderIndex cạnh tranh.
- Giới hạn: 50 sections, 100 questions/section; toàn đề 500 questions, 2000 Answer groups, 10000 options, 500 media khác nhau. Mỗi question tối đa 20 groups, mỗi group 50 options và 51 rules. Request JSON tối đa 2 MiB, kể cả khi không có Content-Length; cấu hình EXAM_MAX_REQUEST_BYTES.

**Media:** section/question/answer/option đều có thể nhận imageMediaId/audioMediaId từ API upload. Nếu có media phải gửi draftToken ở root. BE batch-lock và kiểm tra owner/draft/TEMP/hạn dùng/loại file; không nhận path/URL tùy ý. Media chỉ chuyển ATTACHED khi transaction lưu đề commit, path không đổi. Một media được reuse ở nhiều vị trí cùng đề nhưng không vừa là IMAGE vừa AUDIO.

**Mapping FE khi nối sau này:** answerGroups -> answers; items CHOICE/TRUE_FALSE -> options; CHOICE SINGLE/MULTIPLE -> SINGLE_CHOICE/MULTIPLE_CHOICE; TEXT -> ESSAY; SHORT_ANSWER.content làm correctAnswerText; hideWrongAnswers -> hideCorrectAnswerOnWrong. FE và BE dùng thống nhất AFTER_EXAM cho lựa chọn khi tất cả thi xong. FE đã tích hợp POST này từ builder: kiểm tra điểm câu/nhóm, sắp xếp array, upload media bằng cùng draftToken rồi dựng payload. ALL gửi hai targets rỗng; CLASS chỉ gửi classIds; STUDENT chỉ gửi studentIds (ID user, không phải studentCode). Không gửi nguyên local draft. Lỗi validation được map về ID câu/nhóm; lỗi cấu hình được giữ để hiển thị khi quay lại form. Khi kết quả POST chưa rõ, FE giữ pendingSave và chặn gửi lại cho đến khi người dùng kiểm tra danh sách và xác nhận. Code lấy từ response sau lưu thành công.

**Response `201 Created`:**

```json
{
  "id": 105,
  "code": "EX-14-ABCDEF",
  "status": "DRAFT",
  "maxScore": 3.00,
  "assignmentId": 12,
  "updatedAt": "2026-10-08T10:00:00"
}
```

Response nhỏ, không đọc lại toàn bộ cây. GET complete detail sẽ được triển khai ở checkpoint tiếp theo; hiện có thể reuse GET /api/exams để xem đề vừa lưu.

**Lỗi:** 400 cho JSON/validation/targets/media sai loại; field nghiệp vụ có validationErrors, ví dụ sections[0].questions[0].points. 403 cho user không phải giáo viên ACTIVE; 404 khi media thiếu/không thuộc owner/draft; 409 khi code trùng, media hết hạn/đã dùng hoặc dữ liệu liên kết thay đổi; 413 khi JSON quá lớn. Mọi lỗi phát sinh trong transaction đều rollback Exam, Assignment, targets, cây và claim media; file upload trước đó vẫn là TEMP để thử lại hoặc cleanup.

**Checklist test thủ công trên DB development:**

1. Restart BE, gửi request mẫu với subjectId đúng -> 201/DRAFT/maxScore=3. Kiểm tra các bảng chứa đầy đủ cây và GET /api/exams thấy đề.
2. Gửi lại request không media -> tạo đề mới với mã tự sinh khác. API chưa có idempotency: không gửi lại nếu lần trước đã thành công chỉ để kiểm tra trùng.
3. Sửa points câu từ 3 thành 4 -> 400, không có đề mới.
4. CLASS dùng lớp giáo viên khác hoặc STUDENT dùng người ngoài phạm vi -> 400, không lưu đề.
5. Upload MP3 bằng draftToken riêng. Gửi đề có title riêng dễ nhận biết, cùng draftToken nhưng dùng mediaId MP3 ở imageMediaId -> 400. Trường hợp này phát hiện sau insert parent/claim trong transaction: kiểm tra không có exam/assignment/cây của lần tạo lỗi và media vẫn TEMP. Sau đó đổi sang audioMediaId, gửi lại -> phải lưu được và trả mã tự sinh.
6. Đề TRUE_FALSE tất cả isCorrect=false, điểm/rules hợp lệ -> phải lưu được.

Unit tests kiểm tra validation, số lần gọi repository và Spring transaction interception. Chưa chạy PostgreSQL rollback/SQL statistics hoặc HTTP integration tự động trong workspace; checklist trên do người dùng thực hiện. INSERT tăng theo số record là bình thường; batch SELECT validation không tăng theo số câu, và persist targets có khóa ghép tránh merge-read từng target.

Nếu hai request concurrent hiếm khi sinh cùng mã sau existence check, DB từ chối một request: trả 409 và rollback toàn bộ. Gửi lại request lỗi sẽ sinh mã mới. Không sinh lại ngay trong transaction PostgreSQL đã lỗi. Mã chỉ được lưu cùng đề khi transaction commit, không sinh mã sau commit.

### 40. DELETE `/api/exams/{examId}` | Xóa đề và toàn bộ media liên quan

Reuse endpoint DELETE hiện tại, không tạo API mới. Đăng nhập bằng cookie access_token, chỉ được xóa đề thuộc user hiện tại. examId là ID số của đề, không phải chuỗi code EX-...; lấy ID từ response POST hoặc GET /api/exams.

| Tham số | Vị trí | Ý nghĩa |
|---|---|---|
| examId | Path | ID đề cần xóa |
| force | Query, mặc định false | true để xác nhận xóa cả bài làm/kết quả khi đề có attempts |

```powershell
curl.exe --request DELETE "http://localhost:8080/api/exams/105" --cookie "access_token=<token>"
```

**Response 204 No Content:** transaction xóa đề và lên lịch cleanup đã commit. DB cascade xóa Assignment/targets, Sections, Questions, Answers, Options, ScoringRules, Attempts/Events, StudentAnswers/Values/Options và SectionScores liên quan. Không xóa user, môn học hoặc lớp học.

Trong cùng transaction, một bulk update chuyển toàn bộ exam_media có exam_id của đề sang DELETE_PENDING, bỏ exam reference và đặt lịch cleanup ngay. Registry còn giữ path để worker xóa file sau commit. Không tải cây đề hay gọi storage từng file trong DELETE request. Không xóa cả folder draft vì folder có thể có media TEMP chưa được dùng trong đề.

Worker xử lý ảnh/audio thuộc mọi vị trí của đề, xóa file ở storage local/Supabase rồi xóa record exam_media. Nếu lỗi storage, record vẫn còn để retry qua restart. Vì vậy 204 không hứa file và registry đã biến mất ngay; mặc định worker chạy mỗi phút, tối đa 10 file/lượt, đề nhiều media cần nhiều lượt. Media không thuộc đề không bị xóa.

**Lỗi:** không tìm thấy đề/khác chủ sở hữu trả 400 theo convention hiện tại. Có attempts và force=false trả 409, không xóa dữ liệu hoặc queue media. Khi đồng ý xóa cả bài làm, gọi lại với `?force=true`. Lỗi DB rollback cả việc queue media và xóa đề, file storage không bị xóa trước commit.

**Cách test:**

1. Tạo đề có ảnh ở section và audio ở question, ghi lại examId và mediaIds.
2. DELETE theo examId -> 204; GET /api/exams không còn đề, dữ liệu con liên quan không còn trong DB.
3. exam_media của các mediaIds chuyển DELETE_PENDING, exam_id=NULL. Nếu worker đã chạy thì registry có thể đã bị xóa.
4. Chờ các lượt cleanup cần thiết, kiểm tra file thật biến mất và query exam_media theo các mediaIds trả 0 dòng; không dựa vào preview cache trình duyệt.
5. Kiểm tra ảnh/audio của đề khác và avatar vẫn còn.
6. Nếu có dữ liệu attempts để thử: force=false phải 409 và giữ nguyên media; force=true mới xóa cả bài làm.

Tests đơn vị kiểm tra thứ tự queue/delete, ownership và attempts/force; chưa tự chạy cascade/rollback hoặc storage integration trên DB triển khai.

## 41. Lấy cấu hình đề thi

**GET** `/api/exams/{examId}/configuration`

Đăng nhập bằng cookie `access_token` của giáo viên sở hữu đề. Reuse GET danh sách để lấy `id`; endpoint nhận ID số trong DB, không nhận mã `EX-...`. Không có request body.

```http
GET /api/exams/123/configuration
Cookie: access_token=<token>
```

**200 OK**, ví dụ:

```json
{
  "id": 123,
  "code": "EX-11-EHAGXE",
  "status": "DRAFT",
  "maxScore": 10.00,
  "updatedAt": "2026-10-09T17:00:00",
  "basicInfo": {
    "title": "Đề số 3",
    "subjectId": 1,
    "subjectName": "Toán",
    "gradeLevel": "10",
    "purpose": "Ôn tập giữa kì 1",
    "description": "Đề của Lam Sơn",
    "timeLimit": 45,
    "maxAttempts": 0
  },
  "assignments": [
    {
      "id": 456,
      "status": "DRAFT",
      "assignmentType": "CLASS",
      "classIds": [12, 13],
      "studentIds": [],
      "timeLimit": null,
      "maxAttempts": null,
      "scoreVisibility": "AFTER_SUBMIT",
      "answerVisibility": "AFTER_SCORE",
      "threshold": 8.00,
      "hideCorrectAnswerOnWrong": true,
      "openTime": null,
      "closeTime": null,
      "updatedAt": "2026-10-09T17:00:00"
    }
  ]
}
```

- `assignments` trả toàn bộ lần giao, sắp theo ID tăng dần; chưa giao thì `[]`. UI không tự chọn lần giao khi có nhiều phần tử. Luồng POST hiện tại tạo một assignment.
- ID lớp/học sinh được sắp tăng dần; danh sách rỗng trả `[]`. `ALL` không liệt kê động toàn bộ học sinh/lớp. Reuse API môn học, lớp, học sinh hiện có để lấy danh mục chọn.
- Giữ cấu hình đã lưu cả khi lớp/học sinh đã ngừng hoạt động, không tự loại ID và làm mất cấu hình cũ.
- `basicInfo.maxAttempts = 0` là không giới hạn. Assignment có `timeLimit`/`maxAttempts = null` thì kế thừa từ đề; `maxAttempts = 0` là không giới hạn. Không thay null bằng giá trị mặc định.
- `threshold` lấy từ `answer_visibility_score`. Có thể null. Các ngày giờ là LocalDateTime không có hậu tố Z; BE hiện chưa lưu timezone.
- Có thể đọc đề DRAFT/PUBLISHED/ARCHIVED; GET không thay đổi trạng thái hay cho phép chỉnh sửa đề đã xuất bản.
- Không trả section/câu hỏi/đáp án/media. Không gọi storage. Tối đa 4 lượt gọi repository cho đề có assignment, không truy vấn riêng cho từng assignment/target.

**Lỗi:** 400 nếu ID không phải số nguyên dương hoặc sai kiểu; chưa xác thực bị security hiện tại từ chối (401/403 tùy entry point, endpoint không thay đổi cấu hình security); 404 nếu đề không tồn tại hoặc không thuộc tài khoản hiện tại (cùng thông báo để không lộ đề của người khác).

Ví dụ 404 theo ErrorResponse hiện có:

```json
{
  "timestamp": "2026-10-09T17:00:00",
  "status": 404,
  "error": "Không tìm thấy",
  "message": "Không tìm thấy đề thi.",
  "path": "/api/exams/123/configuration"
}
```

**Test sau khi restart BE:**

1. Đăng nhập giáo viên đã tạo đề; lấy ID bằng GET `/api/exams` hoặc response POST.
2. Gọi GET configuration; mong đợi 200. Đối chiếu basicInfo, assignment, classIds/studentIds với request tạo đề đã lưu.
3. Kiểm tra null kế thừa, maxAttempts = 0 và threshold không bị biến thành mặc định khác.
4. Đăng nhập giáo viên khác và gọi cùng ID: mong đợi 404. ID không tồn tại cũng 404; ID 0 hoặc âm trả 400.
5. Đề không có assignment trả `assignments: []`; đề nhiều assignment trả đủ và ổn định thứ tự.

API này chỉ phục vụ đọc cấu hình. PUT cập nhật đầy đủ configuration được hướng dẫn ở mục 43.

## 42. Lấy toàn bộ chi tiết đề thi cho giáo viên

**GET** `/api/exams/{examId}`

Đăng nhập bằng cookie `access_token` của giáo viên sở hữu đề. Không có body. `examId` là ID số trong DB lấy từ response POST hoặc GET danh sách, không phải mã `EX-...`.

```http
GET /api/exams/123
Cookie: access_token=<token>
```

**200 OK:** trả nguyên các trường `id`, `code`, `status`, `maxScore`, `updatedAt`, `basicInfo`, `assignments` như mục 41, đồng thời thêm `sections`. Builder chỉ cần gọi API này một lần; không cần gọi configuration lần nữa.

Ví dụ trường `sections` (các trường cấu hình ở root dùng đúng contract mục 41):

```json
{
  "sections": [
    {
      "id": 1,
      "orderIndex": 1,
      "title": "Phần đúng/sai",
      "paragraph": null,
      "points": 1.00,
      "imageMedia": {"mediaId": "550e8400-e29b-41d4-a716-446655440001", "url": "http://localhost:8080/uploads/exam-media/gv_11/draft/image.png"},
      "audioMedia": null,
      "questions": [
        {
          "id": 2,
          "orderIndex": 1,
          "content": "Xác định tính đúng/sai của phát biểu",
          "points": 1.00,
          "imageMedia": null,
          "audioMedia": null,
          "answers": [
            {
              "id": 3,
              "orderIndex": 1,
              "answerType": "TRUE_FALSE",
              "content": null,
              "points": 1.00,
              "scoringType": "CORRECT_COUNT",
              "correctAnswerText": null,
              "correctBoolean": null,
              "caseSensitive": false,
              "imageMedia": null,
              "audioMedia": null,
              "options": [
                {
                  "id": 4,
                  "orderIndex": 1,
                  "content": "2 + 2 = 4",
                  "isCorrect": true,
                  "points": 0.00,
                  "imageMedia": null,
                  "audioMedia": null
                }
              ],
              "scoringRules": [
                {"id": 5, "correctCount": 0, "score": 0.00},
                {"id": 6, "correctCount": 1, "score": 1.00}
              ]
            }
          ]
        }
      ]
    }
  ]
}
```

**Quy ước dữ liệu:**

- `sections -> questions -> answers -> options` là cấu trúc BE, nhất quán POST. FE chuyển `answers` của câu hỏi thành `answerGroups`, và `options` thành các lựa chọn của nhóm. Không dùng trực tiếp JSON này làm state builder nếu chưa chuyển đổi enum/tên trường.
- Tất cả ID là ID thật trong DB. Các mảng nội dung sắp theo `orderIndex` tăng dần; `scoringRules` theo `correctCount` tăng dần. Các mảng không có phần tử trả `[]`.
- `Answer` có `correctAnswerText`, `correctBoolean`, `caseSensitive`, `scoringType`. `Option` trả `isCorrect` (không phải tên field entity `correct`). Các giá trị null được giữ nguyên; không suy luận/chỉnh lại điểm hay rule khi đọc.
- Section, question, answer và option đều có `imageMedia` và `audioMedia`: không có file thì null; có thì `{mediaId, url}`. Không trả dữ liệu binary, draftToken hoặc thông tin cleanup. FE dùng URL để hiện ảnh/phát audio; tải media khi cần.
- Media được lấy theo examId và trạng thái ATTACHED; đường dẫn trong nội dung phải khớp registry và loại IMAGE/AUDIO. Cùng file dùng nhiều vị trí giữ cùng mediaId/url. Không gọi upload/delete hoặc HTTP kiểm tra storage. URL được dựng một lần cho mỗi đường dẫn khác nhau trong request.
- Các dữ liệu cũ có đường dẫn media nhưng chưa có registry ATTACHED hợp lệ trả 409; cần kiểm tra dữ liệu trước khi tích hợp. API không tự sửa DB và không bỏ media âm thầm.
- Reuse service cấu hình, repository đọc cây theo lô và StorageService.getUrl. Tối đa 10 lượt gọi repository cho cây có dữ liệu + assignment; số lượt không tăng theo số câu/option. Nhóm cha rỗng thì bỏ qua query con. Không join tất cả collection làm nhân bản hàng.
- Cấu hình, nội dung, registry được đọc trong cùng transaction read-only REPEATABLE_READ để giữ cùng snapshot. Không đổi trạng thái đề khi đọc.
- API chỉ dành cho giáo viên sở hữu đề: response có đáp án đúng và rule chấm điểm, không dùng làm API học sinh thi. Có thể đọc DRAFT/PUBLISHED/ARCHIVED.

**Lỗi:**

- 400: ID không phải số nguyên dương hoặc sai kiểu.
- 404: đề không tồn tại hoặc không thuộc tài khoản đang đăng nhập, theo ErrorResponse mục 41.
- 409: tham chiếu media không khớp registry ATTACHED của đề hoặc sai loại; response `{ "message": "Media của đề thi không khớp dữ liệu đã lưu. Cần kiểm tra lại dữ liệu." }`.
- Chưa xác thực: bị cơ chế security hiện tại từ chối; API không thay đổi entry point.

**Test sau khi restart BE:**

1. Đăng nhập giáo viên sở hữu đề đã tạo; gọi GET `/api/exams/<id>`; mong đợi 200.
2. Đối chiếu cấu hình với GET configuration: cùng basicInfo, assignments, code, status, maxScore khi dữ liệu không thay đổi.
3. Đối chiếu số section/câu hỏi/nhóm đáp án/option với request POST; kiểm tra thứ tự, điểm, correctAnswerText/isCorrect và scoringRules.
4. Với đề có ảnh/audio, kiểm tra media đúng vị trí và mediaId khớp response upload. Mở URL ảnh/phát audio; kiểm tra cùng file ở nhiều vị trí có cùng ID/URL. Request GET không tạo/xóa file.
5. Đề không có media phải trả imageMedia/audioMedia null. Nếu có nhóm rỗng do dữ liệu cũ, trả mảng [] tương ứng.
6. Giáo viên khác hoặc ID không tồn tại: 404. ID 0/âm: 400.

Chưa nối FE và chưa thêm chức năng lưu thay đổi cây nội dung trong bước này.

## 43. Cập nhật toàn bộ cấu hình chính của đề thi

**PUT** `/api/exams/{examId}` — mở rộng endpoint PUT đã có, thay contract metadata dạng phẳng cũ.

Cookie `access_token` của giáo viên ACTIVE sở hữu đề. Đề và assignment đang sửa phải DRAFT; assignment chưa có lượt làm. Lấy `examId` và `assignment.id` từ GET configuration (mục 41). Nếu có nhiều assignment, phải chọn một lần giao DRAFT. Nếu đề DRAFT không còn assignment, gửi `assignment.id: null`; request sẽ tạo một assignment DRAFT cùng transaction với cập nhật cấu hình. Trường hợp này chỉ được phép khi đề thực sự chưa có assignment nào.

```json
{
  "basicInfo": {
    "title": "Đề số 3 - đã chỉnh",
    "subjectId": 1,
    "gradeLevel": "10",
    "purpose": "Ôn tập giữa kì 1",
    "description": "Mô tả đã chỉnh",
    "timeLimit": 60,
    "maxAttempts": 0
  },
  "assignment": {
    "id": 456,
    "assignmentType": "CLASS",
    "classIds": [12],
    "studentIds": [],
    "scoreVisibility": "AFTER_SUBMIT",
    "answerVisibility": "AFTER_SUBMIT",
    "threshold": null,
    "hideCorrectAnswerOnWrong": false,
    "openTime": null,
    "closeTime": null
  }
}
```

**Request:** `Content-Type: application/json`. basicInfo và assignment bắt buộc; contract cũ `{title,subjectId,...}` không còn dùng được. Không gửi section/media/draftToken. Không cập nhật code/status/maxScore qua endpoint này.

- basicInfo dùng cùng validation với POST: title không trắng, tối đa 255 ký tự; subjectId dương và môn tồn tại; gradeLevel không trắng tối đa 30; description tối đa 20000; purpose tối đa 50; timeLimit >= 1; maxAttempts >= 0, 0 là không giới hạn.
- Nếu assignment.id có giá trị, ID phải thuộc đề trong URL và lần giao phải DRAFT, chưa có lượt làm. Nếu assignment.id là null, chỉ tạo mới khi đề không có assignment nào; lần giao được tạo ở DRAFT. classIds và studentIds đều phải là mảng, gửi [] cho danh sách không dùng. CLASS: ít nhất một lớp của giáo viên đang ACTIVE, studentIds rỗng. STUDENT: ít nhất một học sinh ACTIVE thuộc lớp ACTIVE giáo viên phụ trách, classIds rỗng. ALL: cả hai mảng rỗng, cùng ý nghĩa với POST.
- Không trùng ID; tối đa 500 lớp/2000 học sinh. Validation và việc kiểm tra quyền mục tiêu dùng chung với POST.
- scoreVisibility: NEVER/AFTER_SUBMIT/AFTER_EXAM. answerVisibility: NEVER/AFTER_SUBMIT/AFTER_EXAM/AFTER_SCORE. AFTER_EXAM giữ quy ước đã chốt ở mục 39: khi tất cả học sinh trong phạm vi đã thi xong, không thay bằng closeTime.
- AFTER_SCORE bắt buộc threshold >= 0, tối đa 2 chữ số thập phân, không lớn hơn maxScore đang lưu. Chế độ khác phải threshold null. PUT dùng tên threshold như GET configuration; POST hiện vẫn dùng answerVisibilityScore.
- hideCorrectAnswerOnWrong bắt buộc boolean. openTime/closeTime có thể null, khi có cả hai thì closeTime > openTime. LocalDateTime theo cơ chế hiện tại, không gửi hậu tố Z.
- Optional field gửi null hoặc bỏ qua sẽ xóa giá trị cũ; purpose/description trắng chuẩn hóa null. Các field bắt buộc phải gửi đầy đủ.
- Bộ thời gian/lượt làm trong UI cập nhật giới hạn của đề; **assignment được chọn được đặt timeLimit/maxAttempts = null để kế thừa**. UI cần cho thấy thay đổi này nếu assignment trước đó có override. Những assignment khác giữ nguyên override/cấu hình/mục tiêu; giới hạn kế thừa của chúng sẽ theo giới hạn chung mới của đề.

**200 OK:** cấu trúc đầy đủ giống GET configuration mục 41, gồm basicInfo và toàn bộ assignments sau cập nhật. Không trả cây nội dung; FE dùng response cập nhật modal, không cần GET lại.

**Ghi dữ liệu:** khóa đề rồi assignment trong cùng transaction; validate trước khi ghi; target ID không đổi được giữ, target bỏ chọn xóa bằng bulk query, target mới persist trực tiếp để tránh merge SELECT từng dòng. Flush trước khi trả response. Mọi thao tác rollback khi có lỗi. Không gọi storage hoặc đọc cây câu hỏi. updatedAt của đề được cập nhật cả khi chỉ thay đổi cấu hình assignment. Hai request được tuần tự hóa bằng khóa. PUT configuration có revision tùy chọn để chặn form cũ; xem cập nhật revision ở mục 44.

**Lỗi:**

- 400: thiếu/sai dữ liệu, với validationErrors theo đường dẫn basicInfo/assignment; ID URL <= 0 hoặc sai kiểu. threshold sai báo assignment.threshold.
- 404: đề không tồn tại/khác chủ; assignment không thuộc đề hoặc không tồn tại.
- 409: đề không DRAFT, assignment không DRAFT hoặc đã có lượt làm.
- 403: chủ đề không còn là giáo viên ACTIVE. Chưa login bị security hiện tại từ chối.

**Test từng bước:**

1. Restart BE, đăng nhập giáo viên; GET `/api/exams/<id>/configuration`, giữ lại response ban đầu và lấy ID assignment.
2. Gửi PUT cùng URL `/api/exams/<id>` với body ví dụ, thay subjectId/classIds/assignment.id bằng ID thực tế. Mong đợi 200, basicInfo và assignment khớp request; code/status/maxScore và ID assignment giữ nguyên.
3. GET configuration để xác nhận dữ liệu đã lưu. GET detail xác nhận sections/questions/answers/options/media không bị thay đổi.
4. Đổi mục tiêu CLASS sang STUDENT hoặc ALL; gửi mảng đúng quy tắc, kiểm tra target cũ được bỏ, target mới đúng và không trùng. Gửi lại cùng body không sinh assignment/target trùng.
5. Gửi AFTER_SCORE với threshold hợp lệ: 200. Gửi threshold vượt maxScore hoặc closeTime trước openTime: 400; GET lại phải giữ cấu hình hợp lệ trước đó.
6. Test request lỗi đồng thời đổi title thành `KHONG_DUOC_LUU` và thêm ID lớp không tồn tại: mong đợi 400; GET lại title/mục tiêu không thay đổi. Đây là kiểm tra không lưu một phần khi validation thất bại.
7. Dùng assignment.id của đề khác hoặc tài khoản giáo viên khác: 404. Đề PUBLISHED/ARCHIVED, assignment đã hoạt động/có lượt làm: 409, không ghi.
8. Kiểm tra title trắng/timeLimit=0/maxAttempts=-1, ID mục tiêu trùng, thiếu basicInfo/assignment: 400.

Unit test đã kiểm tra Spring gọi rollback khi persist target thất bại; rollback thực tế PostgreSQL khi lỗi ghi vẫn cần kiểm tra integration trên môi trường test.

### PATCH `/api/exams/{examId}/assignments/{assignmentId}/result-settings`

Cập nhật riêng cách học sinh xem điểm và đáp án của một assignment, kể cả khi assignment đã có lượt làm/điểm. Chỉ giáo viên ACTIVE sở hữu đề đã xuất bản được gọi; assignment phải thuộc đúng đề. Thay đổi không sửa điểm, nội dung đề, đối tượng nhận, thời gian, trạng thái hoặc assignment khác.

```json
{
  "scoreVisibility": "AFTER_SUBMIT",
  "answerVisibility": "AFTER_EXAM",
  "hideCorrectAnswerOnWrong": true
}
```

`scoreVisibility`: `NEVER`, `AFTER_SUBMIT`, `AFTER_EXAM`. `answerVisibility`: `NEVER`, `AFTER_SUBMIT`, `AFTER_EXAM`, `AFTER_SCORE`. Cả ba trường đều bắt buộc. Thành công trả về cấu hình đầy đủ như GET configuration để FE cập nhật cache.

- 400: enum không hợp lệ hoặc thiếu trường bắt buộc.
- 404: đề không thuộc giáo viên hiện tại hoặc assignment không thuộc đề.
- 409: đề chưa xuất bản.
- 403: giáo viên không còn ACTIVE.

Lưu thay đổi và đọc lại cấu hình trong cùng transaction; chỉ flush assignment đang chọn. Lượt làm/điểm hiện có được giữ nguyên.

## 44. Cập nhật toàn bộ cây nội dung đề thi

**PUT** `/api/exams/{examId}/content` — endpoint mới cho nút Lưu chỉnh sửa trong builder. Reuse GET detail, POST upload media, validator nội dung của POST và worker cleanup. PUT `/api/exams/{examId}` vẫn chỉ sửa cấu hình; không gửi lại basicInfo/assignment trong request content.

Cookie `access_token` của giáo viên ACTIVE sở hữu đề. Chỉ đề DRAFT chưa có bất kỳ lượt làm nào được sửa. GET detail trước để lấy cây và `revision` mới nhất. Không có chức năng sửa đề PUBLISHED/ARCHIVED hoặc tự chuyển chúng về DRAFT.

**Đây là thay thế đầy đủ cây:** phần tử cũ không xuất hiện trong request sẽ bị xóa cùng phần con. Phải giữ tất cả phần tử còn muốn dùng; không dùng một section trích từ cây đầy đủ làm body PUT. Không cho lưu cây rỗng hoặc chưa tải thành công. Giữ maxScore/code/status/configuration/assignment ngoài payload.

Ví dụ đề có một section, một câu cũ và thêm một câu mới (thay ID bằng ID thật; ví dụ này không đại diện toàn bộ cây đề của bạn):

```http
PUT /api/exams/123/content
Content-Type: application/json
Cookie: access_token=<token>
```

```json
{
  "revision": 0,
  "draftToken": null,
  "sections": [
    {
      "id": 1,
      "title": "Phần tự luận",
      "paragraph": null,
      "imageMediaId": null,
      "audioMediaId": null,
      "questions": [
        {
          "id": 2,
          "content": "Nội dung đã chỉnh",
          "points": 1,
          "imageMediaId": null,
          "audioMediaId": null,
          "answers": [
            {
              "id": 3,
              "answerType": "ESSAY",
              "content": null,
              "points": 1,
              "scoringType": "PER_ANSWER",
              "correctAnswerText": null,
              "caseSensitive": false,
              "imageMediaId": null,
              "audioMediaId": null,
              "options": [],
              "scoringRules": []
            }
          ]
        },
        {
          "clientId": "q-new-1",
          "content": "Câu hỏi mới",
          "points": 2,
          "answers": [
            {
              "clientId": "answer-new-1",
              "answerType": "ESSAY",
              "points": 2,
              "scoringType": "PER_ANSWER",
              "caseSensitive": false,
              "options": [],
              "scoringRules": []
            }
          ]
        }
      ]
    }
  ]
}
```

**200 OK**, ví dụ:

```json
{
  "id": 123,
  "code": "EX-11-EHAGXE",
  "status": "DRAFT",
  "maxScore": 3.00,
  "revision": 1,
  "updatedAt": "2026-10-09T17:00:00",
  "idMappings": {
    "sections": [],
    "questions": [{"clientId": "q-new-1", "id": 202}],
    "answers": [{"clientId": "answer-new-1", "id": 303}],
    "options": [],
    "scoringRules": []
  }
}
```

**Identity và thứ tự:**

- Existing section/question/answer/option/rule phải gửi ID thật từ GET detail. Giữ nguyên ID; không chuyển một ID cũ sang cha khác. Muốn chuyển nội dung sang cha khác, tạo phần tử mới không ID và bỏ phần tử cũ.
- Phần tử mới bỏ id hoặc gửi null; bắt buộc clientId không trắng, tối đa 100 ký tự, duy nhất trong toàn bộ cây cho cùng loại phần tử. ID dương; ID/clientId trùng hoặc ID không thuộc đúng đề/cha bị từ chối trước khi ghi cây.
- clientId là khóa tạm của FE, không lưu DB; idMappings chỉ chứa phần tử mới. FE gắn ID nhận được vào state trước lần lưu tiếp theo. Gửi lại phần tử mới không ID bằng revision mới sẽ tạo phần tử mới khác.
- Thứ tự mảng sections/questions/answers/options xác định orderIndex 1..N. Rule dùng correctCount làm khóa thứ tự; body có id/clientId/correctCount/score.
- Không nhận orderIndex để điều khiển thứ tự. Các phần tử đổi thứ tự được đưa sang vị trí tạm lớn hơn cả vị trí cũ và vị trí cuối trong một flush, rồi ghi thứ tự cuối; xử lý cả unique orderIndex và unique correctCount.

**Validation, giới hạn, điểm:**

- Nội dung/đáp án/rules/media/điểm dùng cùng validator với POST (mục 39), không có bộ quy tắc chấm điểm khác.
- 50 section, 100 câu/section, tổng 500 câu, 2000 nhóm đáp án, 10000 option, 500 media; tối đa 20 nhóm/câu, 50 option/nhóm, 51 rule/nhóm. Sections/questions/answers bắt buộc có phần tử. Optional options/scoringRules thiếu/null được coi là [] nên sẽ bỏ phần cũ nếu có.
- Tổng điểm question phải bằng tổng điểm answers. BE tính lại section.points và exam.maxScore; không tin tổng điểm root từ FE. Tổng điểm tối đa 9999.99, mỗi câu > 0.
- Tổng điểm mới không được thấp hơn threshold đang lưu của bất kỳ assignment nào. Nếu vi phạm, sửa cấu hình trước; endpoint content không tự sửa assignment.
- JSON bị giới hạn 2 MiB theo app.exam.max-request-bytes, kể cả request không có Content-Length; trả 413 nếu vượt. ID/clientId cũng nằm trong giới hạn body.

**Revision và tương thích:**

- Migration mới V52 thêm exams.revision, mặc định 0, dùng @Version. GET configuration và GET detail thêm trường revision ở root.
- PUT content bắt buộc gửi revision đúng với revision hiện tại. Đề đã được cập nhật bởi tab khác hoặc PUT configuration thì trả 409; tải lại trước khi lưu. Thành công trả revision mới.
- PUT configuration (mục 43) bổ sung revision tùy chọn để giữ tương thích body đang dùng. Nên gửi revision từ GET để chặn form cấu hình cũ; bỏ revision vẫn được chấp nhận nhưng không chặn ghi đè từ form cấu hình cũ. Mọi cập nhật cấu hình vẫn tăng revision của đề, nên form content cũ bị từ chối.
- Không tự retry PUT với revision mới khi chưa tải/đối chiếu thay đổi. Nếu request mất response, GET detail để xác nhận trạng thái trước khi quyết định retry.

**Media:**

- Ở mỗi vị trí gửi imageMediaId/audioMediaId; không gửi URL. Bỏ trường hoặc null nghĩa là bỏ media tại vị trí đó.
- Media cũ phải ATTACHED của chính đề này và đúng giáo viên/loại. Có thể reuse một file ở nhiều vị trí trong cùng đề.
- Media mới upload qua POST /api/exam-media, phải TEMP còn hạn, đúng giáo viên và draftToken của request. Chỉ cần draftToken khi có media mới; nội dung dùng toàn media ATTACHED không cần token.
- Claim media mới và ghi cây trong cùng transaction; lỗi thì media mới vẫn TEMP. Không gọi HTTP tới local/Supabase trong request content.
- Chỉ media ATTACHED của đề không còn xuất hiện ở bất kỳ vị trí nào trong cây mới được chuyển DELETE_PENDING. Ảnh dùng ở section và question: bỏ khỏi section nhưng giữ ở question thì file không bị xóa.
- Worker hiện có xóa file sau commit rồi xóa registry; lỗi storage được retry. File TEMP không dùng không bị xóa theo đề, được TTL cleanup như trước. 200 không hứa file media bị bỏ đã biến mất ngay.

**DB và response:**

- Khóa dòng đề, kiểm tra quyền/revision/trạng thái/lượt làm; đọc assignment và từng nhóm section/question/answer/option/rule/media theo lô. Không query từng câu/option.
- Cây đầy đủ dùng tối đa 9 lượt đọc repository nếu không có media được tham chiếu, thêm 1 batch lock nếu có media. Số lượt đọc không tăng theo số câu. Có thể có một lượt lazy load teacher, không tăng theo phần tử cây. Đây là giới hạn thiết kế/kiểm tra unit, chưa phải đo SQL thật trên Supabase.
- Xóa phần bỏ chọn bằng bulk ID tối đa một query mỗi nhóm; persist trực tiếp phần tử mới, giữ entity hiện có để dirty checking chỉ update phần thay đổi. IDENTITY vẫn INSERT từng record mới; không tuyên bố đã batch INSERT.
- Có flush trung gian nếu đổi thứ tự và khi queue media; tất cả nằm trong một transaction. Flush cuối cập nhật revision và thời gian. Lỗi ở bất kỳ bước ghi nào rollback cây/điểm/claim/queue.
- Response không đọc lại toàn bộ cây hoặc dựng URL media: FE giữ state đã gửi, cập nhật ID/revision/maxScore từ response. State sau lưu nên chuẩn hóa thứ tự, trim nội dung và default null/false giống BE; có thể dùng GET detail khi cần xác nhận dữ liệu chuẩn hóa.

**Lỗi:** 400 cho validation/ID cha-con/media sai loại; 403 cho chủ đề không còn TEACHER ACTIVE; 404 cho đề khác chủ/không tồn tại hoặc media không hợp lệ về quyền/đề/token; 409 cho đề không DRAFT, đã có lượt làm, revision cũ hoặc media hết hạn/trạng thái không dùng được; 413 cho body vượt giới hạn. Validation có đường dẫn sections/...; identity errors hiện theo tên nhóm phần tử. Các lỗi runtime ở bước ghi không trả success và rollback; chưa có ánh xạ mọi lỗi constraint bất thường thành 409.

**Test sau khi restart BE:**

1. Restart để Flyway áp dụng V52. GET detail của đề DRAFT; kiểm tra revision và giữ nguyên toàn bộ cây còn muốn dùng. Đây là bước thay đổi schema thông qua migration khi BE khởi động, agent chưa chạy DB.
2. Tạo body từ cây thực tế: media object -> mediaId; giữ ID của mọi phần tử cũ (kể cả rule), bỏ trường chỉ đọc/metadata. Chỉnh một câu, gửi revision vừa lấy -> 200. GET lại: ID cũ giữ nguyên, nội dung mới đúng; config/code/status giữ nguyên.
3. Thêm câu/answer/option/rule mới với clientId -> 200, kiểm tra idMappings và gắn ID vào state. Lần lưu tiếp dùng các ID này và revision mới.
4. Bỏ một câu khỏi body -> 200; GET lại không có câu/answer/option/rule của nó. Media chỉ dùng trong câu bị bỏ được queue và worker dọn sau commit.
5. Hoán đổi hai section/câu/answer/option -> 200, ID giữ nguyên và thứ tự mới đúng. Với rule, giữ bộ correctCount hợp lệ và test thay đổi liên quan; không có lỗi unique khi swap.
6. Một ảnh dùng nhiều vị trí: bỏ một vị trí vẫn còn file; bỏ vị trí cuối thì file vào cleanup. Upload media mới và dùng cùng draftToken -> attach; dùng sai token/media của đề khác -> lỗi, cây/điểm giữ nguyên.
7. Gửi lại revision cũ -> 409, không ghi. GET lấy revision mới sau khi cập nhật configuration ở tab khác, content với revision cũ cũng phải 409.
8. Gửi ID từ đề khác, ID trùng, ID dưới sai cha hoặc phần tử mới thiếu clientId -> 400; GET xác nhận cây giữ nguyên.
9. Gửi tổng điểm question không khớp, threshold assignment lớn hơn tổng mới hoặc thiếu đáp án đúng -> 400; không lưu một phần.
10. Đề PUBLISHED/ARCHIVED hoặc có attempt -> 409. Body lớn hơn giới hạn -> 413.

Unit tests kiểm tra luồng, số lượt đọc 1/100 câu, identity, parking thứ tự, mapping, media và Spring rollback interception. Chưa chạy integration PostgreSQL để xác nhận SQL thực tế/cascade/unique/rollback hoặc đo Railway+Supabase. FE chưa nối nút lưu content trong bước này.

## 45. Đổi nội dung chung của section sang paragraph

Không tạo endpoint mới. Từ migration V53, `exam_sections.description` được đổi tên thành `paragraph` (TEXT, nullable), giữ toàn bộ dữ liệu cũ bằng RENAME COLUMN. Không sửa migration V30 đã chạy. `exams.description` và basicInfo.description giữ nguyên.

POST `/api/exams`, GET `/api/exams/{examId}` và PUT `/api/exams/{examId}/content` dùng thống nhất `sections[].paragraph`. Đây là đổi tên contract của section: FE phải chuyển field section cũ sang paragraph trước khi lưu. BE không giữ alias description ở section. Không gửi field section description cũ: field này không còn được map và có thể bị bỏ qua theo cấu hình JSON hiện tại.

```json
{
  "title": "Đọc hiểu - câu 6 đến 13",
  "paragraph": "First paragraph of the passage.\n\nSecond paragraph of the passage.",
  "imageMediaId": null,
  "audioMediaId": null,
  "questions": []
}
```

Ví dụ trên chỉ minh họa field section; khi POST/PUT thực tế phải có questions/answers hợp lệ và gửi toàn bộ cây theo contract mục 39/44. GET trả paragraph ở section cùng các field đang có.

- paragraph tùy chọn, tối đa 20000 ký tự, chuỗi trắng trim thành null; thiếu/null ở PUT content sẽ xóa đoạn cũ.
- Trim chỉ hai đầu; giữ xuống dòng và dòng trống bên trong. Lưu văn bản như gửi lên, không tự diễn giải Markdown/HTML. FE cần render văn bản/định dạng theo quy ước của ứng dụng.
- Paragraph thuộc section, được hiển thị dùng chung cho các câu trong section. Không thêm bảng, FK, API hoặc query riêng; không thay đổi scoring/media/cleanup.
- Section không còn field description riêng làm hướng dẫn. Có thể dùng title hoặc phần đầu paragraph nếu cần hướng dẫn chung; không tự thêm passage/description khác trong bước này.

**Test:** Restart BE để Flyway áp dụng V53; GET detail đề có section description cũ phải thấy nội dung đó ở paragraph. POST một đề có paragraph nhiều dòng, GET xác nhận giữ xuống dòng. PUT content với revision hiện tại thay paragraph, GET lại xác nhận ID section/điểm/media giữ nguyên; revision tăng. paragraph null/chuỗi trắng xóa đoạn cũ. Dài hơn 20000 trả 400 với validationErrors.sections[0].paragraph và không ghi. basicInfo.description vẫn giữ nguyên tên và chức năng.

Đã cập nhật BE và tài liệu; chưa sửa FE và chưa chạy migration/DB thật. FE cũ cần đổi mapping từ description sang paragraph trước khi dùng POST/PUT mới.

## Tài liệu (materials)

Tất cả endpoint bên dưới yêu cầu đăng nhập. API quản lý kho dùng quyền giáo viên; file được lưu qua `StorageService`, không lưu byte trong database:

- Local: mặc định `STORAGE_TYPE=local`, tệp nằm trong `STORAGE_LOCAL_DIR/materials/teachers/{teacherId}/{uploadId}/`.
- Production chạy với `SPRING_PROFILES_ACTIVE=prod` sẽ mặc định dùng Supabase; cần cấu hình `SUPABASE_URL`, `SUPABASE_SECRET_KEY` và `SUPABASE_BUCKET`. Có thể override bằng `STORAGE_TYPE`; bucket URL được trả về cho FE, còn database chỉ lưu object path.
- Upload hỗ trợ PDF, Word, PowerPoint, Excel, TXT và ZIP; tối đa 10 MB.

### Lấy tài liệu trong kho của giáo viên

`GET /api/materials`

Trả danh sách tài liệu mới nhất trước, gồm metadata tệp và phạm vi phân phối (`ALL`, `CLASS`, `STUDENT`) cùng ID đích:

```json
[
  {
    "id": 12,
    "title": "Bài giảng chương 1",
    "content": "Nội dung giới thiệu",
    "fileUrl": "https://storage.example/...",
    "fileName": "chuong-1.pdf",
    "fileSize": 238401,
    "fileContentType": "application/pdf",
    "source": "UPLOAD",
    "targetType": "CLASS",
    "classIds": [3, 4],
    "excludedClassIds": [],
    "studentIds": [],
    "studentClassIds": {},
    "createdAt": "2026-10-19T10:30:00"
  }
]
```

### Đăng tài liệu

`POST /api/materials` với `multipart/form-data`:

| Trường | Bắt buộc | Nội dung |
|---|---|---|
| `title` | Có | Tên tài liệu, tối đa 255 ký tự |
| `content` | Không | Mô tả |
| `file` | Có | Tệp tài liệu, tối đa 10 MB |
| `assignmentType` | Có | `ALL`, `CLASS` hoặc `STUDENT` |
| `classIds` | Với `CLASS` | ID lớp được chọn; lặp trường cho nhiều lớp |
| `studentIds` | Với `STUDENT` | ID học sinh được chọn; lặp trường cho nhiều học sinh |

BE kiểm tra giáo viên sở hữu lớp/học sinh trước khi ghi tệp. `ALL` phân phối cho các lớp hiện có và lớp sau này của giáo viên; `CLASS`/`STUDENT` chỉ lưu target đã chọn. Trả về đối tượng tài liệu vừa tạo với HTTP 201.

### Cập nhật hoặc xóa tài liệu

- `PUT /api/materials/{materialId}`: multipart theo cùng contract upload; bỏ `file` để giữ tệp hiện tại, gửi `file` để thay tệp.
- `DELETE /api/materials/{materialId}`: xóa tài liệu, assignment và object file.
- `DELETE /api/materials/{materialId}/classes/{classroomId}`: gỡ phân phối khỏi lớp; với assignment `ALL`, tạo ngoại lệ cho lớp đó; nếu gỡ đích cuối cùng của assignment `CLASS`/`STUDENT`, xóa tài liệu và file.

`GET /api/classes/{classroomId}/materials` trả tài liệu thực sự được phân phối cho lớp, dành cho giáo viên sở hữu lớp và học sinh đang là thành viên. Khi xóa lớp hoặc gỡ/xóa học sinh, BE cũng dọn target assignment liên quan; material/file được xóa nếu assignment không còn đích nhận nào.

## Student completed exam count

`GET /api/users/me/student-exam-count` uses the authenticated student, with no user ID parameter.

Response: `{ "completedExamCount": 3 }`. Counts distinct exams with attempts in `SUBMITTED` or `GRADED` status; excludes unstarted/in-progress attempts.

## 46. Lấy danh sách lớp học sinh hiện tại đã tham gia

**GET** `/api/users/me/classes`

Endpoint mới trong UserController. Đăng nhập tài khoản STUDENT và gửi cookie HttpOnly `access_token`. Không có request body, không nhận studentId; BE lấy tài khoản từ authentication để truy vấn membership của chính học sinh. TEACHER/ADMIN gọi trả 403. Không thay đổi GET `/api/classes/my` của giáo viên.

```http
GET /api/users/me/classes
Cookie: access_token=<token>
```

**200 OK:** reuse ClassroomResponse, ví dụ:

```json
[
  {
    "id": 12,
    "name": "Lớp Toán 12A1",
    "code": "12-MATH-example",
    "subjectId": 1,
    "subjectName": "Toán",
    "teacherId": 11,
    "teacherName": "Giáo viên A",
    "academicYear": "2026-2027",
    "description": "Thông tin lớp học",
    "status": "ACTIVE",
    "createdAt": "2026-10-01T08:00:00",
    "updatedAt": "2026-10-10T08:00:00"
  }
]
```

- Chỉ lớp có membership trong class_students. Join request đang chờ, bị từ chối hoặc membership đã bị xóa không xuất hiện. Không phải API tìm tất cả lớp để đăng ký.
- Trả cả ACTIVE và ARCHIVED, UI dùng status để hiện lớp lưu trữ/vô hiệu. Việc vào chi tiết/làm bài cần quyền riêng; xuất hiện trong danh sách không đồng nghĩa mọi hành động được phép.
- Mới tham gia trước: joined_at giảm dần, ID lớp giảm dần để ổn định thứ tự khi cùng thời gian. Chưa có lớp trả [] và 200.
- Trả danh sách đầy đủ, chưa phân trang, không trả danh sách học sinh hay thống kê từng lớp. UI có thể dùng length để đếm lớp.
- Reuse DTO/mapper lớp; một query tìm người dùng, một query projection membership+class+subject+teacher. Không lazy traverse entity lớp/môn/giáo viên, không storage/HTTP/API gọi thêm và không tải attendance.
- Nếu dữ liệu thiếu môn/giáo viên, LEFT JOIN vẫn giữ membership và trả các field tương ứng null.

**Lỗi:** 403 nếu tài khoản không STUDENT, theo ErrorResponse hiện tại; 400 nếu user trong authentication không còn tồn tại; chưa login bị security hiện tại từ chối (entry point hiện có). Endpoint không sửa security chung hoặc kiểm tra status khác với các API đọc học sinh hiện có.

**Test:**

1. Restart BE, đăng nhập học sinh có membership; GET `/api/users/me/classes` -> 200, đúng lớp của học sinh, tên môn/giáo viên/năm học/status khớp DB.
2. Học sinh chưa tham gia lớp -> []. Học sinh có request tham gia đang chờ nhưng chưa có membership -> không có lớp đó.
3. Lớp ARCHIVED vẫn xuất hiện với status ARCHIVED; UI hiện trạng thái phù hợp.
4. Đăng nhập học sinh khác -> chỉ các membership của tài khoản đó. Không gửi studentId để lấy lớp người khác.
5. Đăng nhập giáo viên/admin -> 403. Không đăng nhập -> bị security từ chối.

Unit tests kiểm tra mapping/quyền/danh sách rỗng và 1/100 lớp cùng hai lượt đọc repository. Chưa chạy SQL/HTTP integration hoặc đo thời gian Railway/Supabase. Không cần migration mới. FE chưa nối API trong bước này.

### 47. GET `/api/notifications` | Lấy toàn bộ thông báo theo user_id hiện tại

Không cần request body, userId hoặc tham số phân trang. BE lấy username từ tài khoản đã xác thực, nối users với notifications qua user_id để chỉ trả thông báo của tài khoản đó. Trả cả đã đọc và chưa đọc, sắp xếp createdAt giảm dần rồi id giảm dần. API không tự đánh dấu đã đọc. Mọi thông báo mới do BE tạo được lưu với `is_read = false` (response `read: false`); entity bảo đảm mặc định này khi insert, không thay đổi trạng thái của thông báo đã tồn tại.

```bash
curl http://localhost:8080/api/notifications --cookie "access_token=<token>"
```

**Response `200 OK`:**

```json
[
  {
    "id": 15,
    "type": "REQUEST_REJECTED",
    "title": "Yêu cầu tham gia lớp bị từ chối",
    "message": "Yêu cầu vào lớp Lớp Anh 12A5 của bạn đã bị từ chối",
    "referenceType": "CLASS",
    "referenceId": 3,
    "read": false,
    "createdAt": "2026-10-10T12:00:00"
  }
]
```

Không có thông báo trả `[]`. Thiếu hoặc cookie access_token không hợp lệ: `401 Unauthorized`. Không hỗ trợ lấy thông báo của tài khoản khác bằng cách truyền userId.

Dữ liệu được chọn thẳng vào DTO bằng một query, không tải entity user hoặc truy vấn từng thông báo; không có N+1. API trả toàn bộ nên kích thước response tăng theo số lượng thông báo.

**Test:** đăng nhập học sinh có thông báo từ chối, gọi GET và kiểm tra nội dung cùng referenceId; đăng nhập tài khoản khác để kiểm tra dữ liệu được tách theo user_id; tài khoản chưa có thông báo nhận [].

### 48. DELETE `/api/notifications/{notificationId}` | Xóa thông báo

Lấy notificationId từ field `id` của GET `/api/notifications`. Chỉ xóa thông báo của tài khoản đang đăng nhập; không xóa request, lớp hoặc dữ liệu tham chiếu. Không cần request body.

```bash
curl -X DELETE http://localhost:8080/api/notifications/15 --cookie "access_token=<token>"
```

Thành công: `204 No Content`, không có response body. Sau đó GET không còn thông báo đó. Xóa lại ID đã xóa: `404 Not Found`.

### 48a. DELETE `/api/notifications` | Xóa toàn bộ thông báo

Chỉ xóa các thông báo thuộc tài khoản đang đăng nhập; không xóa yêu cầu tham gia lớp hoặc dữ liệu tham chiếu. Không cần request body. Thành công trả `204 No Content`.

```bash
curl -X DELETE http://localhost:8080/api/notifications --cookie "access_token=<token>"
```

### 49. PATCH `/api/notifications/{notificationId}/read` | Đổi is_read

Request body bắt buộc có boolean `read`: `true` là đã đọc, `false` là chưa đọc. DB lưu vào cột `is_read`. Chỉ cập nhật thông báo của tài khoản đang đăng nhập. Không thay đổi createdAt; không tạo thông báo mới.

```bash
curl -X PATCH http://localhost:8080/api/notifications/15/read \
  --cookie "access_token=<token>" \
  -H "Content-Type: application/json" \
  -d '{"read":true}'
```

Thành công: `204 No Content`, không có response body. Gửi lại cùng trạng thái vẫn thành công; đổi thành `{"read":false}` để đánh dấu chưa đọc. GET sẽ phản ánh trạng thái mới.

**Lỗi chung hai API:** `401` nếu chưa đăng nhập/token không hợp lệ; `400` nếu notificationId không phải số nguyên dương; `404` nếu ID không tồn tại hoặc thuộc người khác. PATCH trả `400` nếu thiếu/null read, body thiếu hoặc sai định dạng. Truy vấn kiểm tra chủ sở hữu và mutation trong một câu lệnh DB, không có N+1 hoặc query đọc trước khi ghi.

**Test:** đăng nhập chủ thông báo, PATCH true rồi GET xác nhận read=true; PATCH false rồi GET xác nhận false; DELETE rồi GET xác nhận không còn. Tài khoản khác thử PATCH/DELETE cùng ID phải nhận 404 và dữ liệu không đổi. Thử PATCH `{}`/`{"read":null}` nhận 400. Không cần migration.

### GET `/api/users/me/student-dashboard` | Count lớp đang chờ duyệt

Response hiện có bổ sung field `pendingJoinClassCount` (số nguyên, không null). BE đếm requests với sender_id là học sinh đang đăng nhập, type JOIN_CLASS và status PENDING bằng một query COUNT; không tải danh sách request, không có N+1. APPROVED và request của học sinh khác không được tính; không có request phù hợp trả 0. Field này đếm số yêu cầu tham gia đang chờ, dựa trên quy tắc hiện tại mỗi học sinh chỉ có một yêu cầu PENDING cho một lớp.

Ví dụ response tài khoản chưa có dữ liệu khác:

```json
{
  "fullName": "Student",
  "classes": [],
  "pendingJoinClassCount": 2,
  "attendanceCount": 0,
  "attendedCount": 0,
  "attendanceRate": 0.0
}
```

```bash
curl http://localhost:8080/api/users/me/student-dashboard --cookie "access_token=<token>"
```

FE đọc response.pendingJoinClassCount để hiển thị Lớp đang chờ duyệt. API dashboard vẫn chỉ cho STUDENT; thiếu xác thực 401, sai role 403. Sau khi gửi yêu cầu/duyệt/từ chối cần tải lại dashboard để nhận count hiện tại. Không thêm endpoint hoặc migration. Phần bổ sung count không thay đổi logic thống kê điểm danh hiện có.

Test: học sinh có JOIN_CLASS/PENDING nhận count đúng; chuyển APPROVED hoặc reject xóa request thì count giảm; đăng nhập học sinh khác không tính request tài khoản trước; không có yêu cầu nhận 0.

### DELETE `/api/classes/{classroomId}/students` | Xóa toàn bộ học sinh và gửi thông báo

Nút Xóa toàn bộ ở StudentsTab đang gọi API này; giữ nguyên URL, method và không cần request body. Chỉ giáo viên sở hữu lớp được thực hiện. Thành công trả 204 No Content.

```bash
curl -X DELETE http://localhost:8080/api/classes/3/students --cookie "access_token=<token>"
```

BE xóa attempts và completion-cohort của học sinh thuộc lớp trong các assignment `ALL`/`CLASS` áp dụng cho lớp đó; target `STUDENT` có ngữ cảnh lớp này cũng bị xóa. Assignment, trạng thái đề và dữ liệu của học sinh khác được giữ nguyên. Sau đó BE xóa membership trong class_students, tạo một notification cho mỗi học sinh thực sự bị gỡ: type CLASS_REMOVED, title `Bạn đã bị xóa khỏi lớp`, message `Bạn đã bị xóa khỏi lớp <tên lớp>`, referenceType CLASS, referenceId classroomId, is_read=false. Tài khoản học sinh và lớp vẫn tồn tại.

Cùng transaction: lỗi cleanup, tạo thông báo hoặc lỗi xóa rollback toàn bộ. Một query khóa lớp và tải giáo viên để kiểm tra quyền, một bulk query cleanup exam theo cả lớp và danh sách thành viên hiện tại, sau đó một native SQL dùng DELETE RETURNING và INSERT SELECT để xóa membership và tạo thông báo theo lô; không tải danh sách học sinh và không có N+1. Lớp rỗng/gọi lại sau khi xóa hết vẫn trả 204, không tạo thêm thông báo.

400: classroomId không phải số nguyên dương. 401: chưa đăng nhập. 403: không phải giáo viên sở hữu lớp. 404: lớp không tồn tại. Không cần migration hoặc API notification bổ sung.

Test: lớp có N học sinh, giáo viên nhấn Xóa toàn bộ nhận 204; class_students không còn membership của lớp; có đúng N thông báo CLASS_REMOVED với đúng người nhận, tên lớp, read=false. Gọi lại không tạo thông báo mới. Giáo viên khác gọi 403, dữ liệu không đổi. Xóa một học sinh vẫn tạo một thông báo như trước.

**Lưu ý triển khai accept/reject:** detail đang được Hibernate quản lý phải được delete và flush trước khi delete request. Chỉ dựa vào ON DELETE CASCADE khi detail đã được load có thể gây TransientPropertyValueException. Thứ tự này đã được sửa cho cả PATCH approve/reject; URL, response 204 và transaction không đổi. DB cascade vẫn giữ làm ràng buộc dự phòng; không cần migration.

### Học sinh tự điểm danh qua POST /api/classes/{classroomId}/attendances

Với tài khoản STUDENT, body: {"attendanceCode":"mật khẩu","note":"lý do trễ (nếu cần)"}. BE lấy học sinh từ authentication và ngày/giờ theo Asia/Ho_Chi_Minh; không dùng studentId/status/date do học sinh gửi. Chỉ thành viên lớp ACTIVE được điểm danh, trong startTime–endTime và với mật khẩu đúng. Trước lateTime lưu PRESENT; từ lateTime lưu LATE và bắt buộc lý do tối đa 500 ký tự.

Nếu mật khẩu đúng nhưng trễ và chưa có lý do: 409 {"code":"LATE_REASON_REQUIRED","message":"Bạn đã đi trễ buổi này, hãy nhập lý do trễ."}, chưa lưu điểm danh. Gửi lại cùng POST với note; BE kiểm tra lại toàn bộ điều kiện. Thành công 201 trả danh sách AttendanceResponse để FE cập nhật bảng/count. Điểm danh trùng vẫn bị từ chối. Luồng nhập danh sách điểm danh của giáo viên giữ body date/students cũ.

#### Lớp ngữ cảnh khi giao riêng STUDENT (POST/PUT đề thi)

Reuse POST `/api/exams` và PUT `/api/exams/{examId}`, không thêm endpoint. `assignment.classId` là field tùy chọn, số nguyên dương, chỉ dùng khi assignmentType=STUDENT. Đây là lớp ngữ cảnh chung cho tất cả studentIds trong lần giao này; classIds vẫn phải rỗng vì không giao cho cả lớp.

```json
{
  "assignmentType": "STUDENT",
  "classIds": [],
  "studentIds": [21, 22],
  "classId": 3,
  "scoreVisibility": "NEVER",
  "answerVisibility": "NEVER",
  "hideCorrectAnswerOnWrong": false,
  "openTime": null,
  "closeTime": null
}
```

Đây là phần assignment của POST; PUT thêm id của assignment và vẫn gửi đầy đủ basicInfo/revision theo contract hiện có. BE validate lớp tồn tại, ACTIVE, thuộc giáo viên; tất cả học sinh phải ACTIVE, có role STUDENT và thuộc lớp ngữ cảnh. Membership được kiểm tra bằng một query theo lô, không truy vấn từng học sinh. Không truyền/null classId thì giao riêng không gắn lớp; validation quyền nhận đề hiện có vẫn áp dụng.

POST lưu class_id trên từng exam_assignment_students. PUT cập nhật ngữ cảnh cả học sinh đã có và học sinh mới; gửi classId=null hoặc bỏ field sẽ xóa ngữ cảnh của những học sinh còn được giao vì PUT thay thế cấu hình đầy đủ. Không đổi quyền nhận đề: vẫn dựa vào student_id, không mở đề cho cả lớp.

GET `/api/exams/{examId}/configuration` và GET detail bổ sung `assignments[].studentClasses`, ví dụ `[{"studentId":21,"classId":3},{"studentId":22,"classId":3}]`. studentIds cũ giữ nguyên; dữ liệu cũ trả classId=null. Khi sửa form có ngữ cảnh chung, FE lấy classId từ studentClasses và gửi lại trong assignment.classId để giữ lớp ngữ cảnh. GET chỉ đọc ID của lazy classroom, không tải tên lớp hay thêm query từng học sinh.

Validation trả 400 với field assignment.classId hoặc assignment.studentIds. Test POST STUDENT với lớp hợp lệ, kiểm tra class_id DB và GET; PUT giữ studentIds nhưng đổi classId rồi kiểm tra cập nhật; PUT null kiểm tra xóa ngữ cảnh; lớp khác giáo viên/lớp ARCHIVED/học sinh không thuộc lớp phải bị từ chối trước khi ghi. V55 cần đã được áp dụng. Chưa thêm API danh sách đề dành cho học sinh ở bước này.

### 50. GET `/api/users/me/exams` | Danh sách bài thi của học sinh

Xác thực bằng cookie access_token. Chỉ STUDENT có tài khoản ACTIVE được gọi (sai role/status: 403). Không nhận userId từ FE. Một card là một assignmentId; cùng đề giao nhiều lần với lịch khác nhau vẫn là các card riêng. Không trả section/question/answer/media hay điểm/đáp án chuẩn.

Quyền dùng chung cho danh sách, thống kê và GET assignment detail:

- ALL động: học sinh hiện đang tham gia ít nhất một lớp ACTIVE thuộc giáo viên sở hữu đề. Không cần target trong exam_assignment_classes. Học sinh mới gia nhập nhận đề, rời hết lớp phù hợp thì không thấy assignment trong danh sách này nữa.
- CLASS: học sinh hiện thuộc ít nhất một lớp ACTIVE được liên kết với assignment.
- STUDENT: có exam_assignment_students gắn với học sinh. class_id chỉ là ngữ cảnh hiển thị, không điều kiện thu hồi quyền khi rời lớp. class_id=null thì classes=[].
- Đề DRAFT hoặc assignment DRAFT không được trả. Đề/assignment CLOSED vẫn có thể hiển thị metadata nhưng không cho bắt đầu/tiếp tục. GET không tự xuất bản đề hay đổi status assignment.

| Query | Mặc định | Ý nghĩa |
|---|---|---|
| page | 0 | >=0 |
| size | 20 | 1..100 |
| q | rỗng | Tìm tên/mã không phân biệt hoa thường; tối đa 255 ký tự; ký tự %/_ được xem là ký tự thường |
| classId | không lọc | ID lớp >0; STUDENT lọc lớp ngữ cảnh, ALL/CLASS lọc lớp phù hợp học sinh đang tham gia |
| date | không lọc | YYYY-MM-DD, ngày openTime; openTime=null không khớp bộ lọc ngày |
| sort | newest | newest/oldest theo createdAt assignment, opening theo openTime tăng dần (null cuối); có ID làm tie-break |

```bash
curl "http://localhost:8080/api/users/me/exams?page=0&size=20&sort=newest" --cookie "access_token=<token>"
```

Ví dụ response 200:

```json
{
  "items": [
    {
      "assignmentId": 12,
      "examId": 5,
      "title": "Kiểm tra Toán 12",
      "code": "EX-11-ABCDEF",
      "description": "Kiểm tra chương 1",
      "assignmentType": "STUDENT",
      "classes": [{"id": 3, "name": "Lớp Toán 12A1"}],
      "openTime": null,
      "closeTime": null,
      "timeLimit": 45,
      "maxAttempts": 2,
      "attemptsUsed": 0,
      "attemptId": null,
      "attemptStatus": "NOT_STARTED",
      "canStart": true,
      "canResume": false,
      "blockedReason": null
    }
  ],
  "page": 0,
  "size": 20,
  "totalElements": 1,
  "stats": {"completedCount": 0, "notStartedCount": 1, "pendingGradingCount": 0}
}
```

Ví dụ canStart=true chỉ khi exam PUBLISHED và assignment OPEN, hoặc SCHEDULED đã đến openTime. FE hiển thị nhãn `(giao riêng cho bạn)` cạnh lớp khi assignmentType=STUDENT; không có lớp thì ghi Giao riêng cho bạn. ALL/CLASS có thể có nhiều lớp khớp nhưng mỗi assignment chỉ một item.

Stats tính trên toàn bộ assignment đủ quyền, không phụ thuộc trang/tìm kiếm/bộ lọc: completedCount=GRADED; pendingGradingCount=SUBMITTED; notStartedCount=chưa có attempt hoặc NOT_STARTED. IN_PROGRESS không thuộc ba ô đó; item có trạng thái Đang làm và nút tiếp tục. Stats theo assignment và lượt cuối, không đếm số lần thi; API student-exam-count cũ giữ contract riêng (đếm distinct exam đã nộp/chấm).

Query sai định dạng/phạm vi trả 400. Thiếu cookie hợp lệ bị chặn bởi security. Không có assignment trả items=[] và stats/count tương ứng; trang vượt dữ liệu vẫn trả totalElements thật. Projection metadata + EXISTS không nhân bản item. Một query user, một query trang, một query lớp theo lô (bỏ nếu trang rỗng), một query total có filter, một query aggregate stats; số query không tăng theo số card. Đọc trong REPEATABLE_READ để trang/count/stats nhất quán.

### 51. GET `/api/exam-assignments/{assignmentId}` | Thông tin trước khi thi

```bash
curl http://localhost:8080/api/exam-assignments/12 --cookie "access_token=<token>"
```

Response 200 có cùng các field như một item ở mục 50, không wrapper items/stats. Dùng assignmentId lấy từ danh sách, không phải examId. Metadata chưa gồm nội dung thi; GET không tạo/reset attempt, không tăng attempt_count và không xóa câu trả lời cũ. Không tồn tại/không đủ quyền/DRAFT trả 404; ID không dương trả 400; sai role/tài khoản không ACTIVE trả 403. Query access dùng cùng predicate với danh sách.

Cấu hình hiệu lực lấy assignment.timeLimit/maxAttempts nếu có, nếu null kế thừa exam. maxAttempts=0 là không giới hạn. attemptStatus/attemptsUsed/attemptId chỉ đọc bản ghi hiện có (mỗi assignment/student một dòng, lượt cuối).

canStart=true khi còn quyền, cấu hình hợp lệ, exam PUBLISHED, assignment OPEN hoặc SCHEDULED đã mở, chưa đến closeTime, chưa đạt số lượt và không IN_PROGRESS. canResume=true khi IN_PROGRESS còn trong giờ mở/đóng và chưa hết startedAt+timeLimit; không tăng lượt khi tiếp tục. closeTime và hạn làm bài là mốc kết thúc loại trừ (đúng mốc đã hết giờ). Giờ tính theo Asia/Ho_Chi_Minh, các timestamp trả định dạng local như API hiện có.

blockedReason: null, NOT_OPEN_YET, CLOSED, ATTEMPT_LIMIT_REACHED, TIME_EXPIRED, INVALID_CONFIGURATION. canStart/canResume chỉ phục vụ UI; API bắt đầu/nộp bài phải kiểm tra lại các điều kiện trong transaction khi được triển khai.

**Chuẩn bị và test:** restart BE áp dụng V56 index class_students(student_id,class_id), V55 cần đã chạy. Đăng nhập STUDENT ACTIVE; dùng dữ liệu exam PUBLISHED và assignment OPEN/SCHEDULED/CLOSED có sẵn để test, hai GET không tự đổi DRAFT thành công bố. Kiểm tra ALL động theo membership ACTIVE giáo viên, CLASS đúng lớp, STUDENT giao riêng kể cả không có lớp; học sinh khác không thấy đề không được giao; một assignment khớp nhiều lớp không trùng. Thử q/classId/date/page/sort, đối chiếu count và lớp ngữ cảnh. Detail không có đáp án/câu hỏi. IN_PROGRESS hiển thị tiếp tục, đủ lượt không cho bắt đầu mới, maxAttempts=0 không giới hạn. SQL chưa được chạy trên DB thật trong quá trình kiểm tra local.

### 52. PATCH `/api/exams/{examId}/publish` | Xuất bản đề thi

Không cần request body. Dùng examId từ GET `/api/exams`. Đăng nhập bằng cookie access_token, chỉ giáo viên ACTIVE sở hữu đề được xuất bản. Nút Xuất bản trên danh sách giáo viên đã nối API qua service và TanStack mutation; giữ trạng thái đang gửi, cập nhật cache danh sách/invalidate cấu hình và detail khi thành công. Đưa về nháp dùng endpoint riêng ở mục 53.

```bash
curl -X PATCH http://localhost:8080/api/exams/5/publish --cookie "access_token=<token>"
```

Response 200 ví dụ:

```json
{
  "id": 5,
  "code": "EX-11-ABCDEF",
  "status": "PUBLISHED",
  "revision": 3,
  "updatedAt": "2026-10-13T18:00:00",
  "assignments": [{"id": 12, "status": "OPEN"}]
}
```

BE khóa exam (cùng khóa PUT/xóa đề), kiểm tra DRAFT chưa có lượt thi và ít nhất một assignment DRAFT. Reuse batch loader GET detail và validator cấu trúc để kiểm tra basicInfo, nội dung section/question/answer/options/scoring rules, registry media ATTACHED, tổng điểm câu/section/đề, cấu hình assignment/threshold. Target được kiểm tra lại theo lô: lớp ACTIVE thuộc giáo viên, học sinh STUDENT ACTIVE thuộc phạm vi giáo viên, lớp ngữ cảnh giao riêng vẫn có học sinh. ALL giữ phạm vi động, không sinh target lớp/học sinh. Không claim media TEMP mới, không upload/download file hoặc gọi API FE khác.

Sau khi toàn bộ validation pass, trong cùng transaction:

- exams.status -> PUBLISHED.
- Mỗi assignment: openTime ở tương lai -> SCHEDULED; openTime null hoặc đã tới giờ -> OPEN.
- closeTime nếu có phải ở tương lai; closeTime<=thời điểm xuất bản bị từ chối, không xuất bản một phần.
- Giữ timeLimit/maxAttempts, target, cấu hình xem điểm/đáp án và lịch đã lưu; tăng revision của exam khi flush.

Nếu đã PUBLISHED, gọi lại trả 200 với trạng thái hiện tại, không reset lịch/assignment hoặc tạo bản ghi mới. Đề CLOSED không được xuất bản lại. SQL lỗi thì rollback toàn bộ. Query đọc cây và target theo lô, không truy vấn mỗi câu hỏi/học sinh/assignment. Response chỉ metadata nhỏ, không trả toàn bộ nội dung.

Lỗi: 400 ID không dương hoặc validationErrors theo field; 401 thiếu xác thực theo security; 403 giáo viên không ACTIVE/sai role; 404 đề không tồn tại hoặc không thuộc giáo viên; 409 đề CLOSED, draft đã có lượt làm hoặc assignment không còn DRAFT; media sai registry có thể trả 409 từ detail loader.

Test: restart BE, đăng nhập chủ đề DRAFT hoàn chỉnh, gọi PATCH nhận 200/PUBLISHED; kiểm tra assignment OPEN nếu không đặt lịch, SCHEDULED nếu lịch mở tương lai. Đăng nhập học sinh đủ quyền gọi GET `/api/users/me/exams` thấy đề mới; OPEN và trong hạn cho canStart, SCHEDULED chưa mở cho NOT_OPEN_YET. Gọi PATCH lại không sinh assignment mới, không mở lại assignment CLOSED. Kiểm tra target lớp/học sinh đã mất quyền hoặc closeTime quá khứ bị từ chối và trạng thái vẫn DRAFT. Không cần migration mới; chưa triển khai bắt đầu/nộp bài ở bước này.

### 53. PATCH `/api/exams/{examId}/unpublish` | Về nháp

Reuse ExamController, ExamPublishService, PublishExamResponse và mutation/cache quản lý đề. Không cần request body. Đăng nhập giáo viên ACTIVE sở hữu đề. Nút Về nháp hiển thị cho PUBLISHED, gọi một PATCH; vô hiệu hóa nút đổi trạng thái trong lúc chờ, cập nhật cache/invalidate cấu hình và detail sau thành công. Không xóa nội dung hoặc tạo lại assignment.

```bash
curl -X PATCH http://localhost:8080/api/exams/5/unpublish --cookie "access_token=<token>"
```

Response 200 cùng format publish, ví dụ:

```json
{
  "id": 5,
  "code": "EX-11-ABCDEF",
  "status": "DRAFT",
  "revision": 4,
  "updatedAt": "2026-10-13T18:00:00",
  "assignments": [{"id": 12, "status": "DRAFT"}]
}
```

BE khóa exam cùng cách publish/PUT/delete, kiểm tra chưa có bất kỳ dòng exam_attempts nào của đề (kể cả NOT_STARTED). Đề và mọi assignment chuyển DRAFT trong cùng transaction. Giữ toàn bộ nội dung, media, target, lớp ngữ cảnh, lịch mở/đóng và cấu hình điểm/đáp án. Học sinh không còn thấy đề qua GET list/detail vì chúng loại DRAFT. Giáo viên có thể sửa rồi publish lại; publish vẫn validate target và lịch tại thời điểm xuất bản lại.

Đề đã DRAFT và các assignment đều DRAFT: gọi lại trả 200, không ghi lại hoặc tăng revision. Đề CLOSED không được đưa về nháp. Lỗi DB rollback toàn bộ. Không tải cây nội dung hay query từng học sinh; một query khóa đề, một EXISTS attempt, một query assignment và flush các thay đổi. Không cần migration.

Lỗi: 400 examId không dương; 403 sai role/tài khoản giáo viên không ACTIVE; 404 không có đề hoặc không thuộc giáo viên; 409 đề CLOSED hoặc đã có lượt thi. Thiếu cookie hợp lệ bị security từ chối.

Test: publish đề chưa có lượt thi, nhấn Về nháp nhận 200; exams/assignments đều DRAFT, nội dung/target giữ nguyên; GET học sinh không còn đề. Mở chỉnh sửa cấu hình rồi xuất bản lại. Gọi unpublish lại khi đã nháp không đổi dữ liệu. Đề có attempt phải 409 và trạng thái không đổi. Chưa chạy kiểm chứng transaction trên DB thật trong quá trình kiểm tra local.

## Trang thông tin điểm số của học sinh

`GET /api/users/me/grades` chỉ trả bài đã chấm khi `score_visibility` cho phép xem: `AFTER_SUBMIT` hiển thị sau khi nộp; `AFTER_EXAM` chỉ sau khi `results_released_at` được ghi nhận khi toàn bộ nhóm thi đã hoàn tất; `NEVER` không trả bài đã chấm ở trang điểm số. Các bài `SUBMITTED` đang chờ chấm vẫn có thể xuất hiện như tiến độ nhưng không kèm điểm. Điểm chưa được công bố không được đưa vào danh sách, thống kê, biểu đồ hoặc tùy chọn lọc.

## API bài làm học sinh — attempt runtime

### Kết quả và tổng quan điểm một học sinh trong lớp (giáo viên)

```http
GET /api/classes/{classId}/students/{studentId}/exam-results?page=0&size=10
```

Cookie đăng nhập hiện có; chỉ TEACHER ACTIVE là chủ lớp, học sinh phải có membership hiện tại trong lớp và role STUDENT. Sai role/tài khoản bị 403; không có lớp/quyền/membership trả 404. classId/studentId > 0; page >= 0, size 1..100, mặc định 0/10; vi phạm trả 400. Không nhận teacherId từ client.

Một response phục vụ cả ô Kết quả học tập và Tổng quan điểm số:

```json
{
  "classId":31,"studentId":21,"page":0,"size":10,"totalElements":8,
  "items":[{
    "assignmentId":12,"examId":5,"title":"Kiểm tra chương 1","code":"EX-5",
    "assignmentType":"CLASS","attemptId":10,"attemptNumber":1,"status":"GRADED",
    "maxScore":20,"totalScore":15,"scoreOnTen":7.5,"isFinal":true,
    "submittedAt":"2026-10-14T10:30:00+07:00","durationSeconds":1800,"teacherComment":"Làm tốt"
  }],
  "summary":{"total":8,"notStarted":2,"inProgress":1,"submitted":5,"pendingGrading":2,"graded":3,
    "averageScoreOnTen":7.5,"highestScoreOnTen":9,"lowestScoreOnTen":6}
}
```

Một item cho một assignment, chỉ lượt cuối theo schema hiện tại. Sắp xếp assignment.created_at giảm, assignmentId giảm; không trả lịch sử các lượt. totalElements/summary tính trên toàn tập, không chỉ trang hiện tại. Trang vượt phạm vi trả items=[] nhưng summary vẫn đầy đủ. Chưa có attempt: attemptId/totalScore/scoreOnTen/submittedAt/durationSeconds/teacherComment=null, attemptNumber=0, status=NOT_STARTED, isFinal=false. Giáo viên mở bài bằng GET /api/exam-attempts/{attemptId}/result hiện có; không gọi GET result cho từng item để dựng trang.

Phạm vi: chỉ assignment không còn DRAFT do giáo viên chủ lớp tạo và gắn rõ với lớp đang xem: CLASS phải target đúng classId; STUDENT phải target đúng studentId và lớp ngữ cảnh s.class_id=classId. ALL áp dụng cho nhiều lớp nên không được tính vào thống kê lớp cụ thể; có thể hiển thị trong trang hồ sơ học sinh toàn cục. CLASS tại lớp đã archive chỉ giữ item đã có attempt; không tạo thêm bài chưa làm cho lớp archive. STUDENT legacy thiếu class_id không được gán đoán sang lớp này. Đây là dữ liệu giáo viên, không áp dụng chính sách ẩn điểm của học sinh. Quyền truy cập và phạm vi dựa cấu trúc hiện tại, không phục dựng lịch sử lớp/target đã xóa.

submitted = SUBMITTED + GRADED; pendingGrading = SUBMITTED; graded = GRADED. Chỉ GRADED và maxScore>0 được dùng cho thống kê điểm: scoreOnTen = totalScore/maxScore*10, làm tròn 2 số lẻ. Điểm trung bình lấy trung bình các điểm quy đổi chưa làm tròn, mỗi assignment trọng số bằng nhau; không cộng các điểm thô khác thang. SUBMITTED có thể trả totalScore tạm thời nhưng scoreOnTen=null/isFinal=false; FE cần hiện chờ chấm. Chưa có điểm hợp lệ thì ba thống kê điểm là null, không phải 0. Điểm 0 đã chấm hợp lệ vẫn tham gia trung bình.

Một request FE; BE có một query tìm tài khoản, một EXISTS kiểm tra chủ lớp/membership, hai query dữ liệu (trang + tổng hợp). Không đọc cây đề, không SELECT từng assignment/câu hỏi, không ghi attempt, không migration/service mới. Checklist sau restart: teacher sai chủ, HS ngoài lớp; ALL/CLASS/STUDENT và target lớp khác; đề DRAFT; chưa làm; bài chờ chấm; bài 15/20 quy đổi 7.50; trang rỗng; đối chiếu summary trên DB thật. Kiểm tra tự động hiện dùng unit/JDBC stub, chưa thay thế SQL/HTTP integration PostgreSQL.

### Màn hình giáo viên xem phân công và bài làm

Reuse 2 GET khi mở màn hình: `/api/exams/{examId}/configuration` lấy thông tin đề/assignment, sau đó `/api/exam-assignments/{assignmentId}/attempts` lấy trang bài làm của assignment đang chọn. Chỉ gọi `/api/exam-attempts/{attemptId}/result` khi mở một bài cụ thể, không gọi cho từng thẻ học sinh.

Configuration bổ sung `createdAt` (LocalDateTime theo convention hiện có), `creator: {id, fullName, avatarUrl}` và `assignments[].classrooms: [{id, name, code}]`. Giữ nguyên classIds/studentIds/studentClasses cũ. CLASS trả lớp được chọn; STUDENT trả các lớp ngữ cảnh được lưu; ALL trả các lớp ACTIVE hiện tại của chủ đề (động, không snapshot). Một query projection đọc lớp cho toàn bộ assignment, không lazy-load từng classroom. Creator dùng teacher đã fetch cùng exam, avatarUrl được resolve qua StorageService hiện có.

Danh sách bài làm:

`classId` tùy chọn, số dương: bỏ để xem toàn phân công; gửi để danh sách/count/stats cùng phạm vi lớp. BE kiểm tra lớp thuộc giáo viên chủ đề và đúng target: ALL là lớp ACTIVE của giáo viên, CLASS có trong target classes, STUDENT có lớp ngữ cảnh đã lưu. Sai phạm vi trả 404, ID không dương trả 400; không được dùng classId lớp khác để xem học sinh. ALL/CLASS lọc thành viên hiện tại của lớp; STUDENT lọc đúng s.class_id được lưu, không thay thế bằng membership lớp khác. Assignment STUDENT legacy không có ngữ cảnh không xuất hiện ở lớp cụ thể nhưng vẫn xem được ở toàn phân công.

Người nhận chưa bắt đầu được tính theo quyền hiện tại: user STUDENT ACTIVE và predicate ALL/CLASS/STUDENT dùng chung với API nhận đề. Học sinh mới vào lớp ALL/CLASS tự xuất hiện. Không nhân bản học sinh khi thuộc nhiều lớp vì dùng EXISTS. Bài đã có được giữ ở danh sách toàn assignment ngay cả khi học sinh mất membership hoặc không ACTIVE; trong danh sách lớp ALL/CLASS chỉ hiện nếu còn membership lớp đó (không có snapshot lớp lúc thi). Không ghi thêm attempt chỉ vì giáo viên mở danh sách. Đây là danh sách quản trị nên xem được cả phân công đề DRAFT, không phụ thuộc trạng thái xuất bản.

Chưa có attempt: `attemptId=null`, `attemptNumber=0`, `status=NOT_STARTED`, `tabSwitchCount=0`, `totalScore=null`, `startedAt/submittedAt/durationSeconds/teacherComment/revision=null`, `isFinal=false`. FE dùng studentId làm key và vô hiệu nút xem/chấm/nhận xét nếu chưa có attemptId. Dòng NOT_STARTED có sẵn từ dữ liệu cũ vẫn có attemptId/revision nhưng chưa được chấm/nhận xét; luôn kiểm tra status.

```text
GET /api/exam-assignments/12/attempts?classId=21&page=0&size=20&q=Nguyen&status=SUBMITTED&sort=newest
```

page >= 0, size 1..100; status không bắt buộc nhận enum NOT_STARTED/IN_PROGRESS/SUBMITTED/GRADED. q không bắt buộc, trim, tối đa 200 ký tự, tìm không phân biệt hoa/thường theo tên, mã HS hoặc email; `%`, `_`, `!` được escape thành ký tự literal. Không tự bỏ dấu tiếng Việt. sort gồm newest (mặc định, updatedAt giảm), oldest (updatedAt tăng), name (tên tăng), score_desc, score_asc; luôn có studentId để ổn định thứ tự; timestamp/điểm null xếp cuối. Sort ngoài danh sách bị 400, không nối SQL do client gửi.

Response ví dụ:

```json
{
  "items":[{
    "attemptId":10,"studentId":21,"fullName":"Nguyễn Văn A","attemptNumber":2,
    "status":"GRADED","tabSwitchCount":1,"totalScore":8.5,
    "avatarUrl":"http://localhost:8080/uploads/avatars/student.png",
    "studentCode":"ST-21","email":"student@example.com",
    "startedAt":"2026-10-14T10:00:00+07:00","submittedAt":"2026-10-14T10:30:00+07:00",
    "durationSeconds":1800,"teacherComment":"Làm tốt","isFinal":true,"revision":7
  }],
  "page":0,"size":20,"totalElements":1,
  "stats":{"total":8,"notStarted":1,"inProgress":2,"submitted":5,"pendingGrading":3,"graded":2}
}
```

totalElements là số dòng khớp q/status cho phân trang. stats là thống kê trong phạm vi assignment/classId, không đổi theo q/status: submitted = SUBMITTED + GRADED (tổng bài đã nộp), pendingGrading = SUBMITTED (đang chờ chấm), graded = GRADED. Danh sách gồm người đang được giao và các bài đã có, LEFT JOIN exam_attempts; notStarted tính cả học sinh chưa có dòng attempt. isFinal chỉ true khi GRADED; điểm của SUBMITTED có thể còn tạm thời, IN_PROGRESS không nên hiển thị như điểm đã chấm. Chỉ giữ lượt cuối mỗi HS; attemptNumber là số lượt đã dùng, không trả lịch sử từng lượt. Trang vượt phạm vi vẫn trả items=[] cùng totalElements/stats. Hai query dữ liệu (trang + tổng hợp), ngoài query kiểm tra tài khoản/chủ assignment; không đọc đáp án/cây đề khi dựng danh sách.

PATCH grades cho phép chỉ sửa nhận xét (vẫn cần attemptNumber/revision mới nhất từ list hoặc result):

```json
{"attemptNumber":2,"revision":7,"teacherComment":"Cần trình bày rõ hơn"}
```

grades được bỏ hoặc []; teacherComment phải khác null cho nhánh chỉ nhận xét. Chuỗi trắng xóa nhận xét; body không có cả điểm lẫn nhận xét bị 400. Chỉ bài đã nộp, đúng giáo viên sở hữu được sửa; lượt/revision cũ bị 409. Nhánh nhận xét không ghi lại đáp án/điểm hoặc đổi trạng thái chấm, nhưng response vẫn là result đầy đủ của giáo viên theo contract cũ. Nhánh gửi điểm tự luận giữ validation/chấm lại hiện có; teacherComment=null giữ nhận xét cũ. FE dùng revision mới từ response sau mỗi PATCH.

Không thêm endpoint/migration/FE trong thay đổi này. Kiểm tra PostgreSQL thật sau restart: creator/tên lớp ALL/CLASS/STUDENT, tìm q chứa wildcard, trang rỗng, từng sort/status, stats không đổi theo bộ lọc; nhận xét riêng không đổi điểm/status, sai chủ/lượt/revision bị chặn.

### Giải thích câu hỏi (V58)

`questions.explanation` là TEXT nullable, lời giải chung của một câu hỏi (không phải từng nhóm answers). Tái sử dụng POST `/api/exams` và PUT `/api/exams/{examId}/content`: gửi `sections[].questions[].explanation` là chuỗi tối đa 20000 ký tự. BE trim hai đầu, giữ xuống dòng bên trong; null/chuỗi trắng lưu null. PUT content là thay thế nội dung đầy đủ: bỏ field explanation cũng xóa lời giải, nên FE cần giữ/gửi lại field từ GET khi sửa đề. Payload cũ không có field vẫn hợp lệ.

GET `/api/exams/{examId}` của giáo viên trả explanation trong từng question. GET configuration chỉ chứa cấu hình, không chứa nội dung/lời giải. Publish tái dùng validation gồm giới hạn explanation; không thêm endpoint. Ví dụ một phần question trong body tạo/sửa (giữ các field bắt buộc còn lại):

```json
{"content":"Tính 2 + 3","explanation":"Cộng 2 và 3 được 5.","points":1,"answers":[]}
```

Ví dụ trên chỉ minh họa field, answers thực tế vẫn phải có nhóm đáp án hợp lệ. Start/resume/GET bài đang thi luôn trả explanation=null. Trong submit/result, explanation chỉ trả bên trong result.sections[].questions[] khi answersVisible=true, theo NEVER/AFTER_SUBMIT/AFTER_EXAM/AFTER_SCORE hiện có. Nếu hideCorrectAnswerOnWrong=true, giải thích cấp câu bị ẩn khi có bất kỳ nhóm nào sai hoặc chưa được xác định đúng. Giáo viên chủ đề được xem đầy đủ. Không thêm SELECT hay query từng câu; dùng cột từ batch loader questions hiện có. Chấm điểm và maxScore không bị ảnh hưởng.

V58 chỉ thêm cột nullable, dữ liệu cũ có explanation=null; chưa được agent chạy migration. Phần này mới triển khai BE, chưa thêm ô nhập hoặc mapping field giải thích trên FE. Sau khi rebuild/restart, kiểm tra POST/PUT → GET giữ lời giải, xóa bằng null, từ chối hơn 20000 ký tự, và xác nhận lời giải không lộ trước khi được xem đáp án.

Các endpoint dưới đây dùng cookie đăng nhập hiện có. BE lấy học sinh/giáo viên từ phiên đăng nhập, không nhận userId tùy ý. Reuse API danh sách đề và GET `/api/exam-assignments/{assignmentId}` để lấy thông tin trước khi bắt đầu. FE bài làm chưa được nối trong thay đổi BE này.

| Method | Endpoint | Công dụng |
| --- | --- | --- |
| POST | `/api/exam-assignments/{assignmentId}/attempts` | Học sinh bắt đầu hoặc tiếp tục |
| GET | `/api/exam-attempts/{attemptId}` | Học sinh tải lại bài đang làm |
| PUT | `/api/exam-attempts/{attemptId}/answers` | Lưu toàn bộ snapshot đáp án + sự kiện |
| POST | `/api/exam-attempts/{attemptId}/submit` | Lưu cuối, chấm, nộp và trả kết quả |
| GET | `/api/exam-attempts/{attemptId}/result` | Học sinh xem kết quả được phép; giáo viên chủ đề xem đầy đủ |
| GET | `/api/exam-assignments/{assignmentId}/attempts?page=0&size=20&status=SUBMITTED` | Giáo viên xem danh sách bài; status không bắt buộc |
| PATCH | `/api/exam-attempts/{attemptId}/grades` | Giáo viên chấm nhiều nhóm tự luận trong một request |

### Bắt đầu / tiếp tục

Body POST start:

```json
{"requestId":"79fdc641-d380-44b5-aef9-38780949336c","expectedAttemptCount":0}
```

`expectedAttemptCount` lấy từ số lượt đã dùng trong API danh sách/detail. Tạo UUID một lần cho thao tác bắt đầu; retry giữ cùng UUID, làm lại tạo UUID mới. Cùng UUID trả lượt hiện tại, không reset. Lượt IN_PROGRESS được tiếp tục, không tăng số lượt và không reset giờ. Khi làm lại, BE kiểm tra quyền ALL/CLASS/STUDENT, giờ mở/đóng, trạng thái và maxAttempts rồi tăng attemptNumber, xóa đáp án/điểm/sự kiện cũ. Chỉ giữ lượt cuối cùng cho mỗi assignment/học sinh.

Response start/GET gồm `attemptId`, `assignmentId`, `attemptNumber`, `revision`, `status`, `serverTime`, `deadline`, `tabSwitchCount`, `exam`, `sections`, `answers`, `result`. Thời gian có offset +07:00. Deadline do BE tính từ thời gian bắt đầu + thời lượng hiệu lực, giới hạn bởi closeTime. Cây sections chứa paragraph, media, questions và các nhóm answers/options; không chứa isCorrect, correctAnswerText hay scoring rules. SHORT_ANSWER.content là null vì nội dung này có thể chứa đáp án. Khi đã nộp, sections/answers cấp ngoài rỗng và dữ liệu được phép xem nằm trong result.

### Lưu đáp án và nộp bài

PUT answers và POST submit dùng cùng body. ID minh họa dưới đây phải thay bằng ID nhóm/options từ response bài làm, không dùng index lựa chọn hay questionId thay answerId:

```json
{
  "attemptNumber":1,
  "revision":2,
  "answers":[
    {"answerId":101,"selectedOptionIds":[501]},
    {"answerId":102,"booleanAnswers":[{"optionId":502,"value":false}]},
    {"answerId":103,"text":"Nội dung trả lời"}
  ],
  "events":[{"eventId":"d4850fe8-f8ec-45f3-af04-845605be54ba","type":"TAB_HIDDEN"}]
}
```

Đây là **snapshot đầy đủ**, nhóm bị bỏ khỏi answers được xóa; answers=[] xóa toàn bộ lựa chọn. Nhóm chọn đáp án dùng selectedOptionIds; TRUE_FALSE dùng booleanAnswers (false khác bỏ trống); SHORT_ANSWER/ESSAY dùng text. Autosave trả trạng thái/revision mới, không tải lại cây đề. FE gửi tuần tự các lần lưu, dùng revision mới nhất; nếu 409, GET lại trước khi giải quyết xung đột. Không gửi một request cho mỗi câu.

Nút nộp chỉ cần một POST submit chứa snapshot cuối và events còn chờ; không cần PUT rồi GET result. BE lưu/chấm trong transaction. Retry nộp cùng attemptNumber đã hoàn tất trả kết quả hiện tại, không ghi lại. Request thuộc lượt cũ bị 409. Quá deadline: BE bỏ qua đáp án/sự kiện mới và chấm snapshot đã lưu; PUT quá hạn trả 200 trạng thái kết thúc, POST trả kết quả đã chấm. Cutoff lấy giờ BE khi service nhận thao tác, không lấy giờ máy học sinh.

Chấm SINGLE/MULTIPLE theo tập lựa chọn đúng hoàn toàn. TRUE_FALSE theo PER_ANSWER hoặc CORRECT_COUNT cấu hình; bỏ trống không được coi là false. SHORT_ANSWER chuẩn hóa Unicode NFC, trim và case sensitivity theo cấu hình. Tự luận có nội dung chờ giáo viên; tự luận trống tự động 0. Hoàn tất tự động: GRADED/isFinal=true; còn tự luận: SUBMITTED/isFinal=false, điểm được phép hiển thị là điểm tạm thời.

### Kết quả và chấm tự luận

GET result/POST submit trả `attemptId`, `attemptNumber`, `revision`, `submittedAt`, `durationSeconds`, `status`, `scoreVisible`, `answersVisible`, `isFinal`, `autoScore`, `manualScore`, `totalScore`, `teacherComment`, `sectionScores`, `sections`, `answers`, `review`, `tabSwitchCount`, `events`.

BE áp dụng NEVER/AFTER_SUBMIT/AFTER_EXAM cho điểm; đáp án thêm AFTER_SCORE (chỉ GRADED và đạt ngưỡng). Điểm chưa được xem là null, sectionScores rỗng; đề/đáp án/review chỉ trả khi được phép. hideCorrectAnswerOnWrong che khóa đáp án của nhóm sai. Teacher chủ đề xem đầy đủ và tối đa 1000 sự kiện gần nhất. Học sinh khác/giáo viên khác không xem được. Lượt đang làm được hoàn tất nếu học sinh mất membership; bắt đầu lượt mới phải kiểm tra lại quyền.

GET danh sách giáo viên trả `items`, `page`, `size`, `totalElements`; item gồm attemptId/studentId/fullName/attemptNumber/status/tabSwitchCount/totalScore. page >= 0, size 1..100. Mỗi học sinh một lượt cuối, không có lịch sử từng đợt.

PATCH grades:

```json
{"attemptNumber":1,"revision":3,"grades":[{"answerId":103,"score":1.50}],"teacherComment":"Cần giải thích rõ hơn"}
```

Chỉ nhận ESSAY có nội dung, thuộc bài đã nộp, không trùng và điểm 0..points của nhóm. BE giữ điểm thủ công các nhóm khác, tính lại câu/phần/tổng điểm, chuyển GRADED khi chấm đủ và trả kết quả mới. teacherComment=null giữ nhận xét, chuỗi trắng xóa nhận xét. Không nhận điểm trắc nghiệm do client tính.

### Hoàn thành nhóm, hết giờ và chuyển tab

Publish chốt nhóm học sinh xét AFTER_EXAM vào exam_assignment_completion_students. ALL vẫn nhận học sinh mới theo membership hiện tại; học sinh mới không trì hoãn mở kết quả. Một lần nộp đầu tiên ghi completed_at, giữ khi làm lại. Thành viên mất toàn bộ quyền trước khi bắt đầu được miễn khỏi nhóm; lượt IN_PROGRESS vẫn phải hoàn tất. Khi mọi thành viên đã nộp hoặc được miễn, results_released_at được chốt, không đóng lại. Tự luận chờ chấm không trì hoãn điều kiện “đã nộp”. V57 backfill đề đã xuất bản bằng nhóm **hiện tại lúc migration chạy**, không thể khôi phục nhóm tại thời điểm xuất bản cũ.

Scheduler tự kết thúc bài quá hạn từ snapshot đã lưu mỗi `exam.attempt.expiry-delay-ms` (mặc định 15000 ms), mỗi đợt `app.exam.expiry-batch-size` (mặc định 20, giới hạn 1..100). GET/PUT/POST cũng xử lý hết hạn khi truy cập. FE đồng hồ không cần polling mỗi giây; scheduler có độ trễ xử lý theo chu kỳ và tải.

Events chỉ TAB_HIDDEN/TAB_VISIBLE, mỗi sự kiện UUID riêng; retry trùng UUID không tăng đếm. tabSwitchCount đếm TAB_HIDDEN ở BE. Gửi gộp cùng autosave/submit; không thêm API riêng cho mỗi lần chuyển tab. Thời gian events là giờ BE nhận, không phải thời điểm chuyển tab thực tế. Đây là tín hiệu từ trình duyệt, có thể bị bỏ gửi/tắt script; không tự trừ điểm hoặc kết luận gian lận.

Body tối đa theo filter hiện có (mặc định 2 MiB), tối đa 2000 nhóm đáp án/điểm, 1000 events mỗi body, 50 lựa chọn mỗi nhóm, text 20000 ký tự. Lỗi 400 payload/ID/điểm không hợp lệ, 403 sai role/tài khoản không ACTIVE, 404 tài nguyên không tồn tại/không được phép, 409 lượt/revision/trạng thái hoặc điều kiện bắt đầu không hợp lệ; 413 body quá lớn. Security hiện có xử lý cookie không hợp lệ.

### Kiểm tra tích hợp sau khi restart BE

1. Chạy Flyway V57 bằng quy trình khởi động của dự án; kiểm tra cột runtime/cohort được tạo. Migration chưa được chạy bởi agent.
2. Đăng nhập HS, lấy assignmentId từ API danh sách, POST start; retry cùng UUID không tăng lượt, GET không reset deadline và không lộ khóa đáp án.
3. PUT snapshot, GET xác nhận; thử false rõ ràng/SHORT Unicode/multiple thiếu lựa chọn. Revision cũ và option của đề khác phải bị từ chối, DB không ghi một phần.
4. POST submit một lần, retry không nhân bản; kiểm tra student_answers/values/options/section scores và tổng. ESSAY trống 0, ESSAY có nội dung SUBMITTED rồi teacher PATCH chuyển GRADED khi đủ.
5. Thử đề thời lượng ngắn: autosave rồi chờ hết giờ; scheduler chấm snapshot, submit muộn không thay đáp án. Làm lại kiểm tra số lượt, dữ liệu cũ bị xóa, request lượt cũ 409.
6. Thử ALL/CLASS/STUDENT, tài khoản khác, NEVER/AFTER_SCORE/AFTER_EXAM. Với AFTER_EXAM: học sinh gia nhập sau publish vẫn nhận đề nhưng không chặn mở kết quả; kiểm tra cohort mất quyền và retake.
7. Gửi cùng event UUID hai lần, count không tăng lại. Giáo viên nhận events, học sinh không nhận log. Kiểm tra rollback và các race start/save/submit trên PostgreSQL thật; unit checks chưa thay thế kiểm tra transaction/SQL này.
