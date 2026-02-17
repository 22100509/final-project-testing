package ge.finalproject.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By signupLoginBtn = By.cssSelector("a[href='/login']");
    private By logoutBtn = By.cssSelector("a[href='/logout']");
    private By deleteAccBtn = By.cssSelector("a[href='/delete_account']");
    private By productsBtn = By.cssSelector("a[href='/products']");
    private By cartBtn = By.cssSelector("a[href='/view_cart']");
    private By loggedInText = By.cssSelector("li:has(a i.fa-user)");
    private By accDeletedMsg = By.xpath("//b[text()='Account Deleted!']");
    private By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get("https://automationexercise.com");
        return this;
    }

    @Step("navigate to login/signup page")
    public LoginPage goToLoginPage() {
        click(signupLoginBtn);
        return new LoginPage(driver);
    }

    @Step("logout")
    public LoginPage logout() {
        click(logoutBtn);
        return new LoginPage(driver);
    }

    public HomePage deleteAccount() {
        click(deleteAccBtn);
        return this;
    }

    @Step("go to products page")
    public ProductsPage goToProducts() {
        click(productsBtn);
        return new ProductsPage(driver);
    }

    public CartPage goToCart() {
        click(cartBtn);
        return new CartPage(driver);
    }

    public boolean isLoggedInAs(String username) {
        return getText(loggedInText).contains(username);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInText);
    }

    public boolean isAccountDeleted() {
        return isDisplayed(accDeletedMsg);
    }

    public HomePage clickContinue() {
        click(continueBtn);
        return this;
    }
}
