package tests;

import POM.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.DriverFactory;
import utils.JsonFileManager;

@Epic("AutomationExercise")
@Feature("Automation Exercise Producta Feature")
@Listeners({utils.TestNgListener.class})
public class SubscriptionTests {
    WebDriver driver;
    JsonFileManager pageMessagesData;

    @Test(description = "Check Valid Subscription In Home Page")
    @Description("Check Valid Subscription")
    @Severity(SeverityLevel.NORMAL)
    @Story("Subscription")
    public void checkExistedSubscriptionInHomePage() {
        new HomePage(driver)
                .navigate()
                .checkSubscription(pageMessagesData.getTestData("homePage.subscribedEmail"))
                .assertOnSuccessSubscription(pageMessagesData.getTestData("homePage.subscriptionSuccessMessage"));
    }

    @Test(description = "Check Valid Subscription In Cart Page")
    @Description("Check Valid Subscription In Home Page")
    @Severity(SeverityLevel.NORMAL)
    @Story("Subscription")
    public void checkExistedSubscriptionInCartPage() {
        new HomePage(driver)
                .navigate();
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .checkSubscription(pageMessagesData.getTestData("homePage.subscribedEmail"))
                .assertOnSuccessSubscription(pageMessagesData.getTestData("homePage.subscriptionSuccessMessage"));
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        pageMessagesData = new JsonFileManager("src/test/resources/JsonTestDataFiles/pageTitles&Messages.json");
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }
}
