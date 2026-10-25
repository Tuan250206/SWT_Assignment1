# PHÂN HOẠCH TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING) – TRƯỜNG USERNAME (NV3)

---

## 1. NGUYÊN TẮC THIẾT KẾ
Phân chia miền giá trị đầu vào của trường `Username` thành các lớp tương đương hợp lệ (*Valid*) và không hợp lệ (*Invalid*).

Dựa trên yêu cầu NV3, trường `Username` được phân thành **5 lớp tương đương (EP1 đến EP5)**:

---

## 2. BẢNG PHÂN HOẠCH TƯƠNG ĐƯƠNG USERNAME (EP TABLE)

| Mã lớp | Loại lớp | Mô tả lớp tương đương | Giá trị đại diện (Username) | Password đi kèm | Kết quả mong đợi (Expected Outcome) | Mã Test Case |
| :---: | :---: | :--- | :---: | :---: | :--- | :---: |
| **EP1** | Hợp lệ (*Valid*) | Username tồn tại và đang hoạt động bình thường | `standard_user` | `secret_sauce` | Đăng nhập thành công, điều hướng đến `inventory.html` | `TC-LOGIN-EP1` |
| **EP2** | Không hợp lệ (*Invalid*) | Username tồn tại nhưng ở trạng thái bị khóa | `locked_out_user` | `secret_sauce` | Báo lỗi: `Sorry, this user has been locked out.` | `TC-LOGIN-EP2` |
| **EP3** | Không hợp lệ (*Invalid*) | Username để trống (chuỗi ký tự rỗng) | `""` (chuỗi rỗng) | `secret_sauce` | Báo lỗi: `Username is required` | `TC-LOGIN-EP3` |
| **EP4** | Không hợp lệ (*Invalid*) | Username không tồn tại trong hệ thống | `abc_user` | `secret_sauce` | Báo lỗi: `Username and password do not match any user in this service` | `TC-LOGIN-EP4` |
| **EP5** | Không hợp lệ (*Invalid*) | Username sai quy cách chữ hoa / chữ thường (*Case-sensitivity*) | `Standard_User` | `secret_sauce` | Báo lỗi: `Username and password do not match any user in this service` | `TC-LOGIN-EP5` |

---

## 3. CHI TIẾT CÁC CA KIỂM THỬ THIẾT KẾ
- **`TC-LOGIN-EP1`**: Input `standard_user` / `secret_sauce` $\rightarrow$ Chuyển sang `inventory.html`.
- **`TC-LOGIN-EP2`**: Input `locked_out_user` / `secret_sauce` $\rightarrow$ Thông báo lỗi `Sorry, this user has been locked out.`.
- **`TC-LOGIN-EP3`**: Input `""` / `secret_sauce` $\rightarrow$ Thông báo lỗi `Username is required`.
- **`TC-LOGIN-EP4`**: Input `abc_user` / `secret_sauce` $\rightarrow$ Thông báo lỗi `Username and password do not match any user in this service`.
- **`TC-LOGIN-EP5`**: Input `Standard_User` / `secret_sauce` $\rightarrow$ Thông báo lỗi `Username and password do not match any user in this service`.
