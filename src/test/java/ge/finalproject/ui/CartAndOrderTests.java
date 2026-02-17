package ge.finalproject.ui;

import ge.finalproject.base.BaseTest;
import ge.finalproject.pages.CartPage;
import ge.finalproject.pages.CheckoutPage;
import ge.finalproject.pages.HomePage;
import ge.finalproject.pages.LoginPage;
import ge.finalproject.pages.PaymentPage;
import ge.finalproject.pages.ProductDetailPage;
import ge.finalproject.pages.SignupPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("UI Tests")
@Feature("Cart & Orders")
public class CartAndOrderTests extends BaseTest {

    @Test(priority = 1, description = "TC12 - add products in cart")
    @Severity(SeverityLevel.CRITICAL)
    public void addProductsInCart() {
        driver.get(BASE_URL + "/product_details/1");
        ProductDetailPage detail1 = new ProductDetailPage(driver);
        detail1.addToCart();

        driver.get(BASE_URL + "/product_details/2");
        ProductDetailPage detail2 = new ProductDetailPage(driver);
        detail2.addToCart();

        driver.get(BASE_URL + "/view_cart");
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemCount(), 2, "should have 2 items in cart");
    }

    @Test(priority = 2, description = "TC14 - place order, register while checkout")
    @Severity(SeverityLevel.CRITICAL)
    public void placeOrderRegisterWhileCheckout() {
        String email = "order" + System.currentTimeMillis() + "@mail.com";
        String name = "OrderUser";

        driver.get(BASE_URL + "/product_details/1");
        ProductDetailPage detail = new ProductDetailPage(driver);
        detail.addToCart();

        driver.get(BASE_URL + "/view_cart");
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.hasItems());

        cart.proceedToCheckout();
        LoginPage login = cart.clickRegisterFromModal();

        SignupPage signup = login.signupWith(name, email);
        signup.fillForm("Order@123", "5", "3", "1993",
                "Order", "User", "Corp",
                "100 Main St", "Suite 200", "United States",
                "Illinois", "Chicago", "60601", "3125551234");
        Assert.assertTrue(signup.isAccountCreated());
        signup.clickContinue();

        driver.get(BASE_URL + "/view_cart");
        cart = new CartPage(driver);
        CheckoutPage checkout = cart.proceedToCheckout();

        Assert.assertTrue(checkout.isDeliveryAddressShown());
        Assert.assertTrue(checkout.isOrderInfoShown());

        PaymentPage payment = checkout.placeOrder("Please deliver 9-5");
        payment.pay("Order User", "4100000000000000", "123", "01", "2030");

        Assert.assertTrue(payment.isOrderPlaced(), "order should be confirmed");

        payment.clickContinue();
        HomePage home = new HomePage(driver);
        home.deleteAccount();
        Assert.assertTrue(home.isAccountDeleted());
    }

    @Test(priority = 3, description = "TC17 - remove product from cart")
    public void removeProductFromCart() {
        driver.get(BASE_URL + "/product_details/1");
        ProductDetailPage detail = new ProductDetailPage(driver);
        detail.addToCart();

        driver.get(BASE_URL + "/view_cart");
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.hasItems(), "cart should not be empty");

        cart.removeItem(0);

        Assert.assertTrue(cart.isEmpty(), "cart should be empty after removing the product");
    }
}
