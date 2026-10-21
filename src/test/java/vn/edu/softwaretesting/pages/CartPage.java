package vn.edu.softwaretesting.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class CartPage {

    public static final String ADD = "Add to cart";
    public static final String REMOVE = "Remove";

    public static final List<String> PRODUCTS = List.of(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt",
            "Sauce Labs Fleece Jacket",
            "Sauce Labs Onesie",
            "Test.allTheThings() T-Shirt (Red)");

    private static final By ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By ITEM_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_BUTTON = By.cssSelector(
            "button[data-test^='add-to-cart'], button[data-test^='remove']");
    private static final By BADGE = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By CART_LINK = By.cssSelector(
            "[data-test='shopping-cart-link'], .shopping_cart_link");
    private static final By CART_LIST = By.cssSelector(
            "[data-test='cart-list'], .cart_list");
    private static final By CHECKOUT = By.cssSelector(
            "[data-test='checkout'], #checkout");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait shortWait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    public CartPage addToCart(String product) {
        clickAndWaitForLabel(product, REMOVE);
        return this;
    }

    public CartPage removeProduct(String product) {
        clickAndWaitForLabel(product, ADD);
        return this;
    }

    public String buttonLabel(String product) {
        return items().stream()
                .filter(item -> nameOf(item).equals(product))
                .findFirst()
                .map(item -> item.findElement(ITEM_BUTTON).getText().trim())
                .orElse(null);
    }

    public int badgeCount() {
        List<WebElement> badge = driver.findElements(BADGE);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText().trim());
    }

    public boolean isBadgeVisible() {
        return !driver.findElements(BADGE).isEmpty();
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

    // public void checkout() {
    //     driver.findElement(CHECKOUT).click();
    //     wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    // }

    public CheckoutPage checkout() {
        driver.findElement(CHECKOUT).click();
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
        return new CheckoutPage(driver);
    }

    private void clickAndWaitForLabel(String product, String expectedLabel) {
        WebElement button = items().stream()
                .filter(item -> nameOf(item).equals(product))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Product not on page: " + product))
                .findElement(ITEM_BUTTON);
        button.click();
        try {
            shortWait.until(d -> labelMatches(product, expectedLabel));
        } catch (TimeoutException ignored) {
        }
    }

    private boolean labelMatches(String product, String expectedLabel) {
        try {
            String label = buttonLabel(product);
            return expectedLabel.equals(label) || (ADD.equals(expectedLabel) && label == null);
        } catch (StaleElementReferenceException exception) {
            return false;
        }
    }

    private List<WebElement> items() {
        return driver.findElements(ITEM);
    }

    private String nameOf(WebElement item) {
        return item.findElement(ITEM_NAME).getText().trim();
    }
}
