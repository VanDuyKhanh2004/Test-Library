# HỌC VIỆN CÔNG NGHỆ BƯU CHÍNH VIỄN THÔNG
## KHOA: CÔNG NGHỆ THÔNG TIN

Học phần: Đảm bảo chất lượng phần mềm  
Trình độ đào tạo: Đại học    
Hình thức đào tạo: Chính qui  

---

## THÔNG TIN ĐỀ TÀI DỰ ÁN 
**ĐỀ TÀI:**

### 1. Tên đề tài
**Hệ thống quản lý thư viện thông minh với giao diện desktop - Library Management System**

Xây dựng ứng dụng quản lý thư viện toàn diện, hỗ trợ các chức năng kinh doanh từ đăng ký độc giả, quản lý sách, cho mượn/trả sách, đến quản lý phạt và lịch sử giao dịch. Hệ thống được thiết kế để đáp ứng nhu cầu quản lý hiệu quả cho các thư viện quy mô nhỏ đến trung bình.

### 2. Sinh viên thực hiện
- Nguyễn Văn A - MSSV: [Cập nhật]
- Trần Văn B - MSSV: [Cập nhật]
- Lê Thị C - MSSV: [Cập nhật]
- Phạm Văn D - MSSV: [Cập nhật]

### 3. Mô tả đề tài

#### 3.1 Giải pháp kiến trúc lõi: Kiến trúc Layered (Phân tầng) với MVC Pattern

Để đảm bảo tính dễ bảo trì, mở rộng và chất lượng code cao, hệ thống được thiết kế theo kiến trúc phân tầng **3 lớp (3-Tier Architecture)** kết hợp với **MVC (Model-View-Controller)** pattern.

**Lý do lựa chọn (Quan điểm kỹ thuật):**

- **Tách biệt trách nhiệm (Separation of Concerns):** Mỗi tầng có nhiệm vụ rõ ràng:
  - **Presentation Layer (UI):** Xử lý giao diện người dùng (Swing, Desktop)
  - **Business Logic Layer (Service):** Xử lý các quy tắc kinh doanh, xác thực dữ liệu
  - **Data Access Layer (Repository):** Quản lý tương tác với cơ sở dữ liệu

- **Dễ bảo trì và test:** Mỗi tầng có thể được test độc lập, giảm thiểu lỗi khi thay đổi code.

- **Tính mở rộng (Extensibility):** Việc thêm các chức năng mới (báo cáo, thống kê) không ảnh hưởng đến các tầng khác.

- **Tái sử dụng code:** Các Service có thể được sử dụng bởi nhiều UI hoặc API endpoints khác nhau.

- **An toàn dữ liệu:** Dữ liệu được quản lý tập trung thông qua Repository Pattern, đảm bảo tính nhất quán.

#### 3.2 Các yêu cầu chức năng chính

##### A. Phân hệ Xác thực & Quản lý Người dùng (Authentication & User Management)

**A.1 Chức năng Đăng nhập/Đăng xuất:**
- Đăng nhập bằng Email/Tên đăng nhập và Mật khẩu
- Xác thực thông tin người dùng với cơ sở dữ liệu
- Kiểm tra quyền hạn người dùng (Librarian/Admin/Reader)
- Tạo session người dùng sau khi đăng nhập thành công
- Đăng xuất và hủy session

**A.2 Quản lý Hồ sơ (Profile Management):**
- Xem thông tin cá nhân (Email, Số điện thoại, Địa chỉ, Ngày tham gia)
- Cập nhật thông tin hồ sơ (Tên hiển thị, Số điện thoại, Địa chỉ)
- Đổi mật khẩu
- Quản lý ảnh đại diện (Avatar)

**A.3 Khôi phục Tài khoản:**
- Chức năng "Quên mật khẩu": Gửi mã xác nhận qua email hoặc SMS
- Đặt lại mật khẩu mới
- Xác minh định danh người dùng thông qua các câu hỏi bảo mật

**A.4 Quản lý Trạng thái Người dùng:**
- Hiển thị trạng thái của độc giả (Hoạt động/Bị khóa/Ngừng dịch vụ)
- Khóa/Mở khóa tài khoản độc giả (chỉ Admin)
- Quản lý lịch sử hoạt động người dùng

##### B. Phân hệ Quản lý Kho Sách (Book Catalog Management)

