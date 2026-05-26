Phần 1 - Phân tích logic

Vai trò của HTTP Status Codes: HTTP Status Codes là giao thức tiêu chuẩn để thông báo trạng thái luồng xử lý từ server đến client một cách có cấu trúc mà không cần client phải parse nội dung body.

Hậu quả của việc trả về Null: Khi server trả về null thay vì 404 Not Found, client sẽ nhận HTTP 200 OK. Lập trình viên phía client sẽ mặc định lấy object đó ra chấm thuộc tính (ví dụ item.getName()), dẫn đến lỗi NullPointerException làm crash ứng dụng. Trong các hệ thống quản lý vật lý như Hệ thống Quản lý Mượn/Trả Thiết bị, việc định danh chính xác thiết bị nào không tồn tại là bắt buộc.

Tại sao cần Jackson Dataformat XML: Mặc định, Spring Boot sử dụng MappingJackson2HttpMessageConverter chỉ hỗ trợ JSON. Để hỗ trợ Content Negotiation với định dạng XML (dựa trên header Accept: application/xml), hệ thống bắt buộc phải tích hợp dependency jackson-dataformat-xml để đăng ký thêm MappingJackson2XmlHttpMessageConverter.