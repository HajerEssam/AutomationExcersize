package utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class DriverFactory {
    static WebDriver driver;

    static public WebDriver initiateDriver() {
        return initiateDriver(System.getProperty("targetBrowser"), Boolean.valueOf(System.getProperty("headless")), Boolean.valueOf(System.getProperty("maximizeWindow")));
    }

    @Step("Initializing Browser: [{browserName}], Headless: [{headless}], Maximize: [{maximize}]")
    static public WebDriver initiateDriver(String browserName, Boolean headless, Boolean maximize) {
        System.out.println("Initializing Browser: [" + browserName + "]");
        String browserNameTrimmed = browserName.trim();
        driver = null;
        if (browserNameTrimmed.equalsIgnoreCase("chrome")) {
            ChromeOptions chromeOptions = new ChromeOptions();
            if (headless) {
                chromeOptions.addArguments("--headless=new");
            }
            driver = new ChromeDriver(chromeOptions);
        } else if (browserNameTrimmed.equalsIgnoreCase("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            if (headless) {
                edgeOptions.addArguments("--headless=new");
            }
            driver = new EdgeDriver(edgeOptions);

        } else if (browserNameTrimmed.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            Assert.fail("Selected target browser [" + browserName + "] is not supported");
        }
        if (maximize) {
            System.out.println("Maximizing browser window");
            driver.manage().window().maximize();
        }
        return driver;
    }
}
