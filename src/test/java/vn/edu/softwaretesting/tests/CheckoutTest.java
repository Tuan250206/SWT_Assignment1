package vn.edu.softwaretesting.tests;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CheckoutPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import vn.edu.softwaretesting.pages.LoginPage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import vn.edu.softwaretesting.pages.CartPage;
import vn.edu.softwaretesting.pages.InventoryPage;
import org.junit.jupiter.api.Tag;

@DisplayName("FR-03: Checkout")
public class CheckoutTest extends WebTestBase {
    private static final String BACKPACK = "Sauce Labs Backpack" ;

    private CheckoutPage checkoutPage;

    @BeforeEach
    void setupCheckout() {
        new LoginPage(driver, baseUrl)
                .open()
                .login("standard_user", "secret_sauce");

        new InventoryPage(driver)
                .addToCart(BACKPACK);

        checkoutPage = new CartPage(driver)
                .openCart()
                .checkout();
    }

    @Test
    @DisplayName("TC-CHK-01: Main flow successfully completes checkout")
    void testCheckoutSuccess() {
        checkoutPage.enterInfo("Tuan", "Nguyen", "700000");
        checkoutPage.clickContinue();

        assertTrue(checkoutPage.isOnOverviewStep(), "Phải đang ở trang tổng quan" );
        assertEquals("Total: $32.39", checkoutPage.getTotal());
       
        checkoutPage.clickFinish();

        assertEquals("Thank you for your order!", checkoutPage.getCompleteMessage());
        assertTrue(checkoutPage.isOrderComplete(), "Phải đang ở trang hoàn tất" );

        assertFalse(checkoutPage.backToProducts().isBadgeVisible(), "Giỏ hàng phải rỗng sau khi mua" );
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

        CartPage cart = new CartPage (driver);
        assertTrue(cart.cartProductNames().contains(BACKPACK), "Sản phẩm vẫn phải còn trong giỏ" );
        assertTrue(cart.isBadgeVisible(), "Giỏ hàng phải có sản phẩm" );
    }

    @Test
    @DisplayName("TC-CHK-CODE-EP2: Valid alphanumeric postal code navigates to overview step")
    void testPostalCodeAlphanumeric(){
        checkoutPage.enterInfo("An", "Nguyen", "700000-SG");
        checkoutPage.clickContinue();

        assertTrue(checkoutPage.isOnOverviewStep(),
                "Postal code must be valid with number and letters and to checkout-step-two");
    }

    @Test
    @Tag("known-bug")
    @DisplayName("TC-CHK-CODE-EP4: Postal Code is invalid with whitespace -> BUG-CHK-01")
    void testPostalCodeWhitespaceOnly(){
        checkoutPage.enterInfo("An", "Nguyen", "    ");
        checkoutPage.clickContinue();

        assertFalse(checkoutPage.isOnOverviewStep(),"BUG-CHK-01: System should not accept a postal code containing only whitespace");
        assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"),
                "System should show a validation error and remain on checkout-step-one");
    }
}
