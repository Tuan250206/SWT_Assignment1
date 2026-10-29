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

# 5. Xóa toàn bộ ảnh chụp cũ đi để làm mới
Remove-Item evidence\* -Force