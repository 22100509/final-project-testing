package ge.finalproject.api;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("API Tests")
@Feature("Auth API")
public class AuthApiTests {

    @BeforeClass
    public void init() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter(),
                new io.qameta.allure.restassured.AllureRestAssured());
    }

    @Test(priority = 1, description = "API 11 - create user account")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateAccount() {
        String email = "apiuser" + System.currentTimeMillis() + "@mail.com";

        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("name", "ApiUser")
                .multiPart("email", email)
                .multiPart("password", "Api@12345")
                .multiPart("title", "Mr")
                .multiPart("birth_date", "15")
                .multiPart("birth_month", "6")
                .multiPart("birth_year", "1990")
                .multiPart("firstname", "Api")
                .multiPart("lastname", "User")
                .multiPart("company", "TestCo")
                .multiPart("address1", "123 Api St")
                .multiPart("address2", "Apt 1")
                .multiPart("country", "United States")
                .multiPart("zipcode", "10001")
                .multiPart("state", "New York")
                .multiPart("city", "New York")
                .multiPart("mobile_number", "1234567890")
                .post("/createAccount");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 201);
        Assert.assertEquals(res.jsonPath().getString("message"), "User created!");

        given().contentType("multipart/form-data")
                .multiPart("email", email)
                .multiPart("password", "Api@12345")
                .delete("/deleteAccount");
    }

    @Test(priority = 2, description = "API 7 - verify login valid")
    @Severity(SeverityLevel.CRITICAL)
    public void testVerifyLoginValid() {
        String email = "loginapi" + System.currentTimeMillis() + "@mail.com";
        String pass = "Login@123";

        given().contentType("multipart/form-data")
                .multiPart("name", "LoginApiUser")
                .multiPart("email", email)
                .multiPart("password", pass)
                .multiPart("title", "Mr")
                .multiPart("birth_date", "10")
                .multiPart("birth_month", "5")
                .multiPart("birth_year", "1995")
                .multiPart("firstname", "Login")
                .multiPart("lastname", "Api")
                .multiPart("company", "TestCo")
                .multiPart("address1", "456 St")
                .multiPart("address2", "")
                .multiPart("country", "United States")
                .multiPart("zipcode", "20001")
                .multiPart("state", "DC")
                .multiPart("city", "Washington")
                .multiPart("mobile_number", "9876543210")
                .post("/createAccount");

        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("email", email)
                .multiPart("password", pass)
                .post("/verifyLogin");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertEquals(res.jsonPath().getString("message"), "User exists!");

        given().contentType("multipart/form-data")
                .multiPart("email", email)
                .multiPart("password", pass)
                .delete("/deleteAccount");
    }

    @Test(priority = 3, description = "API 10 - verify login invalid")
    public void testVerifyLoginInvalid() {
        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("email", "doesnotexist@mail.com")
                .multiPart("password", "badpass")
                .post("/verifyLogin");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 404);
        Assert.assertEquals(res.jsonPath().getString("message"), "User not found!");
    }
}
