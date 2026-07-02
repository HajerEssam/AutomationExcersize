package com.gizasystems;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class AccountDeletedPage {
    private WebDriver driver;
    private By accountDeletedText = By.xpath("//h2[@data-qa='account-deleted']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public AccountDeletedPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickonContinue() {
        ElementActions.click(driver, continueButton);
    }

    @Step("Assert On Account Deletion: Expected [{accountDeletionMessage}]")
    public AccountDeletedPage assertOnAccountDeletion(String accountDeletionMessage) {
        Assert.assertEquals(driver.findElement(accountDeletedText).getText(), accountDeletionMessage);
        return this;
    }
}
