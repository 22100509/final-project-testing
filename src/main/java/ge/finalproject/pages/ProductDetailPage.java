package ge.finalproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductDetailPage extends BasePage {

    private By productName = By.cssSelector(".product-information h2");
    private By category = By.cssSelector(".product-information p");
    private By price = By.cssSelector(".product-information span span");
    private By availability = By.xpath("//b[text()='Availability:']");
    private By condition = By.xpath("//b[text()='Condition:']");
    private By brand = By.xpath("//b[text()='Brand:']");

    private By quantityField = By.id("quantity");
    private By addToCartBtn = By.cssSelector("button.cart");
    private By viewCartLink = By.xpath("//div[@id='cartModal']//a[text()='View Cart']");
    private By addedModal = By.cssSelector("#cartModal .modal-body");

    private By reviewName = By.id("name");
    private By reviewEmail = By.id("email");
    private By reviewText = By.id("review");
    private By submitReviewBtn = By.id("button-review");
    private By reviewSuccess = By.cssSelector(".alert-success.alert");
    private By writeReviewTitle = By.xpath("//a[contains(text(),'Write Your Review')]");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
        removeAds();
    }

    public boolean areDetailsVisible() {
        return isDisplayed(productName) && isDisplayed(price)
                && isDisplayed(availability) && isDisplayed(condition)
                && isDisplayed(brand);
    }

    public String getProductName() {
        return getText(productName);
    }

    public void setQuantity(String qty) {
        type(quantityField, qty);
    }

    public void addToCart() {
        scrollTo(addToCartBtn);
        click(addToCartBtn);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(addedModal));
    }

    public CartPage goToCart() {
        click(viewCartLink);
        return new CartPage(driver);
    }

    public boolean isReviewSectionVisible() {
        return isDisplayed(writeReviewTitle);
    }

    public void writeReview(String name, String email, String text) {
        scrollTo(reviewName);
        type(reviewName, name);
        type(reviewEmail, email);
        type(reviewText, text);
        click(submitReviewBtn);
    }

    public boolean isReviewSubmitted() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(reviewSuccess));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