**B.1 Quản lý Sách:**
- Thêm/Xóa/Chỉnh sửa thông tin sách (Mã sách, Tiêu đề, Tác giả, Nhà xuất bản, Năm xuất bản, Thể loại)
- Quản lý bản sao sách (Copy/Edition) - có thể có nhiều bản sao của cùng một đầu sách
- Cập nhật trạng thái sách (Có sẵn/Đang cho mượn/Hỏng/Thất lạc)
- Tìm kiếm sách theo tiêu đề, tác giả, thể loại
- Xem chi tiết sách (bìa, mô tả, thông tin xuất bản)
- Quản lý giá trị sách (Giá sách, Ngôn ngữ, Số trang)

**B.2 Quản lý Thể loại Sách:**
- Thêm/Xóa danh mục thể loại
- Phân loại sách theo thể loại
- Xem danh sách sách theo từng thể loại

**B.3 Báo cáo Kho Sách:**
- Thống kê số lượng sách theo thể loại
- Thống kê sách được mượn nhiều nhất
- Danh sách sách hỏng/mất cần sửa chữa hoặc thay thế

##### C. Phân hệ Quản lý Độc giả (Reader Management)

**C.1 Đăng ký Độc giả:**
- Tạo hồ sơ độc giả mới (Tên, Email, Số điện thoại, Địa chỉ)
- Cấp Mã độc giả duy nhất tự động
- Thiết lập ngày bắt đầu thành viên
- Chọn gói thành viên (Standard/Premium)

**C.2 Quản lý Thông tin Độc giả:**
- Cập nhật thông tin cá nhân độc giả
- Theo dõi trạng thái thành viên (Hoạt động/Hết hạn/Bị khóa)
- Quản lý ngày hết hạn thành viên
- Gia hạn thành viên

**C.3 Theo dõi Hoạt động Độc giả:**
- Lịch sử cho mượn sách của độc giả
- Số lượng sách đang mượn
- Sách đã quá hạn chưa trả
- Tổng tiền phạt phải trả

##### D. Phân hệ Quản lý Cho mượn/Trả sách (Loan & Circulation Management)

**D.1 Chức năng Cho Mượn:**
- Lựa chọn độc giả và sách cần mượn
- Kiểm tra điều kiện cho phép mượn:
  - Độc giả phải có trạng thái hoạt động
  - Sách phải có sẵn
  - Không vượt quá số lượng sách mượn tối đa
  - Không có sách quá hạn chưa trả
- Tạo phiếu mượn với thông tin: Mã mượn, Ngày mượn, Hạn trả dự kiến
- Cập nhật trạng thái sách thành "Đang cho mượn"
- In phiếu mượn

**D.2 Chức năng Trả Sách:**
- Lựa chọn phiếu mượn để trả
- Kiểm tra tình trạng sách (Hỏng/Mất/Bình thường)
- Nếu sách hỏng/mất: Tạo phiếu phạt tương ứng
- Nếu quá hạn: Tính toán tiền phạt quá hạn
- Cập nhật trạng thái sách thành "Có sẵn"
- Tạo phiếu trả với thông tin: Mã trả, Ngày trả, Tiền phạt (nếu có)
- In biên lai trả sách

**D.3 Quản lý Các Quy tắc Cho Mượn:**
- Cấu hình số lượng sách tối đa cho một độc giả có thể mượn
- Cấu hình thời hạn cho mượn mặc định (7, 14, 30 ngày)
- Cấu hình phí phạt quá hạn (Théo ngày/sách)
- Cấu hình phí bồi thường sách hỏng/mất
- Quản lý gia hạn mượn (cho phép gia hạn hoặc không)

##### E. Phân hệ Quản lý Phạt (Fine Management)

**E.1 Chức năng Tính Phạt:**
- Tự động tính phạt quá hạn dựa trên số ngày quá và mức phí/ngày
- Tính phạt bồi thường cho sách hỏng/mất
- Ghi lại chi tiết phạt: Loại phạt, Số tiền, Ngày áp dụng, Mã mượn liên quan

**E.2 Quản lý Thanh toán Phạt:**
- Ghi nhận thanh toán toàn bộ hoặc một phần
- Cập nhật trạng thái phạt (Chưa thanh toán/Thanh toán một phần/Đã thanh toán)
- Lưu ghi chú về phương thức thanh toán
- Không cho phép mượn sách khi có phạt chưa thanh toán (tùy chọn)

**E.3 Báo cáo Phạt:**
- Xem danh sách phạt của một độc giả
- Thống kê tổng tiền phạt
- Báo cáo nợ phạt theo độc giả

##### F. Phân hệ Lịch sử & Tìm kiếm (History & Search)

**F.1 Lịch sử Giao Dịch:**
- Ghi lại toàn bộ lịch sử cho mượn/trả sách
- Lịch sử tạo/chỉnh sửa thông tin sách
- Lịch sử tạo/gia hạn thành viên độc giả
- Lịch sử thanh toán phạt

