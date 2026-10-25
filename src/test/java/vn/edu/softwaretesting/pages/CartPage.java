package vn.edu.softwaretesting.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class CartPage {

    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CART_LINK = By.cssSelector(
            "[data-test='shopping-cart-link'], .shopping_cart_link");
    private static final By CART_LIST = By.cssSelector(
            "[data-test='cart-list'], .cart_list");
    private static final By CHECKOUT = By.cssSelector(
            "[data-test='checkout'], #checkout");

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    public CartPage openCart() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        wait.until(ExpectedConditions.elementToBeClickable(CART_LINK)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
        wait.until(ExpectedConditions.presenceOfElementLocated(CART_LIST));
        return this;
    }

    public List<String> cartProductNames() {
        return driver.findElements(ITEM_NAME).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public boolean isBadgeVisible() {
        return !driver.findElements(BADGE).isEmpty();
    }

    public CheckoutPage checkout() {
        wait.until(ExpectedConditions.elementToBeClickable(CHECKOUT)).click();
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
        return new CheckoutPage(driver);
    }
}
