package utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import org.openqa.selenium.bidi.webextension.ExtensionPath;
import org.openqa.selenium.bidi.webextension.InstallExtensionParameters;
import org.openqa.selenium.bidi.webextension.WebExtension;

import java.nio.file.Paths;
import java.util.HashMap;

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

            HashMap<String, Object> prefs = new HashMap<>();

            String downloadPath = Paths.get(System.getProperty("user.dir"), "downloads").toAbsolutePath().toString();
            System.out.println(downloadPath);
            prefs.put("download.default_directory", downloadPath);
            prefs.put("download.prompt_for_download", false);
            prefs.put("download.directory_upgrade", true);
            prefs.put("safebrowsing.enabled", true);
            chromeOptions.setExperimentalOption("prefs", prefs);

            if (headless) {
                chromeOptions.addArguments("--headless=new");
            }

            chromeOptions.addArguments("--enable-unsafe-extension-debugging");
            chromeOptions.addArguments("--remote-debugging-pipe");
            chromeOptions.enableBiDi();

            driver = new ChromeDriver(chromeOptions);

            String extensionPath = System.getProperty("user.dir")
                    + "/src/main/resources/2026.723.1724_0";

            new WebExtension(driver).install(
                    new InstallExtensionParameters(
                            new ExtensionPath(extensionPath)
                    )
            );
        }else if (browserNameTrimmed.equalsIgnoreCase("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            if (headless) {
                edgeOptions.addArguments("--headless=new");
            }
            edgeOptions.addArguments("--enable-unsafe-extension-debugging");
            edgeOptions.addArguments("--remote-debugging-pipe");
            edgeOptions.enableBiDi();

            String downloadPath = System.getProperty("user.dir") + "/downloads";
            HashMap<String, Object> prefs = new HashMap<>();
            prefs.put("download.default_directory", downloadPath);
            prefs.put("download.prompt_for_download", false);
            prefs.put("download.directory_upgrade", true);
            prefs.put("safebrowsing.enabled", true);
            edgeOptions.setExperimentalOption("prefs", prefs);

            driver = new EdgeDriver(edgeOptions);

            String extensionPath = System.getProperty("user.dir")
                    + "/src/main/resources/2026.723.1724_0";

            new WebExtension(driver).install(
                    new InstallExtensionParameters(
                            new ExtensionPath(extensionPath)
                    )
            );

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
