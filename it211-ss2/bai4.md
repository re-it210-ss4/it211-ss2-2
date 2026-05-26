Phần 1 - Đề xuất Kiến trúc
Dựa trên yêu cầu nghiệp vụ, phương pháp được đề xuất là phân tách kiến trúc thành hai mô hình chuyên biệt:

Hệ thống Legacy Core Banking: Sử dụng SOAP.

Hệ thống Microservices (Web/App): Sử dụng REST.

Phần 2 - Báo cáo Phân tích Toàn diện

1. Lập luận cho hệ thống Legacy (SOAP)

Bảo mật cấp độ thông điệp (Message-level security): SOAP tích hợp sẵn chuẩn WS-Security, cho phép mã hóa và ký điện tử trực tiếp trên từng thành phần của thông điệp XML, đảm bảo dữ liệu giao dịch tài chính an toàn ngay cả khi đi qua nhiều node trung gian (routing), thay vì chỉ dựa vào giao thức truyền tải HTTPS như REST.

Tính toàn vẹn giao dịch phân tán: Hỗ trợ chuẩn WS-AtomicTransaction, cung cấp cơ chế khóa hai pha (Two-Phase Commit) cần thiết để rollback dữ liệu giữa các database ngân hàng khác nhau nếu một tiến trình thất bại, đảm bảo tuân thủ nguyên tắc ACID.

Kiểm tra tính hợp lệ nghiêm ngặt: SOAP sử dụng WSDL làm hợp đồng giao tiếp tĩnh, đi kèm với XSD để ràng buộc kiểu dữ liệu cực kỳ chặt chẽ ngay từ bước nhận request, loại bỏ các lỗi sai định dạng trước khi tiến vào logic nghiệp vụ cốt lõi.

2. Lập luận cho hệ thống Microservices (REST)

Hiệu suất và Khả năng mở rộng: REST tuân thủ nguyên tắc phi trạng thái (Stateless), yêu cầu mỗi request chứa đầy đủ ngữ cảnh để xử lý. Điều này cho phép hệ thống triển khai nhân bản (horizontal scaling) lên hàng nghìn node độc lập mà không bị thắt cổ chai ở bộ nhớ server.

Băng thông tối ưu: Payload định dạng JSON của REST loại bỏ sự cồng kềnh của các thẻ meta-data trong XML, mang lại tốc độ tuần tự hóa (serialization) và giải tuần tự hóa cao, đặc biệt phù hợp cho mạng di động.

Tốc độ phát triển (Agility): Rút ngắn vòng đời phát triển do không yêu cầu biên dịch và tạo các stub/skeleton phức tạp từ WSDL.

3. Glossary (Các khái niệm cốt lõi)

WSDL (Web Services Description Language): Hợp đồng dịch vụ viết bằng XML, định nghĩa chính xác các phương thức, tham số và kiểu dữ liệu mà SOAP Web Service cung cấp.

Stateless: Đặc tính kiến trúc yêu cầu server không lưu trữ bất kỳ trạng thái phiên giao dịch (session state) nào của client giữa các request.

Payload: Phần dữ liệu thực tế đóng gói trong HTTP request/response.