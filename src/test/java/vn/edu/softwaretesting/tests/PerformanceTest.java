package vn.edu.softwaretesting.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.LoginPage;
import vn.edu.softwaretesting.pages.LoginPage.LoginResult;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("NFR-01: Performance Requirements")
public class PerformanceTest extends WebTestBase {

    private static final String GLITCH_USER = "performance_glitch_user";
    private static final String STANDARD_USER = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    /**
     * TC-NFR-01: Đo thời gian tải trang của performance_glitch_user.
     * Test này BẮT BUỘC PHẢI FAIL (do mất ~5s > 3s) để ghi nhận BUG-01.
     */
    @RepeatedTest(value = 5, name = "TC-NFR-01 (Run {currentRepetition}/{totalRepetitions}) [BUG-01]")
    @Tag("known-bug")
    @DisplayName("TC-NFR-01 [BUG-01]: inventory loads within 3 s")
    void inventoryLoadsWithinThreeSeconds() {
        LoginPage loginPage = new LoginPage(driver, baseUrl).open();

        long start = System.nanoTime();
        LoginResult result = loginPage.login(GLITCH_USER, PASSWORD);
        long millis = Duration.ofNanos(System.nanoTime() - start).toMillis();

        System.out.printf("[TC-NFR-01] Loaded in: %d ms%n", millis);

        // Kiểm tra đăng nhập thành công
        assertTrue(result.accepted(), "Login should be accepted");

        // Assertion kiểm tra ngưỡng hiệu năng <= 3s (3000 ms)
        // Hệ thống thực tế mất ~5000 ms nên dòng này sẽ FAIL
        assertTrue(millis <= 3000, () -> "Inventory took " + millis + " ms (exceeded 3000 ms limit)");
    }

    /**
     * Test case đối chứng: standard_user phải hoàn tất trong <= 3s và PASS.
     */
    @Test
    @DisplayName("TC-NFR-02: standard_user login latency benchmark (must PASS)")
    void standardUserLoadsFast() {
        LoginPage loginPage = new LoginPage(driver, baseUrl).open();

        long start = System.nanoTime();
        LoginResult result = loginPage.login(STANDARD_USER, PASSWORD);
        long millis = Duration.ofNanos(System.nanoTime() - start).toMillis();

        System.out.printf("[TC-NFR-02] standard_user loaded in: %d ms%n", millis);

        assertTrue(result.accepted());
        assertTrue(millis <= 3000, () -> "Standard user took " + millis + " ms");
    }
}