package ge.finalproject.ui;

import ge.finalproject.base.BaseTest;
import ge.finalproject.pages.HomePage;
import ge.finalproject.pages.LoginPage;
import ge.finalproject.pages.SignupPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("UI Tests")
@Feature("Authentication")
public class AuthenticationTests extends BaseTest {

    private String password = "Test@12345";

    @Test(priority = 1, description = "TC1 - Register User")
    @Severity(SeverityLevel.CRITICAL)
    public void testRegisterUser() {
        String name = "TestUser" + System.currentTimeMillis();
        String email = "test" + System.currentTimeMillis() + "@mail.com";

        HomePage home = new HomePage(driver);
        LoginPage login = home.goToLoginPage();

        Assert.assertTrue(login.isSignupFormVisible());

        SignupPage signup = login.signupWith(name, email);
        Assert.assertTrue(signup.isAccountInfoVisible());

        signup.fillForm(password, "15", "6", "1990",
                "Test", "User", "TestCompany",
                "123 Test St", "Apt 4B", "United States",
                "California", "Los Angeles", "90001", "1234567890");

        Assert.assertTrue(signup.isAccountCreated());

        HomePage loggedIn = signup.clickContinue();
        Assert.assertTrue(loggedIn.isLoggedIn());

        loggedIn.deleteAccount();
        Assert.assertTrue(loggedIn.isAccountDeleted());
    }

    @Test(priority = 2, description = "TC2 - Login with correct creds")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginCorrectCredentials() {
        String email = "logintest" + System.currentTimeMillis() + "@mail.com";
        String name = "LoginUser";

        HomePage home = new HomePage(driver);
        LoginPage login = home.goToLoginPage();
        SignupPage signup = login.signupWith(name, email);
        signup.fillForm(password, "10", "5", "1995",
                "Login", "Test", "Company",
                "456 Test Ave", "", "United States",
                "New York", "New York", "10001", "9876543210");
        signup.clickContinue();

        home = new HomePage(driver);
        login = home.logout();

        Assert.assertTrue(login.isLoginFormVisible());

        home = login.loginWith(email, password);
        Assert.assertTrue(home.isLoggedInAs(name));

        home.deleteAccount();
    }

    @Test(priority = 3, description = "TC3 - Login with wrong creds")
    public void testLoginIncorrectCredentials() {
        HomePage home = new HomePage(driver);
        LoginPage login = home.goToLoginPage();

        Assert.assertTrue(login.isLoginFormVisible());

        login.enterLoginDetails("wrong@email.com", "wrongpass123");
        Assert.assertTrue(login.isLoginErrorShown());
    }

    @Test(priority = 4, description = "TC4 - Logout")
    public void testLogoutUser() {
        String email = "logouttest" + System.currentTimeMillis() + "@mail.com";
        String name = "LogoutUser";

        HomePage home = new HomePage(driver);
        LoginPage login = home.goToLoginPage();
        SignupPage signup = login.signupWith(name, email);
        signup.fillForm(password, "20", "8", "1992",
                "Logout", "Test", "Company",
                "789 Blvd", "", "United States",
                "Texas", "Houston", "77001", "5551234567");
        signup.clickContinue();

        home = new HomePage(driver);
        Assert.assertTrue(home.isLoggedIn());

        login = home.logout();
        Assert.assertTrue(login.isLoginFormVisible());

        home = login.loginWith(email, password);
        home.deleteAccount();
    }
}
