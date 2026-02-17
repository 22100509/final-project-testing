package ge.finalproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage {

    private By cartRows = By.cssSelector("#cart_info_table tbody tr");
    private By checkoutBtn = By.cssSelector(".btn.btn-default.check_out");
    private By registerLink = By.xpath("//div[@id='checkoutModal']//a[contains(@href,'login')]");
    private By emptyCartMsg = By.xpath("//*[contains(text(),'Cart is empty')]");
    private By deleteButtons = By.cssSelector(".cart_quantity_delete");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getItemCount() {
        return driver.findElements(cartRows).size();
    }

    public boolean hasItems() {
        return getItemCount() > 0;
    }

    public CheckoutPage proceedToCheckout() {
        click(checkoutBtn);
        return new CheckoutPage(driver);
    }

    public LoginPage clickRegisterFromModal() {
        click(registerLink);
        return new LoginPage(driver);
    }

    public CartPage removeItem(int index) {
        List<WebElement> btns = driver.findElements(deleteButtons);
        if (index < btns.size()) {
            WebElement btn = btns.get(index);
            scrollTo(deleteButtons);
            try {
                btn.click();
            } catch (Exception e) {
                jsClick(btn);
            }
        }
        return this;
    }

    public boolean isEmpty() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.invisibilityOfElementLocated(cartRows));
            return true;
        } catch (Exception e) {
        }

        driver.navigate().refresh();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.or(
                        ExpectedConditions.presenceOfElementLocated(emptyCartMsg),
                        ExpectedConditions.presenceOfElementLocated(cartRows)
                ));

        try {
            driver.findElement(emptyCartMsg);
            return true;
        } catch (Exception e) {
            return getItemCount() == 0;
        }
    }
}
