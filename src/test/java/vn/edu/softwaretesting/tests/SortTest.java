package vn.edu.softwaretesting.tests;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.math.BigDecimal;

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

    // Kết quả mong đợi lấy từ đặc tả TestCases, không lấy từ kết quả trên website.
    private static final List<String> NAMES_AZ = List.of(
            "Sauce Labs Backpack", "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket",
            "Sauce Labs Onesie", "Test.allTheThings() T-Shirt (Red)");
    private static final List<BigDecimal> PRICES_ASC = List.of(
            new BigDecimal("7.99"), new BigDecimal("9.99"),
            new BigDecimal("15.99"), new BigDecimal("15.99"),
            new BigDecimal("29.99"), new BigDecimal("49.99"));

    @BeforeEach
    void login() {
        var result = new LoginPage(driver, baseUrl)
                .open()
                .login("standard_user", "secret_sauce");

        assertTrue(result.accepted(), result.message());
        inventoryPage = new InventoryPage(driver);
        assertEquals(6, inventoryPage.names().size(), "Tiền điều kiện: đủ 6 sản phẩm");
    }

    @DisplayName("TC-SORT-01, TC-SORT-02: Sắp xếp theo tên")
    @ParameterizedTest(name = "{0}: option={1}")
    @CsvSource({
            "TC-SORT-01, az, true",
            "TC-SORT-02, za, false"
    })
    void sortByName(String id, String option, boolean ascending) {
        inventoryPage.sortBy(ascending ? "za" : "az");

        var before = inventoryPage.names();
        assertEquals(6, before.size(), id + ": số sản phẩm ban đầu");

        var expected = new ArrayList<>(NAMES_AZ);
        expected.sort(ascending
                ? Comparator.naturalOrder()
                : Comparator.reverseOrder());

        var actual = inventoryPage.sortBy(option).names();
        assertEquals(6, actual.size(), id + ": số sản phẩm sau khi sắp xếp");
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

        var expected = new ArrayList<>(PRICES_ASC);
        expected.sort(ascending
                ? Comparator.naturalOrder()
                : Comparator.reverseOrder());

        var actual = inventoryPage.sortBy(option).prices();
        assertEquals(6, actual.size(), id + ": số sản phẩm sau khi sắp xếp");
        assertEquals(expected, actual,
                id + ": thứ tự giá sản phẩm không đúng");
    }
}
