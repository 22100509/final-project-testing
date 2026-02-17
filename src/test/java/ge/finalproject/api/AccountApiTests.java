package ge.finalproject.api;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("API Tests")
@Feature("Account API")
public class AccountApiTests {

    private String email;
    private String password = "Account@123";

    @BeforeClass
    public void init() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter(),
                new io.qameta.allure.restassured.AllureRestAssured());

        email = "accapi" + System.currentTimeMillis() + "@mail.com";

        given().contentType("multipart/form-data")
                .multiPart("name", "AccApiUser")
                .multiPart("email", email)
                .multiPart("password", password)
                .multiPart("title", "Mrs")
                .multiPart("birth_date", "20")
                .multiPart("birth_month", "8")
                .multiPart("birth_year", "1992")
                .multiPart("firstname", "Acc")
                .multiPart("lastname", "Api")
                .multiPart("company", "Corp")
                .multiPart("address1", "789 Blvd")
                .multiPart("address2", "Floor 3")
                .multiPart("country", "United States")
                .multiPart("zipcode", "30301")
                .multiPart("state", "Georgia")
                .multiPart("city", "Atlanta")
                .multiPart("mobile_number", "5551234567")
                .post("/createAccount");
    }

    @Test(priority = 1, description = "API 14 - get user detail by email")
    @Severity(SeverityLevel.CRITICAL)
    public void getUserByEmail() {
        Response res = given()
                .queryParam("email", email)
                .get("/getUserDetailByEmail");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertNotNull(res.jsonPath().get("user"));
        Assert.assertEquals(res.jsonPath().getString("user.email"), email);
        Assert.assertEquals(res.jsonPath().getString("user.name"), "AccApiUser");
    }

    @Test(priority = 2, description = "API 13 - update user account")
    @Severity(SeverityLevel.CRITICAL)
    public void updateAccount() {
        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("name", "UpdatedUser")
                .multiPart("email", email)
                .multiPart("password", password)
                .multiPart("title", "Mrs")
                .multiPart("birth_date", "25")
                .multiPart("birth_month", "12")
                .multiPart("birth_year", "1993")
                .multiPart("firstname", "Updated")
                .multiPart("lastname", "User")
                .multiPart("company", "NewCorp")
                .multiPart("address1", "999 New St")
                .multiPart("address2", "")
                .multiPart("country", "United States")
                .multiPart("zipcode", "40401")
                .multiPart("state", "Kentucky")
                .multiPart("city", "Louisville")
                .multiPart("mobile_number", "5559876543")
                .put("/updateAccount");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertEquals(res.jsonPath().getString("message"), "User updated!");
    }

    @Test(priority = 3, description = "API 12 - delete user account")
    @Severity(SeverityLevel.CRITICAL)
    public void deleteAccount() {
        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("email", email)
                .multiPart("password", password)
                .delete("/deleteAccount");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertEquals(res.jsonPath().getString("message"), "Account deleted!");
    }
}
