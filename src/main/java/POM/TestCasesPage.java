package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class TestCasesPage {
    private WebDriver driver;
    private String url = System.getProperty("baseUrl")+"test_cases";
    private By title = By.xpath("//h2[contains(@class,'title')]");

    public TestCasesPage(WebDriver driver){this.driver= driver;}

    @Step("Assert on Test Cases Page URL")
    public TestCasesPage assertOnPageLink(){
        Assert.assertEquals(driver.getCurrentUrl(),url);
        return this;
    }

    @Step("Assert on Test Cases Page Title")
    public TestCasesPage assertOnPageTitle(String expectedTitle){
        Assert.assertEquals(driver.findElement(title).getText(),expectedTitle);
        return this;
    }
}
