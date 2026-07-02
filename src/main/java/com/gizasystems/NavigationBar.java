package com.gizasystems;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class NavigationBar {
    private WebDriver driver;
    private By signupLoginLink = By.xpath("//li//a[@href='/login']");
    private By deleteAccountLink = By.xpath("//li//a[@href='/delete_account']");
    private By logoutLink = By.xpath("//li//a[@href='/logout']");
    private By loggedIn = By.xpath("//div//div//div//div//ul//li[10]//a");

    public NavigationBar(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Navigate to Signup-Login Page")
    public void goToSignupLoginPage() {
        ElementActions.click(driver,signupLoginLink);
    }

    @Step("delete user account")
    public void deleteUserAccount() {
        ElementActions.click(driver,deleteAccountLink);
    }

    @Step("log out user account")
    public void logOutUserAccount() {
        ElementActions.click(driver,logoutLink);
    }

    @Step("Assert on Logged in user : Expected [{name}]")
    public NavigationBar assertOnLoggedInText(String name) {
        Assert.assertEquals(driver.findElement(loggedIn).getText(), "Logged in as " + name);
        return this;
    }
}
