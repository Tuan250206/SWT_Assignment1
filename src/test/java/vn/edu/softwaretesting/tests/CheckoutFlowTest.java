package vn.edu.softwaretesting.tests;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import vn.edu.softwaretesting.core.WebTestBase;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CheckoutFlowTest extends WebTestBase {
    @Test
    void checkoutFromCsv() throws Exception {
        // Đọc lần lượt các bước từ file; không viết cố định URL hay locator trong Java.
        var stream = Objects.requireNonNull(
                getClass().getResourceAsStream("/checkout-flow.csv"), "Thiếu checkout-flow.csv");
        var wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            assertEquals("page,locator,action,value", reader.readLine(), "Tiêu đề CSV sai");
            int stepCount = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] step = line.split(",", 4); // Tách dòng thành 4 cột.
                if (step.length != 4) throw new IllegalArgumentException("Dòng CSV sai: " + line);
                String page = step[0];
                String locator = step[1];
                String action = step[2];
                String value = step[3];
                System.out.println("Bước " + (++stepCount) + " - " + page + ": " + action);
                // Chọn hành động được ghi ở cột action.
                switch (action) {
                    case "open" -> driver.get(value);
                    case "type" -> {
                        var field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locator)));
                        field.clear();
                        field.sendKeys(value);
                    }
                    case "click" -> wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(locator))).click();
                    case "text" -> assertEquals(value, wait.until(
                            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locator))).getText(), page);
                    default -> throw new IllegalArgumentException("Action chưa hỗ trợ: " + action);
                }
            }
            assertTrue(stepCount > 0, "CSV phải có ít nhất một bước");
        }
    }
}
