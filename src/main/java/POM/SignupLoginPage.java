package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class SignupLoginPage {
    private WebDriver driver;

    private String url = System.getProperty("baseUrl")+"login";
    private By signUpText = By.xpath("//div[@class='signup-form']//h2");
    private By signupNameField = By.xpath("//form[@action='/signup']//input[@data-qa='signup-name']");
    private By signupEmailField = By.xpath("//form[@action='/signup']//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//form[@action='/signup']//button[@data-qa='signup-button']");
    private By signUpErrorMessage = By.xpath("//form[@action='/signup']/p[@style='color: red;']");

    private By logInText = By.xpath("//div[@class='login-form']//h2");
    private By loginEmailField = By.xpath("//form[@action='/login']//input[@data-qa='login-email']");
    private By loginPasswordField = By.xpath("//form[@action='/login']//input[@data-qa='login-password']");
    private By loginButton = By.xpath("//form[@action='/login']//button[@data-qa='login-button']");
    private By logInErrorMessage = By.xpath("//p[@style='color: red;']");

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Go To SignUp/Login Page")
    public SignupLoginPage navigate(){
        driver.navigate().to(url);
        return this;
    }

    @Step("User SignUp")
    public SignupLoginPage signupUser(String signupName, String signupEmail) {
        ElementActions.type(driver,signupNameField,signupName);
        ElementActions.type(driver,signupEmailField,signupEmail);
        ElementActions.click(driver,signupButton);
        return this;
    }

    @Step("User Login")
    public SignupLoginPage loginUser(String loginEmail, String loginPassword) {
        ElementActions.type(driver, loginEmailField, loginEmail);
        ElementActions.type(driver,loginPasswordField,loginPassword);
        ElementActions.click(driver,loginButton);
        return this;
    }

    @Step("Assert on Error Message : Expected [{signupErrorMessage}]")
    public SignupLoginPage assertOnSignupErrorMessage(String signupErrorMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(signUpErrorMessage));
        Assert.assertEquals(driver.findElement(signUpErrorMessage).getText(), signupErrorMessage);
        return this;
    }

    @Step("Assert on Error Message : Expected [{loginErrorMessage}]")
    public SignupLoginPage assertOnLoginErrorMessage(String loginErrorMessage) {
        Assert.assertEquals(driver.findElement(logInErrorMessage).getText(), loginErrorMessage);
        return this;
    }

    @Step("Assert on SignUp Existence : Expected [{signupTitle}]")
    public SignupLoginPage assertOnSignupExistence(String signupTitle) {
        Assert.assertEquals(driver.findElement(signUpText).getText(), signupTitle);
        return this;
    }

    @Step("Assert on LogIn Existence : Expected [{loginTitle}]")
    public SignupLoginPage assertOnLoginExistence(String loginTitle) {
        Assert.assertEquals(driver.findElement(logInText).getText(), loginTitle);
        return this;
    }

    @Step("Assert On Signup/Login Page Link")
    public SignupLoginPage assertOnPageLink() {
        Assert.assertEquals(driver.getCurrentUrl(), url);
        return this;
    }
}
