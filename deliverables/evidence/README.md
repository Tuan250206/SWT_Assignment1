# THƯ MỤC LƯU TRỮ BẰNG CHỨNG KIỂM THỬ (TEST EVIDENCE DIRECTORY)

Thư mục này dùng để lưu trữ các hình ảnh chụp màn hình (*Screenshots*) làm bằng chứng thực tế cho bài Assignment 1.

---

## DANH MỤC CÁC HÌNH ẢNH CẦN CHỤP VÀ ĐẶT TÊN

### 1. Bằng chứng Thực thi Tự động (Automation Evidence - NV1)
1. `01_mvn_test_5_cases.png`: Ảnh chụp cửa sổ Terminal/Command Prompt chạy lệnh `mvn clean test` hiển thị kết quả `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0` và `BUILD SUCCESS`.
2. `02_browser_execution.png`: Ảnh chụp cửa sổ trình duyệt Chrome tự động mở khi chạy lệnh `mvn test -Dheadless=false -Dbrowser=chrome`.
3. `03_surefire_reports.png`: Ảnh chụp file báo cáo `TEST-vn.edu.softwaretesting.tests.LoginTest.xml` hoặc text summary trong thư mục `target/surefire-reports/`.

---

### 2. Bằng chứng Thực thi Thủ công (Manual Execution Evidence - NV4)
1. `evidence_EP1.png`: Ảnh chụp màn hình trang sau khi đăng nhập thành công bằng `standard_user` / `secret_sauce` (URL hiển thị `inventory.html`, danh sách sản phẩm và nút giỏ hàng).
2. `evidence_EP2.png`: Ảnh chụp màn hình báo lỗi khi đăng nhập bằng `locked_out_user` / `secret_sauce` (thông báo đỏ `Sorry, this user has been locked out.`).
3. `evidence_EP3.png`: Ảnh chụp màn hình báo lỗi khi để trống Username (thông báo đỏ `Username is required`).
4. `evidence_EP4.png`: Ảnh chụp màn hình báo lỗi khi nhập Username không tồn tại `abc_user` (thông báo đỏ `Username and password do not match any user in this service`).
5. `evidence_EP5.png`: Ảnh chụp màn hình báo lỗi khi nhập Username sai chữ hoa/thường `Standard_User` (thông báo đỏ `Username and password do not match...`).
6. `evidence_PWD2.png`: Ảnh chụp màn hình báo lỗi khi để trống Password (thông báo đỏ `Password is required`).
7. `evidence_PWD3.png`: Ảnh chụp màn hình báo lỗi khi nhập sai Password `wrong_password`.
8. `evidence_PWD4.png`: Ảnh chụp màn hình khi nhập mật khẩu chỉ chứa khoảng trắng `"   "`.
9. `evidence_DT3.png`: Ảnh chụp màn hình kiểm tra quy tắc R3 trong bảng quyết định (`locked_out_user` / `wrong_password`).

---

## HƯỚNG DẪN CHÈN VÀO BÁO CÁO WORD/PDF
- Chèn hình ảnh rõ nét, không bị mờ chữ.
- Ghi rõ chú thích hình ảnh: `Hình X: Bằng chứng kiểm thử ca kiểm thử [Mã TC]`.
- Giữ nguyên tỷ lệ khung hình thực tế khi chụp trên màn hình máy tính.
