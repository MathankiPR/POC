package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterUserPage {
    private WebDriver driver;


    private By homePageLogo = By.xpath("//img[@alt='Website for automation practice']");
    private By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");

    private By newUserSignupText = By.xpath("//h2[contains(text(),'New User Signup!')]");
    private By nameInput = By.xpath("//input[@name='name']");
    private By emailInput = By.xpath("//input[@data-qa='signup-email']");
    private By signupBtn = By.xpath("//button[contains(text(),'Signup')]");
    private By accountInfoText = By.xpath("//b[contains(text(),'Enter Account Information')]");


    private By titleMr = By.id("id_gender1");
    private By passwordInput = By.id("password");
    private By daysDropdown = By.id("days");
    private By monthsDropdown = By.id("months");
    private By yearsDropdown = By.id("years");
    private By newsletterCheckbox = By.id("newsletter");
    private By offersCheckbox = By.id("optin");


    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");
    private By company = By.id("company");
    private By address1 = By.id("address1");
    private By address2 = By.id("address2");
    private By country = By.id("country");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zipcode = By.id("zipcode");
    private By mobileNumber = By.id("mobile_number");

    private By createAccountBtn = By.xpath("//button[contains(text(),'Create Account')]");
    private By accountCreatedText = By.xpath("//b[contains(text(),'Account Created!')]");
    private By continueBtn = By.xpath("//a[contains(text(),'Continue')]");
    private By loggedInAsText = By.xpath("//a[contains(text(),'Logged in as')]");
    private By deleteAccountBtn = By.xpath("//a[contains(text(),'Delete Account')]");
    private By accountDeletedText = By.xpath("//b[contains(text(),'Account Deleted!')]");


    public RegisterUserPage(WebDriver driver) {
        this.driver = driver;
    }


    public void launchUrl(String url) {
        driver.get(url);
    }

    public boolean isHomePageVisible() {
        return driver.findElement(homePageLogo).isDisplayed();
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginBtn).click();
    }

    public boolean isNewUserSignupVisible() {
        return driver.findElement(newUserSignupText).isDisplayed();
    }

    public void enterNameEmail(String name, String email) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
    }

    public void clickSignup() {
        driver.findElement(signupBtn).click();
    }

    public boolean isAccountInfoVisible() {
        return driver.findElement(accountInfoText).isDisplayed();
    }

    public void fillAccountInfo(String password, String day, String month, String year) {
        driver.findElement(titleMr).click();
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(daysDropdown).sendKeys(day);
        driver.findElement(monthsDropdown).sendKeys(month);
        driver.findElement(yearsDropdown).sendKeys(year);
    }

    public void selectCheckboxes() {
        driver.findElement(newsletterCheckbox).click();
        driver.findElement(offersCheckbox).click();
    }

    public void fillAddressInfo(String fName, String lName, String comp, String addr1, String addr2,
                                String countryName, String stateName, String cityName, String zip, String mobile) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(company).sendKeys(comp);
        driver.findElement(address1).sendKeys(addr1);
        driver.findElement(address2).sendKeys(addr2);
        driver.findElement(country).sendKeys(countryName);
        driver.findElement(state).sendKeys(stateName);
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(zipcode).sendKeys(zip);
        driver.findElement(mobileNumber).sendKeys(mobile);
    }

    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }

    public boolean isAccountCreatedVisible() {
        return driver.findElement(accountCreatedText).isDisplayed();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public boolean isLoggedInAsVisible() {
        return driver.findElement(loggedInAsText).isDisplayed();
    }

    public void clickDeleteAccount() {
        driver.findElement(deleteAccountBtn).click();
    }

    public boolean isAccountDeletedVisible() {
        return driver.findElement(accountDeletedText).isDisplayed();
    }
}
