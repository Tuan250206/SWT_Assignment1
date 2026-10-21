package vn.edu.softwaretesting.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CartPage;
import vn.edu.softwaretesting.pages.CheckoutPage;
import vn.edu.softwaretesting.pages.InventoryPage;
import vn.edu.softwaretesting.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("FR-03: Checkout")
public class CheckoutTest extends WebTestBase {

    private CheckoutPage checkoutPage;

    @BeforeEach
    void setupCheckout() {
        var loginResult = new LoginPage(driver, baseUrl)
                .open()
                .login("standard_user", "secret_sauce");
        assertTrue(loginResult.accepted(), loginResult.message());

        new InventoryPage(driver)
                .addToCart("Sauce Labs Backpack");
        new CartPage(driver)
                .openCart()
                .checkout();

        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    @DisplayName("TC-CHK-01: Main flow successfully completes checkout")
    void testCheckoutSuccess() {
        checkoutPage.enterInfo("Tuan", "Nguyen", "700000");
        checkoutPage.clickContinue();

        assertEquals("Total: $32.39", checkoutPage.getTotal());
        assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"));

        checkoutPage.clickFinish();
        assertEquals("Thank you for your order!", checkoutPage.getCompleteMessage());
        assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"));
    }

    @ParameterizedTest(name = "{0}: missing field -> {4}")
    @CsvSource({
            "TC-CHK-02, '', Nguyen, 700000, First Name is required",
            "TC-CHK-03, Tuan, '', 700000, Last Name is required",
            "TC-CHK-04, Tuan, Nguyen, '', Postal Code is required"
    })
    @DisplayName("TC-CHK-02..04: Missing required field shows an error")
    void testMissingFieldsShowError(String id, String first, String last,
                                    String code, String expectedError) {
        checkoutPage.enterInfo(first, last, code);
        checkoutPage.clickContinue();

        assertTrue(checkoutPage.getErrorMessage().contains(expectedError),
                () -> id + ": expected error containing '" + expectedError + "'");
    }

    @Test
    @DisplayName("TC-CHK-05: Cancel returns to the cart")
    void testCancelCheckout() {
        checkoutPage.clickCancel();
        assertTrue(driver.getCurrentUrl().contains("cart.html"));
    }
}
