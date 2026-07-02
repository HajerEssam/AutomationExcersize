package com.gizasystems;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class SignupLoginPage {
    private WebDriver driver;

    private By signUpText = By.xpath("//div[@class='signup-form']//h2");
    private By signupNameField = By.xpath("//form[@action='/signup']//input[@data-qa='signup-name']");
    private By signupEmailField = By.xpath("//form[@action='/signup']//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//form[@action='/signup']//button[@data-qa='signup-button']");

    private By logInText = By.xpath("//div[@class='login-form']//h2");
    private By loginEmailField = By.xpath("//form[@action='/login']//input[@data-qa='login-email']");
    private By loginPasswordField = By.xpath("//form[@action='/login']//input[@data-qa='login-password']");
    private By loginButton = By.xpath("//form[@action='/login']//button[@data-qa='login-button']");
    private By logInErrorMessage = By.xpath("//p[@style='color: red;']");

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("User SignUp")
    public void signupUser(String signupName, String signupEmail) {
        ElementActions.type(driver,signupNameField,signupName);
        ElementActions.type(driver,signupEmailField,signupEmail);
        ElementActions.click(driver,signupButton);
    }

    @Step("User Login")
    public SignupLoginPage loginUser(String loginEmail, String loginPassword) {
        ElementActions.type(driver, loginEmailField, loginEmail);
        ElementActions.type(driver,loginPasswordField,loginPassword);
        ElementActions.click(driver,loginButton);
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
}
