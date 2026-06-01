# Phần 1: Phân tích logic

## 1. Sự khác biệt giữa CSRF trong ứng dụng Web truyền thống và REST API

### Ứng dụng Web truyền thống (Session-Based)

Trong ứng dụng web truyền thống, sau khi người dùng đăng nhập thành công, server sẽ tạo một Session và lưu Session ID trong Cookie của trình duyệt.
Khi người dùng gửi request tiếp theo, trình duyệt sẽ tự động gửi Cookie chứa Session ID đến server để xác thực người dùng.
Điều này tạo ra nguy cơ tấn công CSRF (Cross-Site Request Forgery). Kẻ tấn công có thể lừa người dùng truy cập một trang web độc hại và trình duyệt sẽ tự động gửi Cookie đăng nhập đến hệ thống thật, khiến server hiểu nhầm rằng yêu cầu đó đến từ người dùng hợp lệ.

Vì vậy Spring Security mặc định bật CSRF Protection để yêu cầu một CSRF Token hợp lệ trong các request thay đổi dữ liệu như:

- POST
- PUT
- PATCH
- DELETE

---

### REST API (Stateless / Token-Based)

Trong kiến trúc REST API hiện đại, đặc biệt với ứng dụng mobile hoặc SPA, hệ thống thường sử dụng JWT Token hoặc Access Token.

Sau khi đăng nhập:

1. Server trả về Token.
2. Client lưu Token.
3. Mỗi request gửi Token thông qua Header.

Ví dụ:

```http
Authorization: Bearer eyJhbGciOiJIUzI1Ni...
```

Khác với Cookie, trình duyệt không tự động gửi Authorization Header.

Do đó kẻ tấn công không thể lợi dụng trình duyệt để gửi Token thay người dùng.

Vì vậy nguy cơ CSRF gần như không còn tồn tại trong mô hình REST API Stateless.

---

## 2. Tại sao không nên vô hiệu hóa CSRF một cách mù quáng?

Nếu tắt CSRF cho toàn bộ ứng dụng web truyền thống sử dụng Session và Cookie: thì hệ thống sẽ mất lớp bảo vệ chống giả mạo yêu cầu.

Khi đó:
- Người dùng đăng nhập vào hệ thống.
- Session Cookie vẫn còn hiệu lực.
- Người dùng truy cập một website độc hại.
- Website đó tự động gửi request POST hoặc DELETE đến hệ thống.

Do trình duyệt tự động gửi Cookie nên server sẽ nghĩ đây là request hợp lệ từ người dùng.

Hậu quả:
- Thay đổi thông tin tài khoản.
- Đặt hàng trái phép.
- Chuyển tiền trái phép.
- Xóa dữ liệu quan trọng.

Đây là một lỗ hổng bảo mật nghiêm trọng.