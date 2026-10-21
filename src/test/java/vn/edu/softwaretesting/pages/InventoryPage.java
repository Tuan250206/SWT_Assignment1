package vn.edu.softwaretesting.pages;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;

public final class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    public InventoryPage sortBy(String option) {
        By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
        var dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(sortDropdown));
        new Select(dropdown).selectByValue(option);
        return this;
    }

    public List<String> names() {
        By productNames = By.cssSelector(".inventory_item_name");
        return wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames))
                .stream()
                .map(element -> element.getText())
                .toList();
    }

    public List<BigDecimal> prices() {
        By productPrices = By.cssSelector(".inventory_item_price");
        return wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices))
                .stream()
                .map(element -> new BigDecimal(
                        element.getText().replace("$", "").trim()))
                .toList();
    }

    private static final By BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    public boolean isBadgeVisible() {
        return !driver.findElements(BADGE).isEmpty();
    }
}
