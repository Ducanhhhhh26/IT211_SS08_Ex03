
1. Bối cảnh & Nghiệp vụ
   Một cổng thanh toán quốc tế xử lý hàng triệu giao dịch mỗi ngày với 3 nghiệp vụ chính: Thanh toán nội địa (processDomesticPayment), Thanh toán quốc tế (processInternationalPayment), và Hoàn tiền (processRefund). Trước đây hệ thống dùng Pointcut dựa trên tên hàm (execution(* process*(..))), dẫn đến việc khi lập trình viên đổi tên hàm, hệ thống bảo mật lập tức bị vô hiệu hóa. Bạn được yêu cầu chuyển dịch toàn bộ sang kiến trúc dựa trên Custom Annotation.

Thực thể dữ liệu:
Transaction: id (Long), transactionCode (String), amount (Double), currency (String), type (String).
Quy tắc nghiệp vụ & Khía cạnh cắt ngang:
Lập trình viên tự định nghĩa 2 Custom Annotation: @RequireOtp và @RequireManagerApproval.
Hàm processInternationalPayment được gắn nhãn @RequireOtp. Aspect phải kiểm tra giá trị OTP truyền lên từ Header (X-OTP). Nếu không khớp với mã mặc định (ví dụ: "123456"), giao dịch bị từ chối.
Hàm processRefund được gắn nhãn @RequireManagerApproval. Aspect phải kiểm tra Header X-Role. Nếu không phải là "MANAGER", hệ thống lập tức báo lỗi bảo mật.
Tầng Service hoàn toàn không chứa bất kỳ câu lệnh if-else nào liên quan đến OTP hay kiểm tra chức vụ.
2. Hệ thống Endpoint (REST API)
   Method

Endpoint

Request Headers

Request Body

Mô tả

POST

/api/payments/domestic

Không yêu cầu

{ "amount": 500000, "currency": "VND" }

Thanh toán nội địa (Không cần bảo mật cao).

POST

/api/payments/international

X-OTP

{ "amount": 200, "currency": "USD" }

Thanh toán quốc tế (Yêu cầu OTP thông qua Aspect).

POST

/api/payments/refund

X-Role

{ "transactionCode": "TXN999", "amount": 100 }

Hoàn tiền giao dịch (Yêu cầu quyền MANAGER).



3. Ràng buộc kỹ thuật & Bẫy dữ liệu
   Bẫy lỗ hổng bảo mật (SQL Injection / XSS): Tại DTO nhận dữ liệu cho hàm hoàn tiền, sinh viên phải áp dụng Regex Validation (@Pattern) cho trường transactionCode. Nếu client cố tình truyền vào các chuỗi độc hại dạng kí tự đặc biệt hoặc mệnh đề SQL (ví dụ: "TXN999' OR '1'='1"), hệ thống phải từ chối ngay lập tức.
   AOP Annotation Pointcut: Viết biểu thức Pointcut sử dụng @annotation(...) thay vì execution(...) để đảm bảo tính bao đóng và linh hoạt của mã nguồn.