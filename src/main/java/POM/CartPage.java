package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    private By subscreptionSearchField= By.id("susbscribe_email");
    private By subscriptionButton = By.id("subscribe");
    private By successSubscripeMessage = By.id("success-subscribe");
    private By checkoutButton = By.xpath("//section[@id='cart_items']//div[@class='col-sm-6']//a");
    private By loginRegister = By.xpath("//div[@class='modal-body']//a");
    private By removeProductButton = By.xpath("//a[@class='cart_quantity_delete']");
    private By emptyCartMessage = By.xpath("//span[@id='empty_cart']//p//b");

    public CartPage(WebDriver driver){this.driver = driver;}

    @Step("Check Subscription")
    public CartPage checkSubscription(String email){
        ElementActions.type(driver,subscreptionSearchField,email);
        ElementActions.click(driver,subscriptionButton);
        return this;
    }

    @Step("Click Proceed to Checkout")
    public CartPage clickProceedToCheckout(){
        ElementActions.click(driver,checkoutButton);
        return this;
    }

    @Step("Click Login/Register Link on Popup")
    public void clickLoginRegisterLink(){
        ElementActions.click(driver,loginRegister);
    }

    @Step("Click on 'x' Remove Product")
    public CartPage removeProductFromCart(){
        ElementActions.click(driver,removeProductButton);
        return this;
    }

    @Step("Assert on Products Info")
    public CartPage assertOnProductsInfo(int itemNumber, CartItem item) {
        Assert.assertEquals(driver.findElement(itemName(itemNumber)).getText(), item.getName());
        Assert.assertEquals(driver.findElement(itemPrice(itemNumber)).getText(), item.getPrice());
        Assert.assertEquals(driver.findElement(itemQuantity(itemNumber)).getText(), item.getQuantity());
        Assert.assertEquals(driver.findElement(itemTotalPrice(itemNumber)).getText(), item.getTotal());
        return this;
    }

    @Step("Assert on Subscription Success Message")
    public void assertOnSuccessSubscription(String successMessage){
        Assert.assertEquals(driver.findElement(successSubscripeMessage).getText(),successMessage);
    }

    @Step("Assert on Empty Cart Message")
    public void assertOnEmptyCart(String expectedMessage){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(emptyCartMessage)));
        Assert.assertEquals(driver.findElement(emptyCartMessage).getText(),expectedMessage);
    }

    private By itemName(int itemNumber) {
        return By.xpath("//tr[@id='product-" + itemNumber + "']/td[2]//h4//a");
    }

    private By itemPrice(int itemNumber) {
        return By.xpath("//tr[@id='product-" + itemNumber + "']/td[3]");
    }

    private By itemQuantity(int itemNumber) {
        return By.xpath("//tr[@id='product-" + itemNumber + "']/td[4]//button");
    }

    private By itemTotalPrice(int itemNumber) {
        return By.xpath("//tr[@id='product-" + itemNumber + "']/td[5]");
    }
}
