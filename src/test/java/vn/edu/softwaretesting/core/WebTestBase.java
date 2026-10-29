package vn.edu.softwaretesting.core;

import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(ScreenshotOnFailureExtension.class)
public abstract class WebTestBase {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeEach
    void openBrowser() {
        baseUrl = System.getProperty("baseUrl", "https://www.saucedemo.com");
        String browser = System.getProperty("browser", "chrome")
                .toLowerCase(Locale.ROOT);
        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", "true"));

        driver = switch (browser) {
            case "chrome" -> new ChromeDriver(chromeOptions(headless));
            case "firefox" -> new FirefoxDriver(firefoxOptions(headless));
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        };

        // 60s thay vì 20s: khi chạy cả bộ (39 phiên Chrome liên tiếp) renderer của Chrome
        // có thể chậm, ném "Timed out receiving message from renderer" (lỗi môi trường, không
        // phải bug hệ thống). Nới hạn chờ giúp loại bỏ các ERROR giả này.
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().window().setSize(
                new org.openqa.selenium.Dimension(1440, 900));
    }

    // Không quit() trình duyệt ở @AfterEach: TestWatcher chạy SAU @AfterEach nên nếu quit ở đây
    // thì extension không còn trình duyệt để chụp ảnh khi test FAIL.
    // Việc dọn trình duyệt do ScreenshotOnFailureExtension (gắn bằng @ExtendWith bên dưới) đảm nhận
    // cho cả 4 trạng thái: failed / successful / aborted / disabled.

    private ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--disable-search-engine-choice-screen");

        // Các cờ chống "Timed out receiving message from renderer" khi chạy headless:
        // Chrome tự hạ ưu tiên/treo renderer khi cửa sổ bị coi là không hiển thị, hoặc khi
        // hết bộ nhớ chia sẻ. Tắt các cơ chế đó để trình duyệt không "ngủ" giữa test.
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-backgrounding-occluded-windows");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-features=PasswordCheck,PasswordLeakDetection");
        
        return options;
    }

    private FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }
}
