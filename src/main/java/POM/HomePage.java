package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private String url = System.getProperty("baseUrl");
    private By subscreptionSearchField= By.id("susbscribe_email");
    private By subscriptionButton = By.id("subscribe");
    private By successSubscripeMessage = By.id("success-subscribe");
    private By continueShoppingButton = By.xpath("//button[contains(@class,'btn-block')]");
    private By scrollUpButton = By.id("scrollUp");
    private By subscribtion = By.xpath("//div[@class='single-widget']//h2");
    private By topText = By.xpath("//*[contains(text(),'Full-Fledged practice website for Automation Engineers')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Navigate to Home Page")
    public HomePage navigate() {
        driver.navigate().to(url);
        return this;
    }

    @Step("Check Subscription")
    public HomePage checkSubscription(String email) {
        ElementActions.type(driver, subscreptionSearchField, email);
        ElementActions.click(driver, subscriptionButton);
        return this;
    }
    @Step("Click on Scroll Up")
    public HomePage clickOnScrollUpButton() {
        ElementActions.click(driver,scrollUpButton);
        return this;
    }

    @Step("Add Product {productNumber} to cart")
    public HomePage AddProductToCart  (int productNumber){
        ElementActions.click(driver,productAddingButton(productNumber));
        ElementActions.click(driver,continueShoppingButton);
        return this;
    }

    @Step("Assert on page top text")
    public HomePage assertOnPageTopText(String expected){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(topText));
        Assert.assertTrue(driver.findElement(topText).isDisplayed());
        return this;
    }

    @Step("Assert on Subscription Existence")
    public HomePage assertOnSubscription(String expected){
        Assert.assertEquals(driver.findElement(subscribtion).getText(),expected);
        return this;
    }

    @Step("Assert on Subscription Success Message")
    public void assertOnSuccessSubscription(String successMessage){
        Assert.assertEquals(driver.findElement(successSubscripeMessage).getText(),successMessage);
    }

    @Step("Assert On Home Page")
    public HomePage assertOnPageLink() {
        Assert.assertEquals(driver.getCurrentUrl(), url);
        return this;
    }

    private By productAddingButton(int itemNumber) {
        return By.xpath("//div[contains(@class,'productinfo')]//a[@data-product-id='"+itemNumber+"']");
    }
}
