# **BỘ THÔNG TIN VÀ TRUYỀN THÔNG**

# **HỌC VIỆN CÔNG NGHỆ BƯU CHÍNH VIỄN THÔNG**

# **KHOA CÔNG NGHỆ THÔNG TIN 2**

---

## **Báo cáo đồ án**

### **ĐẢM BẢO CHẤT LƯỢNG PHẦN MỀM**

**Đề tài:**

### **HỆ THỐNG QUẢN LÝ THƯ VIỆN DESKTOP**

|                           |                     |
| ------------------------- | ------------------- |
| **Giảng viên hướng dẫn:** | ThS. Nguyễn Anh Hào |
| **Sinh viên thực hiện:**  | Khánh – N21DCCN001  |

Thành phố Hồ Chí Minh, ngày 15 tháng 04 năm 2026

---

## **LỜI CẢM ƠN**

Lời đầu tiên, nhóm xin gửi lời cảm ơn chân thành đến thầy Nguyễn Anh Hào, giảng viên Khoa Công nghệ Thông tin 2, đã tận tình giảng dạy, hướng dẫn và tạo điều kiện thuận lợi để nhóm có thể hoàn thành bài báo cáo cuối kỳ này. Sự hỗ trợ quý báu của thầy không chỉ giúp nhóm có thêm nhiều kiến thức bổ ích về chuyên đề Công nghệ Phần mềm, mà còn mang lại những kinh nghiệm thực tế trong quá trình nghiên cứu và phát triển sản phẩm.

Bên cạnh đó, nhóm cũng xin bày tỏ lòng biết ơn đến các thầy cô trong Khoa Công nghệ Thông tin, những người đã truyền đạt những kiến thức nền tảng quan trọng, giúp nhóm có đủ hành trang để thực hiện đề tài "Hệ Thống Quản Lý Thư Viện Desktop".

Trong suốt quá trình thực hiện bài báo cáo, nhóm đã cố gắng hết sức để hoàn thiện sản phẩm và nội dung trình bày. Tuy nhiên, do giới hạn về thời gian và kinh nghiệm, nhóm không tránh khỏi những thiếu sót. Vì vậy, nhóm rất mong nhận được sự góp ý và phản hồi từ thầy để có thể chỉnh sửa, hoàn thiện bài báo cáo một cách tốt nhất.

Thành phố Hồ Chí Minh, ngày 15 tháng 04 năm 2026

---

## **MỤC LỤC**

CHƯƠNG 1. Giới thiệu đồ án 4

- 1.1. Tên đồ án 4
- 1.2. Mục đích của đồ án 4
- 1.3. Mục tiêu của đồ án 4
- 1.4. Phương pháp tiến hành 5

CHƯƠNG 2. Phân tích hệ thống phần mềm 6

- 2.1. CRC card của các đối tượng thành phần trong hệ thống phần mềm 6
- 2.2. Usecase quản lý sách – Book catalog management usecase 9
- 2.3. Usecase quản lý độc giả – Reader management usecase 11
- 2.4. Usecase lưu thông sách – Circulation operation usecase 13

CHƯƠNG 3. Thiết kế hệ thống phần mềm 17

- 3.1. Xử lý của phần mềm 17
- 3.2. Cơ sở dữ liệu của phần mềm 19

---

## **CHƯƠNG 1. Giới thiệu đồ án**

### **1.1. Tên đồ án**

Hệ thống quản lý thư viện desktop

### **1.2. Mục đích của đồ án**

Thư viện là một cơ sở thông tin quan trọng, cung cấp tài liệu và kiến thức cho cộng đồng. Quản lý thư viện hiệu quả là yêu cầu thiết yếu để tối ưu hóa việc sử dụng tài nguyên, theo dõi mượn trả sách, quản lý độc giả và xử phạt muộn. Hiện nay, nhiều thư viện vẫn sử dụng các phương pháp thủ công hoặc các hệ thống lỗi thời, dẫn đến các vấn đề như:

