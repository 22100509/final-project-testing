package ge.finalproject.ui;

import ge.finalproject.base.BaseTest;
import ge.finalproject.pages.*;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Products")
public class ProductTests extends BaseTest {

    @Test(priority = 1, description = "TC8 - verify all products page and product detail")
    public void verifyAllProductsAndDetail() {
        HomePage home = new HomePage(driver);
        ProductsPage products = home.goToProducts();

        Assert.assertTrue(products.isAllProductsPageVisible(), "all products page not visible");
        Assert.assertTrue(products.getProductCount() > 0, "no products found");

        ProductDetailPage detail = products.openFirstProduct();
        Assert.assertTrue(detail.areDetailsVisible(), "product details missing");
    }

    @Test(priority = 2, description = "TC9 - search product")
    public void searchProduct() {
        HomePage home = new HomePage(driver);
        ProductsPage products = home.goToProducts();

        Assert.assertTrue(products.isAllProductsPageVisible());

        products.searchFor("Top");

        Assert.assertTrue(products.isSearchResultsVisible(), "search results title missing");
        Assert.assertTrue(products.getSearchResultCount() > 0, "no search results");
    }

    @Test(priority = 3, description = "TC21 - add review on product")
    public void addReviewOnProduct() {
        HomePage home = new HomePage(driver);
        ProductsPage products = home.goToProducts();
        ProductDetailPage detail = products.openFirstProduct();

        Assert.assertTrue(detail.isReviewSectionVisible());

        detail.writeReview("Nutsa", "nutsa@test.com", "Great product, good quality!");

        Assert.assertTrue(detail.isReviewSubmitted(), "review success message not shown");
    }
}
