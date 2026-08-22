package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class CheckoutPage {
    WebDriver driver;
    private By firstAddress = By.xpath("//ul[@id='address_delivery']//li[4]");
    private By secondAddress = By.xpath("//ul[@id='address_delivery']//li[5]");
    private By cityStateZipcode = By.xpath("//ul[@id='address_delivery']//li[6]");
    private By country = By.xpath("//ul[@id='address_delivery']//li[7]");

    private By textArea = By.xpath("//div[@id='ordermsg']//textarea");
    private By placeOrderButton = By.xpath("//a[contains(@class,'check_out')]");

    public CheckoutPage(WebDriver driver) {
        this.driver=driver;
    }


    @Step("Checkout")
    public void Checkout(String message){
        ElementActions.type(driver,textArea,message);
        ElementActions.click(driver,placeOrderButton);
    }

    @Step("Review Your Address Details In Checkout Page")
    public CheckoutPage ReviewYourAddressInCheckout(String address1, String address2, String cityStateZip, String country){
        Assert.assertEquals(driver.findElement(firstAddress).getText(),address1);
        Assert.assertEquals(driver.findElement(secondAddress).getText(),address2);
        Assert.assertEquals(driver.findElement(cityStateZipcode).getText(),cityStateZip);
        Assert.assertEquals(driver.findElement(this.country).getText(),country);
        return this;
    }

    @Step("Assert on Products Info")
    public CheckoutPage assertOnProductsInfo(int itemNumber, CartItem item) {
        Assert.assertEquals(driver.findElement(itemName(itemNumber)).getText(), item.getName());
        Assert.assertEquals(driver.findElement(itemPrice(itemNumber)).getText(), item.getPrice());
        Assert.assertEquals(driver.findElement(itemQuantity(itemNumber)).getText(), item.getQuantity());
        Assert.assertEquals(driver.findElement(itemTotalPrice(itemNumber)).getText(), item.getTotal());
        return this;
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
