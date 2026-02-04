package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");
    By loginHeader = By.xpath("//h2[contains(text(),'Login to your account')]");
    By emailInput = By.xpath("//input[@data-qa='login-email']");
    By passwordInput = By.xpath("//input[@data-qa='login-password']");
    By loginBtn = By.xpath("//button[@data-qa='login-button']");
    By loggedInUser = By.xpath("//a[contains(text(),'Logged in as')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginBtn).click();
    }

    public boolean isLoginHeaderVisible() {
        return driver.findElement(loginHeader).isDisplayed();
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String pwd) {
        driver.findElement(passwordInput).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public boolean isLoggedInVisible() {
        return driver.findElement(loggedInUser).isDisplayed();
    }
}