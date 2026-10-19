# BẢNG QUYẾT ĐỊNH (DECISION TABLE TESTING) – FR-01: ĐĂNG NHẬP

---

## 1. NGUYÊN TẮC THIẾT KẾ
Kỹ thuật **Bảng quyết định (Decision Table Testing - DT)** là phương pháp kiểm thử hộp đen tối ưu để mô hình hóa các logic điều kiện và hành vi phức tạp của hệ thống khi có sự kết hợp giữa nhiều biến đầu vào.

Theo đề bài Assignment 1 (trang 9), bảng quyết định kiểm thử chức năng Đăng nhập bao gồm:
- **4 Điều kiện (Conditions - C1 đến C4)**
- **5 Hành động (Actions - A1 đến A5)**
- **5 Quy tắc nghiệp vụ (Rules - R1 đến R5)** tương ứng với 5 ca kiểm thử chuẩn `TC-LOGIN-DT1` đến `TC-LOGIN-DT5`.

---

## 2. BẢNG QUYẾT ĐỊNH (DECISION TABLE)

| Thành phần | Mã | Mô tả điều kiện / Hành động | R1 (TC-LOGIN-DT1) | R2 (TC-LOGIN-DT2) | R3 (TC-LOGIN-DT3) | R4 (TC-LOGIN-DT4) | R5 (TC-LOGIN-DT5) |
| :--- | :---: | :--- | :---: | :---: | :---: | :---: | :---: |
| **Conditions** | **C1** | Username để trống (*Empty*)? | **Y** | **N** | **N** | **N** | **N** |
| | **C2** | Password để trống (*Empty*)? | **–** | **Y** | **N** | **N** | **N** |
| | **C3** | Cặp Username / Password đúng (*Valid pair*)? | **–** | **–** | **N** | **Y** | **Y** |
| | **C4** | Tài khoản bị khóa (*Account is locked*)? | **–** | **–** | **–** | **Y** | **N** |
| **Actions** | **A1** | Hiển thị thông báo: `Username is required` | **X** | | | | |
| | **A2** | Hiển thị thông báo: `Password is required` | | **X** | | | |
| | **A3** | Hiển thị thông báo: `Username and password do not match any user in this service` | | | **X** | | |
| | **A4** | Hiển thị thông báo: `Sorry, this user has been locked out.` | | | | **X** | |
| | **A5** | Đăng nhập thành công, chuyển hướng đến `inventory.html` | | | | | **X** |

---

## 3. GIẢI THÍCH KÝ HIỆU VÀ TÍNH LOGIC
- **`Y` (Yes):** Điều kiện được thỏa mãn (Đúng).
- **`N` (No):** Điều kiện không được thỏa mãn (Sai).
- **`–` (Don't Care / Irrelevant):** Điều kiện không làm thay đổi kết quả của quy tắc.
  - Tại **R1**: Khi `Username` rỗng (`C1 = Y`), hệ thống ưu tiên bắt lỗi trường đầu tiên ngay lập tức. Do đó, việc `Password` có rỗng hay không (`C2`), hay cặp tài khoản có đúng hay không (`C3`, `C4`) hoàn toàn **không ảnh hưởng** đến hành động hiển thị lỗi `Username is required`.
  - Tại **R2**: Khi `Username` có giá trị (`C1 = N`) và `Password` rỗng (`C2 = Y`), hệ thống chặn lại và báo `Password is required` trước khi thực hiện bước xác thực thông tin tài khoản với cơ sở dữ liệu (`C3`, `C4 = –`).
  - Tại **R3**: Khi cả Username và Password đều không rỗng (`C1 = N, C2 = N`), nhưng cặp thông tin không khớp (`C3 = N`), hệ thống không cần kiểm tra trạng thái khóa (`C4 = –`) mà báo lỗi không khớp ngay lập tức.
- **`X`:** Hành động được thực thi tương ứng với quy tắc.

---

## 4. BẢNG DỮ LIỆU KIỂM THỬ TƯƠNG ỨNG (TEST CASES DERIVED FROM DECISION TABLE)

| Quy tắc | Mã Test Case | Dữ liệu kiểm thử (Username) | Dữ liệu kiểm thử (Password) | Kết quả mong đợi (Expected Result) | Liên kết EP |
| :---: | :---: | :---: | :---: | :--- | :---: |
| **R1** | `TC-LOGIN-DT1` | `""` (chuỗi rỗng) | `secret_sauce` | Đăng nhập thất bại. Hiển thị: `Username is required` | `TC-LOGIN-EP3` |
| **R2** | `TC-LOGIN-DT2` | `standard_user` | `""` (chuỗi rỗng) | Đăng nhập thất bại. Hiển thị: `Password is required` | `TC-LOGIN-EP-PWD2` |
| **R3** | `TC-LOGIN-DT3` | `locked_out_user` *(hoặc `standard_user`)* | `wrong_password` | Đăng nhập thất bại. Hiển thị: `Username and password do not match any user in this service` | `TC-LOGIN-EP-PWD3` |
| **R4** | `TC-LOGIN-DT4` | `locked_out_user` | `secret_sauce` | Đăng nhập thất bại. Hiển thị: `Sorry, this user has been locked out.` | `TC-LOGIN-EP2` |
| **R5** | `TC-LOGIN-DT5` | `standard_user` | `secret_sauce` | Đăng nhập thành công. Chuyển hướng đến `inventory.html` | `TC-LOGIN-EP1` |
