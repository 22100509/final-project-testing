package ge.finalproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductsPage extends BasePage {

    private By allProductsTitle = By.xpath("//h2[text()='All Products']");
    private By productCards = By.cssSelector(".features_items .col-sm-4");
    private By searchField = By.id("search_product");
    private By searchBtn = By.id("submit_search");
    private By searchedTitle = By.xpath("//h2[text()='Searched Products']");
    private By firstProductLink = By.cssSelector("a[href='/product_details/1']");
    private By continueShoppingBtn = By.cssSelector("button.btn-success");
    private By viewCartModal = By.xpath("//div[@id='cartModal']//a[text()='View Cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
        removeAds();
    }

    public boolean isAllProductsPageVisible() {
        return isDisplayed(allProductsTitle);
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    public ProductDetailPage openFirstProduct() {
        scrollTo(firstProductLink);
        click(firstProductLink);
        return new ProductDetailPage(driver);
    }

    public ProductsPage searchFor(String keyword) {
        type(searchField, keyword);
        click(searchBtn);
        return this;
    }

    public boolean isSearchResultsVisible() {
        return isDisplayed(searchedTitle);
    }

    public int getSearchResultCount() {
        return driver.findElements(productCards).size();
    }

    public ProductsPage hoverAndAddProduct(int index) {
        removeAds();
        List<WebElement> cards = driver.findElements(productCards);
        if (index < cards.size()) {
            WebElement card = cards.get(index);

            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", card);

            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(card));

            removeAds();

            Actions act = new Actions(driver);
            act.moveToElement(card).perform();

            WebDriverWait overlayWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            try {
                WebElement overlayBtn = overlayWait.until(
                        ExpectedConditions.visibilityOf(
                                card.findElement(By.cssSelector(".product-overlay .add-to-cart"))));
                try {
                    overlayBtn.click();
                } catch (Exception e) {
                    jsClick(overlayBtn);
                }
            } catch (Exception e) {
                List<WebElement> infoBtns = card.findElements(By.cssSelector(".productinfo .add-to-cart"));
                if (!infoBtns.isEmpty()) {
                    jsClick(infoBtns.get(0));
                }
            }
        }
        return this;
    }

    public ProductsPage continueShopping() {
        click(continueShoppingBtn);
        return this;
    }

    public CartPage openCartFromModal() {
        try {
            waitForVisible(viewCartModal);
            click(viewCartModal);
        } catch (Exception e) {
            driver.get("https://automationexercise.com/view_cart");
        }
        return new CartPage(driver);
    }

    public CartPage goToCartDirectly() {
        driver.get("https://automationexercise.com/view_cart");
        return new CartPage(driver);
    }
}
