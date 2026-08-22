package tests;

import POM.HomePage;
import POM.NavigationBar;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.DriverFactory;
import utils.ElementActions;
import utils.JsonFileManager;

@Epic("AutomationExercise")
@Feature("Automation Exercise Scrolling Feature")
@Listeners({utils.TestNgListener.class})
public class ScrollingTests {
    WebDriver driver;
    JsonFileManager pagesData;

    @Test(description = "Verify Scroll Up using 'Arrow' button and Scroll Down functionality")
    @Description("Verify Scroll Up using 'Arrow' button and Scroll Down functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("Vertical Scrolling")
    public void validateScrollingUpUsingButton() {
        new NavigationBar(driver)
                .assertOnHomeColor();
        ElementActions
                .scrollToBottom(driver);
        new HomePage(driver)
                .assertOnSubscription(pagesData.getTestData("homePage.subscribtion"))
                .clickOnScrollUpButton()
                .assertOnPageTopText(pagesData.getTestData("homePage.topText"));
    }

    @Test(description = "Verify Scroll Up without 'Arrow' button and Scroll Down functionality")
    @Description("Verify Scroll Up without 'Arrow' button and Scroll Down functionality")
    @Severity(SeverityLevel.NORMAL)
    @Story("Vertical Scrolling")
    public void validateScrollingDownAndUpUsing() {
        new NavigationBar(driver)
                .assertOnHomeColor();
        ElementActions
                .scrollToBottom(driver);
        new HomePage(driver)
                .assertOnSubscription(pagesData.getTestData("homePage.subscribtion"));
        ElementActions.scrollToTop(driver);
        new HomePage(driver)
                .assertOnPageTopText(pagesData.getTestData("homePage.topText"));
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        pagesData = new JsonFileManager("src/test/resources/JsonTestDataFiles/pageTitles&Messages.json");
        new HomePage(driver).navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }
}
