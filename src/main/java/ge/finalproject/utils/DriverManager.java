package ge.finalproject.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--remote-allow-origins=*");

        options.addArguments("--host-resolver-rules=" +
                "MAP googleads.g.doubleclick.net 127.0.0.1," +
                "MAP pagead2.googlesyndication.com 127.0.0.1," +
                "MAP tpc.googlesyndication.com 127.0.0.1," +
                "MAP ade.googlesyndication.com 127.0.0.1," +
                "MAP adservice.google.com 127.0.0.1," +
                "MAP www.googletagservices.com 127.0.0.1," +
                "MAP p.adsymptotic.com 127.0.0.1," +
                "MAP cdn.freeprivacypolicy.com 127.0.0.1"
        );

        WebDriver wd = new ChromeDriver(options);
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wd.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.set(wd);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
