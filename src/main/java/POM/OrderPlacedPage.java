package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class OrderPlacedPage {
    WebDriver driver;
    private By orderPlacedTitle = By.xpath("//h2[@data-qa='order-placed']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");
    private By downloadInvoice = By.xpath("//a[contains(@class,'check_out')]");

    public OrderPlacedPage(WebDriver driver){
        this.driver=driver;
    }

    @Step("Click On Continue Button")
    public void clickOnContinue(){
        ElementActions.click(driver,continueButton);
    }

    @Step("Click On Download Invoice Button")
    public OrderPlacedPage clickOnDownloadInvoice(){
        ElementActions.click(driver,downloadInvoice);
        Path invoice = Paths.get(System.getProperty("user.dir"), "downloads", "invoice.txt");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> Files.exists(invoice));
        Assert.assertTrue(Files.exists(invoice));
        return this;
    }

    @Step("Assert on Order Placement Message")
    public OrderPlacedPage assertOnOrderPlacementMessage(String ExpectedMessage){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedTitle));
        Assert.assertEquals(driver.findElement(orderPlacedTitle).getText(),ExpectedMessage);
        return this;
    }
}
