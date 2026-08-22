package tests;

import POM.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.JsonFileManager;
import utils.TestDataContext;
import utils.TestNgListener;

@Epic("AutomationExercise")
@Feature("Automation Exercise Login Feature")
@Listeners({TestNgListener.class})
public class Login_LogoutTests {
    WebDriver driver;
    JsonFileManager loginTestData;

    @Test(description = "Login with Valid User")
    @Description("Login with Hajer Data")
    @Severity(SeverityLevel.BLOCKER)
    @Story("User Login")
    public void ValidUserLogin() {
        signupSteps();
        new NavigationBar(driver)
                .logOutUserAccount();
        new SignupLoginPage(driver)
                .assertOnLoginExistence(loginTestData.getTestData("AssertionData.loginTitle"))
                .loginUser(loginTestData.getTestData("userSignupData.email"), loginTestData.getTestData("userSignupData.password"));
        new NavigationBar(driver)
                .assertOnLoggedInText(loginTestData.getTestData("userSignupData.userName"));
    }

    @Test(description = "Login with Invalid User")
    @Description("Login with Locked Data")
    @Severity(SeverityLevel.NORMAL)
    @Story("User Login")
    public void InvalidUserLogin() {
        new HomePage(driver)
                .assertOnPageLink();
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .assertOnLoginExistence(loginTestData.getTestData("AssertionData.loginTitle"))
                .loginUser(loginTestData.getTestData("invalidUserData.email"), loginTestData.getTestData("invalidUserData.password"))
                .assertOnLoginErrorMessage(loginTestData.getTestData("AssertionData.loginErrorMessage"));
    }

    @Test(description = "Logout User")
    @Description("Logout with Valid User Data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User Logout")
    public void UserLogout() {
        signupSteps();
        new NavigationBar(driver)
                .assertOnLoggedInText(loginTestData.getTestData("userSignupData.userName"))
                .logOutUserAccount();
        new SignupLoginPage(driver)
                .assertOnPageLink();
    }

    @BeforeClass(description="Setup TestData")
    public void setupData(){
        loginTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/loginTestData.json");
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        TestDataContext.setTimestamp();
        new HomePage(driver)
                .navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
        TestDataContext.clear();
    }

    public void signupSteps(){
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .signupUser(loginTestData.getTestData("userSignupData.userName"), loginTestData.getTestData("userSignupData.email"));
        new SignupPage(driver)
                .fillAccountInformation(loginTestData.getTestData("userSignupData.title"), loginTestData.getTestData("userSignupData.password"))
                .enterBirthDate(loginTestData.getTestData("userSignupData.birthDay"), loginTestData.getTestData("userSignupData.birthMonth"), loginTestData.getTestData("userSignupData.birthYear"))
                .selectOptions(Boolean.valueOf(loginTestData.getTestData("userSignupData.firstChoice")), Boolean.valueOf(loginTestData.getTestData("userSignupData.secondChoice")))
                .fillAddressInformation(loginTestData.getTestData("userSignupData.firstName"), loginTestData.getTestData("userSignupData.lastName"), loginTestData.getTestData("userSignupData.company"), loginTestData.getTestData("userSignupData.mobileNumber"))
                .fillAddressDetails(loginTestData.getTestData("userSignupData.address"), loginTestData.getTestData("userSignupData.address2"), loginTestData.getTestData("userSignupData.country"), loginTestData.getTestData("userSignupData.state"), loginTestData.getTestData("userSignupData.city"), loginTestData.getTestData("userSignupData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .clickonContinue();
    }
}
