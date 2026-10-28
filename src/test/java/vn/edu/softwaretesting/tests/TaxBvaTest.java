package vn.edu.softwaretesting.tests;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CartPage;
import vn.edu.softwaretesting.pages.CheckoutPage;
import vn.edu.softwaretesting.pages.InventoryPage;
import vn.edu.softwaretesting.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("BVA: Làm tròn thuế checkout")
class TaxBvaTest extends WebTestBase {

    private CheckoutPage checkoutPage;

    @BeforeEach
    void openCheckout() {
        var result = new LoginPage(driver, baseUrl)
                .open()
                .login("standard_user", "secret_sauce");
        assertTrue(result.accepted(), result.message());
        checkoutPage = new CheckoutPage(driver);
    }

    @DisplayName("TC-TAX-BVA-01, 03..06: Kiểm tra tiền hàng, thuế và tổng thanh toán")
    @ParameterizedTest(name = "{0}: subtotal=${4}, expected tax=${5}")
    @CsvSource(delimiter = '|', value = {
            "TC-TAX-BVA-01|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;test.allthethings()-t-shirt-(red);sauce-labs-bike-light;sauce-labs-onesie|''|6|129.94|10.40|140.34",
            "TC-TAX-BVA-03|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;test.allthethings()-t-shirt-(red);sauce-labs-bike-light|sauce-labs-bike-light|4|111.96|8.96|120.92",
            "TC-TAX-BVA-04|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt|''|3|95.97|7.68|103.65",
            "TC-TAX-BVA-05|sauce-labs-fleece-jacket;sauce-labs-backpack|''|2|79.98|6.40|86.38",
            "TC-TAX-BVA-06|sauce-labs-fleece-jacket|''|1|49.99|4.00|53.99"
    })
    void taxMatchesExpectedAmounts(String id, String productIds,
                                 String removedProductId, int expectedProductCount,
                                 String expectedSubtotal, String expectedTax,
                                 String expectedTotal) {
        assertTaxCase(id, productIds, removedProductId, expectedProductCount,
                expectedSubtotal, expectedTax, expectedTotal);
    }

    @Test
    @Tag("known-bug")
    @DisplayName("TC-TAX-BVA-02 [BUG-TAX-01]: Item total uses two decimal places")
    void itemTotalIsDisplayedToTwoDecimalPlaces() {
        assertTaxCase("TC-TAX-BVA-02",
                "sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;"
                        + "test.allthethings()-t-shirt-(red);sauce-labs-bike-light;sauce-labs-onesie",
                "sauce-labs-onesie", 5,
                "121.95", "9.76", "131.71");
    }

    private void assertTaxCase(String id, String productIds,
                               String removedProductId, int expectedProductCount,
                               String expectedSubtotal, String expectedTax,
                               String expectedTotal) {
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertEquals(0, inventoryPage.badgeCount(), id + ": giỏ hàng rỗng trước khi chuẩn bị");
        var initialProducts = Arrays.stream(productIds.split(";"))
                .map(TaxBvaTest::productName)
                .toList();
        initialProducts.forEach(inventoryPage::addToCart);
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        assertEquals(initialProducts, cartPage.cartProductNames(),
                id + ": sản phẩm trong giỏ trước thao tác kiểm thử");

        // TC-02 và TC-03 xóa sản phẩm ngay trong giỏ theo các bước trong Excel.
        if (!removedProductId.isEmpty()) {
            cartPage.removeProduct(productName(removedProductId));
        }
        var expectedProducts = initialProducts.stream()
                .filter(name -> removedProductId.isEmpty()
                        || !name.equals(productName(removedProductId)))
                .toList();
        assertEquals(expectedProductCount, cartPage.cartProductNames().size(),
                id + ": số sản phẩm trước khi checkout");
        assertEquals(expectedProducts, cartPage.cartProductNames(),
                id + ": danh sách sản phẩm trước khi checkout");
        checkoutPage = cartPage.checkout();

        checkoutPage.enterInfo("Hien", "Nguyen Minh", "700000");
        checkoutPage.clickContinue();

        assertAll(id,
                () -> assertEquals("Item total: $" + expectedSubtotal,
                        checkoutPage.getItemTotal(), id + ": subtotal and formatting"),
                () -> assertEquals("Tax: $" + expectedTax,
                        checkoutPage.getTax(), id + ": thuế làm tròn"),
                () -> assertEquals("Total: $" + expectedTotal,
                        checkoutPage.getTotal(), id + ": tổng thanh toán"));
    }

    private static String productName(String productId) {
        return switch (productId) {
            case "sauce-labs-fleece-jacket" -> "Sauce Labs Fleece Jacket";
            case "sauce-labs-backpack" -> "Sauce Labs Backpack";
            case "sauce-labs-bolt-t-shirt" -> "Sauce Labs Bolt T-Shirt";
            case "test.allthethings()-t-shirt-(red)" -> "Test.allTheThings() T-Shirt (Red)";
            case "sauce-labs-bike-light" -> "Sauce Labs Bike Light";
            case "sauce-labs-onesie" -> "Sauce Labs Onesie";
            default -> throw new IllegalArgumentException("Unknown product id: " + productId);
        };
    }
}
