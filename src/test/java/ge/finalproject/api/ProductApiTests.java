package ge.finalproject.api;

import io.qameta.allure.Feature;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Feature("Product API")
public class ProductApiTests {

    @BeforeClass
    public void init() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter(),
                new io.qameta.allure.restassured.AllureRestAssured());
    }

    @Test(priority = 1, description = "API 1 - get all products")
    public void getAllProducts() {
        Response res = given().get("/productsList");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);

        int count = res.jsonPath().getList("products").size();
        Assert.assertTrue(count > 0, "products list is empty");
        Assert.assertNotNull(res.jsonPath().getString("products[0].name"));
    }

    @Test(priority = 2, description = "API 3 - get all brands")
    public void getAllBrands() {
        Response res = given().get("/brandsList");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertTrue(res.jsonPath().getList("brands").size() > 0);
        Assert.assertNotNull(res.jsonPath().getString("brands[0].brand"));
    }

    @Test(priority = 3, description = "API 5 - search product")
    public void searchProduct() {
        Response res = given()
                .contentType("multipart/form-data")
                .multiPart("search_product", "top")
                .post("/searchProduct");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 200);
        Assert.assertTrue(res.jsonPath().getList("products").size() > 0,
                "search should return results for 'top'");
    }

    @Test(priority = 4, description = "API 6 - search without param")
    public void searchWithoutParam() {
        Response res = given().post("/searchProduct");

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getInt("responseCode"), 400);
        Assert.assertEquals(res.jsonPath().getString("message"),
                "Bad request, search_product parameter is missing in POST request.");
    }
}
