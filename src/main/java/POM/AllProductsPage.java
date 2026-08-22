package POM;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.ElementActions;

import java.util.List;

public class AllProductsPage {
    private WebDriver driver;
    private By title = By.xpath("//h2[contains(@class,'title')]");

    private By categoriesTitle = By.xpath("//div[@class='left-sidebar']/h2");
    private By womenCategory = By.xpath("//a[@href='#Women']");
    private By dressesSection = By.xpath("//div[@id='Women']//li[1]/a");
    private By menCategory = By.xpath("//a[@href='#Men']");
    private By tshirtsSection = By.xpath("//div[@id='Men']//li[1]/a");

    private By brandTitle = By.xpath("//div[@class='brands_products']/h2");
    private By poloBrand = By.xpath("//div[@class='brands-name']//li[1]/a");
    private By hAndM = By.xpath("//div[@class='brands-name']//li[2]/a");

    private By productCard = By.className("product-image-wrapper");
    private By firstProductName = By.xpath("//div[contains(@class,'productinfo')]//p[1]");
    private By view1stProductDetails = By.xpath("//a[@href='/product_details/1']");
    private By continueShoppingButton = By.xpath("//button[contains(@class,'btn-block')]");
    private By searchBar = By.xpath("//input[@id='search_product']");
    private By searchButton = By.xpath("//button[@id='submit_search']");

    public AllProductsPage(WebDriver driver){this.driver = driver;}

    @Step("View Details of the First Product")
    public void View1stCardDetails(){
        ElementActions.click(driver,view1stProductDetails);
    }

    @Step("Add Product {productNumber} to cart")
    public AllProductsPage AddProductToCart  (int productNumber){
        ElementActions.click(driver,productAddingButton(productNumber));
        ElementActions.click(driver,continueShoppingButton);
        return this;
    }

    @Step("Open Women Dropdown")
    public AllProductsPage openWomenDropDown(){
        ElementActions.click(driver,womenCategory);
        return this;
    }

    @Step("Click on Dresses Section")
    public AllProductsPage clickDressSection(){
        ElementActions.click(driver,dressesSection);
        return this;
    }

    @Step("Open Men Dropdown")
    public AllProductsPage openMenDropDown(){
        ElementActions.click(driver,menCategory);
        return this;
    }

    @Step("Click on Shirts Section")
    public AllProductsPage clickTshirtsSection(){
        ElementActions.click(driver,tshirtsSection);
        return this;
    }

    @Step("Click on polo Section")
    public AllProductsPage clickPoloSection(){
        ElementActions.click(driver,poloBrand);
        return this;
    }

    @Step("Click on H&M Section")
    public AllProductsPage clickHAndMSection(){
        ElementActions.click(driver,hAndM);
        return this;
    }

    @Step("Search for {productNAme} Product")
    public AllProductsPage searchForProduct(String productName){
        ElementActions.type(driver,searchBar,productName);
        ElementActions.click(driver,searchButton);
        return this;
    }

    @Step("Assert On Page Title")
    public AllProductsPage assertOnPageTitle(String expectedTitle){
        Assert.assertEquals(driver.findElement(title).getText(),expectedTitle);
        return this;
    }

    @Step("Assert on Sidebar First Section Title")
    public AllProductsPage assertOnSideBarFirstSection(String expected){
        Assert.assertEquals(driver.findElement(categoriesTitle).getText(),expected);
        return this;
    }

    @Step("Assert on Sidebar Second Section Title")
    public AllProductsPage assertOnSideBarSecondSection(String expected){
        Assert.assertEquals(driver.findElement(brandTitle).getText(),expected);
        return this;
    }

    @Step("Assert On Products list Existence")
    public AllProductsPage assertProductsListNotEmpty(){
        List<WebElement> productList = driver.findElements(productCard);
        Assert.assertFalse(productList.isEmpty(), "Products list is empty.");
        return this;
    }

    @Step("Assert on first product name")
    public AllProductsPage assertOnFirstProductName(String expected){
        Assert.assertEquals(driver.findElement(firstProductName).getText(),expected);
        return this;
    }

    private By productAddingButton(int itemNumber) {
        return By.xpath("//div[contains(@class,'productinfo')]//a[@data-product-id='"+itemNumber+"']");
    }
}