- Thất thoát dữ liệu về sách và độc giả
- Khó khăn trong theo dõi tình trạng mượn trả
- Không có báo cáo lịch sử rõ ràng
- Quản lý phạt tiền không hiệu quả

Để giải quyết các vấn đề này, nhóm đề xuất xây dựng **Hệ thống quản lý thư viện desktop** là công cụ toàn diện giúp thư viện:

- Quản lý danh mục sách một cách có hệ thống
- Quản lý thông tin độc giả
- Xử lý các giao dịch mượn trả sách
- Theo dõi lịch sử mượn trả và tính toán phạt tự động

### **1.3. Mục tiêu của đồ án**

Mục tiêu chính của đề tài là xây dựng một ứng dụng desktop đầy đủ với các chức năng:

1. **Quản lý sách**: Cho phép thêm, cập nhật, xóa, tìm kiếm thông tin sách (mã sách, tên, tác giả, nhà xuất bản, năm xuất bản, số lượng, trạng thái)

2. **Quản lý độc giả**: Quản lý thông tin độc giả (mã độc giả, họ tên, điện thoại, email, giới hạn mượn, trạng thái)

3. **Lưu thông sách**: Xử lý các giao dịch mượn, trả và gia hạn sách với tính toán hạn trả tự động

4. **Lịch sử**: Theo dõi lịch sử chi tiết của từng lần mượn sách, bao gồm thông tin độc giả, thư thư, ngày mượn, ngày trả và phạt (nếu có)

5. **Kiểm soát quyền truy cập**: Phân biệt giữa quản trị viên (ADMIN) và thư thư thường (LIBRARIAN)

### **1.4. Phương pháp tiến hành**

- Phân tích yêu cầu của thư viện hiện đại
- Thiết kế kiến trúc hệ thống theo mô hình 3 lớp (Presentation, Application, Infrastructure)
- Thiết kế cơ sở dữ liệu quan hệ
- Lựa chọn công nghệ: Java, Swing GUI, JDBC, cơ sở dữ liệu quan hệ
- Phát triển các module chức năng chính
- Kiểm thử và tối ưu hóa

---

## **CHƯƠNG 1.5. Biểu đồ Use Case tổng quan**

![Use Case Diagram](./diagrams/usecase-diagram.png)

_Hình 1: Biểu đồ Use Case mô tả các chức năng chính của hệ thống và các actor (Độc giả, Thư thư, Quản trị viên)_

---

## **CHƯƠNG 1.6. Usecase Đăng nhập – Authentication Usecase**

#### **Ý nghĩa:**
Người dùng (Thư thư hoặc Quản trị viên) phải đăng nhập vào hệ thống trước khi sử dụng. Hệ thống kiểm tra tài khoản và cấp quyền phù hợp.

#### **Actor:**
Librarian, Admin

#### **Điều kiện trước:**
- Ứng dụng vừa được khởi động
- Người dùng có tài khoản hợp lệ trong hệ thống

#### **Điều kiện sau:**
- Người dùng được xác thực thành công
- Phiên đăng nhập được tạo
- Giao diện chính hiển thị với quyền hạn tương ứng

#### **Kịch bản tương tác:**
1. Ứng dụng startup, hiển thị LoginDialog
2. Người dùng nhập username
3. Người dùng nhập password
4. Bấm nút "Đăng nhập"
5. Hệ thống xác thực:
   - Kiểm tra username có tồn tại không
   - Kiểm tra password có đúng không
6. Nếu hợp lệ:
   - Tạo phiên đăng nhập
   - Hiển thị giao diện chính với menu theo role (ADMIN/LIBRARIAN)
7. Nếu không hợp lệ:
   - Hiển thị thông báo lỗi
   - Cho phép nhập lại

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Authentication](./diagrams/sequence-authentication.mmd)

_Hình 1a: Quy trình đăng nhập - bao gồm xác thực tài khoản, kiểm tra mật khẩu, và khởi tạo phiên đăng nhập_

