package TestScripts;

import Pom.RegisterUserPage;
import base.BrowserInitialize;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.WebDriver;

public class RegisterUserValidation {

    WebDriver driver;
    RegisterUserPage registerUserPage;
    SoftAssert softAssert;

    @BeforeClass
    public void setup() {
        driver = BrowserInitialize.startBrowser();   // Open browser & URL once
        registerUserPage = new RegisterUserPage(driver);
        softAssert = new SoftAssert();
        System.out.println("=== Browser Started ===");
    }

    @AfterClass
    public void tearDown() {
        BrowserInitialize.closeBrowser();  // Close browser once after all tests
        softAssert.assertAll();            // Check all assertions
        System.out.println("=== Browser Closed ===");
    }

    @Test(priority = 1)
    public void testHomePageVisible() {
        System.out.println("Page Title: " + driver.getTitle());
        softAssert.assertTrue(registerUserPage.isHomePageVisible(), "Home page not visible");
        System.out.println(" Home page verified");
    }

    @Test(priority = 2)
    public void testSignupLoginPageVisible() {
        registerUserPage.clickSignupLogin();
        System.out.println("Page Title: " + driver.getTitle());
        softAssert.assertTrue(registerUserPage.isNewUserSignupVisible(), "Signup/Login page not visible");
        System.out.println("Signup/Login page verified");
    }

    @Test(priority = 3)
    public void testEnterSignupDetails() throws InterruptedException {
        String email = "testuser" + System.currentTimeMillis() + "@mail.com";
        registerUserPage.enterNameEmail("TestUser", email);
        registerUserPage.clickSignup();
        Thread.sleep(4000);
        System.out.println("Page Title: " + driver.getTitle());
        softAssert.assertTrue(registerUserPage.isAccountInfoVisible(), "Account info page not visible");
        System.out.println(" Account info page verified");
        Thread.sleep(4000);
    }

    @Test(priority = 4)
    public void testFillAccountAndAddress() throws InterruptedException {
        registerUserPage.fillAccountInfo("Test@123", "10", "May", "1995");
        registerUserPage.selectCheckboxes();
        Thread.sleep(4000);
        registerUserPage.fillAddressInfo("John", "Doe", "TestCompany", "123 Street", "Apt 45",
                "India", "Karnataka", "Bangalore", "560001", "9876543210");
        Thread.sleep(4000);
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println(" Account & Address info filled");
    }

    @Test(priority = 5)
    public void testCreateAccountAndDelete() {
        registerUserPage.clickCreateAccount();
        softAssert.assertTrue(registerUserPage.isAccountCreatedVisible(), "Account not created");
        System.out.println("Account created successfully");

        registerUserPage.clickContinue();
        softAssert.assertTrue(registerUserPage.isLoggedInAsVisible(), "Logged in user not visible");
        System.out.println("Logged in successfully");

        registerUserPage.clickDeleteAccount();
        softAssert.assertTrue(registerUserPage.isAccountDeletedVisible(), "Account not deleted");
        System.out.println(" Account deleted successfully");
    }
}
