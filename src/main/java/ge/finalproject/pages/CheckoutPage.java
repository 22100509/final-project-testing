package ge.finalproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private By deliveryAddress = By.id("address_delivery");
    private By billingAddress = By.id("address_invoice");
    private By orderInfo = By.id("cart_info");
    private By commentArea = By.cssSelector("textarea[name='message']");
    private By placeOrderBtn = By.cssSelector("a.btn.btn-default.check_out");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDeliveryAddressShown() {
        return isDisplayed(deliveryAddress);
    }

    public boolean isOrderInfoShown() {
        return isDisplayed(orderInfo);
    }

    public PaymentPage placeOrder(String comment) {
        type(commentArea, comment);
        scrollTo(placeOrderBtn);
        click(placeOrderBtn);
        return new PaymentPage(driver);
    }
}
