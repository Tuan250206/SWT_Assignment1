# BÁO CÁO VÀ HƯỚNG DẪN THỰC THI KIỂM THỬ: NV1 (AUTOMATION TEST STARTER)

---

## 1. MÔI TRƯỜNG THỰC THI THỰC TẾ
Các thông số môi trường đã được kiểm tra và ghi nhận trực tiếp trên hệ thống:
- **Hệ điều hành:** Windows 11 Home / Pro (amd64, phiên bản 10.0)
- **Phiên bản Java (JDK):** `Java 24.0.2` (Oracle Corporation JDK build 24.0.2+12-54, tương thích cấu hình Java 17+ của dự án)
- **Phiên bản Apache Maven:** `3.9.11`
- **Phiên bản Trình duyệt Google Chrome:** `155.0.8059.85`
- **Thư viện JUnit 5:** `5.11.4` (JUnit Jupiter)
- **Thư viện Selenium WebDriver:** `4.27.0` (quản lý driver tự động qua Selenium Manager)
- **Surefire Plugin:** `3.5.2`

---

## 2. GIẢI THÍCH VAI TRÒ CÁC ANNOTATION JUNIT 5

### 2.1. `@BeforeEach`
- **Định nghĩa:** Là annotation thuộc gói `org.junit.jupiter.api.BeforeEach`.
- **Vai trò:** Đánh dấu một phương thức sẽ được tự động thực thi **ngay trước mỗi ca kiểm thử** (`@Test` hoặc mỗi lần lặp của `@ParameterizedTest`).
- **Ý nghĩa trong dự án:**
  - Trong `WebTestBase.java`: Phương thức `openBrowser()` được gắn `@BeforeEach` để khởi tạo một phiên WebDriver mới, cấu hình kích thước cửa sổ (`1440x900`), timeout và chế độ headless.
  - Trong `LoginTest.java`: Phương thức `openLoginPage()` được gắn `@BeforeEach` để mở URL gốc `https://www.saucedemo.com/` và khởi tạo đối tượng `LoginPage`.
  - **Lợi ích:** Đảm bảo nguyên tắc độc lập kiểm thử (*Test Isolation*). Mỗi test case bắt đầu trên một trình duyệt sạch, không bị ảnh hưởng bởi cookie, session hay dữ liệu nhập của test case trước đó.

