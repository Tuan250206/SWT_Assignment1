# BẢNG QUYẾT ĐỊNH (DECISION TABLE TESTING) – FR-01: ĐĂNG NHẬP (NV3)

---

## 1. NGUYÊN TẮC THIẾT KẾ
Theo yêu cầu NV3, thiết kế **Bảng Quyết Định (Decision Table)** kết hợp các điều kiện:
- `Username` rỗng hay không rỗng.
- `Password` rỗng hay không rỗng.
- Cặp thông tin tài khoản đúng hay sai.
- Trạng thái tài khoản (bình thường hay bị khóa).

Sinh ra **5 quy tắc nghiệp vụ (Rules - R1 đến R5)** tương ứng với 5 ca kiểm thử chuẩn `TC-LOGIN-DT1` đến `TC-LOGIN-DT5`.

---

## 2. BẢNG QUYẾT ĐỊNH (DECISION TABLE)

| Thành phần | Mã | Mô tả điều kiện / Hành động | R1 (TC-LOGIN-DT1) | R2 (TC-LOGIN-DT2) | R3 (TC-LOGIN-DT3) | R4 (TC-LOGIN-DT4) | R5 (TC-LOGIN-DT5) |
| :--- | :---: | :--- | :---: | :---: | :---: | :---: | :---: |
| **Conditions** | **C1** | Username để trống (*Empty*)? | **Y** | **N** | **N** | **N** | **N** |
| | **C2** | Password để trống (*Empty*)? | **–** | **Y** | **N** | **N** | **N** |
| | **C3** | Cặp Username / Password đúng (*Valid pair*)? | **–** | **–** | **N** | **Y** | **Y** |
| | **C4** | Tài khoản bị khóa (*Account is locked*)? | **–** | **–** | **–** | **Y** | **N** |
| **Actions** | **A1** | Báo lỗi: `Username is required` | **X** | | | | |
| | **A2** | Báo lỗi: `Password is required` | | **X** | | | |
| | **A3** | Báo lỗi: `Username and password do not match any user in this service` | | | **X** | | |
| | **A4** | Báo lỗi: `Sorry, this user has been locked out.` | | | | **X** | |
| | **A5** | Đăng nhập thành công, chuyển hướng sang `inventory.html` | | | | | **X** |

---

## 3. DANH SÁCH 5 TEST CASE TƯƠNG ỨNG TỪ BẢNG QUYẾT ĐỊNH

| Quy tắc | Mã Test Case | Dữ liệu kiểm thử (Username) | Dữ liệu kiểm thử (Password) | Kết quả mong đợi (Expected Result) |
| :---: | :---: | :---: | :---: | :--- |
| **R1** | `TC-LOGIN-DT1` | `""` (chuỗi rỗng) | `secret_sauce` | Chặn đăng nhập. Báo lỗi: `Username is required` |
| **R2** | `TC-LOGIN-DT2` | `standard_user` | `""` (chuỗi rỗng) | Chặn đăng nhập. Báo lỗi: `Password is required` |
| **R3** | `TC-LOGIN-DT3` | `locked_out_user` | `wrong_pass` | Chặn đăng nhập. Báo lỗi: `Username and password do not match any user in this service` |
| **R4** | `TC-LOGIN-DT4` | `locked_out_user` | `secret_sauce` | Chặn đăng nhập. Báo lỗi: `Sorry, this user has been locked out.` |
| **R5** | `TC-LOGIN-DT5` | `standard_user` | `secret_sauce` | Đăng nhập thành công. Chuyển hướng sang `inventory.html` |
