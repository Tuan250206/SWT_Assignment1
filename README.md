# Assignment 1 — SauceDemo Test Automation (JUnit 5 + Selenium)

Bộ kiểm thử tự động cho hệ thống SauceDemo (https://www.saucedemo.com) thuộc học phần Kiểm thử phần mềm.

## 1. Môi trường yêu cầu
- **Java:** JDK 17+ (đã xác thực trên JDK 17 và JDK 21)
- **Công cụ build:** Apache Maven 3.9+
- **Trình duyệt:** Google Chrome (phiên bản 155+)
- **Thư viện kiểm thử:** JUnit Jupiter 5.11.4, Selenium WebDriver 4.27.0, Surefire Plugin 3.5.2

## 2. Hướng dẫn chạy kiểm thử (Maven Commands)
Mở Terminal tại thư mục chứa file `pom.xml` và chạy một trong các lệnh sau:

```bash
# 1. Chạy bàn giao chuẩn: Bỏ qua lỗi đã biết để BUILD SUCCESS
mvn test -DexcludedGroups=known-bug

# 2. Chạy toàn bộ bộ test (Bao gồm các test bắt lỗi hệ thống -> BUILD FAILURE theo thiết kế)
mvn clean test

# 3. Chạy hiển thị giao diện trình duyệt trực quan (xem thao tác tự động)
mvn test -Dheadless=false

# 4. Chạy đổi trình duyệt sang Firefox (nếu có)
mvn test -Dbrowser=firefox
```

Xóa ảnh chụp cũ (PowerShell):

```powershell
Remove-Item evidence\* -Force
```

## 3. Bonus: Kịch bản đọc từ CSV (data-driven mức 2)

Chạy: `mvn "-Dtest=CheckoutFlowTest" test`

Sửa `src/test/resources/checkout-flow.csv` để thay URL, CSS locator, dữ liệu và thứ tự bước.
Mỗi dòng là một bước, chạy lần lượt trong cùng một trình duyệt:

| Cột | Ý nghĩa |
| --- | --- |
| page | Tên trang để đọc log và xác định bước lỗi |
| locator | CSS selector, ví dụ `#user-name` là phần tử có ID user-name |
| action | `open`: mở URL; `type`: nhập; `click`: bấm; `text`: so sánh nội dung |
| value | URL, dữ liệu nhập hoặc nội dung mong đợi |

Đây là định dạng CSV đơn giản: ba cột đầu không chứa dấu phẩy, không dùng cú pháp quote CSV.
Cột value có thể chứa dấu phẩy. URL nằm ở value của bước open; page chỉ là nhãn log.
Đổi sang website có cùng các hành động trên chỉ cần sửa CSV. Nếu cần hành động mới
(ví dụ upload file), phải bổ sung action trong Java.

Ví dụ `Login,#user-name,type,standard_user` nghĩa là: tại trang Login,
tìm ô có ID user-name rồi nhập standard_user.

Luồng Java: mở file → bỏ tiêu đề → đọc từng dòng → tách 4 cột → thực hiện action.
Các bước trong file là một kịch bản checkout, nên Maven báo 1 test, không phải 16 test.
