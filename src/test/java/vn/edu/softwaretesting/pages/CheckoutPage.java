package vn.edu.softwaretesting.pages;

// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;

// import java.time.Duration;

// public final class CheckoutPage {
//     private static final By FIRST_NAME = By.id("first-name");
//     private static final By LAST_NAME = By.id("last-name");
//     private static final By POSTAL = By.id("postal-code");
//     private static final By CONTINUE = By.id("continue");
//     private static final By ERROR = By.cssSelector("[data-test='error']");
//     private static final By TOTAL = By.cssSelector(".summary_total_label");

//     private final WebDriver driver;
//     private final WebDriverWait wait;

//     public CheckoutPage(WebDriver driver) {
//         this.driver = driver;
//         this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
//     }

//     public CheckoutPage fillInformation(String first, String last, String postal) {
//         wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME))
//             .sendKeys(first);
//         driver.findElement(LAST_NAME).sendKeys(last);
//         driver.findElement(POSTAL).sendKeys(postal);
//         return this;
//     }

//     public String continueExpectingError() {
//         driver.findElement(CONTINUE).click();
//         return wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR))
//                    .getText();
//     }

//     public String continueToOverviewAndReadTotal() {
//         driver.findElement(CONTINUE).click();
//         return wait.until(ExpectedConditions.visibilityOfElementLocated(TOTAL))
//                    .getText();
//     }
// }

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;

    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");

    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");
    private By finishButton = By.id("finish");
    private By backToProductsButton = By.id("back-to-products");

    private By errorMessage = By.cssSelector("[data-test='error']");
    private By completeMessage = By.cssSelector("[data-test='complete-header']");
    
    private By totalLabel = By.cssSelector(".summary_total_label");
    private By itemTotalLabel = By.cssSelector(".summary_subtotal_label");
    private By taxLabel = By.cssSelector(".summary_tax_label");

    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterInfo(String first, String last, String code) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        
        if (first != null && !first.isEmpty())
            driver.findElement(firstNameField).sendKeys(first);
        if (last != null && !last.isEmpty())
            driver.findElement(lastNameField).sendKeys(last);
        if (code != null && !code.isEmpty())
            driver.findElement(postalCodeField).sendKeys(code);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains( "checkout-step-two" ),
                ExpectedConditions.visibilityOfElementLocated(errorMessage)));
    }   

    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        wait.until(ExpectedConditions.urlContains( "cart.html" ));
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        wait.until(ExpectedConditions.urlContains( "checkout-complete" ));
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    public String getCompleteMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeMessage)).getText();
    }

    public String getTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel)).getText();
    }

    public String getItemTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotalLabel)).getText();
    }

    public String getTax() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel)).getText();
    }

    public InventoryPage backToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(backToProductsButton)).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        return new InventoryPage(driver);
    }

    public boolean isOnOverviewStep() {
        return driver.getCurrentUrl().contains("checkout-step-two");
    }

    public boolean isOrderComplete() {
        return driver.getCurrentUrl().contains("checkout-complete");
    }
}
