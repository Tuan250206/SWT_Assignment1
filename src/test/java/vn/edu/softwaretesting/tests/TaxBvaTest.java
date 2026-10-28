package vn.edu.softwaretesting.tests;

import java.util.List;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("BVA: Làm tròn thuế checkout")
class TaxBvaTest extends WebTestBase {

    private static final List<String> PRODUCTS = List.of(
            "Sauce Labs Fleece Jacket", "Sauce Labs Backpack", "Sauce Labs Bolt T-Shirt",
            "Test.allTheThings() T-Shirt (Red)", "Sauce Labs Bike Light", "Sauce Labs Onesie");

    @ParameterizedTest(name = "{0}: subtotal=${3}, tax=${4}")
    @CsvSource({
            "TC-TAX-BVA-01, 6, '',                    129.94, 10.40, 140.34",
            "TC-TAX-BVA-03, 5, Sauce Labs Bike Light, 111.96, 8.96,  120.92",
            "TC-TAX-BVA-04, 3, '',                    95.97,  7.68,  103.65",
            "TC-TAX-BVA-05, 2, '',                    79.98,  6.40,  86.38",
            "TC-TAX-BVA-06, 1, '',                    49.99,  4.00,  53.99"
    })
    void checkTax(String id, int count, String removed, String sub, String tax, String total) {
        new LoginPage(driver, baseUrl).open().login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        for (int i = 0; i < count; i++) inventory.addToCart(PRODUCTS.get(i));

        CartPage cart = new CartPage(driver).openCart();
        if (!removed.isEmpty()) cart.removeProduct(removed);

        CheckoutPage checkout = cart.checkout();
        checkout.enterInfo("Hien", "Nguyen Minh", "700000");
        checkout.clickContinue();

        assertEquals("Tax: $" + tax, checkout.getTax());
        assertEquals("Total: $" + total, checkout.getTotal());
        assertEquals("Item total: $" + sub, checkout.getItemTotal());
    }

    @Test
    @Tag("known-bug")
    void itemTotalIsDisplayedToTwoDecimalPlaces() {
        checkTax("TC-TAX-BVA-02", 6, "Sauce Labs Onesie", "121.95", "9.76", "131.71");
    }
}
