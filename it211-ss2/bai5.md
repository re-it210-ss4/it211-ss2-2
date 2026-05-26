Phần 1 - Phân tích logic
Hệ thống sử dụng một biến tĩnh (static) để theo dõi tổng số request hợp lệ đã được thực thi trên toàn cục. Kiến trúc sử dụng @RestControllerAdvice đóng vai trò là một lớp AOP (Aspect-Oriented Programming) nhằm bắt và xử lý ngoại lệ đồng nhất trước khi dữ liệu trả về client. Các quy ước mã lỗi:

200 OK / 201 Created: Điều ước thực thi thành công.

400 Bad Request: Validation lỗi do payload không hợp lệ.

403 Forbidden: Lỗi nghiệp vụ (Business Rule) khi số lượng điều ước vượt quá 3.