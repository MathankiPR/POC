package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInitialize {

    public static WebDriver driver;

    // Method to initialize browser and open URL
    public static WebDriver startBrowser() {
        driver = new ChromeDriver(); // Opens Chrome
        driver.manage().window().maximize();
        driver.get("http://automationexercise.com"); // Launch URL
        return driver;
    }

    // Method to quit browser
   public static void closeBrowser() {
       if (driver != null) {
           driver.quit();
       }
   }
}
