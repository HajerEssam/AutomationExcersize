package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class NavigationBar {
    private WebDriver driver;
    private By homePageLink = By.xpath("//ul[contains(@class,'navbar')]//li[1]//a");
    private By signupLoginLink = By.xpath("//li//a[@href='/login']");
    private By deleteAccountLink = By.xpath("//li//a[@href='/delete_account']");
    private By logoutLink = By.xpath("//li//a[@href='/logout']");
    private By loggedIn = By.xpath("//li[10]//a");
    private By contactUsLink = By.xpath("//ul[contains(@class,'navbar')]//li[8]//a");
    private By testCasesLink = By.xpath("//ul[contains(@class,'navbar')]//li[5]//a");
    private By productsLink = By.xpath("//ul[contains(@class,'navbar')]//li[2]//a");
    private By cartLink = By.xpath("//ul[contains(@class,'navbar')]//li[3]//a");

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

    @Step("Navigate to Contact Us Page")
    public void goToContactUsPage() {
        ElementActions.click(driver,contactUsLink);
    }

    @Step("Navigate to Test Cases Page")
    public void goToTestCasesPage() {
        ElementActions.click(driver,testCasesLink);
    }

    @Step("Navigate to All Products Page")
    public void goToAllProductsPage() {
        ElementActions.click(driver,productsLink);
    }

    @Step("Navigate to Cart Page")
    public NavigationBar goToCartPage(){
        ElementActions.click(driver,cartLink);
        return this;
    }

    @Step("Assert on Logged in user : Expected [{name}]")
    public NavigationBar assertOnLoggedInText(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loggedIn));
        Assert.assertEquals(driver.findElement(loggedIn).getText(), "Logged in as " + name);
        return this;
    }

    @Step("Assert Home Page is visible")
    public NavigationBar assertOnHomeColor(){
        Assert.assertEquals(driver.findElement(homePageLink).getCssValue("color"), "rgba(255, 165, 0, 1)");
        return this;
    }


    @Step("Assert Cart Page is visible")
    public NavigationBar assertOnCartColor(){
        Assert.assertEquals(driver.findElement(cartLink).getCssValue("color"), "rgba(255, 165, 0, 1)");
        return this;
    }
}
