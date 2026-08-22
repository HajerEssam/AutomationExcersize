package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class ProductDetailsPage {
    private WebDriver driver;
    private By productName = By.xpath("//div[@class='product-information']//h2");
    private By productCategory = By.xpath("//div[@class='product-information']//p[1]");
    private By productPrice = By.xpath("//div[@class='product-information']//span//span");
    private By productAvailability = By.xpath("//div[@class='product-information']//p[2]");
    private By productCondition = By.xpath("//div[@class='product-information']//p[3]");
    private By productBrand = By.xpath("//div[@class='product-information']//p[4]");
    private By quantity = By.id("quantity");
    private By addToCartButton = By.xpath("//span//button");
    private By continueShoppingButton = By.xpath("//button[contains(@class,'btn-block')]");

    private By reviewSectionTitle = By.xpath("//div[@class='col-sm-12']//a");
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By reviewField = By.id("review");
    private By submitButton = By.id("button-review");
    private By reviewSuccessMessage = By.xpath("//div[contains(@class,'alert-success')]//span");


    public ProductDetailsPage(WebDriver driver){this.driver = driver;}

    @Step("Add a Product with Quantity: 4 to cart")
    public void addProductToCartWithQuantity(){
        ElementActions.type(driver,quantity,"4");
        ElementActions.click(driver,addToCartButton);
        ElementActions.click(driver,continueShoppingButton);
    }

    @Step("add a comment on a product")
    public ProductDetailsPage writeReview(String name, String email, String review){
        ElementActions.type(driver, nameField, name);
        ElementActions.type(driver, emailField, email);
        ElementActions.type(driver,reviewField, review);
        ElementActions.click(driver,submitButton);
        return this;
    }

    @Step("Assert On Product Details Existence")
    public Boolean assertProductDetailsVisibility(){
        return driver.findElement(productName).isDisplayed()
                && driver.findElement(productCategory).isDisplayed()
                && driver.findElement(productPrice).isDisplayed()
                && driver.findElement(productAvailability).isDisplayed()
                && driver.findElement(productCondition).isDisplayed()
                && driver.findElement(productBrand).isDisplayed();
    }

    @Step("Assert On Review Section Title")
    public ProductDetailsPage assertReviewSectionTitle(String expected){
        Assert.assertEquals(driver.findElement(reviewSectionTitle).getText(),expected);
        return this;
    }

    @Step("Assert On Review Submission Success Message")
    public ProductDetailsPage assertReviewSuccessMessage(String expected){
        Assert.assertEquals(driver.findElement(reviewSuccessMessage).getText(),expected);
        return this;
    }
}
