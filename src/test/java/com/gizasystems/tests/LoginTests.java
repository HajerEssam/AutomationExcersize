package com.gizasystems.tests;

import com.gizasystems.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.JsonFileManager;
import utils.TestNgListener;

import java.lang.classfile.instruction.SwitchCase;
import java.time.Duration;
@Epic("AutomationExercise")
@Feature("Automation Exercise Login Feature")
@Listeners({TestNgListener.class})
public class LoginTests {
    WebDriver driver;
    JsonFileManager loginTestData;

    @Test(description = "Login with Valid User")
    @Description("Login with Hajer Data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User Login")
    public void ValidUserLogin() {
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
        new NavigationBar(driver)
                .logOutUserAccount();
        new HomePage(driver)
                .navigate()
                .assertOnPageLink();
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .assertOnLoginExistence(loginTestData.getTestData("AssertionData.loginTitle"))
                .loginUser(loginTestData.getTestData("validUserData.loginEmail"), loginTestData.getTestData("validUserData.loginPassword"));
        new NavigationBar(driver)
                .assertOnLoggedInText(loginTestData.getTestData("userSignupData.userName"))
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(loginTestData.getTestData("AssertionData.accountDeletionMessage"));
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
                .loginUser(loginTestData.getTestData("invalidUserData.loginEmail"), loginTestData.getTestData("invalidUserData.loginPassword"))
                .assertOnLoginErrorMessage(loginTestData.getTestData("AssertionData.loginErrorMessage"));
    }
    @BeforeClass(description="Setup TestData")
    public void setupData(){
        loginTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/loginTestData.json");
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        new HomePage(driver)
                .navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }
}
