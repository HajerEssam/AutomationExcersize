package com.gizasystems;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
    private WebDriver driver;
    private String url = System.getProperty("baseUrl");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Navigate to Home Page")
    public HomePage navigate() {
        driver.navigate().to(url);
        return this;
    }

    @Step("Assert On Home Page")
    public HomePage assertOnPageLink() {
        Assert.assertEquals(driver.getCurrentUrl(), url);
        return this;
    }
}
