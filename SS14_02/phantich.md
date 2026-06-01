1. Khác biệt giữa CSRF của Web truyền thống và REST API
   Web truyền thống (Session-based)
   Ứng dụng web thông thường:

Dùng Session

Đăng nhập bằng Cookie

Trình duyệt tự động gửi cookie trong mỗi request

Ví dụ:

User login → Server tạo Session → Browser lưu Cookie JSESSIONID
Khi user gửi request:

POST /transfer-money
Cookie: JSESSIONID=abc123
Trình duyệt tự gửi cookie, kể cả khi request bị kích hoạt từ website độc hại.

Tấn công CSRF xảy ra thế nào?
User đã login vào ngân hàng.

Sau đó mở trang web độc hại:

<form action="https://bank.com/transfer" method="POST">
    <input type="hidden" name="money" value="1000000">
</form>

<script>
    document.forms[0].submit();
</script>
Browser vẫn tự gửi:

JSESSIONID
=> Server tưởng request hợp lệ.

Để chống lại điều này, Spring Security dùng:

CSRF Token
Mỗi form phải có token hợp lệ.

REST API (Stateless / Token-based)
REST API thường dùng:

JWT Token
Bearer Token
Access Token
Ví dụ:

Authorization: Bearer eyJhbGciOi...
Token được gửi thủ công trong header.

Browser không tự động gửi Authorization header như cookie.

=> Hacker không thể dễ dàng giả mạo request.

Vì vậy:

CSRF thường không cần cho REST API stateless
và thường:

csrf.disable()

2. Vì sao không được disable CSRF mù quáng?
   Nếu là ứng dụng web truyền thống mà disable:

csrf(csrf -> csrf.disable())
thì rất nguy hiểm.

Ví dụ:

User login hệ thống quản trị

Cookie session còn hiệu lực

User mở website độc hại

Website đó có thể tự gửi:

POST /delete-user
Browser sẽ tự đính kèm:

JSESSIONID
=> Xóa dữ liệu, chuyển tiền, đổi password…

Nên:

Quy tắc đúng
Kiểu ứng dụng CSRF
Web truyền thống (Session + Cookie)    | Bật

REST API (JWT/Token Stateless)    | Có thể tắt

SPA dùng cookie auth | Nên dùng CookieCsrfTokenRepository