### 2.2. `@ParameterizedTest`
- **Định nghĩa:** Là annotation thuộc gói `org.junit.jupiter.params.ParameterizedTest`.
- **Vai trò:** Cho phép một phương thức kiểm thử duy nhất có thể được thực thi nhiều lần với các bộ tham số đầu vào khác nhau (*Data-Driven Testing - Kiểm thử hướng dữ liệu*).
- **Ý nghĩa trong dự án:**
  - Thay vì viết 5 phương thức `@Test` riêng biệt cho 5 trường hợp đăng nhập, ta chỉ cần một phương thức `loginShouldMatchExpectedOutcome(username, password, expectedAccepted, expectedEvidence)`.
  - Giảm thiểu tối đa việc lặp lại mã nguồn kiểm thử (*DRY - Don't Repeat Yourself*), giúp việc bảo trì và mở rộng thêm các ca kiểm thử mới trở nên dễ dàng.
  - Hỗ trợ định dạng tên hiển thị sinh động qua thuộc tính `name = "{0}: user={1}, accepted={3}"`.

### 2.3. `@CsvFileSource`
- **Định nghĩa:** Là annotation thuộc gói `org.junit.jupiter.params.provider.CsvFileSource`.
- **Vai trò:** Đóng vai trò là nhà cung cấp dữ liệu (*ArgumentSource*) cho `@ParameterizedTest`, đọc dữ liệu trực tiếp từ tệp định dạng CSV.
- **Ý nghĩa trong dự án:**
  - Thuộc tính `resources = "/login-data.csv"` trỏ trực tiếp đến tệp dữ liệu trong thư mục `src/test/resources/`.
  - Thuộc tính `numLinesToSkip = 1` giúp bỏ qua dòng đầu tiên (dòng header tiêu đề).
  - Thuộc tính `emptyValue = ""` đảm bảo các trường để trống trong CSV được JUnit chuyển đổi thành chuỗi rỗng `""` thay vì giá trị `null`, ngăn ngừa ngoại lệ `IllegalArgumentException` khi truyền vào hàm `sendKeys()`.
  - Tách rời hoàn toàn tầng dữ liệu kiểm thử (Test Data) khỏi tầng mã nguồn kịch bản (Test Scripts).

---

## 3. QUÁ TRÌNH THỰC THI VÀ MỞ RỘNG MÃ NGUỒN

### 3.1. Chạy mã nguồn ban đầu (Baseline Test)
- **Lệnh thực hiện:**
  ```powershell
  mvn clean test
  ```
- **Kết quả thực tế ghi nhận:**
  - Số lượng test thực thi: **3 tests**
  - Số lượng lỗi (Failures/Errors): **0**
  - Trạng thái: **BUILD SUCCESS**
  - Thời gian thực thi: **27.22 giây**

### 3.2. Bổ sung hai test case mới vào `src/test/resources/login-data.csv`
Theo yêu cầu đề bài, hai trường hợp kiểm thử biên về trường rỗng được bổ sung:
```csv
username,password,accepted,expectedEvidence
standard_user,secret_sauce,true,inventory.html
locked_out_user,secret_sauce,false,locked out
standard_user,wrong_password,false,Username and password do not match
"",secret_sauce,false,Username is required
standard_user,"",false,Password is required
```
- Dòng 5: Kiểm tra khi `Username` rỗng (`""`), mong đợi thất bại (`accepted = false`) và thông báo chứa `Username is required`.
- Dòng 6: Kiểm tra khi `Password` rỗng (`""`), mong đợi thất bại (`accepted = false`) và thông báo chứa `Password is required`.

### 3.3. Xử lý an toàn chuỗi rỗng theo yêu cầu đề bài
- Theo đúng hướng dẫn kỹ thuật của đề bài: Chuỗi rỗng được ghi rõ dạng `""` trong tệp `login-data.csv`.
- Nhờ việc khai báo rõ `""`, JUnit Jupiter tự động phân tích thành chuỗi rỗng (empty String) thay vì giá trị `null`, giúp phương thức `sendKeys()` của Selenium WebDriver thực thi bình thường mà không phát sinh lỗi ngoại lệ `IllegalArgumentException (Keys to send should be a not null CharSequence)`.
- Nhờ đó, toàn bộ mã nguồn Java của starter-code (`LoginPage.java`, `LoginTest.java`) được giữ nguyên bản, hoàn toàn không cần can thiệp hay thêm bất kỳ mã phức tạp nào.

### 3.4. Chạy lại toàn bộ test suite sau khi mở rộng
- **Lệnh thực hiện:**
  ```powershell
  mvn clean test
  ```
- **Kết quả thực tế ghi nhận:**
  - Số lượng test thực thi: **5 tests**
  - Số lượng thất bại: **0**
  - Số lượng lỗi: **0**
  - Trạng thái: **BUILD SUCCESS**
  - Thời gian thực thi: **10.97 giây** (thời gian chạy test suite: **8.58 giây**)

---

## 4. CHI TIẾT KẾT QUẢ TỪNG TEST CASE ĐO ĐƯỢC
Dữ liệu trích xuất từ file báo cáo Surefire XML (`target/surefire-reports/TEST-vn.edu.softwaretesting.tests.LoginTest.xml`):

| STT | Tên Test Case | Dữ liệu kiểm thử | Kết quả mong đợi | Kết quả thực tế | Trạng thái | Thời gian chạy |
| :---: | :--- | :--- | :--- | :--- | :---: | :---: |
| 1 | `TC-LOGIN-EP1` | `user=standard_user, pass=secret_sauce` | accepted=true, URL chứa `inventory.html` | accepted=true, URL chứa `inventory.html` | **PASS** | 4.29s |
| 2 | `TC-LOGIN-EP2` | `user=locked_out_user, pass=secret_sauce` | accepted=false, message chứa `locked out` | accepted=false, message chứa `locked out` | **PASS** | 4.61s |
| 3 | `TC-LOGIN-EP-PWD2` | `user=standard_user, pass=wrong_password` | accepted=false, message chứa `do not match` | accepted=false, message chứa `do not match` | **PASS** | 3.71s |
| 4 | `TC-LOGIN-EP3` | `user="", pass=secret_sauce` | accepted=false, message chứa `Username is required` | accepted=false, message chứa `Username is required` | **PASS** | 3.84s |
| 5 | `TC-LOGIN-EP-PWD3` | `user=standard_user, pass=""` | accepted=false, message chứa `Password is required` | accepted=false, message chứa `Password is required` | **PASS** | 3.69s |

---

## 5. HƯỚNG DẪN CHỤP ẢNH BẰNG CHỨNG (EVIDENCE SCREENSHOTS) CHO BÁO CÁO

Để đưa bằng chứng chân thực vào bài báo cáo nộp, sinh viên thực hiện các bước sau:

1. **Ảnh chụp Terminal kết quả BUILD SUCCESS (5 tests):**
   - Mở Terminal trong VS Code hoặc PowerShell.
   - Chạy lệnh: `mvn clean test`
   - Cuộn terminal đến đoạn:
     ```text
     [INFO] Running vn.edu.softwaretesting.tests.LoginTest
     ...
     [INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
     [INFO] ------------------------------------------------------------------------
     [INFO] BUILD SUCCESS
     [INFO] ------------------------------------------------------------------------
     ```
   - Chụp lại toàn màn hình terminal (bao gồm dấu thời gian hoặc đường dẫn thư mục dự án) và lưu vào `deliverables/evidence/01_mvn_test_5_cases.png`.

2. **Ảnh chụp chạy có giao diện (Headed mode):**
   - Chạy lệnh:
     ```powershell
     mvn test -Dheadless=false -Dbrowser=chrome
     ```
   - Quan sát trình duyệt Chrome tự động bật lên, điền thông tin và thực thi kiểm thử. Chụp lại cửa sổ trình duyệt và lưu vào `deliverables/evidence/02_browser_execution.png`.

3. **Ảnh chụp file kết quả Surefire Reports:**
   - Mở thư mục `target/surefire-reports/`.
   - Mở file `vn.edu.softwaretesting.tests.LoginTest.txt` hoặc mở VS Code chụp cấu trúc thư mục chứa file báo cáo XML. Lưu ảnh vào `deliverables/evidence/03_surefire_reports.png`.
