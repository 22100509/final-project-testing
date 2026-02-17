package ge.finalproject.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    private By accountInfoHeader = By.xpath("//b[text()='Enter Account Information']");
    private By genderMr = By.id("id_gender1");
    private By passwordField = By.id("password");
    private By daysSelect = By.id("days");
    private By monthsSelect = By.id("months");
    private By yearsSelect = By.id("years");
    private By newsletterCheck = By.id("newsletter");
    private By offersCheck = By.id("optin");
    private By firstnameField = By.id("first_name");
    private By lastnameField = By.id("last_name");
    private By companyField = By.id("company");
    private By address1Field = By.id("address1");
    private By address2Field = By.id("address2");
    private By countrySelect = By.id("country");
    private By stateField = By.id("state");
    private By cityField = By.id("city");
    private By zipField = By.id("zipcode");
    private By phoneField = By.id("mobile_number");
    private By createAccBtn = By.cssSelector("button[data-qa='create-account']");
    private By accCreatedMsg = By.xpath("//b[text()='Account Created!']");
    private By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountInfoVisible() {
        return isDisplayed(accountInfoHeader);
    }

    @Step("fill registration form")
    public SignupPage fillForm(String password, String day, String month, String year,
                               String fname, String lname, String company,
                               String addr1, String addr2, String country,
                               String state, String city, String zip, String phone) {
        click(genderMr);
        type(passwordField, password);
        selectByValue(daysSelect, day);
        selectByValue(monthsSelect, month);
        selectByValue(yearsSelect, year);
        click(newsletterCheck);
        click(offersCheck);

        type(firstnameField, fname);
        type(lastnameField, lname);
        type(companyField, company);
        type(address1Field, addr1);
        type(address2Field, addr2);
        selectByText(countrySelect, country);
        type(stateField, state);
        type(cityField, city);
        type(zipField, zip);
        type(phoneField, phone);

        click(createAccBtn);
        return this;
    }

    public boolean isAccountCreated() {
        return isDisplayed(accCreatedMsg);
    }

    public HomePage clickContinue() {
        click(continueBtn);
        return new HomePage(driver);
    }
}
