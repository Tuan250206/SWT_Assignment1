# THƯ MỤC LƯU TRỮ BẰNG CHỨNG KIỂM THỬ (TEST EVIDENCE DIRECTORY)

Thư mục này lưu trữ hình ảnh chụp màn hình (*Screenshots*) làm bằng chứng thực tế cho Assignment 1:

---

## 1. Bằng chứng Thực thi Tự động (NV1 & NV5)
- `01_mvn_test_nv1.png`: Ảnh chụp terminal chạy `mvn clean test` cho NV1 (5 test cases, BUILD SUCCESS).
- `02_mvn_test_nv5.png`: Ảnh chụp terminal chạy `mvn clean test` cho NV5 (8 test cases bao phủ toàn bộ EP/DT, BUILD SUCCESS).

---

## 2. Bằng chứng Thực thi Thủ công (NV4)
- `evidence_EP1.png`: Ảnh chụp đăng nhập thành công bằng `standard_user` / `secret_sauce` (chuyển sang `inventory.html`).
- `evidence_EP2.png`: Ảnh chụp báo lỗi khi đăng nhập bằng `locked_out_user` (`Sorry, this user has been locked out.`).
- `evidence_EP3.png`: Ảnh chụp báo lỗi để trống Username (`Username is required`).
- `evidence_EP4.png`: Ảnh chụp báo lỗi Username không tồn tại `abc_user`.
- `evidence_EP5.png`: Ảnh chụp báo lỗi Username sai chữ hoa/thường `Standard_User`.
- `evidence_PWD2.png`: Ảnh chụp báo lỗi mật khẩu sai `wrong_pass`.
- `evidence_PWD3.png`: Ảnh chụp báo lỗi để trống mật khẩu (`Password is required`).
- `evidence_DT3.png`: Ảnh chụp kiểm tra quy tắc R3 (`locked_out_user` / `wrong_pass`).
