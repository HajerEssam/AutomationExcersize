package tests;

import POM.ContactUsPage;
import POM.HomePage;
import POM.NavigationBar;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.DriverFactory;
import utils.JsonFileManager;

@Epic("AutomationExercise")
@Feature("Automation Exercise Contact Us Feature")
@Listeners({utils.TestNgListener.class})
public class ContactUsTests {
    WebDriver driver;
    JsonFileManager contactUsTestData;
    JsonFileManager pagesData;

    @Test(description = "Valid Contact Us ")
    @Description("Submit a Contact Us Request with Valid Data")
    @Severity(SeverityLevel.NORMAL)
    @Story("Contact Us")
    public void submitContactUsRequest() {
        new NavigationBar(driver)
                .assertOnHomeColor()
                .goToContactUsPage();
        new ContactUsPage(driver)
                .assertOnFormTitle(pagesData.getTestData("contactUsPage.formTitle"))
                .fillForm(contactUsTestData.getTestData("name"),contactUsTestData.getTestData("email"),contactUsTestData.getTestData("subject"),contactUsTestData.getTestData("message"),contactUsTestData.getTestData("filePath"))
                .acceptAlert()
                .assertOnSuccessMessage(pagesData.getTestData("contactUsPage.successMessage"))
                .clickOnHomeButton();
        new HomePage(driver)
                .assertOnPageLink();
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        contactUsTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/contactUsTestData.json");
        pagesData = new JsonFileManager("src/test/resources/JsonTestDataFiles/pageTitles&Messages.json");
        new HomePage(driver).navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }
}
