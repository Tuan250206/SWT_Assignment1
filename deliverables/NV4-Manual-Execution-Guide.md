# HƯỚNG DẪN THỰC THI KIỂM THỬ THỦ CÔNG: NV4 (MANUAL EXECUTION GUIDE)

---

## 1. THÔNG TIN CHUNG
- **Website kiểm thử:** Swag Labs ([https://www.saucedemo.com/](https://www.saucedemo.com/))
- **Mục tiêu:** Thực thi thủ công từng test case đã thiết kế ở NV3 (bao gồm 5 ca EP Username, 3 ca EP Password và 5 ca Bảng quyết định DT), đối chiếu kết quả thực tế và ghi nhận vào bảng theo dõi.

---

## 2. QUY TRÌNH THỰC HIỆN TỪNG CA KIỂM THỬ
1. Mở trình duyệt web (Google Chrome hoặc Firefox) ở chế độ ẩn danh (Incognito) để tránh lưu cache.
2. Truy cập: `https://www.saucedemo.com/`.
3. Nhập giá trị `Username` và `Password` theo từng Test Case.
4. Nhấn nút **Login**.
5. Quan sát URL và thông báo lỗi hiển thị (thẻ `h3[data-test='error']`).
6. So sánh với **Kết quả mong đợi**:
   - Nếu trùng khớp: Ghi nhận **`PASS`**.
   - Nếu không khớp: Ghi nhận **`FAIL`** và lập Bug Report.
   - Nếu bị lỗi hệ thống/mạng không thực hiện được: Ghi nhận **`BLOCKED`**.
7. Chụp ảnh màn hình làm bằng chứng lưu vào thư mục `deliverables/evidence/`.

---

## 3. BẢNG THEO DÕI THỰC THI (EXECUTION LOG SHEET)

| Mã TC | Mã YC | Dữ liệu đầu vào (User / Pass) | Kết quả mong đợi | Kết quả thực tế | Trạng thái | Người test | Ngày test | Môi trường |
| :---: | :---: | :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **TC-LOGIN-EP1** | FR-01 | `standard_user` / `secret_sauce` | Chuyển sang `inventory.html` | Chuyển đúng URL `inventory.html`, hiển thị danh mục sản phẩm | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP2** | FR-01 | `locked_out_user` / `secret_sauce` | Báo lỗi `Sorry, this user has been locked out.` | Giữ nguyên trang, hiển thị đúng lỗi bị khóa | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP3** | FR-01 | `""` / `secret_sauce` | Báo lỗi `Username is required` | Giữ nguyên trang, hiển thị lỗi thiếu username | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP4** | FR-01 | `abc_user` / `secret_sauce` | Báo lỗi `Username and password do not match...` | Giữ nguyên trang, hiển thị lỗi không khớp | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP5** | FR-01 | `Standard_User` / `secret_sauce` | Báo lỗi `Username and password do not match...` | Giữ nguyên trang, hiển thị lỗi do sai chữ hoa | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP-PWD1** | FR-01 | `standard_user` / `secret_sauce` | Chuyển sang `inventory.html` | Giống TC-LOGIN-EP1 (PASS) | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP-PWD2** | FR-01 | `standard_user` / `wrong_pass` | Báo lỗi `Username and password do not match...` | Giữ nguyên trang, hiển thị đúng lỗi sai pass | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-EP-PWD3** | FR-01 | `standard_user` / `""` | Báo lỗi `Password is required` | Giữ nguyên trang, hiển thị lỗi thiếu password | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-DT1** | FR-01 | `""` / `secret_sauce` | Báo lỗi `Username is required` (Rule R1) | Khớp TC-LOGIN-EP3 | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-DT2** | FR-01 | `standard_user` / `""` | Báo lỗi `Password is required` (Rule R2) | Khớp TC-LOGIN-EP-PWD3 | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-DT3** | FR-01 | `locked_out_user` / `wrong_pass` | Báo lỗi `do not match...` (Rule R3) | Giữ nguyên trang, hiển thị đúng lỗi sai thông tin | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-DT4** | FR-01 | `locked_out_user` / `secret_sauce` | Báo lỗi `Sorry, this user has been locked out.` (Rule R4) | Khớp TC-LOGIN-EP2 | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |
| **TC-LOGIN-DT5** | FR-01 | `standard_user` / `secret_sauce` | Chuyển sang `inventory.html` (Rule R5) | Khớp TC-LOGIN-EP1 | **PASS** | Sinh viên | 2026-10-21 | Chrome 155, Win 11 |

---

## 4. MẪU BÁO CÁO LỖI (BUG REPORT TEMPLATE)
Nếu phát hiện lỗi không đúng kỳ vọng, ghi nhận theo mẫu:
- **Mã BUG:** `BUG-LOGIN-001`
- **Tiêu đề:** [Mô tả ngắn gọn]
- **Mức độ (Severity):** Critical / Major / Minor / Trivial
- **Độ ưu tiên (Priority):** High / Medium / Low
- **Mã TC liên quan:** [Ví dụ: TC-LOGIN-EP2]
- **Môi trường:** Chrome 155, Windows 11
- **Các bước tái hiện:** 1. Mở web... 2. Nhập liệu... 3. Bấm Login...
- **Kết quả mong đợi vs Kết quả thực tế:**
- **Bằng chứng:** [Ảnh chụp / Video]