---

## **CHƯƠNG 2. Phân tích hệ thống phần mềm**

### **2.1. CRC card của các đối tượng thành phần trong hệ thống phần mềm**

#### **a) Các lớp đóng vai trò ánh xạ dữ liệu (Domain Models)**

**Lớp "Book":**

| Class                | Book                                                                                                                                                                                               |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Lưu trữ thông tin sách khi ánh xạ đến bảng "books" trong CSDL thông qua ORM framework • Bao gồm: mã sách, tên, tác giả, nhà xuất bản, năm xuất bản, số lượng tổng, số lượng khả dụng, trạng thái |
| **Collaborators**    | • BookCatalogService • BookRepository                                                                                                                                                              |

**Lớp "Reader":**

| Class                | Reader                                                                                                                                                                   |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Responsibilities** | • Lưu trữ thông tin độc giả khi ánh xạ đến bảng "readers" trong CSDL thông qua ORM framework • Bao gồm: mã độc giả, họ tên, điện thoại, email, giới hạn mượn, trạng thái |
| **Collaborators**    | • ReaderManagementService • ReaderRepository                                                                                                                             |

**Lớp "Loan":**

| Class                | Loan                                                                                                                                                                     |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Responsibilities** | • Lưu trữ thông tin phiếu mượn khi ánh xạ đến bảng "loans" trong CSDL • Bao gồm: mã phiếu, mã độc giả, mã thư thư, ngày mượn, ngày hạn trả, ngày trả thực tế, trạng thái |
| **Collaborators**    | • CirculationService • LoanRepository • Reader • Librarian                                                                                                               |

**Lớp "LoanDetail":**

| Class                | LoanDetail                                                                                                                                                                           |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Responsibilities** | • Lưu trữ chi tiết mượn (chi tiết từng cuốn sách trong phiếu mượn) khi ánh xạ đến bảng "loan_details" trong CSDL • Bao gồm: chi tiết ID, mã phiếu, mã sách, số lượng, trạng thái trả |
| **Collaborators**    | • CirculationService • LoanDetailRepository • Loan • Book                                                                                                                            |

**Lớp "Fine":**

| Class                | Fine                                                                                                                                                                     |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Responsibilities** | • Lưu trữ thông tin phạt tiền khi mượn sách quá hạn khi ánh xạ đến bảng "fines" trong CSDL • Bao gồm: mã phạt, mã phiếu mượn, số tiền phạt, lý do, trạng thái thanh toán |
| **Collaborators**    | • CirculationService • FineRepository • Loan                                                                                                                             |

**Lớp "Librarian":**

| Class                | Librarian                                                                                                                                          |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Lưu trữ thông tin nhân viên thư viện (thư thư) khi ánh xạ đến bảng "librarians" trong CSDL • Bao gồm: mã thư thư, tên, vai trò (ADMIN/LIBRARIAN) |
| **Collaborators**    | • AuthenticationService • LibrarianRepository                                                                                                      |

#### **b) Các lớp đóng vai trò truy cập dữ liệu (Repository)**

**Lớp "BookRepository":**

| Class                | BookRepository                                                                                                                              |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "books" trong CSDL • Expose giao diện để tìm kiếm, liệt kê sách theo các tiêu chí |
| **Collaborators**    | • Book • BookCatalogService                                                                                                                 |

**Lớp "ReaderRepository":**

| Class                | ReaderRepository                                                                             |
| -------------------- | -------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "readers" trong CSDL thông qua ORM |
| **Collaborators**    | • Reader • ReaderManagementService                                                           |

**Lớp "LoanRepository":**

| Class                | LoanRepository                                                               |
| -------------------- | ---------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "loans" trong CSDL |
| **Collaborators**    | • Loan • CirculationService                                                  |

**Lớp "LoanDetailRepository":**

| Class                | LoanDetailRepository                                                                |
| -------------------- | ----------------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "loan_details" trong CSDL |
| **Collaborators**    | • LoanDetail • CirculationService • Book • Loan                                     |

