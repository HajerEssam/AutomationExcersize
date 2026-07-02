package com.gizasystems;

import io.qameta.allure.Epic;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class AccountCreatedPage {
    private WebDriver driver;
    private By accountCreatedText = By.xpath("//h2[@data-qa='account-created']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Click on Continue")
    public void clickonContinue() {
        ElementActions.click(driver, continueButton);
    }

    @Step("Assert On Account Creation: Expected [{accountCreationMessage}]")
    public AccountCreatedPage assertOnAccountCreation(String accountCreationMessage) {
        Assert.assertEquals(driver.findElement(accountCreatedText).getText(), accountCreationMessage);
        return this;
    }
}
