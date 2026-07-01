package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private final WebDriver driver;

    private final By commentField = By.cssSelector("textarea[name='message']");
    private final By placeOrderBtn = By.cssSelector("a[href='/payment']");
    private final By nameOnCard = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumber = By.cssSelector("input[data-qa='card-number']");
    private final By cvc = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonth = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYear = By.cssSelector("input[data-qa='expiry-year']");
    private final By payButton = By.cssSelector("button[data-qa='pay-button']");
    private final By successMessage = By.cssSelector("#success_message");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickPlaceOrder() {
        driver.findElement(placeOrderBtn).click();
    }

    public void fillPaymentDetails(String name, String number, String cvcValue, String month, String year) {
        driver.findElement(nameOnCard).sendKeys(name);
        driver.findElement(cardNumber).sendKeys(number);
        driver.findElement(cvc).sendKeys(cvcValue);
        driver.findElement(expiryMonth).sendKeys(month);
        driver.findElement(expiryYear).sendKeys(year);
    }

    public void clickPay() {
        driver.findElement(payButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

    public boolean isOrderPlaced() {
        return driver.findElements(successMessage).size() > 0;
    }

    public void completePayment(String name, String number, String cvcValue, String month, String year) {
        fillPaymentDetails(name, number, cvcValue, month, year);
        clickPay();
    }
}