**F.2 Tìm kiếm Nâng cao:**
- Tìm kiếm sách theo tiêu đề, tác giả, thể loại, năm xuất bản
- Tìm kiếm độc giả theo tên, email, mã độc giả
- Tìm kiếm giao dịch theo ngày, loại, người liên quan
- Lọc kết quả tìm kiếm theo các tiêu chí

**F.3 Báo cáo Thống kê:**
- Báo cáo số lượng sách tổng cộng, sách có sẵn, sách đang cho mượn
- Báo cáo số lượng độc giả hoạt động
- Báo cáo top sách được mượn nhiều nhất
- Báo cáo top độc giả mượn nhiều sách nhất
- Báo cáo doanh thu phạt theo tháng/quý/năm

##### G. Chức năng Bảo mật & Quản trị Hệ thống (Security & Administration)

**G.1 Quản lý Quyền truy cập:**
- Role-based access control (RBAC): Admin, Librarian, Reader
- Phân quyền chức năng theo từng vai trò
- Quản lý người dùng hệ thống (Thêm/Xóa/Đặt lại mật khẩu)

**G.2 Audit Log:**
- Ghi lại các hoạt động quan trọng (Đăng nhập, Xóa sách, Xóa độc giả)
- Ghi lại thông tin ai, khi nào, thực hiện hành động gì
- Bảo mật mật khẩu: Mã hóa mật khẩu (Hash + Salt)

**G.3 Sao lưu dữ liệu:**
- Hỗ trợ sao lưu cơ sở dữ liệu
- Khôi phục từ bản sao lưu

---

## 4. Yêu cầu đối với nhóm và thành viên

### 4.1 Tiến độ thực hiện
- Thực hiện theo đúng tiến độ được giao của giảng viên
- Báo cáo tiến độ định kỳ hàng tuần

### 4.2 Phân công nhiệm vụ
- **Mỗi phân hệ chính có một thành viên chịu trách nhiệm chính:**
  - Phân hệ Xác thực & Quản lý Người dùng
  - Phân hệ Quản lý Kho Sách
  - Phân hệ Quản lý Độc giả & Cho mượn/Trả sách
  - Phân hệ Quản lý Phạt & Lịch sử

- **Thành viên chịu trách nhiệm phải:**
  - Phân tích chi tiết các use-case trong phân hệ
  - Viết code cho các Service và Repository liên quan
  - Viết Unit Test để kiểm thử code
  - Trình bày rõ phần việc của mình trong báo cáo, demo và slide thuyết trình

### 4.3 Hoạt động nhóm
- **Tất cả thành viên cùng tham gia:**
  - Phân析 đệ quy thiết kế hệ thống (Domain Model Design)
  - Review code của các thành viên khác (Code Review)
  - Kiểm thử tích hợp (Integration Testing)
  - Xây dựng UI chung

### 4.4 Sản phẩm bàn giao
- **Báo cáo chi tiết:**
  - Tài liệu mô tả thiết kế (Architecture, Design Pattern)
  - Tài liệu hướng dẫn sử dụng ứng dụng
  - Tài liệu API (nếu có service API)
  - Báo cáo kết quả kiểm thử

- **Source Code:**
  - Code sạch, có comment chi tiết
  - Đủ Unit Test (Coverage >= 70%)
  - Push lên GitHub/GitLab với commit message rõ ràng
  - README.md hướng dẫn setup và chạy project

- **Ứng dụng:**
  - Ứng dụng Desktop (Java Swing) chạy ổn định trên Windows/Mac/Linux
  - Database setup script (SQL)

- **Bảo vệ đề tài:**
  - Slide thuyết trình chi tiết chức năng
  - Demo live các chức năng chính
  - Trả lời câu hỏi của giảng viên

---

## 5. Công nghệ & Công cụ sử dụng

- **Ngôn ngữ:** Java 8+
- **Framework/Library:** Swing (UI), JDBC (Database Access)
- **Database:** MySQL / PostgreSQL / SQLite
- **Build Tool:** Maven / Gradle
- **Version Control:** Git / GitHub / GitLab
- **Testing:** JUnit, Mockito
- **IDE:** IntelliJ IDEA, Eclipse, VS Code

---

## 6. Tiêu chí đánh giá

- Đúng tiến độ
- Chất lượng code (Clean Code, Design Pattern)
- Phạm vi chức năng hoàn thành
- Chất lượng kiểm thử
- Hiệu suất ứng dụng
- Tài liệu hoàn thiện
- Khả năng demo và trình bày
