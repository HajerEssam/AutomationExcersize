package tests;

import POM.*;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.JsonFileManager;
import utils.TestDataContext;

@Epic("AutomationExercise")
@Feature("Automation Exercise Producta Feature")
@Listeners({utils.TestNgListener.class})
public class FullScenarioTests {
    WebDriver driver;
    JsonFileManager signupTestData;
    JsonFileManager creditTestData;
    JsonFileManager itemsData;
    JsonFileManager messagesData;
    JsonFileManager loginTestData;

    @Test(description = "Place Order: Register before Checkout")
    @Description("Verify order placement and checking out with registered account")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Checkout")
    public void registerBeforeCheckout() {
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        new HomePage(driver)
                .assertOnPageLink();
        signupSteps();
        new NavigationBar(driver)
                .assertOnLoggedInText(signupTestData.getTestData("userTestData.userName"))
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage()
                .assertOnCartColor();
        new CartPage(driver)
                .clickProceedToCheckout();
        new CheckoutPage(driver)
                .ReviewYourAddressInCheckout(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"),signupTestData.getTestData("userTestData.city")+" "+signupTestData.getTestData("userTestData.state")+" "+signupTestData.getTestData("userTestData.zipCode"),signupTestData.getTestData("userTestData.country"))
                .assertOnProductsInfo(1,item)
                .Checkout("test message");
        new PaymentPage(driver)
                .enterPaymentCardInfo(creditTestData.getTestData("name"),creditTestData.getTestData("cardNumber"),creditTestData.getTestData("cvc"),creditTestData.getTestData("expMonth"),creditTestData.getTestData("expYear"));
                //.assertOnPaymentSuccess(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new OrderPlacedPage(driver)
                .assertOnOrderPlacementMessage(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new NavigationBar(driver)
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(messagesData.getTestData("deletedAccountPage.accountDeletionMessage"))
                .clickonContinue();
    }

    @Test(description = "Verify address details in checkout page")
    @Description("Verify address in checkout is the same as the one entered in register")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Checkout")
    public void ValidateAddressOnCheckout() {
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        new HomePage(driver)
                .assertOnPageLink();
        signupSteps();
        new NavigationBar(driver)
                .assertOnLoggedInText(signupTestData.getTestData("userTestData.userName"))
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage()
                .assertOnCartColor();
        new CartPage(driver)
                .clickProceedToCheckout();
        new CheckoutPage(driver)
                .ReviewYourAddressInCheckout(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"),signupTestData.getTestData("userTestData.city")+" "+signupTestData.getTestData("userTestData.state")+" "+signupTestData.getTestData("userTestData.zipCode"),signupTestData.getTestData("userTestData.country"));
        new NavigationBar(driver)
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(messagesData.getTestData("deletedAccountPage.accountDeletionMessage"))
                .clickonContinue();
    }

    @Test(description = "Place Order: Register While Checkout")
    @Description("Register after filling the cart")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Checkout")
    public void registerWhileCheckout() {
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage()
                .assertOnCartColor();
        new CartPage(driver)
                .clickProceedToCheckout()
                .clickLoginRegisterLink();
        new SignupLoginPage(driver)
                .assertOnSignupExistence(signupTestData.getTestData("AssertionData.signupTitle"))
                .signupUser(signupTestData.getTestData("userTestData.userName"), signupTestData.getTestData("userTestData.email"));
        new SignupPage(driver)
                .assertOnFirstSectionTitle(signupTestData.getTestData("AssertionData.signupFormTitle"))
                .fillAccountInformation(signupTestData.getTestData("userTestData.title"), signupTestData.getTestData("userTestData.password"))
                .enterBirthDate(signupTestData.getTestData("userTestData.birthDay"), signupTestData.getTestData("userTestData.birthMonth"), signupTestData.getTestData("userTestData.birthYear"))
                .selectOptions(Boolean.valueOf(signupTestData.getTestData("userTestData.firstChoice")), Boolean.valueOf(signupTestData.getTestData("userTestData.secondChoice")))
                .fillAddressInformation(signupTestData.getTestData("userTestData.firstName"), signupTestData.getTestData("userTestData.lastName"), signupTestData.getTestData("userTestData.company"), signupTestData.getTestData("userTestData.mobileNumber"))
                .fillAddressDetails(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"), signupTestData.getTestData("userTestData.country"), signupTestData.getTestData("userTestData.state"), signupTestData.getTestData("userTestData.city"), signupTestData.getTestData("userTestData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .assertOnAccountCreation(signupTestData.getTestData("AssertionData.accountCreationMessage"))
                .clickonContinue();

        new NavigationBar(driver)
                .goToCartPage()
                .assertOnCartColor();
        new CartPage(driver)
                .clickProceedToCheckout();
        new CheckoutPage(driver)
                .ReviewYourAddressInCheckout(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"),signupTestData.getTestData("userTestData.city")+" "+signupTestData.getTestData("userTestData.state")+" "+signupTestData.getTestData("userTestData.zipCode"),signupTestData.getTestData("userTestData.country"))
                .assertOnProductsInfo(1,item)
                .Checkout("test message");
        new PaymentPage(driver)
                .enterPaymentCardInfo(creditTestData.getTestData("name"),creditTestData.getTestData("cardNumber"),creditTestData.getTestData("cvc"),creditTestData.getTestData("expMonth"),creditTestData.getTestData("expYear"));
                //.assertOnPaymentSuccess(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new OrderPlacedPage(driver)
                .assertOnOrderPlacementMessage(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new NavigationBar(driver)
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(messagesData.getTestData("deletedAccountPage.accountDeletionMessage"))
                .clickonContinue();
    }

    @Test(description = " Download Invoice after purchase order")
    @Description("Register after filling the cart")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Checkout")
    public void validateDownloadingInvoice() {
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .clickProceedToCheckout()
                .clickLoginRegisterLink();
        new SignupLoginPage(driver)
                .assertOnSignupExistence(signupTestData.getTestData("AssertionData.signupTitle"))
                .signupUser(signupTestData.getTestData("userTestData.userName"), signupTestData.getTestData("userTestData.email"));
        new SignupPage(driver)
                .assertOnFirstSectionTitle(signupTestData.getTestData("AssertionData.signupFormTitle"))
                .fillAccountInformation(signupTestData.getTestData("userTestData.title"), signupTestData.getTestData("userTestData.password"))
                .enterBirthDate(signupTestData.getTestData("userTestData.birthDay"), signupTestData.getTestData("userTestData.birthMonth"), signupTestData.getTestData("userTestData.birthYear"))
                .selectOptions(Boolean.valueOf(signupTestData.getTestData("userTestData.firstChoice")), Boolean.valueOf(signupTestData.getTestData("userTestData.secondChoice")))
                .fillAddressInformation(signupTestData.getTestData("userTestData.firstName"), signupTestData.getTestData("userTestData.lastName"), signupTestData.getTestData("userTestData.company"), signupTestData.getTestData("userTestData.mobileNumber"))
                .fillAddressDetails(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"), signupTestData.getTestData("userTestData.country"), signupTestData.getTestData("userTestData.state"), signupTestData.getTestData("userTestData.city"), signupTestData.getTestData("userTestData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .assertOnAccountCreation(signupTestData.getTestData("AssertionData.accountCreationMessage"))
                .clickonContinue();

        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .clickProceedToCheckout();
        new CheckoutPage(driver)
                .ReviewYourAddressInCheckout(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"),signupTestData.getTestData("userTestData.city")+" "+signupTestData.getTestData("userTestData.state")+" "+signupTestData.getTestData("userTestData.zipCode"),signupTestData.getTestData("userTestData.country"))
                .assertOnProductsInfo(1,item)
                .Checkout("test message");
        new PaymentPage(driver)
                .enterPaymentCardInfo(creditTestData.getTestData("name"),creditTestData.getTestData("cardNumber"),creditTestData.getTestData("cvc"),creditTestData.getTestData("expMonth"),creditTestData.getTestData("expYear"));
        //.assertOnPaymentSuccess(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new OrderPlacedPage(driver)
                .assertOnOrderPlacementMessage(messagesData.getTestData("paymentPage.confirmationSuccessMessage"))
                .clickOnDownloadInvoice();
        new NavigationBar(driver)
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(messagesData.getTestData("deletedAccountPage.accountDeletionMessage"))
                .clickonContinue();
    }

    @Test(description = "Place Order: Login before Checkout")
    @Description("Verify order placement and checking out with logged in account")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Checkout")
    public void loginBeforeCheckout(){
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        signupSteps();
        new NavigationBar(driver)
                .logOutUserAccount();
        new SignupLoginPage(driver)
                .assertOnLoginExistence(loginTestData.getTestData("AssertionData.loginTitle"))
                .loginUser(loginTestData.getTestData("userSignupData.email"), loginTestData.getTestData("userSignupData.password"));

        new NavigationBar(driver)
                .assertOnLoggedInText(signupTestData.getTestData("userTestData.userName"))
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage()
                .assertOnCartColor();
        new CartPage(driver)
                .clickProceedToCheckout();
        new CheckoutPage(driver)
                .ReviewYourAddressInCheckout(signupTestData.getTestData("userTestData.address"), signupTestData.getTestData("userTestData.address2"),signupTestData.getTestData("userTestData.city")+" "+signupTestData.getTestData("userTestData.state")+" "+signupTestData.getTestData("userTestData.zipCode"),signupTestData.getTestData("userTestData.country"))
                .assertOnProductsInfo(1,item)
                .Checkout("test message");
        new PaymentPage(driver)
                .enterPaymentCardInfo(creditTestData.getTestData("name"),creditTestData.getTestData("cardNumber"),creditTestData.getTestData("cvc"),creditTestData.getTestData("expMonth"),creditTestData.getTestData("expYear"));
                //.assertOnPaymentSuccess(messagesData.getTestData("paymentPage.confirmationSuccessMessage"));
        new OrderPlacedPage(driver)
                .assertOnOrderPlacementMessage(messagesData.getTestData("paymentPage.confirmationSuccessMessage"))
                .clickOnContinue();
        new NavigationBar(driver)
                .deleteUserAccount();
        new AccountDeletedPage(driver)
                .assertOnAccountDeletion(messagesData.getTestData("deletedAccountPage.accountDeletionMessage"))
                .clickonContinue();
    }

    @Test(description = "Search Products and Verify Cart After Login")
    @Description("Search Products and Verify Cart After Login")
    @Severity(SeverityLevel.NORMAL)
    @Story("Checkout")
    public void verifyLoginWhileCheckingOutSearchedProduct() {
        CartItem item = new CartItem(itemsData.getTestData("item1.name"),itemsData.getTestData("item1.price"),itemsData.getTestData("item1.quantity"),itemsData.getTestData("item1.totalPrice"));
        signupSteps();
        new NavigationBar(driver)
                .logOutUserAccount();
        new NavigationBar(driver)
                .goToAllProductsPage();
        new AllProductsPage(driver)
                .assertOnPageTitle(messagesData.getTestData("allProductsPage.title"))
                .searchForProduct(messagesData.getTestData("allProductsPage.productName"))
                .assertOnPageTitle(messagesData.getTestData("allProductsPage.searchTitle"))
                .assertProductsListNotEmpty()
                .assertOnFirstProductName(messagesData.getTestData("allProductsPage.productName"))
                .AddProductToCart(1);
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1,item);
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .loginUser(loginTestData.getTestData("userSignupData.email"), loginTestData.getTestData("userSignupData.password"));
        new NavigationBar(driver)
                .goToCartPage();
        new CartPage(driver)
                .assertOnProductsInfo(1,item);
    }

    @BeforeMethod(description = "Setup Browser")
    private void beforeMethod() {
        driver = DriverFactory.initiateDriver();
        TestDataContext.setTimestamp();
        signupTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/signupTestData.json");
        loginTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/loginTestData.json");
        creditTestData = new JsonFileManager("src/test/resources/JsonTestDataFiles/creditCard.json");
        messagesData = new JsonFileManager("src/test/resources/JsonTestDataFiles/pageTitles&Messages.json");
        itemsData = new JsonFileManager("src/test/resources/JsonTestDataFiles/cartItemsInfo.json");
        new HomePage(driver).navigate();
    }

    @AfterMethod(description = "Tear Down")
    private void afterMethod() {
        driver.quit();
    }

    public void signupSteps(){
        new NavigationBar(driver)
                .goToSignupLoginPage();
        new SignupLoginPage(driver)
                .assertOnSignupExistence(signupTestData.getTestData("AssertionData.signupTitle"))
                .signupUser(loginTestData.getTestData("userSignupData.userName"), loginTestData.getTestData("userSignupData.email"));
        new SignupPage(driver)
                .fillAccountInformation(loginTestData.getTestData("userSignupData.title"), loginTestData.getTestData("userSignupData.password"))
                .enterBirthDate(loginTestData.getTestData("userSignupData.birthDay"), loginTestData.getTestData("userSignupData.birthMonth"), loginTestData.getTestData("userSignupData.birthYear"))
                .selectOptions(Boolean.valueOf(loginTestData.getTestData("userSignupData.firstChoice")), Boolean.valueOf(loginTestData.getTestData("userSignupData.secondChoice")))
                .fillAddressInformation(loginTestData.getTestData("userSignupData.firstName"), loginTestData.getTestData("userSignupData.lastName"), loginTestData.getTestData("userSignupData.company"), loginTestData.getTestData("userSignupData.mobileNumber"))
                .fillAddressDetails(loginTestData.getTestData("userSignupData.address"), loginTestData.getTestData("userSignupData.address2"), loginTestData.getTestData("userSignupData.country"), loginTestData.getTestData("userSignupData.state"), loginTestData.getTestData("userSignupData.city"), loginTestData.getTestData("userSignupData.zipCode"))
                .createAccount();
        new AccountCreatedPage(driver)
                .assertOnAccountCreation(signupTestData.getTestData("AssertionData.accountCreationMessage"))
                .clickonContinue();
    }
}
