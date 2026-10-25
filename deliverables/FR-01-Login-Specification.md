# ĐẶC TẢ YÊU CẦU CHỨC NĂNG & ĐÁNH GIÁ RỦI RO: FR-01 – ĐĂNG NHẬP (USER AUTHENTICATION)

---

## 1. THÔNG TIN CHUNG
- **Mã yêu cầu (Requirement ID):** `FR-01`
- **Tên chức năng (Feature Name):** Đăng nhập hệ thống (User Authentication)
- **Hệ thống áp dụng:** Website Swag Labs ([https://www.saucedemo.com/](https://www.saucedemo.com/))
- **Môn học:** Kiểm Thử Phần Mềm (Software Testing)
- **Học phần:** Assignment 1 – Black-box Testing & Test Automation

---

## 2. MỤC TIÊU (OBJECTIVE)
Cung cấp cơ chế xác thực danh tính người dùng vào hệ thống Swag Labs thông qua tên đăng nhập (`Username`) và mật khẩu (`Password`). Đảm bảo:
1. Người dùng có tài khoản hợp lệ được cấp quyền truy cập vào khu vực mua hàng (`inventory.html`).
2. Hệ thống kiểm soát chặt chẽ và hiển thị chính xác **1 trong 4 thông báo lỗi** tiêu chuẩn đối với các trường hợp để trống thông tin, thông tin không chính xác hoặc tài khoản bị khóa.

---

## 3. TÁC NHÂN (ACTOR)
- **Người dùng cuối (Customer / Tester):** Người dùng truy cập trang chủ để xác thực danh tính và mua hàng.

---

## 4. TIỀN ĐIỀU KIỆN (PRECONDITIONS)
1. Người dùng có kết nối Internet ổn định và sử dụng trình duyệt web tương thích (Chrome, Firefox, Edge).
2. Người dùng truy cập thành công vào URL gốc: `https://www.saucedemo.com/`.
3. Form đăng nhập hiển thị đầy đủ:
   - Ô nhập tên đăng nhập: `#user-name`
   - Ô nhập mật khẩu: `#password`
   - Nút đăng nhập: `#login-button`

---

## 5. DỮ LIỆU ĐẦU VÀO (INPUTS)
| Tên trường | Kiểu dữ liệu | Bắt buộc | Ràng buộc kỹ thuật |
| :--- | :--- | :---: | :--- |
| **Username** | Text (chuỗi ký tự) | Có | Phân biệt chữ hoa và chữ thường (*case-sensitive*). Không được để trống. |
| **Password** | Text (masked) | Có | Trường mật khẩu bị ẩn ký tự hiển thị. Không được để trống. |

---

## 6. LUỒNG XỬ LÝ (FLOW OF EVENTS)

### 6.1. Luồng chính (Main Flow - Đăng nhập thành công)
1. Người dùng truy cập `https://www.saucedemo.com/`.
2. Người dùng nhập `Username` hợp lệ và đang hoạt động (ví dụ: `standard_user`).
3. Người dùng nhập `Password` chính xác tương ứng (ví dụ: `secret_sauce`).
4. Người dùng nhấn nút **Login**.
5. Hệ thống xác thực danh tính thành công.
6. Hệ thống điều hướng người dùng sang trang danh sách sản phẩm:
   - URL chuyển thành: `https://www.saucedemo.com/inventory.html`
   - Vùng danh sách sản phẩm `#inventory_container` xuất hiện đầy đủ.

### 6.2. Các luồng ngoại lệ (Alternative / Exception Flows - Đăng nhập thất bại)
Hệ thống chặn điều hướng và hiển thị chính xác **1 trong 4 thông báo lỗi**:

| Luồng | Điều kiện kích hoạt | Thông báo lỗi hiển thị tại `[data-test='error']` |
| :---: | :--- | :--- |
| **E1** | Người dùng để trống trường `Username` (dù Password có nhập hay không). | `Epic sadface: Username is required` |
| **E2** | Người dùng đã nhập `Username`, nhưng để trống trường `Password`. | `Epic sadface: Password is required` |
| **E3** | `Username` không tồn tại (`abc_user`), HOẶC `Password` sai (`wrong_pass`), HOẶC sai quy cách chữ hoa/thường (`Standard_User`). | `Epic sadface: Username and password do not match any user in this service` |
| **E4** | Người dùng nhập tài khoản bị khóa (`locked_out_user`) với mật khẩu đúng `secret_sauce`. | `Epic sadface: Sorry, this user has been locked out.` |

---

## 7. ĐÁNH GIÁ RỦI RO (RISK ANALYSIS) - YÊU CẦU NV2
Đánh giá mức độ rủi ro theo ma trận xác suất và mức độ tác động (*Risk = Probability × Impact*):

- **Xác suất xảy ra lỗi ($P$ - Probability):** **`3`** (Mức trung bình). Người dùng thường xuyên thao tác nhập sai thông tin, quên mật khẩu hoặc nhập sai quy cách chữ hoa/thường.
- **Mức độ tác động ($I$ - Impact):** **`4`** (Mức nghiêm trọng cao). Chức năng Đăng nhập (Authentication) là cổng kiểm soát truy cập duy nhất vào hệ thống. Lỗi ở chức năng này sẽ chặn toàn bộ luồng nghiệp vụ phía sau (xem hàng, thêm giỏ hàng, thanh toán).
- **Chỉ số rủi ro ($R$ - Risk Score):**
  $$R = P \times I = 3 \times 4 = 12 \quad \Longrightarrow \quad \textbf{Mức rủi ro CAO (High Risk)}$$

**Kết luận chiến lược kiểm thử:** Do mức độ rủi ro $R = 12$, chức năng Đăng nhập cần được thiết kế kiểm thử toàn diện với độ bao phủ cao (kết hợp Phân hoạch tương đương, Bảng quyết định) và được tự động hóa (Test Automation) để chạy hồi quy trong mọi bản build.

---

## 8. QUY TẮC NGHIỆP VỤ (BUSINESS RULES)
1. **BR-01 (Case Sensitivity):** Phân biệt chữ hoa/thường đối với Username (`standard_user` khác `Standard_User`).
2. **BR-02 (Thứ tự ưu tiên lỗi rỗng):** Nếu cả Username và Password đều rỗng, hệ thống ưu tiên bắt lỗi trường đầu tiên: `Username is required`.
3. **BR-03 (Bảo vệ tài khoản khóa):** Tài khoản bị khóa tuyệt đối không được phép đăng nhập dù mật khẩu chính xác.
4. **BR-04 (Bảo mật thông tin):** Trường hợp thông tin không khớp, hệ thống không chỉ ra chi tiết "sai tên" hay "sai mật khẩu" nhằm bảo mật chống dò quét tài khoản.
