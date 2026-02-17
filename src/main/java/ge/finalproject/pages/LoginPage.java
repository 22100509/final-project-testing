package ge.finalproject.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By loginEmailField = By.cssSelector("input[data-qa='login-email']");
    private By loginPassField = By.cssSelector("input[data-qa='login-password']");
    private By loginBtn = By.cssSelector("button[data-qa='login-button']");
    private By loginError = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    private By signupNameField = By.cssSelector("input[data-qa='signup-name']");
    private By signupEmailField = By.cssSelector("input[data-qa='signup-email']");
    private By signupBtn = By.cssSelector("button[data-qa='signup-button']");

    private By loginHeader = By.xpath("//h2[text()='Login to your account']");
    private By signupHeader = By.xpath("//h2[text()='New User Signup!']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormVisible() {
        return isDisplayed(loginHeader);
    }

    public boolean isSignupFormVisible() {
        return isDisplayed(signupHeader);
    }

    @Step("login with {email}")
    public HomePage loginWith(String email, String password) {
        type(loginEmailField, email);
        type(loginPassField, password);
        click(loginBtn);
        return new HomePage(driver);
    }

    public void enterLoginDetails(String email, String password) {
        type(loginEmailField, email);
        type(loginPassField, password);
        click(loginBtn);
    }

    public boolean isLoginErrorShown() {
        return isDisplayed(loginError);
    }

    @Step("signup as {name}")
    public SignupPage signupWith(String name, String email) {
        type(signupNameField, name);
        type(signupEmailField, email);
        click(signupBtn);
        return new SignupPage(driver);
    }
}
