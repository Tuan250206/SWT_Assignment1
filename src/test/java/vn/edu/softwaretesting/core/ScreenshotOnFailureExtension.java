package vn.edu.softwaretesting.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * JUnit 5 extension tự chụp ảnh màn hình khi test FAIL (điểm bonus mục 7.7).
 *
 * <p>Thứ tự thực thi đã đo được của JUnit 5:
 * {@code test method -> @AfterEach -> TestWatcher.testFailed}.
 * Vì {@code TestWatcher} chạy <b>sau</b> {@code @AfterEach}, nếu {@code WebTestBase} quit
 * trình duyệt trong {@code @AfterEach} thì lúc chụp ảnh phiên Chrome đã đóng và
 * {@code getScreenshotAs()} ném {@code NoSuchSessionException}.
 *
 * <p>Vì vậy extension này <b>sở hữu luôn việc dọn trình duyệt</b>: {@code WebTestBase} không
 * còn {@code @AfterEach} quit, thay vào đó 4 callback bên dưới quit cho cả 4 trạng thái
 * (failed / successful / aborted / disabled). Riêng {@code testFailed} chụp ảnh trước rồi mới quit.
 *
 * <p>Ảnh lưu vào {@code evidence/} với tên {@code LopTest.tenHam_MaTC_thoiGian.png}; đường dẫn
 * được in ra console (nằm trong {@code target/surefire-reports}) để dùng làm bằng chứng báo lỗi.
 */
public class ScreenshotOnFailureExtension implements TestWatcher {

    private static final Path SCREENSHOT_DIR = Path.of("evidence");
    private static final DateTimeFormatter STAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final int MAX_NAME_LENGTH = 60;

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        captureScreenshot(context);
        quitDriver(context);
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        quitDriver(context);
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        quitDriver(context);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        // Test bị @Disabled: chưa từng mở trình duyệt, chỉ dọn cho chắc
        quitDriver(context);
    }

    // ── Chụp ảnh ─────────────────────────────────────────────────────────────

    private void captureScreenshot(ExtensionContext context) {
        WebTestBase testBase = testBaseOf(context);
        WebDriver driver = testBase == null ? null : testBase.driver;
        if (driver == null) {
            return; // chưa kịp mở trình duyệt (ví dụ @BeforeEach đã fail)
        }

        try {
            // Chờ trang và ảnh render xong, tránh ảnh chụp bị "trắng" hoặc thiếu hình sản phẩm
            waitForPageReady(driver);

            Files.createDirectories(SCREENSHOT_DIR);
            Path target = SCREENSHOT_DIR.resolve(fileName(context));
            Path source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[screenshot] " + target.toAbsolutePath());
        } catch (RuntimeException | IOException exception) {
            // Không được che mất lỗi gốc của test, chỉ ghi nhận việc chụp ảnh thất bại
            System.out.println("[screenshot] không chụp được: " + exception.getMessage());
        }
    }

    /**
     * Chờ {@code document.readyState == 'complete'} và mọi thẻ {@code <img>} đã tải xong
     * ({@code complete && naturalWidth > 0}). Tối đa 5 giây; hết hạn thì vẫn chụp ảnh hiện trạng
     * để làm bằng chứng, không được làm fail test.
     */
    private void waitForPageReady(WebDriver driver) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .pollingEvery(Duration.ofMillis(200))
                    .until(d -> isPageReady((JavascriptExecutor) d));
        } catch (TimeoutException ignored) {
            // Trang quá chậm: chấp nhận chụp ảnh chưa hoàn chỉnh
        }
    }

    private boolean isPageReady(JavascriptExecutor js) {
        Object readyState = js.executeScript("return document.readyState");
        Object imagesLoaded = js.executeScript(
                "return Array.from(document.images)"
                        + ".every(function (img) { return img.complete && img.naturalWidth > 0; });");
        return "complete".equals(readyState) && Boolean.TRUE.equals(imagesLoaded);
    }

    // ── Dọn trình duyệt (thay cho @AfterEach của WebTestBase) ────────────────

    private void quitDriver(ExtensionContext context) {
        WebTestBase testBase = testBaseOf(context);
        if (testBase == null || testBase.driver == null) {
            return;
        }
        try {
            testBase.driver.quit();
        } catch (RuntimeException ignored) {
            // Trình duyệt có thể đã chết sẵn; không được làm fail test
        } finally {
            testBase.driver = null;
        }
    }

    // ── Tiện ích ─────────────────────────────────────────────────────────────

    private WebTestBase testBaseOf(ExtensionContext context) {
        return context.getTestInstance()
                .filter(WebTestBase.class::isInstance)
                .map(WebTestBase.class::cast)
                .orElse(null);
    }

    private String fileName(ExtensionContext context) {
        String testClass = context.getRequiredTestClass().getSimpleName();
        String testMethod = context.getRequiredTestMethod().getName();
        String displayName = sanitize(context.getDisplayName());
        return "%s.%s_%s_%s.png".formatted(
                testClass, testMethod, displayName, LocalDateTime.now().format(STAMP));
    }

    private String sanitize(String raw) {
        String cleaned = raw.replaceAll("[^A-Za-z0-9.-]+", "_");
        return cleaned.length() <= MAX_NAME_LENGTH
                ? cleaned
                : cleaned.substring(0, MAX_NAME_LENGTH);
    }
}
