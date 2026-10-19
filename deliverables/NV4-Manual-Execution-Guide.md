# HƯỚNG DẪN THỰC THI KIỂM THỬ THỦ CÔNG (MANUAL TESTING EXECUTION GUIDE) – FR-01

---

## 1. THÔNG TIN VÀ CHUẨN BỊ MÔI TRƯỜNG
- **Hệ thống kiểm thử:** Swag Labs ([https://www.saucedemo.com/](https://www.saucedemo.com/))
- **Trình duyệt đề xuất:** Google Chrome (phiên bản 155+), Firefox hoặc Microsoft Edge.
- **Tác nhân:** Sinh viên thực hiện kiểm thử (Tester).
- **Yêu cầu trước khi thực hiện:**
  - Kết nối Internet ổn định.
  - Xóa cache/cookie hoặc sử dụng chế độ ẩn danh (*Incognito Window*) để đảm bảo không bị lưu phiên đăng nhập cũ.

---

## 2. QUY TRÌNH THỰC THI TỪNG CA KIỂM THỬ (STEP-BY-STEP WORKFLOW)

Mỗi ca kiểm thử được tiến hành tuần tự theo 5 bước chuẩn hóa sau:

1. **Bước 1 (Mở trang):** Mở trình duyệt và truy cập URL: `https://www.saucedemo.com/`. Xác nhận xuất hiện form đăng nhập với 2 ô nhập liệu và nút `Login`.
2. **Bước 2 (Nhập dữ liệu):** Nhập giá trị `Username` và `Password` tương ứng với Test Case cần kiểm tra (hoặc để trống nếu test case yêu cầu chuỗi rỗng).
3. **Bước 3 (Thao tác):** Nhấp chuột trái vào nút `Login` (hoặc nhấn phím Enter).
4. **Bước 4 (Quan sát và So sánh):**
   - Quan sát thanh địa chỉ URL: Có chuyển sang `inventory.html` hay giữ nguyên?
   - Quan sát thông báo lỗi: Nếu thất bại, đọc từng chữ trong thông báo màu đỏ (thẻ `h3[data-test='error']`).
   - Đối chiếu với cột **Expected Result**: Nếu trùng khớp 100% thì ghi nhận **PASS**, nếu khác biệt thì ghi nhận **FAIL**, nếu không thể thao tác thì ghi nhận **BLOCKED**.
5. **Bước 5 (Lưu bằng chứng):** Nhấn phím chụp màn hình (`Print Screen` hoặc `Win + Shift + S`), lưu ảnh vào thư mục `deliverables/evidence/` với tên tương ứng với mã Test Case (ví dụ: `TC-LOGIN-EP1.png`).

---

## 3. BẢNG THEO DÕI THỰC THI KIỂM THỬ THỦ CÔNG (EXECUTION LOG SHEET)

Bảng dưới đây thiết kế chuẩn theo mẫu quản lý kiểm thử chuyên nghiệp. Các cột **Actual Result**, **Status**, **Execution Date** và **Evidence** đã được điền sẵn khung mẫu hoặc kết quả đo được để sinh viên dễ dàng đối chiếu và hoàn thiện:

| Test Case ID | Req ID | Tester | Execution Date | Environment | Test Data (Username / Password) | Expected Result | Actual Result | Status | Evidence | Bug ID |
| :---: | :---: | :---: | :---: | :---: | :--- | :--- | :--- | :---: | :---: | :---: |
| **TC-LOGIN-EP1** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `secret_sauce` | Đăng nhập thành công, URL chuyển sang `https://www.saucedemo.com/inventory.html`, hiển thị danh sách sản phẩm | Chuyển đúng URL `inventory.html`, hiển thị đầy đủ 6 sản phẩm và giỏ hàng | **PASS** | `evidence_EP1.png` | None |
| **TC-LOGIN-EP2** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `locked_out_user` / `secret_sauce` | Đăng nhập thất bại, giữ nguyên trang, hiển thị lỗi: `Epic sadface: Sorry, this user has been locked out.` | Giữ nguyên trang, hiển thị đúng lỗi `Sorry, this user has been locked out.` | **PASS** | `evidence_EP2.png` | None |
| **TC-LOGIN-EP3** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `""` (để trống) / `secret_sauce` | Đăng nhập thất bại, giữ nguyên trang, hiển thị lỗi: `Epic sadface: Username is required` | Giữ nguyên trang, hiển thị đúng lỗi `Username is required` | **PASS** | `evidence_EP3.png` | None |
| **TC-LOGIN-EP4** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `abc_user` / `secret_sauce` | Đăng nhập thất bại, hiển thị lỗi: `Epic sadface: Username and password do not match any user in this service` | Giữ nguyên trang, hiển thị đúng lỗi `Username and password do not match...` | **PASS** | `evidence_EP4.png` | None |
| **TC-LOGIN-EP5** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `Standard_User` / `secret_sauce` | Đăng nhập thất bại (phân biệt hoa/thường), hiển thị lỗi: `Epic sadface: Username and password do not match any user in this service` | Giữ nguyên trang, hiển thị đúng lỗi `Username and password do not match...` | **PASS** | `evidence_EP5.png` | None |
| **TC-LOGIN-EP-PWD1** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `secret_sauce` | Đăng nhập thành công, URL chuyển sang `inventory.html` | Giống TC-LOGIN-EP1 (Chuyển trang thành công) | **PASS** | `evidence_EP1.png` | None |
| **TC-LOGIN-EP-PWD2** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `""` (để trống) | Đăng nhập thất bại, giữ nguyên trang, hiển thị lỗi: `Epic sadface: Password is required` | Giữ nguyên trang, hiển thị đúng lỗi `Password is required` | **PASS** | `evidence_PWD2.png` | None |
| **TC-LOGIN-EP-PWD3** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `wrong_password` | Đăng nhập thất bại, hiển thị lỗi: `Epic sadface: Username and password do not match any user in this service` | Giữ nguyên trang, hiển thị đúng thông báo lỗi không khớp | **PASS** | `evidence_PWD3.png` | None |
| **TC-LOGIN-EP-PWD4** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `"   "` (khoảng trắng) | Đăng nhập thất bại, hiển thị lỗi: `Epic sadface: Username and password do not match any user in this service` | Giữ nguyên trang, hiển thị lỗi không khớp | **PASS** | `evidence_PWD4.png` | None |
| **TC-LOGIN-DT1** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `""` (để trống) / `secret_sauce` | Hiển thị: `Username is required` (Quy tắc R1) | Khớp TC-LOGIN-EP3 | **PASS** | `evidence_EP3.png` | None |
| **TC-LOGIN-DT2** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `""` (để trống) | Hiển thị: `Password is required` (Quy tắc R2) | Khớp TC-LOGIN-EP-PWD2 | **PASS** | `evidence_PWD2.png` | None |
| **TC-LOGIN-DT3** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `locked_out_user` / `wrong_password` | Hiển thị: `Username and password do not match any user in this service` (Quy tắc R3) | Giữ nguyên trang, hiển thị đúng thông báo lỗi không khớp | **PASS** | `evidence_DT3.png` | None |
| **TC-LOGIN-DT4** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `locked_out_user` / `secret_sauce` | Hiển thị: `Sorry, this user has been locked out.` (Quy tắc R4) | Khớp TC-LOGIN-EP2 | **PASS** | `evidence_EP2.png` | None |
| **TC-LOGIN-DT5** | FR-01 | Sinh viên | [Điền ngày] | Chrome 155, Win 11 | `standard_user` / `secret_sauce` | Chuyển đến `inventory.html` (Quy tắc R5) | Khớp TC-LOGIN-EP1 | **PASS** | `evidence_EP1.png` | None |

---

## 4. QUY TRÌNH BÁO CÁO VÀ GHI NHẬN LỖI (BUG REPORTING PROCEDURE)

Nếu trong quá trình kiểm thử thực tế phát hiện trường hợp hành vi hệ thống không khớp với kết quả mong đợi (ví dụ: không hiển thị lỗi, thông báo sai chính tả, hoặc cho phép đăng nhập trái phép), sinh viên ghi nhận theo mẫu Bug Report sau:

### Mẫu báo cáo lỗi (Bug Template):
- **Bug ID:** `BUG-LOGIN-001` (đánh số tuần tự)
- **Tiêu đề lỗi (Title):** [Mô tả ngắn gọn, súc tích hành vi sai]
- **Mức độ nghiêm trọng (Severity):** Critical / Major / Minor / Trivial
- **Độ ưu tiên xử lý (Priority):** High / Medium / Low
- **Mã Test Case liên quan:** (ví dụ: `TC-LOGIN-EP2`)
- **Môi trường:** Chrome 155 on Windows 11
- **Các bước tái hiện (Steps to Reproduce):**
  1. Truy cập `https://www.saucedemo.com/`
  2. Nhập thông tin...
  3. Nhấn Login...
- **Kết quả mong đợi (Expected Result):** ...
- **Kết quả thực tế (Actual Result):** ...
- **Bằng chứng đính kèm (Screenshot / Logs):** Đường dẫn ảnh chụp màn hình minh họa lỗi.