**Lớp "FineRepository":**

| Class                | FineRepository                                                               |
| -------------------- | ---------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "fines" trong CSDL |
| **Collaborators**    | • Fine • CirculationService                                                  |

**Lớp "LibrarianRepository":**

| Class                | LibrarianRepository                                                               |
| -------------------- | --------------------------------------------------------------------------------- |
| **Responsibilities** | • Thực hiện các thao tác truy cập dữ liệu (CRUD) đến bảng "librarians" trong CSDL |
| **Collaborators**    | • Librarian • AuthenticationService                                               |

#### **c) Các lớp chứa business logic (Service)**

**Lớp "BookCatalogService":**

| Class                | BookCatalogService                                                                                                                                                  |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Liệt kê toàn bộ sách • Tìm kiếm sách theo tên, tác giả, nhà xuất bản • Lọc sách còn khả dụng • Thêm sách mới • Cập nhật thông tin sách • Kiểm tra trạng thái sách |
| **Collaborators**    | • Book • BookRepository                                                                                                                                             |

**Lớp "ReaderManagementService":**

| Class                | ReaderManagementService                                                                                                                       |
| -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Liệt kê độc giả • Thêm độc giả mới • Cập nhật thông tin độc giả • Xác thực thông tin độc giả • Lấy số lượng sách hiện đang mượn của độc giả |
| **Collaborators**    | • Reader • ReaderRepository                                                                                                                   |

**Lớp "CirculationService":**

| Class                | CirculationService                                                                                                                                                                                  |
| -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Tạo phiếu mượn sách mới • Xử lý trả sách • Tính toán phạt tiền khi quá hạn • Gia hạn phiếu mượn • Kiểm tra điều kiện mượn (không vượt giới hạn, sách còn khả dụng) • Quản lý transaction mượn trả |
| **Collaborators**    | • Loan • LoanDetail • Fine • Book • Reader • CirculationRules                                                                                                                                       |

**Lớp "HistoryService":**

| Class                | HistoryService                                                                                                      |
| -------------------- | ------------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Lấy lịch sử mượn của độc giả • Lấy chi tiết phiếu mượn • Thống kê số lần mượn • Cung cấp báo cáo lịch sử chi tiết |
| **Collaborators**    | • Loan • LoanDetail • Reader • Librarian • Fine                                                                     |

**Lớp "AuthenticationService":**

| Class                | AuthenticationService                                                                                          |
| -------------------- | -------------------------------------------------------------------------------------------------------------- |
| **Responsibilities** | • Xác thực đăng nhập thư thư • Quản lý phiên đăng nhập • Kiểm tra quyền truy cập (ADMIN/LIBRARIAN) • Đăng xuất |
| **Collaborators**    | • Librarian • LibrarianRepository                                                                              |

#### **d) Các lớp tiện ích (Support)**

**Lớp "CirculationRules":**

| Class                | CirculationRules                                                                                                                                                               |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Responsibilities** | • Định nghĩa hạn mượn mặc định (14 ngày) • Định nghĩa mức phạt hàng ngày khi quá hạn • Định nghĩa giới hạn mượn tối đa (5 cuốn) • Định nghĩa định dạng ngày tháng (yyyy-MM-dd) |
| **Collaborators**    | • CirculationService                                                                                                                                                           |

#### **e) Biểu đồ Class tổng quan**

![Class Diagram](./diagrams/class-diagram.png)

_Hình 2: Biểu đồ Class mô tả mối quan hệ giữa các entity, repository, và service trong hệ thống_

---

### **2.2. Usecase quản lý sách – Book Catalog Management Usecase**

#### **Ý nghĩa:**

Quản trị viên (ADMIN) có thể thêm, chỉnh sửa, xóa, tìm kiếm thông tin sách trong thư viện. Usecase này cho phép duy trì danh mục sách cập nhật và chính xác.

#### **Actor:**

ADMIN – Quản trị viên thư viện

