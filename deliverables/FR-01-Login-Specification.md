# ĐẶC TẢ YÊU CẦU CHỨC NĂNG: FR-01 – ĐĂNG NHẬP (USER AUTHENTICATION)

---

## 1. THÔNG TIN CHUNG
- **Mã yêu cầu (Requirement ID):** `FR-01`
- **Tên chức năng (Feature Name):** Đăng nhập hệ thống (User Authentication)
- **Hệ thống áp dụng:** Website Swag Labs ([https://www.saucedemo.com/](https://www.saucedemo.com/))
- **Môn học:** Kiểm Thử Phần Mềm (Software Testing) – Trường Đại học Sài Gòn (SGU)
- **Học phần:** Assignment 1 – Black-box Testing & Test Automation

---

## 2. MỤC TIÊU (OBJECTIVE)
Cung cấp cơ chế xác thực danh tính người dùng vào hệ thống Swag Labs thông qua tên đăng nhập (`Username`) và mật khẩu (`Password`). Đảm bảo:
1. Chỉ người dùng có thông tin tài khoản hợp lệ và đang ở trạng thái hoạt động mới được cấp quyền truy cập vào khu vực mua hàng (`inventory.html`).
2. Hệ thống phải ngăn chặn và thông báo lỗi rõ ràng, chính xác đối với các trường hợp để trống thông tin, thông tin không chính xác hoặc tài khoản bị khóa.

---

## 3. TÁC NHÂN (ACTOR)
- **Người dùng cuối (End User / Customer / Tester):** Bất kỳ người dùng nào truy cập vào trang chủ hệ thống nhằm mục đích xác thực và sử dụng dịch vụ.

---

## 4. TIỀN ĐIỀU KIỆN (PRECONDITIONS)
1. Người dùng có kết nối Internet ổn định và sử dụng trình duyệt web tương thích (Google Chrome, Mozilla Firefox, Microsoft Edge, ...).
2. Người dùng truy cập thành công vào URL gốc của hệ thống: `https://www.saucedemo.com/`.
3. Trang đăng nhập hiển thị đầy đủ các thành phần giao diện:
   - Ô nhập tên đăng nhập: `#user-name`
   - Ô nhập mật khẩu: `#password`
   - Nút đăng nhập: `#login-button`

---

## 5. DỮ LIỆU ĐẦU VÀO (INPUTS)
| Tên trường | Kiểu dữ liệu | Bắt buộc | Ràng buộc kỹ thuật |
| :--- | :--- | :---: | :--- |
| **Username** | Text (chuỗi ký tự) | Có | Phân biệt chữ hoa và chữ thường (*case-sensitive*). Không được để trống. |
| **Password** | Text (masked) | Có | Trường mật khẩu bị ẩn ký tự hiển thị. Không được để trống. |

---

## 6. DANH SÁCH TÀI KHOẢN ĐẶC THÙ HỆ THỐNG
Theo tài liệu đặc tả của SauceDemo:
- `standard_user` / `secret_sauce`: Tài khoản người dùng chuẩn, hoạt động bình thường.
- `locked_out_user` / `secret_sauce`: Tài khoản đã bị quản trị viên khóa truy cập.
- `problem_user` / `secret_sauce`: Tài khoản giả lập lỗi giao diện/hình ảnh.
- `performance_glitch_user` / `secret_sauce`: Tài khoản giả lập trễ hiệu năng tải trang.

---

## 7. LUỒNG XỬ LÝ (FLOW OF EVENTS)

### 7.1. Luồng chính (Main Flow - Happy Path)
1. Người dùng truy cập `https://www.saucedemo.com/`.
2. Người dùng nhập `Username` hợp lệ và đang hoạt động (ví dụ: `standard_user`).
3. Người dùng nhập `Password` chính xác tương ứng (ví dụ: `secret_sauce`).
4. Người dùng nhấn nút **Login** (hoặc nhấn phím Enter tại trường nhập liệu).
5. Hệ thống xác thực danh tính thành công.
6. Hệ thống điều hướng người dùng đến trang danh sách sản phẩm:
   - URL chuyển thành: `https://www.saucedemo.com/inventory.html`
   - Vùng hiển thị sản phẩm `#inventory_container` xuất hiện.

### 7.2. Các luồng ngoại lệ (Alternative / Exception Flows)

#### [E1] Username để trống
- **Điều kiện kích hoạt:** Người dùng để trống trường `Username` (dù trường `Password` có nhập hay không).
- **Thao tác:** Nhấn nút **Login**.
- **Xử lý của hệ thống:**
  - Chặn điều hướng, giữ nguyên ở trang đăng nhập.
  - Hiển thị thông báo lỗi tại vùng thông báo lỗi `[data-test='error']`:
    > `Epic sadface: Username is required`
  - Hiển thị biểu tượng cảnh báo lỗi (icon chữ X màu đỏ) tại các ô nhập liệu.

#### [E2] Password để trống
- **Điều kiện kích hoạt:** Người dùng đã nhập `Username`, nhưng để trống trường `Password`.
- **Thao tác:** Nhấn nút **Login**.
- **Xử lý của hệ thống:**
  - Chặn điều hướng, giữ nguyên ở trang đăng nhập.
  - Hiển thị thông báo lỗi tại `[data-test='error']`:
    > `Epic sadface: Password is required`
  - Hiển thị biểu tượng cảnh báo lỗi tại các ô nhập liệu.

#### [E3] Username và Password không khớp (Sai Username, sai Password hoặc sai chữ hoa/thường)
- **Điều kiện kích hoạt:** 
  - `Username` không tồn tại trong hệ thống (ví dụ: `abc_user`), HOẶC
  - `Password` không đúng (ví dụ: `wrong_password`), HOẶC
  - `Username` bị sai quy cách viết hoa/thường (ví dụ: `Standard_User`).
- **Thao tác:** Nhấn nút **Login**.
- **Xử lý của hệ thống:**
  - Chặn điều hướng, giữ nguyên ở trang đăng nhập.
  - Hiển thị thông báo lỗi tại `[data-test='error']`:
    > `Epic sadface: Username and password do not match any user in this service`
  - Hiển thị biểu tượng cảnh báo lỗi tại các ô nhập liệu.

#### [E4] Tài khoản bị khóa (Locked out account)
- **Điều kiện kích hoạt:** Người dùng nhập `Username` của tài khoản bị khóa (`locked_out_user`) và nhập đúng mật khẩu `secret_sauce`.
- **Thao tác:** Nhấn nút **Login**.
- **Xử lý của hệ thống:**
  - Chặn điều hướng, giữ nguyên ở trang đăng nhập.
  - Hiển thị thông báo lỗi tại `[data-test='error']`:
    > `Epic sadface: Sorry, this user has been locked out.`
  - Hiển thị biểu tượng cảnh báo lỗi tại các ô nhập liệu.

---

## 8. HẬU ĐIỀU KIỆN (POSTCONDITIONS)
- **Khi đăng nhập thành công:** Khởi tạo phiên làm việc của người dùng, trình duyệt chuyển hướng đến `inventory.html`.
- **Khi đăng nhập thất bại:** Phiên làm việc không được khởi tạo, giữ nguyên tại màn hình đăng nhập và hiển thị thông điệp lỗi tương ứng.

---

## 9. QUY TẮC NGHIỆP VỤ VÀ TIÊU CHÍ CHẤP NHẬN (BUSINESS RULES & ACCEPTANCE CRITERIA)
1. **BR-01 (Phân biệt chữ hoa/thường):** Tên người dùng `standard_user` phân biệt tuyệt đối với `Standard_user` hoặc `STANDARD_USER`. Nhập sai chữ hoa/thường bị tính là không khớp tài khoản.
2. **BR-02 (Thứ tự ưu tiên lỗi rỗng):** Nếu cả `Username` và `Password` đều để trống cùng lúc, hệ thống kiểm tra và ưu tiên hiển thị thông báo lỗi trường đầu tiên: `Username is required`.
3. **BR-03 (Bảo vệ tài khoản khóa):** Tài khoản bị khóa tuyệt đối không được phép đăng nhập vào hệ thống dù mật khẩu hoàn toàn chính xác.
4. **BR-04 (An toàn thông tin):** Trường hợp thông tin không khớp, hệ thống không chỉ ra chi tiết "sai tên" hay "sai mật khẩu" nhằm bảo mật chống dò quét tài khoản.
