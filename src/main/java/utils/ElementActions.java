package utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ElementActions {

    @Step("Typing [{input}] on element with locator: {elementLocator}")
    static public void type(WebDriver driver, By elementLocator, String input) {
        System.out.println("Typing [" + input + "]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));

        if (!driver.findElement(elementLocator).getAttribute("value").isBlank()) {
            driver.findElement(elementLocator).clear();
        }
        try {
            driver.findElement(elementLocator).sendKeys(input);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Step("Clicking element with locator: {elementLocator}")
    static public void click(WebDriver driver, By elementLocator) {
        System.out.println("Clicking element with locator[" + elementLocator + "]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        wait.until(ExpectedConditions.elementToBeClickable(elementLocator));
        try {
            driver.findElement(elementLocator).click();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Step("Scroll to bottom of page")
    public static void scrollToBottom(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    @Step("Scroll to top of page")
    public static void scrollToTop(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");
    }

    @Step("Uploading file [{filePath}] to element: {elementLocator}")
    public static void uploadFile(WebDriver driver, By elementLocator, String filePath) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(elementLocator));

        try {
            driver.findElement(elementLocator).sendKeys(filePath);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
}
