# Assignment 1 — SauceDemo (JUnit 5 + Selenium)

Bộ test tự động cho https://www.saucedemo.com (FR-01..FR-04, NFR-01).

## Môi trường

- Java 17 (`maven.compiler.release = 17` trong `pom.xml`), chạy thử trên JDK 21.0.8
- Maven 3.9.11
- Google Chrome 156.0.8078.48 (headless)
- Selenium WebDriver 4.27.0, JUnit Jupiter 5.11.4

## Lệnh chạy

```bash
mvn clean test                        # toàn bộ test, Chrome headless
mvn test -Dheadless=false             # xem trình duyệt chạy
mvn test -DexcludedGroups=known-bug   # bỏ qua các ca gắn với lỗi đã biết
```

Báo cáo ghi ở `target/surefire-reports/`. Các ca mang `@Tag("known-bug")` (BUG-01, BUG-FR02-*,
BUG-TAX-01) **cố ý FAIL** để ghi nhận lỗi hệ thống, nên `mvn clean test` sẽ kết thúc bằng
BUILD FAILURE; dùng `-DexcludedGroups=known-bug` khi cần build xanh.

Chi tiết phân tích, đặc tả và ma trận truy vết: xem `report.pdf` / `test-cases.xlsx`.
