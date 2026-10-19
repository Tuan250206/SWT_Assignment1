# PHÂN HOẠCH TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING) – TRƯỜNG USERNAME

---

## 1. NGUYÊN TẮC THIẾT KẾ
Kỹ thuật **Phân hoạch tương đương (Equivalence Partitioning - EP)** là kỹ thuật kiểm thử hộp đen trong đó miền dữ liệu đầu vào của trường `Username` được chia thành các lớp tương đương hợp lệ (*Valid Equivalence Classes*) và không hợp lệ (*Invalid Equivalence Classes*). Giả định cơ bản là nếu một giá trị đại diện trong lớp hoạt động đúng/sai thì tất cả các giá trị khác trong cùng lớp cũng sẽ có hành vi tương tự.

Dựa trên tài liệu đề bài Assignment 1 (trang 8), trường `Username` được phân tích thành **5 lớp tương đương (EC1 đến EC5)**.

---

## 2. BẢNG PHÂN HOẠCH TƯƠNG ĐƯƠNG (EP TABLE)

| Mã lớp | Loại lớp | Mô tả lớp tương đương | Giá trị đại diện | Điều kiện kiểm thử (Password đi kèm) | Kết quả mong đợi (Expected Outcome) | Mã Test Case |
| :---: | :---: | :--- | :---: | :---: | :--- | :---: |
| **EC1** | Hợp lệ (*Valid*) | Username tồn tại trong hệ thống và đang hoạt động bình thường | `standard_user` | `secret_sauce` (Mật khẩu đúng) | Đăng nhập thành công; Chuyển hướng đến `inventory.html` | `TC-LOGIN-EP1` |
| **EC2** | Không hợp lệ (*Invalid*) | Username tồn tại trong hệ thống nhưng đang ở trạng thái bị khóa (*locked out*) | `locked_out_user` | `secret_sauce` (Mật khẩu đúng) | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Sorry, this user has been locked out.` | `TC-LOGIN-EP2` |
| **EC3** | Không hợp lệ (*Invalid*) | Username để trống (chuỗi ký tự rỗng) | `""` (chuỗi rỗng) | `secret_sauce` (Mật khẩu bất kỳ) | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Username is required` | `TC-LOGIN-EP3` |
| **EC4** | Không hợp lệ (*Invalid*) | Username không tồn tại trong cơ sở dữ liệu hệ thống | `abc_user` | `secret_sauce` (Mật khẩu bất kỳ) | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Username and password do not match any user in this service` | `TC-LOGIN-EP4` |
| **EC5** | Không hợp lệ (*Invalid*) | Username tồn tại nhưng nhập sai định dạng chữ hoa / chữ thường (*Case-sensitive violation*) | `Standard_User` | `secret_sauce` (Mật khẩu đúng) | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Username and password do not match any user in this service` | `TC-LOGIN-EP5` |

---

## 3. CHI TIẾT CÁC CA KIỂM THỬ (TEST CASE SPECIFICATION)

### TC-LOGIN-EP1: Kiểm thử Username hợp lệ và đang hoạt động
- **Mục tiêu:** Xác minh người dùng có thể đăng nhập thành công khi nhập username chuẩn và mật khẩu chính xác.
- **Tiền điều kiện:** Đang mở trang `https://www.saucedemo.com/`.
- **Dữ liệu kiểm thử:**
  - `Username`: `standard_user`
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Nhập `standard_user` vào ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thành công, URL chuyển hướng đến `https://www.saucedemo.com/inventory.html`, hiển thị vùng danh mục sản phẩm.

---

### TC-LOGIN-EP2: Kiểm thử Username bị khóa
- **Mục tiêu:** Xác minh hệ thống chặn đăng nhập và thông báo lỗi rõ ràng đối với tài khoản đã bị khóa truy cập.
- **Tiền điều kiện:** Đang mở trang `https://www.saucedemo.com/`.
- **Dữ liệu kiểm thử:**
  - `Username`: `locked_out_user`
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Nhập `locked_out_user` vào ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, giữ nguyên trang đăng nhập, hiển thị thông báo lỗi chứa chuỗi: `Sorry, this user has been locked out.`

---

### TC-LOGIN-EP3: Kiểm thử Username để trống
- **Mục tiêu:** Xác minh hệ thống kiểm tra trường bắt buộc và cảnh báo khi người dùng không điền username.
- **Tiền điều kiện:** Đang mở trang `https://www.saucedemo.com/`.
- **Dữ liệu kiểm thử:**
  - `Username`: `""` (để trống)
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Để trống ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, hiển thị thông báo lỗi chứa chuỗi: `Username is required`

---

### TC-LOGIN-EP4: Kiểm thử Username không tồn tại
- **Mục tiêu:** Xác minh hệ thống từ chối đăng nhập khi tài khoản chưa từng được đăng ký trong hệ thống.
- **Tiền điều kiện:** Đang mở trang `https://www.saucedemo.com/`.
- **Dữ liệu kiểm thử:**
  - `Username`: `abc_user`
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Nhập `abc_user` vào ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, hiển thị thông báo lỗi chứa chuỗi: `Username and password do not match any user in this service`

---

### TC-LOGIN-EP5: Kiểm thử Username sai chữ hoa/thường
- **Mục tiêu:** Xác minh tính năng phân biệt chữ hoa và chữ thường (*case-sensitivity*) của hệ thống đối với tên tài khoản.
- **Tiền điều kiện:** Đang mở trang `https://www.saucedemo.com/`.
- **Dữ liệu kiểm thử:**
  - `Username`: `Standard_User` (hoặc `STANDARD_USER`)
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Nhập `Standard_User` vào ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, hiển thị thông báo lỗi chứa chuỗi: `Username and password do not match any user in this service`