#### **Điều kiện trước:**

- Quản trị viên đã đăng nhập vào hệ thống
- Quản trị viên có quyền quản lý sách

#### **Điều kiện sau:**

- Danh mục sách được cập nhật chính xác
- Thông tin sách có thể được tìm kiếm và lọc

#### **Kịch bản tương tác:**

1. Quản trị viên đăng nhập vào hệ thống
2. Chọn tab "Sách"
3. **Để tìm kiếm:**
   - Nhập từ khóa vào ô tìm kiếm (có thể tìm theo tên sách, tác giả)
   - Tùy chọn lọc "Chỉ sách còn khả dụng"
   - Bấm "Tra cứu"
   - Hệ thống hiển thị kết quả tìm kiếm
4. **Để thêm sách:**
   - Bấm "Thêm mới" (nếu có quyền)
   - Điền form: mã sách, tên, tác giả, nhà xuất bản, năm, số lượng tổng, số lượng khả dụng, trạng thái
   - Bấm "Thêm mới"
   - Hệ thống kiểm tra mã sách không trùng lặp
   - Nếu thành công: thông báo "Đã tạo sách mới" và refresh danh sách
5. **Để cập nhật sách:**
   - Chọn sách từ bảng
   - Thông tin sách được load vào form
   - Chỉnh sửa thông tin cần thiết
   - Bấm "Cập nhật"
   - Hệ thống kiểm tra dữ liệu hợp lệ
   - Nếu thành công: thông báo "Đã cập nhật sách"

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Book Catalog Management](./diagrams/sequence-book-catalog.mmd)

_Hình 2a: Quy trình quản lý sách - bao gồm tải danh sách, tìm kiếm, thêm mới, và cập nhật sách trong hệ thống_

---

### **2.3. Usecase quản lý độc giả – Reader Management Usecase**

#### **Ý nghĩa:**

Quản trị viên có thể thêm, chỉnh sửa độc giả mới. Usecase này đảm bảo thông tin độc giả được quản lý chính xác, bao gồm giới hạn mượn và trạng thái.

#### **Actor:**

ADMIN – Quản trị viên thư viện

#### **Điều kiện trước:**

- Quản trị viên đã đăng nhập vào hệ thống
- Quản trị viên có quyền quản lý độc giả

#### **Điều kiện sau:**

- Thông tin độc giả được lưu trữ chính xác
- Độc giả có thể được tìm kiếm và quản lý

#### **Kịch bản tương tác:**

1. Quản trị viên chọn tab "Độc Giả"
2. Hệ thống tải danh sách độc giả
3. **Để thêm độc giả:**
   - Bấm "Thêm mới"
   - Điền form: mã độc giả, họ tên, số điện thoại, email, giới hạn mượn, trạng thái
   - Bấm "Thêm mới"
   - Hệ thống kiểm tra mã độc giả không trùng lặp
   - Nếu thành công: thông báo và refresh danh sách
4. **Để cập nhật độc giả:**
   - Chọn độc giả từ bảng
   - Thông tin được load vào form
   - Chỉnh sửa thông tin (ví dụ: cập nhật trạng thái, giới hạn mượn)
   - Bấm "Cập nhật"

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Reader Management](./diagrams/sequence-reader-management.mmd)

_Hình 2b: Quy trình quản lý độc giả - bao gồm tải danh sách, tìm kiếm, thêm mới, và cập nhật thông tin độc giả_

---

### **2.4. Usecase lưu thông sách – Circulation Operation Usecase**

#### **Ý nghĩa:**

Thư thư (LIBRARIAN) xử lý các giao dịch mượn sách, trả sách, gia hạn hạn trả, và tính toán phạt tự động. Đây là chức năng trọng tâm của hệ thống.

#### **Actor:**

LIBRARIAN – Thư thư

#### **Điều kiện trước:**

- Thư thư đã đăng nhập vào hệ thống
- Độc giả và sách đã tồn tại trong hệ thống
- Độc giả chưa vượt giới hạn mượn

