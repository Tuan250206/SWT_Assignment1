package vn.edu.softwaretesting.tests;

import java.util.Arrays;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CheckoutPage;
import vn.edu.softwaretesting.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

    @DisplayName("TC-TAX-BVA-01..06: Thuế 8% được làm tròn đúng đến cent")
    @ParameterizedTest(name = "{0}: subtotal=${2}, expected tax=${3}")
    @CsvSource(delimiter = '|', value = {
            "TC-TAX-BVA-01|sauce-labs-fleece-jacket|49.99|4.00|53.99",
            "TC-TAX-BVA-02|sauce-labs-fleece-jacket;sauce-labs-backpack|79.98|6.40|86.38",
            "TC-TAX-BVA-03|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt|95.97|7.68|103.65",
            "TC-TAX-BVA-04|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;test.allthethings()-t-shirt-(red)|111.96|8.96|120.92",
            "TC-TAX-BVA-05|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;test.allthethings()-t-shirt-(red);sauce-labs-bike-light|121.95|9.76|131.71",
            "TC-TAX-BVA-06|sauce-labs-fleece-jacket;sauce-labs-backpack;sauce-labs-bolt-t-shirt;test.allthethings()-t-shirt-(red);sauce-labs-bike-light;sauce-labs-onesie|129.94|10.40|140.34"
    })
    void taxRoundsUpNearHalfCent(String id, String productIds,
                                 String expectedSubtotal, String expectedTax,
                                 String expectedTotal) {
        Arrays.stream(productIds.split(";"))
                .forEach(productId -> driver
                        .findElement(By.id("add-to-cart-" + productId))
                        .click());

        driver.findElement(By.className("shopping_cart_link")).click();
        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(ExpectedConditions.elementToBeClickable(By.id("checkout")))
                .click();

        checkoutPage.enterInfo("Test", "User", "700000");
        checkoutPage.clickContinue();

        assertEquals(new BigDecimal(expectedSubtotal),
                moneyValue(checkoutPage.getItemTotal()), id + ": subtotal");
        assertEquals("Tax: $" + expectedTax,
                checkoutPage.getTax(), id + ": thuế làm tròn");
        assertEquals("Total: $" + expectedTotal,
                checkoutPage.getTotal(), id + ": tổng thanh toán");
    }

    private BigDecimal moneyValue(String label) {
        String amount = label.substring(label.indexOf('$') + 1);
        return new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP);
    }
}
