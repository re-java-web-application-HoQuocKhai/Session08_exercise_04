# Bài 4: Nỗi đau "Mật khẩu không khớp" (Cross-field Validation)

## Phần 1 - Phân tích & Đề xuất đa giải pháp

### 1. Xác định Input / Output
- **Input:** Một Data Transfer Object (DTO) nhận dữ liệu từ Form Đăng ký bao gồm 3 trường: `username`, `password`, và `confirmPassword`.
- **Output:**
  - Nếu hợp lệ: Không phát sinh lỗi validation, tiếp tục luồng xử lý đăng ký.
  - Nếu không hợp lệ: Báo lỗi (Validation error) nếu `password` và `confirmPassword` không khớp nhau. Đồng thời, hệ thống phải xử lý an toàn (không bị crash hay quăng `NullPointerException`) khi một hoặc cả hai trường bị null.

### 2. Đề xuất 2 giải pháp kỹ thuật
- **Giải pháp 1: Xử lý thủ công bên trong Controller hoặc Service (sử dụng if-else)**
  - Trong phương thức của Controller, sau khi nhận DTO (và sau khi đã validate các field cơ bản như `@NotBlank`), ta viết thêm đoạn lệnh `if-else` để so sánh `password` và `confirmPassword`.
  - Nếu không khớp, ta thêm thủ công một lỗi vào đối tượng `BindingResult`.
- **Giải pháp 2: Viết một Custom Validation áp dụng ở Cấp độ Class (Class-Level Annotation)**
  - Tạo một annotation tùy chỉnh (ví dụ: `@PasswordMatch`) và đặt nó trên đầu khai báo class của DTO.
  - Viết class triển khai `ConstraintValidator` tương ứng để chứa logic lấy ra `password`, `confirmPassword` và so sánh an toàn, trả về `true`/`false`.

## Phần 2 - So sánh & Lựa chọn

| Tiêu chí | Giải pháp 1: Xử lý thủ công (if-else) | Giải pháp 2: Class-Level Annotation |
| :--- | :--- | :--- |
| **Số lượng boilerplate code** | Cao. Phải lặp lại các khối lệnh `if-else` bắt lỗi trong mọi Controller cần kiểm tra. | Thấp. Code logic so sánh chỉ viết 1 lần trong Validator. Ở DTO chỉ cần gắn Annotation. |
| **Khả năng tái sử dụng** | Kém. Nếu có form Đổi mật khẩu hoặc form Khôi phục mật khẩu, ta lại phải copy/paste đoạn if-else. | Rất cao. Có thể dùng lại cùng một annotation cho các DTO khác nhau (như `ChangePasswordDto`, `ResetPasswordDto`). |
| **Separation of Concerns (SoC)** | Vi phạm. Controller phải gánh thêm logic kiểm tra tính hợp lệ của dữ liệu, làm cho Controller bị phình to. | Tuân thủ tốt. Logic validation được tách biệt riêng vào lớp Validator. Controller chỉ tập trung vào việc xử lý luồng HTTP và gọi Service. |

**Chốt giải pháp:** Dựa vào các tiêu chí trên, **Giải pháp 2 (Custom Class-Level Annotation)** là lựa chọn tối ưu nhất để giải quyết bài toán, đảm bảo tính sạch sẽ, dễ bảo trì và mở rộng cho codebase.