#### **Điều kiện sau:**

- Phiếu mượn được tạo với ngày hạn trả tính toán tự động
- Trả sách được xử lý, phạt được tính (nếu có)
- Lịch sử được ghi nhận

#### **Kịch bản tương tác - LẬP PHIẾU MƯỢN:**

1. Thư thư chọn tab "Lưu Thông"
2. Ở phần "Lập phiếu mượn":
   - Nhập mã độc giả
   - Nhập danh sách mã sách (cách nhau bằng dấu phẩy)
   - Bấm "Tạo phiếu mượn"
3. Hệ thống xác thực:
   - Độc giả tồn tại
   - Sách tồn tại và còn khả dụng
   - Độc giả chưa vượt giới hạn mượn
4. Nếu hợp lệ:
   - Tạo phiếu mượn với mã tự động
   - Tính hạn trả (ví dụ: ngày mượn + 14 ngày)
   - Cập nhật số lượng sách khả dụng
   - Hiển thị biên lai mượn (mã phiếu, độc giả, hạn trả, số đầu sách)
5. Nếu không hợp lệ: Hiển thị thông báo lỗi

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Borrow Books](./diagrams/sequence-borrow.png)

_Hình 3: Quy trình tương tác khi thư thư lập phiếu mượn sách - bao gồm xác thực độc giả, kiểm tra sách còn khả dụng, và cập nhật cơ sở dữ liệu_

#### **Kịch bản tương tác - TRẢ SÁCH:**

1. Ở phần "Trả sách":
   - Nhập mã phiếu mương
   - Làm trống ô sách trả (hoặc nhập danh sách mã sách nếu trả một phần)
   - Nhập ngày trả thực tế
   - Bấm "Xử lý trả sách"
2. Hệ thống:
   - Kiểm tra phiếu mượn tồn tại
   - Nếu trả muộn (ngày trả > ngày hạn):
     - Tính phạt: (ngày trả - ngày hạn) × mức lệ phạt
     - Tạo bản ghi phạt
   - Cập nhật sách trả về trạng thái khả dụng
   - Cập nhật trạng thái phiếu mượn
3. Hiển thị biên lai trả (mã phiếu, trạng thái, ngày trả, số tiền phạt - nếu có)

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Return Books](./diagrams/sequence-return.png)

_Hình 4: Quy trình tương tác khi thư thư xử lý trả sách - bao gồm kiểm tra hạn trả, tính toán phạt tự động (nếu có), và cập nhật trạng thái sách_

#### **Kịch bản tương tác - GIA HẠN:**

1. Ở phần "Gia hạn":
   - Nhập mã phiếu mượn
   - Nhập số ngày gia hạn (mặc định 7)
   - Nhập ngày tham chiếu
   - Bấm "Gia hạn"
2. Hệ thống:
   - Kiểm tra phiếu mượn tồn tại
   - Cập nhật ngày hạn: ngày hạn cũ + số ngày gia hạn
   - Hiển thị hạn trả mới

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - Renew Loan](./diagrams/sequence-renew.mmd)

_Hình 3a: Quy trình gia hạn mượn - bao gồm xác thực phiếu, tính ngày hạn mới, và cập nhật cơ sở dữ liệu_

#### **Usecase Lịch Sử – History & Search Usecase**

#### **Ý nghĩa:**
Người dùng (ADMIN hoặc LIBRARIAN) có thể tra cứu lịch sử mượn sách của độc giả hoặc chi tiết của từng phiếu mượn. Usecase này hỗ trợ thống kê, báo cáo và kiểm tra thông tin lịch sử.

#### **Actor:**
ADMIN, LIBRARIAN

#### **Điều kiện trước:**
- Người dùng đã đăng nhập vào hệ thống
- Hệ thống có dữ liệu lịch sử mượn

#### **Điều kiện sau:**
- Lịch sử được hiển thị chính xác
- Chi tiết phiếu mượn có thể được xem
- Thông tin phạt (nếu có) được hiển thị

