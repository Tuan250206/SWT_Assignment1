package vn.edu.softwaretesting.pages;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public final class InventoryPage {

    public static final String ADD = "Add to cart";
    public static final String REMOVE = "Remove";
    public static final List<String> PRODUCTS = List.of(
            "Sauce Labs Backpack", "Sauce Labs Bike Light", "Sauce Labs Bolt T-Shirt",
            "Sauce Labs Fleece Jacket", "Sauce Labs Onesie", "Test.allTheThings() T-Shirt (Red)");

    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public InventoryPage sortBy(String option) {
        new Select(driver.findElement(By.className("product_sort_container"))).selectByValue(option);
        return this;
    }

    public List<String> names() {
        List<String> list = new ArrayList<>();
        for (WebElement e : driver.findElements(By.className("inventory_item_name"))) list.add(e.getText());
        return list;
    }

    public List<BigDecimal> prices() {
        List<BigDecimal> list = new ArrayList<>();
        for (WebElement e : driver.findElements(By.className("inventory_item_price")))
            list.add(new BigDecimal(e.getText().replace("$", "")));
        return list;
    }

    public InventoryPage addToCart(String product) {
        findButton(product).click();
        return this;
    }

    public InventoryPage removeProduct(String product) {
        return addToCart(product);
    }

    public String buttonLabel(String product) {
        return findButton(product).getText();
    }

    public int badgeCount() {
        var badge = driver.findElements(By.className("shopping_cart_badge"));
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }

    public boolean isBadgeVisible() {
        return badgeCount() > 0;
    }

    private WebElement findButton(String product) {
        for (WebElement item : driver.findElements(By.className("inventory_item")))
            if (item.getText().contains(product)) return item.findElement(By.tagName("button"));
        return null;
    }
}
