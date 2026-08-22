package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.ElementActions;

import java.time.Duration;

public class SignupPage {
    private WebDriver driver;
    private By firstSectionTitle = By.xpath("//div[@class='login-form']//h2"); //
    private By mrTitle = By.id("id_gender1");
    private By mrsTitle = By.id("id_gender2");
    private By passwordField = By.id("password");
    private By birthDayList = By.id("days");
    private By birthMonthList = By.id("months");
    private By birthYearList = By.id("years");

    private By newsletterSignupCheckbox = By.id("newsletter");
    private By specialOffersChickbox = By.id("optin");

    private By firstNameField = By.id("first_name");
    private By lastNameField = By.id("last_name");
    private By companyField = By.id("company");
    private By firstAddressField = By.id("address1");
    private By secondAddressField = By.id("address2");
    private By countryList = By.id("country");
    private By stateField = By.id("state");
    private By cityField = By.id("city");
    private By zipcodeField = By.id("zipcode");
    private By mobileNumberField = By.id("mobile_number");
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Fill Account Information")
    public SignupPage fillAccountInformation(String title, String password) {
        if (title.equals("Mr"))
            ElementActions.click(driver, mrTitle);
        else
            ElementActions.click(driver, mrsTitle);
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    @Step("Choose BirthDate")
    public SignupPage enterBirthDate(String birthDay, String birthMonth, String birthYear) {
        Select daySelect = new Select(driver.findElement(birthDayList));
        daySelect.selectByValue(birthDay);

        Select monthSelect = new Select(driver.findElement(birthMonthList));
        monthSelect.selectByVisibleText(birthMonth);

        Select yearSelect = new Select(driver.findElement(birthYearList));
        yearSelect.selectByValue(birthYear);
        return this;
    }

    @Step("Select Options")
    public SignupPage selectOptions(boolean firstOption, boolean secondOption) {
        if (firstOption == true)
            ElementActions.click(driver, newsletterSignupCheckbox);
        if (secondOption == true)
            ElementActions.click(driver, specialOffersChickbox);
        return this;
    }

    @Step("Fill Address Information")
    public SignupPage fillAddressInformation(String firstName, String lastName, String company, String mobileNumber) {
        ElementActions.type(driver, firstNameField, firstName);
        ElementActions.type(driver, lastNameField, lastName);
        ElementActions.type(driver, companyField, company);
        ElementActions.type(driver, mobileNumberField, mobileNumber);
        return this;
    }

    @Step("Fill Address Details")
    public SignupPage fillAddressDetails(String firstAddress, String secondAddress, String country, String state, String city, String zipcode) {
        ElementActions.type(driver, firstAddressField, firstAddress);
        ElementActions.type(driver, secondAddressField, secondAddress);
        Select countrySelect = new Select(driver.findElement(countryList));
        countrySelect.selectByValue(country);
        ElementActions.type(driver, stateField, state);
        ElementActions.type(driver, cityField, city);
        ElementActions.type(driver, zipcodeField, zipcode);
        return this;
    }

    @Step("Create Account")
    public void createAccount() {
        ElementActions.click(driver, createAccountButton);
    }

    @Step("Assert on SignUp Information Form Existence : Expected [{signupFormTitle}]")
    public SignupPage assertOnFirstSectionTitle(String signupFormTitle) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstSectionTitle));
        Assert.assertEquals(driver.findElement(firstSectionTitle).getText(), signupFormTitle);
        return this;
    }
}
