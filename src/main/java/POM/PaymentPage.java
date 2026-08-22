package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class PaymentPage {
    WebDriver driver;
    private By nameOnCardField = By.xpath("//input[@name='name_on_card']");
    private By cardNumberField = By.xpath("//input[@data-qa='card-number']");
    private By cvcField = By.xpath("//input[@data-qa='cvc']");
    private By expiryMonthField = By.xpath("//input[@data-qa='expiry-month']");
    private By expiryYearField = By.xpath("//input[@data-qa='expiry-year']");
    private By payButton = By.id("submit");
    private By successMessage = By.xpath("//p[contains(@class,'alert-success')]");

    public PaymentPage(WebDriver driver){
        this.driver = driver;
    }

    @Step("Add Payment Card Info")
    public PaymentPage enterPaymentCardInfo(String nameOnCard, String cardNum, String cvc, String expiryMonth, String expiryYear){
        ElementActions.type(driver,nameOnCardField,nameOnCard);
        ElementActions.type(driver,cardNumberField,cardNum);
        ElementActions.type(driver, cvcField,cvc);
        ElementActions.type(driver,expiryMonthField,expiryMonth);
        ElementActions.type(driver,expiryYearField,expiryYear);
        ElementActions.click(driver,payButton);
        return this;
    }

    @Step("Assert on Payment Success Message")
    public void assertOnPaymentSuccess(String expected){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        Assert.assertEquals(driver.findElement(successMessage).getText(),expected);
    }
}
