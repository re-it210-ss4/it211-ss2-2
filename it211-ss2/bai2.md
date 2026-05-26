Phần 1 - Phân tích logic

POST vs PUT và tính Idempotent: Theo chuẩn RFC 7231 của HTTP, PUT là phương thức có tính Idempotent (gửi 1 lần hay 100 lần với cùng một payload thì trạng thái tài nguyên trên server vẫn y hệt nhau). Ngược lại, POST không có tính Idempotent, nó được dùng để khởi tạo một tài nguyên mới hoàn toàn tại một URI do server quyết định.

Nguyên nhân lỗi: Việc dùng chung POST cho cả cập nhật và tạo mới gây ra lỗ hổng về tính toàn vẹn dữ liệu. Khi có sự cố mạng khiến client gửi lại (retry) một request cập nhật chứa ID, đoạn code cũ kiểm tra không thấy ID tồn tại sẽ tự động tạo ra một bản ghi mới. Việc bóc tách mã lỗi cực kỳ quan trọng, hệ thống cần phân định rõ trạng thái "không tìm thấy tài nguyên để cập nhật" (404) thay vì tự động tạo bừa.