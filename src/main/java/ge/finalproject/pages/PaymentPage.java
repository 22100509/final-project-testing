package ge.finalproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    private By nameOnCard = By.cssSelector("input[data-qa='name-on-card']");
    private By cardNum = By.cssSelector("input[data-qa='card-number']");
    private By cvc = By.cssSelector("input[data-qa='cvc']");
    private By expMonth = By.cssSelector("input[data-qa='expiry-month']");
    private By expYear = By.cssSelector("input[data-qa='expiry-year']");
    private By payBtn = By.cssSelector("button[data-qa='pay-button']");
    private By successMsg = By.xpath("//b[text()='Order Placed!']");
    private By confirmMsg = By.xpath("//p[contains(text(),'Congratulations')]");
    private By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public PaymentPage pay(String name, String number, String cvv, String month, String year) {
        type(nameOnCard, name);
        type(cardNum, number);
        type(cvc, cvv);
        type(expMonth, month);
        type(expYear, year);
        click(payBtn);
        return this;
    }

    public boolean isOrderPlaced() {
        return isDisplayed(successMsg) || isDisplayed(confirmMsg);
    }

    public HomePage clickContinue() {
        click(continueBtn);
        return new HomePage(driver);
    }
}
