package ge.finalproject.base;

import ge.finalproject.utils.AllureUtils;
import ge.finalproject.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {

    protected static final String BASE_URL = "https://automationexercise.com";
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        driver.get(BASE_URL);
        handleOverlays();
    }

    private void handleOverlays() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement consentBtn = shortWait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector(".fc-cta-consent")));
            consentBtn.click();
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-consent-root")));
        } catch (Exception e) {
        }

        try {
            ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('iframe[id^=\"aswift\"], iframe[id^=\"google_ads\"], " +
                "#dismissible, .adsbygoogle, ins.adsbygoogle, #ad_position_box, " +
                "#slider-carousel .item iframe, .grip-ad, #header-ad, " +
                ".fc-consent-root, #cookie-consent').forEach(el => el.remove());"
            );
        } catch (Exception e) {
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            AllureUtils.takeScreenshot(DriverManager.getDriver());
        }
        DriverManager.quitDriver();
    }
}
