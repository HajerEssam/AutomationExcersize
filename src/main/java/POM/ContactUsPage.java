package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class ContactUsPage {
    private WebDriver driver;
    private By getInTouchTitle = By.xpath("//div[@class='contact-form']//h2");
    private By nameField = By.xpath("//input[@name='name']");
    private By emailField = By.xpath("//input[@name='email']");
    private By subjectFiled = By.xpath("//input[@name='subject']");
    private By messageField = By.id("message");
    private By chooseFileButton = By.xpath("//input[@name='upload_file']");
    private By submitButton = By.xpath("//input[@name='submit']");
    private By successMessage = By.xpath("//div[contains(@class,'status')]");
    private By homeButton = By.xpath("//a[contains(@class,'btn-success')]");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Fill Form Data")
    public ContactUsPage fillForm(String name, String email, String subject, String message, String filePath){
        ElementActions.type(driver,nameField,name);
        ElementActions.type(driver,emailField,email);
        ElementActions.type(driver,subjectFiled,subject);
        ElementActions.type(driver,messageField,message);
        ElementActions.uploadFile(driver,chooseFileButton,filePath);
        ElementActions.click(driver,submitButton);
        return this;
    }

    @Step("Accept Browser Alert")
    public ContactUsPage acceptAlert(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        return this;
    }

    @Step("Click on Home Button")
    public void clickOnHomeButton(){
        ElementActions.click(driver,homeButton);
    }

    @Step("Assert On Form Title")
    public ContactUsPage assertOnFormTitle(String formTitle){
        Assert.assertEquals(driver.findElement(getInTouchTitle).getText(), formTitle);
        return this;
    }

    @Step("Assert On Success Message")
    public ContactUsPage assertOnSuccessMessage(String expectedSuccessMessage){
        Assert.assertEquals(driver.findElement(successMessage).getText(), expectedSuccessMessage);
        return this;
    }
}