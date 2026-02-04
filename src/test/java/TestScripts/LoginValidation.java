package TestScripts;

import Pom.LoginPage;
import dataproviders.ExcelDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginValidation {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://automationexercise.com");
        loginPage = new LoginPage(driver);
    }

    @Test(dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
    public void testLogin(String email, String password) {
        // Step 3: Verify home page visible
        Assert.assertTrue(driver.getTitle().contains("Automation Exercise"), "Home page not visible");

        // Step 4: Click Signup / Login
        loginPage.clickSignupLogin();

        // Step 5: Verify 'Login to your account' visible
        Assert.assertTrue(loginPage.isLoginHeaderVisible(), "Login header not visible");

        // Step 6: Enter email & password from Excel
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);

        // Step 7: Click login
        loginPage.clickLogin();

        // Step 8: Verify 'Logged in as username' visible
        Assert.assertTrue(loginPage.isLoggedInVisible(), "'Logged in as username' not visible");

       // driver.navigate().back(); // go back to home for next test iteration

        // Step 9: Logout
        driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();

       // driver.navigate().back(); // go back to home for next test iteration
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
