package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage {

    private final WebDriver driver;

    private final By titleMr = By.id("id_gender1");
    private final By passwordField = By.cssSelector("input[data-qa='password']");
    private final By daysDropdown = By.cssSelector("select[data-qa='days']");
    private final By monthsDropdown = By.cssSelector("select[data-qa='months']");
    private final By yearsDropdown = By.cssSelector("select[data-qa='years']");
    private final By firstName = By.cssSelector("input[data-qa='first_name']");
    private final By lastName = By.cssSelector("input[data-qa='last_name']");
    private final By company = By.cssSelector("input[data-qa='company']");
    private final By address = By.cssSelector("input[data-qa='address']");
    private final By country = By.cssSelector("select[data-qa='country']");
    private final By state = By.cssSelector("input[data-qa='state']");
    private final By city = By.cssSelector("input[data-qa='city']");
    private final By zipcode = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumber = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountBtn = By.cssSelector("button[data-qa='create-account']");
    private final By continueBtn = By.cssSelector("a[data-qa='continue-button']");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillAccountDetails(String password) {
        driver.findElement(titleMr).click();
        driver.findElement(passwordField).sendKeys(password);
        new Select(driver.findElement(daysDropdown)).selectByValue("10");
        new Select(driver.findElement(monthsDropdown)).selectByValue("5");
        new Select(driver.findElement(yearsDropdown)).selectByValue("1995");
        driver.findElement(firstName).sendKeys("QA");
        driver.findElement(lastName).sendKeys("Tester");
        driver.findElement(company).sendKeys("Test Corp");
        driver.findElement(address).sendKeys("123 Automation St");
        new Select(driver.findElement(country)).selectByValue("United States");
        driver.findElement(state).sendKeys("California");
        driver.findElement(city).sendKeys("San Francisco");
        driver.findElement(zipcode).sendKeys("94105");
        driver.findElement(mobileNumber).sendKeys("1234567890");
    }

    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void createAccount(String password) {
        fillAccountDetails(password);
        clickCreateAccount();
        clickContinue();
    }
}
