package tests;

import POM.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.JsonFileManager;
import utils.TestDataContext;

@Epic("AutomationExercise")
@Feature("Automation Exercise Signup Feature")
@Listeners({utils.TestNgListener.class})
public class SignupTests {
    WebDriver driver;
    JsonFileManager signupTestData;

    @Test(description = "SignUp with Valid User")
    @Description("SignUp with Hajer Data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User SignUp")
    public void ValidUserSignup() {
        new HomePage(driver)
                .assertOnPageLink();
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .assertOnSignupExistence(signupTestData.getTestData("AssertionData.signupTitle"))
                .signupUser(signupTestData.getTestData("userTestData.userName"), signupTestData.getTestData("userTestData.email"));
        new SignupPage(driver)
                .assertOnFirstSectionTitle(signupTestData.getTestData("AssertionData.signupFormTitle"))
                .fillAccountInformation(signupTestData.getTestData("userTestData.title"), signupTestData.getTestData("userTestData.password"))
                .enterBirthDate(signupTestData.getTestData("userTestData.birthDay"), signupTestData.getTestData("userTestData.birthMonth"), signupTestData.getTestData("userTestData.birthYear"))
                .selectOptions(Boolean.valueOf(signupTestData.getTestData("userTestData.firstChoice")), Boolean.valueOf(signupTestData.getTestData("userTestData.secondChoice")))
                .fillAddressInformation(signupTestData.getTestData("userTestData.firstName"), signupTestData.getTestData("userTestData.lastName"), signupTestData.getTestData("userTestData.company"), signupTestData.getTestData("userTestData.mobileNumber"))
                .fillAddressDetails(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"), signupTestData.getTestData("userTestData.country"), signupTestData.getTestData("userTestData.state"), signupTestData.getTestData("userTestData.city"), signupTestData.getTestData("userTestData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .assertOnAccountCreation(signupTestData.getTestData("AssertionData.accountCreationMessage"))
                .clickonContinue();
        new NavigationBar(driver)
                .assertOnLoggedInText(signupTestData.getTestData("userTestData.userName"));
    }

    @Test(description = "SignUp with Existed User")
    @Description("SignUp with Previously Existed Account Data")
    @Severity(SeverityLevel.NORMAL)
    @Story("User SignUp")
    public void ExistedUserSignup() {
        new HomePage(driver)
                .assertOnPageLink();
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .signupUser(signupTestData.getTestData("userTestData.userName"), signupTestData.getTestData("userTestData.email"));
        new SignupPage(driver)
                .assertOnFirstSectionTitle(signupTestData.getTestData("AssertionData.signupFormTitle"))
                .fillAccountInformation(signupTestData.getTestData("userTestData.title"), signupTestData.getTestData("userTestData.password"))
                .enterBirthDate(signupTestData.getTestData("userTestData.birthDay"), signupTestData.getTestData("userTestData.birthMonth"), signupTestData.getTestData("userTestData.birthYear"))
                .selectOptions(Boolean.valueOf(signupTestData.getTestData("userTestData.firstChoice")), Boolean.valueOf(signupTestData.getTestData("userTestData.secondChoice")))
                .fillAddressInformation(signupTestData.getTestData("userTestData.firstName"), signupTestData.getTestData("userTestData.lastName"), signupTestData.getTestData("userTestData.company"), signupTestData.getTestData("userTestData.mobileNumber"))
                .fillAddressDetails(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"), signupTestData.getTestData("userTestData.country"), signupTestData.getTestData("userTestData.state"), signupTestData.getTestData("userTestData.city"), signupTestData.getTestData("userTestData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .clickonContinue();
        new NavigationBar(driver)
                .logOutUserAccount();
        new SignupLoginPage(driver)
                .signupUser(signupTestData.getTestData("userTestData.userName"), signupTestData.getTestData("userTestData.email"))
                .assertOnSignupErrorMessage(signupTestData.getTestData("AssertionData.signupErrorMessage"));
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        TestDataContext.setTimestamp();
        signupTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/signupTestData.json");
        new HomePage(driver).navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
        TestDataContext.clear();
    }
}
