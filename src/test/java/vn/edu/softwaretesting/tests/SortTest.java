package vn.edu.softwaretesting.tests;

import java.util.ArrayList;
import java.util.Comparator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.InventoryPage;
import vn.edu.softwaretesting.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("FR-04: Sắp xếp sản phẩm")
class SortTest extends WebTestBase {

    private InventoryPage inventoryPage;

    @BeforeEach
    void login() {
        var result = new LoginPage(driver, baseUrl)
                .open()
                .login("standard_user", "secret_sauce");

        assertTrue(result.accepted(), result.message());
        inventoryPage = new InventoryPage(driver);
    }

    @DisplayName("TC-SORT-01, TC-SORT-02: Sắp xếp theo tên")
    @ParameterizedTest(name = "{0}: option={1}")
    @CsvSource({
            "TC-SORT-01, az, true",
            "TC-SORT-02, za, false"
    })
    void sortByName(String id, String option, boolean ascending) {
        // Tạo thứ tự ban đầu ngược với chế độ cần kiểm tra.
        inventoryPage.sortBy(ascending ? "za" : "az");

        var before = inventoryPage.names();
        assertEquals(6, before.size(), id + ": số sản phẩm ban đầu");

        // Tự tính thứ tự mong đợi bằng Java.
        var expected = new ArrayList<>(before);
        expected.sort(ascending
                ? Comparator.naturalOrder()
                : Comparator.reverseOrder());

        // Đọc kết quả thực tế sau khi website sắp xếp.
        var actual = inventoryPage.sortBy(option).names();

        assertEquals(expected, actual,
                id + ": thứ tự tên sản phẩm không đúng");
    }

    @DisplayName("TC-SORT-03, TC-SORT-04: Sắp xếp theo giá")
    @ParameterizedTest(name = "{0}: option={1}")
    @CsvSource({
            "TC-SORT-03, lohi, true",
            "TC-SORT-04, hilo, false"
    })
    void sortByPrice(String id, String option, boolean ascending) {
        inventoryPage.sortBy(ascending ? "hilo" : "lohi");

        var before = inventoryPage.prices();
        assertEquals(6, before.size(), id + ": số sản phẩm ban đầu");

        var expected = new ArrayList<>(before);
        expected.sort(ascending
                ? Comparator.naturalOrder()
                : Comparator.reverseOrder());

        var actual = inventoryPage.sortBy(option).prices();

        assertEquals(expected, actual,
                id + ": thứ tự giá sản phẩm không đúng");
    }
}