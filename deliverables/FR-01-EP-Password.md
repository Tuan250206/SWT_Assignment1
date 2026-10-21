# PHÂN HOẠCH TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING) – TRƯỜNG PASSWORD (NV3)

---

## 1. NGUYÊN TẮC THIẾT KẾ
Theo yêu cầu tự làm thêm của thành viên trong Nhiệm vụ 3 (NV3), trường `Password` được phân tích thành **3 lớp tương đương**:
1. Mật khẩu đúng (`secret_sauce`)
2. Mật khẩu sai (`wrong_pass`)
3. Mật khẩu rỗng (`""`)

Tài khoản `standard_user` được chọn làm giá trị cố định cho trường `Username` để cô lập biến kiểm thử cho trường `Password`.

---

## 2. BẢNG PHÂN HOẠCH TƯƠNG ĐƯƠNG PASSWORD (EP TABLE)

| Mã lớp | Loại lớp | Mô tả lớp tương đương | Giá trị đại diện (Password) | Username đi kèm | Kết quả mong đợi (Expected Outcome) | Mã Test Case |
| :---: | :---: | :--- | :---: | :---: | :--- | :---: |
| **PWD1** | Hợp lệ (*Valid*) | Mật khẩu đúng khớp với tài khoản | `secret_sauce` | `standard_user` | Đăng nhập thành công, điều hướng đến `inventory.html` | `TC-LOGIN-EP-PWD1` |
| **PWD2** | Không hợp lệ (*Invalid*) | Mật khẩu sai (không khớp tài khoản) | `wrong_pass` | `standard_user` | Báo lỗi: `Username and password do not match any user in this service` | `TC-LOGIN-EP-PWD2` |
| **PWD3** | Không hợp lệ (*Invalid*) | Mật khẩu để trống (chuỗi ký tự rỗng) | `""` (chuỗi rỗng) | `standard_user` | Báo lỗi: `Password is required` | `TC-LOGIN-EP-PWD3` |

---

## 3. CHI TIẾT CÁC CA KIỂM THỬ THIẾT KẾ
- **`TC-LOGIN-EP-PWD1`**: Input `standard_user` / `secret_sauce` $\rightarrow$ Chuyển sang `inventory.html`.
- **`TC-LOGIN-EP-PWD2`**: Input `standard_user` / `wrong_pass` $\rightarrow$ Thông báo lỗi `Username and password do not match any user in this service`.
- **`TC-LOGIN-EP-PWD3`**: Input `standard_user` / `""` $\rightarrow$ Thông báo lỗi `Password is required`.