#### **Kịch bản tương tác:**

1. Người dùng chọn tab "Lịch Sử"
2. Hệ thống hiển thị form tìm kiếm
3. **Để tìm kiếm theo độc giả:**
   - Nhập mã độc giả
   - Bấm "Tìm kiếm"
   - Hệ thống hiển thị tất cả phiếu mượn của độc giả này
4. **Để tìm kiếm theo phiếu:**
   - Nhập mã phiếu mượn
   - Bấm "Tìm kiếm"
   - Hệ thống hiển thị thông tin phiếu đó
5. Bảng hiển thị:
   - Mã phiếu, mã độc giả, ngày mượn, hạn trả, ngày trả, thư thư, tiền phạt (nếu có)
6. **Để xem chi tiết:**
   - Chọn một hàng từ bảng
   - Hệ thống hiển thị popup với:
     - Thông tin phiếu mượn
     - Chi tiết sách mượn (mã, tên, số lượng)
     - Thông tin phạt (nếu có)

**Quy trình chi tiết - Sequence Diagram:**

![Sequence Diagram - History & Search](./diagrams/sequence-history.mmd)

_Hình 4a: Quy trình tra cứu lịch sử - bao gồm tìm kiếm theo độc giả hoặc phiếu, lấy chi tiết sách và phạt từ cơ sở dữ liệu_

---

## **CHƯƠNG 3. Thiết kế hệ thống phần mềm**

### **3.1. Xử lý của phần mềm**

#### **a) Các form giao diện**

**Form: Quản lý Sách**

| Thành phần           | Mô tả                                                                      |
| -------------------- | -------------------------------------------------------------------------- |
| Người dùng           | ADMIN                                                                      |
| Vai trò              | Quản lý danh mục sách                                                      |
| Thành phần giao diện | Bảng hiển thị sách, thanh tìm kiếm, form nhập thông tin, nút Thêm/Cập nhật |
| Controller           | BookPanel – phương thức refreshTable(), createBook(), updateBook()         |

**Form: Quản lý Độc giả**

| Thành phần           | Mô tả                                                                    |
| -------------------- | ------------------------------------------------------------------------ |
| Người dùng           | ADMIN                                                                    |
| Vai trò              | Quản lý thông tin độc giả                                                |
| Thành phần giao diện | Bảng độc giả, form nhập thông tin, nút Thêm/Cập nhật                     |
| Controller           | ReaderPanel – phương thức refreshTable(), createReader(), updateReader() |

**Form: Lưu Thông**

| Thành phần           | Mô tả                                                                   |
| -------------------- | ----------------------------------------------------------------------- |
| Người dùng           | LIBRARIAN                                                               |
| Vai trò              | Xử lý mượn/trả sách                                                     |
| Thành phần giao diện | 3 panel con (Lập phiếu mượn, Trả sách, Gia hạn), vùng hiển thị biên lai |
| Controller           | CirculationPanel – phương thức createLoan(), returnBooks(), renewLoan() |

**Form: Lịch Sử**

| Thành phần           | Mô tả                                                            |
| -------------------- | ---------------------------------------------------------------- |
| Người dùng           | ADMIN, LIBRARIAN                                                 |
| Vai trò              | Xem lịch sử mượn, chi tiết phiếu                                 |
| Thành phần giao diện | Bảng lịch sử, tìm kiếm theo độc giả/mã phiếu, vùng chi tiết      |
| Controller           | HistoryPanel – phương thức loadReaderHistory(), loadLoanRecord() |

#### **b) Các dịch vụ (Service)**

**Service: Lập phiếu mượn**

- Input: Mã độc giả, danh sách mã sách
- Xác thực: Độc giả tồn tại, sách tồn tại, đủ số lượng, độc giả chưa vượt giới hạn
- Output: LoanReceipt (mã phiếu, độc giả, ngày hạn, số đầu sách)

**Service: Trả sách**

