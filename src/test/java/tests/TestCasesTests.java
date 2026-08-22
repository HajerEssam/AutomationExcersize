package tests;

import POM.HomePage;
import POM.NavigationBar;
import POM.TestCasesPage;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.DriverFactory;
import utils.JsonFileManager;

@Epic("AutomationExercise")
@Feature("Automation Exercise Test Cases Feature")
@Listeners({utils.TestNgListener.class})
public class TestCasesTests {
    WebDriver driver;
    JsonFileManager pagesData;

    @Test(description = "Successful Navigation to Test Cases Page")
    @Description("Verify Navigation To Test Cases Page")
    @Severity(SeverityLevel.NORMAL)
    @Story("Test Cases")
    public void testCasesPageNavigation(){
        new NavigationBar(driver)
                .assertOnHomeColor()
                .goToTestCasesPage();
        new TestCasesPage(driver)
                .assertOnPageLink()
                .assertOnPageTitle(pagesData.getTestData("testCasesPage.title"));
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
