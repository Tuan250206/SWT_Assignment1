package vn.edu.softwaretesting.tests;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.params.ParameterizedTest;
// import org.junit.jupiter.params.provider.CsvSource;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import vn.edu.softwaretesting.pages.CheckoutPage;

// @DisplayName("FR-03: Checkout")
// class CheckoutTest extends WebTestBase {

//     private CheckoutPage checkoutPage;

//     @BeforeEach
//     // void goToCheckoutWithOneItem() {
//     //     new LoginPage(driver, baseUrl).open().login("standard_user", "secret_sauce");
//     //     new InventoryPage(driver).addToCart("sauce-labs-backpack").openCart();
//     //     checkoutPage = new CartPage(driver).checkout();
//     // }

//     @Test
//     @DisplayName("TC-CHK-01: main flow computes total with 8% tax")
//     void mainFlowShowsCorrectTotal() {
//         String total = checkoutPage
//                 .fillInformation("An", "Nguyen", "700000")
//                 .continueToOverviewAndReadTotal();
//         assertEquals("Total: $32.39", total);
//     }

//     @ParameterizedTest(name = "{0}: missing field -> {4}")
//     @CsvSource({
//             "TC-CHK-02, '', Nguyen, 700000, First Name is required",
//             "TC-CHK-03, An, '', 700000, Last Name is required",
//             "TC-CHK-04, An, Nguyen, '', Postal Code is required"
//     })
//     void missingFieldShowsError(String id, String first, String last,
//                                String postal, String expected) {
//         String message = checkoutPage
//                 .fillInformation(first, last, postal)
//                 .continueExpectingError();
//         assertTrue(message.contains(expected),
//                 () -> id + " got: " + message);
//     }
// }
import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CheckoutPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import vn.edu.softwaretesting.pages.LoginPage;
import org.openqa.selenium.By;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("FR-03: Checkout")
public class CheckoutTest extends WebTestBase {
    private CheckoutPage checkoutPage;

    @BeforeEach
    void setupCheckout() {
        new LoginPage(driver, baseUrl).open().login("standard_user", "secret_sauce");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();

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
    @DisplayName("TC-CHK-02, TC-CHK-03, TC-CHK-04: Missing field shows error ")
    void testMissingFieldsShowError(String id, String first, String last, String code, String expectedError) {
        checkoutPage.enterInfo(first, last, code);
        checkoutPage.clickContinue();

        assertTrue(checkoutPage.getErrorMessage().contains(expectedError));
    }

    @Test 
    @DisplayName ("TC-CHK-05: Cancel button returns to cart page")
    void testCancelCheckout() {
        checkoutPage.clickCancel();
        assertTrue(driver.getCurrentUrl().contains("cart.html"));
    }
}