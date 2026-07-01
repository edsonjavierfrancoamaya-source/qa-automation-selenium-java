package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;

    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By signupName = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By loggedInAs = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By logoutLink = By.xpath("//a[contains(text(),'Logout')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToLogin() {
        driver.findElement(By.linkText("Signup / Login")).click();
    }

    public void enterEmail(String email) {
        driver.findElement(loginEmail).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(loginPassword).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String email, String password) {
        navigateToLogin();
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public void enterSignupName(String name) {
        driver.findElement(signupName).sendKeys(name);
    }

    public void enterSignupEmail(String email) {
        driver.findElement(signupEmail).sendKeys(email);
    }

    public void clickSignup() {
        driver.findElement(signupButton).click();
    }

    public void signup(String name, String email) {
        navigateToLogin();
        enterSignupName(name);
        enterSignupEmail(email);
        clickSignup();
    }

    public boolean isLoggedIn() {
        return driver.findElements(loggedInAs).size() > 0;
    }

    public String getLoggedInUser() {
        return driver.findElement(loggedInAs).getText();
    }

    public boolean isErrorDisplayed() {
        return driver.findElements(By.cssSelector(".login-form p")).size() > 0
                || driver.findElements(By.xpath("//form[@action='/login']//p")).size() > 0;
    }

    public String getErrorMessage() {
        return driver.findElement(By.cssSelector(".login-form p")).getText();
    }
}
