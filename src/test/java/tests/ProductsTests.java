package tests;

import POM.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.JsonFileManager;

@Epic("AutomationExercise")
@Feature("Automation Exercise Producta Feature")
@Listeners({utils.TestNgListener.class})
public class ProductsTests {
    WebDriver driver;
    JsonFileManager pageTitlesData;
    JsonFileManager itemsData;

    @Test(description = "Search Product")
    @Description("Search Product by Name")
    @Severity(SeverityLevel.NORMAL)
    @Story("Products")
    public void VerifySearchProductByName(){
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .searchForProduct(pageTitlesData.getTestData("allProductsPage.productName"))
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.searchTitle"))
                .assertProductsListNotEmpty()
                .assertOnFirstProductName(pageTitlesData.getTestData("allProductsPage.productName"));
    }

    @Test(description = "View Product Details")
    @Description("View 1st Product Details")
    @Severity(SeverityLevel.NORMAL)
    @Story("Products")
    public void VerifyProductDetails() {
        new NavigationBar(driver)
                .assertOnHomeColor()
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.title"))
                .assertProductsListNotEmpty()
                .View1stCardDetails();
        new ProductDetailsPage(driver)
                .assertProductDetailsVisibility();
    }

    @Test(description = "Verify Products filtration based on categories")
    @Description("View 1st Product Details")
    @Severity(SeverityLevel.NORMAL)
    @Story("Products")
    public void VerifyProductsFilterationWithCategories() {
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .assertOnSideBarFirstSection(pageTitlesData.getTestData("allProductsPage.sidebar1stSection"))
                .openWomenDropDown()
                .clickDressSection()
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.dressesTitle"))
                .openMenDropDown()
                .clickTshirtsSection()
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.tshirtsTitle"));
    }

    @Test(description = "Verify Products filtration based on Brands")
    @Description("View 1st Product Details")
    @Severity(SeverityLevel.NORMAL)
    @Story("Products")
    public void VerifyProductsFilterationWithBrands() {
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .assertOnSideBarSecondSection(pageTitlesData.getTestData("allProductsPage.sidebar2ndSection"))
                .clickPoloSection()
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.poloTitle"))
                .clickHAndMSection()
                .assertOnPageTitle(pageTitlesData.getTestData("allProductsPage.H&MTitle"));
    }

    @Test(description = "Verify adding to cart functionality")
    @Description("Verify adding first two products to cart successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Products")
    public void VerifyAddingProductsToCart() {
        CartItem item1 = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        CartItem item2 = new CartItem(itemsData.getTestData("item2.name"),itemsData.getTestData("item2.price"),itemsData.getTestData("item2.quantity"),itemsData.getTestData("item2.totalPrice"));

        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1)
                .AddProductToCart(2);
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1, item1)
                .assertOnProductsInfo(2, item2);
    }

    @Test(description = "Verify adding a Product to cart with quantity")
    @Description("Verify adding product to cart with Quantity of 4 successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Products")
    public void VerifyAddingProductToCartWithQuantity() {
        CartItem item = new CartItem(itemsData.getTestData("extraItem.name"),itemsData.getTestData("extraItem.price"),itemsData.getTestData("extraItem.quantity"),itemsData.getTestData("extraItem.totalPrice"));

        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .View1stCardDetails();
        new ProductDetailsPage(driver)
                .addProductToCartWithQuantity();
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1, item);
    }

    @Test(description = "Verify removing a Product from cart")
    @Description("Verify removing a Product from cart")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Products")
    public void VerifyRemovingProductFromCart() {
        CartItem item1 = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));

        new NavigationBar(driver)
                .assertOnHomeColor()
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1, item1)
                .removeProductFromCart()
                .assertOnEmptyCart(pageTitlesData.getTestData("cartPage.emptyCart"));
    }

    @Test(description = "Verify adding comment on a product")
    @Description("Add comment on a product")
    @Severity(SeverityLevel.MINOR)
    @Story("Products")
    public void VerifyAddingCommentOnProduct() {
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .View1stCardDetails();
        new ProductDetailsPage(driver)
                .assertReviewSectionTitle(pageTitlesData.getTestData("productDetailsPage.reviewSectionTitle"))
                .writeReview(pageTitlesData.getTestData("productDetailsPage.reviewerName"),pageTitlesData.getTestData("productDetailsPage.reviewerMail"),pageTitlesData.getTestData("productDetailsPage.review"))
                .assertReviewSuccessMessage(pageTitlesData.getTestData("productDetailsPage.reviewSuccessMessage"));

    }

    @Test(description = "Verify adding Recommended Products to cart functionality")
    @Description("Verify adding first recommended product to cart successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Products")
    public void VerifyAddingRecommendedProductsToCart() {
        CartItem item1 = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        new HomePage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1, item1);
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        pageTitlesData = new JsonFileManager("src/test/resources/JsonTestDataFiles/pageTitles&Messages.json");
        itemsData = new JsonFileManager("src/test/resources/JsonTestDataFiles/cartItemsInfo.json");
        new HomePage(driver).navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }
}
