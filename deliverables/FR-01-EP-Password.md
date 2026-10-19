# PHÂN HOẠCH TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING) – TRƯỜNG PASSWORD

---

## 1. NGUYÊN TẮC VÀ BỐI CẢNH THIẾT KẾ
Theo yêu cầu mở rộng của giảng viên môn Kiểm Thử Phần Mềm, sinh viên thực hiện phân tích các lớp tương đương cho trường `Password`.

> [!NOTE]
> **Lưu ý nghiệp vụ:** 
> Hệ thống SauceDemo không công bố quy tắc ràng buộc độ dài tối thiểu hay độ phức tạp mật khẩu (chữ hoa, số, ký tự đặc biệt). Do đó, thiết kế kiểm thử chỉ tập trung vào các trạng thái dữ liệu thực tế: mật khẩu hợp lệ (khớp tài khoản), mật khẩu rỗng, mật khẩu sai và trường hợp mở rộng mật khẩu chỉ chứa khoảng trắng.
> Tài khoản `standard_user` được chọn làm tài khoản mặc định để cô lập biến kiểm thử cho trường `Password`.

---

## 2. BẢNG PHÂN HOẠCH TƯƠNG ĐƯƠNG CHO PASSWORD (EP TABLE)

| Mã lớp | Loại lớp | Mô tả lớp tương đương | Giá trị đại diện | Username sử dụng | Kết quả mong đợi (Expected Outcome) | Mã Test Case |
| :---: | :---: | :--- | :---: | :---: | :--- | :---: |
| **EC-PWD1** | Hợp lệ (*Valid*) | Mật khẩu chính xác khớp với tài khoản | `secret_sauce` | `standard_user` | Đăng nhập thành công; Chuyển hướng đến `inventory.html` | `TC-LOGIN-EP-PWD1` |
| **EC-PWD2** | Không hợp lệ (*Invalid*) | Mật khẩu để trống (chuỗi ký tự rỗng) | `""` (chuỗi rỗng) | `standard_user` | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Password is required` | `TC-LOGIN-EP-PWD2` |
| **EC-PWD3** | Không hợp lệ (*Invalid*) | Mật khẩu không đúng (sai mật khẩu) | `wrong_password` | `standard_user` | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Username and password do not match any user in this service` | `TC-LOGIN-EP-PWD3` |
| **EC-PWD4** | Không hợp lệ / Bổ sung (*Invalid / Edge Case*) | Mật khẩu chỉ chứa các ký tự khoảng trắng (*Whitespace-only*) | `"   "` (3 khoảng trắng) | `standard_user` | Đăng nhập thất bại; Hiển thị thông báo: `Epic sadface: Username and password do not match any user in this service` *(Cần xác minh thực tế)* | `TC-LOGIN-EP-PWD4` |

---

## 3. CHI TIẾT CÁC CA KIỂM THỬ (TEST CASE SPECIFICATION)

### TC-LOGIN-EP-PWD1: Mật khẩu hợp lệ và khớp tài khoản
- **Mục tiêu:** Xác minh người dùng đăng nhập thành công khi nhập mật khẩu chính xác cho tài khoản đang hoạt động.
- **Dữ liệu kiểm thử:**
  - `Username`: `standard_user`
  - `Password`: `secret_sauce`
- **Các bước thực hiện:**
  1. Nhập `standard_user` vào ô `Username`.
  2. Nhập `secret_sauce` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thành công, điều hướng đến trang `inventory.html`.

---

### TC-LOGIN-EP-PWD2: Mật khẩu để trống
- **Mục tiêu:** Xác minh hệ thống kiểm tra trường bắt buộc và hiển thị thông báo lỗi khi không điền mật khẩu.
- **Dữ liệu kiểm thử:**
  - `Username`: `standard_user`
  - `Password`: `""` (để trống)
- **Các bước thực hiện:**
  1. Nhập `standard_user` vào ô `Username`.
  2. Để trống ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, hiển thị thông báo lỗi: `Epic sadface: Password is required`.

---

### TC-LOGIN-EP-PWD3: Mật khẩu sai (không khớp)
- **Mục tiêu:** Xác minh hệ thống từ chối đăng nhập và bảo mật thông tin khi người dùng nhập sai mật khẩu.
- **Dữ liệu kiểm thử:**
  - `Username`: `standard_user`
  - `Password`: `wrong_password`
- **Các bước thực hiện:**
  1. Nhập `standard_user` vào ô `Username`.
  2. Nhập `wrong_password` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi:** Đăng nhập thất bại, hiển thị thông báo lỗi: `Epic sadface: Username and password do not match any user in this service`.

---

### TC-LOGIN-EP-PWD4: Mật khẩu chỉ chứa khoảng trắng (Ca kiểm thử mở rộng)
- **Mục tiêu:** Kiểm tra xử lý chuỗi ký tự đặc biệt / biên khi mật khẩu chỉ chứa khoảng trắng trắng (`"   "`).
- **Phân loại:** Ca kiểm thử bổ sung (*Supplemental boundary test*).
- **Dữ liệu kiểm thử:**
  - `Username`: `standard_user`
  - `Password`: `"   "` (3 dấu cách)
- **Các bước thực hiện:**
  1. Nhập `standard_user` vào ô `Username`.
  2. Nhập `"   "` vào ô `Password`.
  3. Nhấn nút `Login`.
- **Kết quả mong đợi dự kiến:** Do mật khẩu phân biệt chính xác từng ký tự (không tự ý trim mật khẩu), mật khẩu này không khớp với `secret_sauce`, hệ thống sẽ trả về: `Epic sadface: Username and password do not match any user in this service`. *(Ghi nhận kết quả này cần được chạy và đối chiếu trên giao diện thực tế)*.