- Input: Mã phiếu, danh sách sách trả, ngày trả
- Xác thực: Phiếu tồn tại, sách trả hợp lệ
- Tính phạt: Nếu quá hạn = (ngày trả - ngày hạn) × 50.000 VND/ngày
- Output: ReturnReceipt (trạng thái, ngày trả, số tiền phạt)

**Service: Gia hạn**

- Input: Mã phiếu, số ngày gia hạn
- Output: Hạn trả mới

**Service: Lịch sử**

- Input: Mã độc giả hoặc mã phiếu
- Output: Danh sách lần mượn, chi tiết phiếu, thông tin phạt

---

### **3.2. Cơ sở dữ liệu của phần mềm**

#### **Thiết kế ER (Entity-Relationship)**

**Các bảng chính:**

**Bảng: books**

| Cột                | Kiểu dữ liệu                                    |
| ------------------ | ----------------------------------------------- |
| book_id (PK)       | VARCHAR(20)                                     |
| title              | VARCHAR(255)                                    |
| author             | VARCHAR(100)                                    |
| publisher          | VARCHAR(100)                                    |
| year_publish       | INT                                             |
| quantity_total     | INT                                             |
| quantity_available | INT                                             |
| status             | ENUM('AVAILABLE', 'UNAVAILABLE', 'MAINTENANCE') |

**Bảng: readers**

| Cột            | Kiểu dữ liệu                            |
| -------------- | --------------------------------------- |
| reader_id (PK) | VARCHAR(20)                             |
| full_name      | VARCHAR(100)                            |
| phone          | VARCHAR(20)                             |
| email          | VARCHAR(100)                            |
| max_borrow     | INT                                     |
| status         | ENUM('ACTIVE', 'SUSPENDED', 'INACTIVE') |

**Bảng: librarians**

| Cột               | Kiểu dữ liệu               |
| ----------------- | -------------------------- |
| librarian_id (PK) | VARCHAR(20)                |
| full_name         | VARCHAR(100)               |
| role              | ENUM('ADMIN', 'LIBRARIAN') |

**Bảng: loans**

| Cột               | Kiểu dữ liệu                           |
| ----------------- | -------------------------------------- |
| loan_id (PK)      | VARCHAR(20)                            |
| reader_id (FK)    | VARCHAR(20)                            |
| librarian_id (FK) | VARCHAR(20)                            |
| loan_date         | DATE                                   |
| due_date          | DATE                                   |
| return_date       | DATE                                   |
| status            | ENUM('ACTIVE', 'COMPLETED', 'OVERDUE') |

**Bảng: loan_details**

| Cột            | Kiểu dữ liệu |
| -------------- | ------------ |
| detail_id (PK) | INT          |
| loan_id (FK)   | VARCHAR(20)  |
| book_id (FK)   | VARCHAR(20)  |
| quantity       | INT          |
| returned       | BOOLEAN      |

**Bảng: fines**

| Cột          | Kiểu dữ liệu           |
| ------------ | ---------------------- |
| fine_id (PK) | VARCHAR(20)            |
| loan_id (FK) | VARCHAR(20)            |
| amount       | DECIMAL(10,2)          |
| reason       | VARCHAR(255)           |
| paid_status  | ENUM('UNPAID', 'PAID') |

#### **Quan hệ:**

- 1 Reader : N Loans (một độc giả có nhiều phiếu mượn)
- 1 Librarian : N Loans (một thư thư lập nhiều phiếu)
- 1 Loan : N LoanDetails (một phiếu có nhiều chi tiết sách)
- 1 Book : N LoanDetails (một sách có nhiều lần được mượn)
- 1 Loan : 0-1 Fine (một phiếu có tối đa một bản ghi phạt)

**Hệ quản trị cơ sở dữ liệu:** PostgreSQL hoặc SQLite (tùy theo cấu hình)

---

**Kết thúc báo cáo**

---

_Tài liệu này được tạo tự động dựa trên mã nguồn và yêu cầu của đề tài._
