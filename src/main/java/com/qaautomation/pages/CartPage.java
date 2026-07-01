package com.qaautomation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    private final WebDriver driver;

    private final By cartItems = By.cssSelector("#cart_info_table tbody tr");
    private final By itemNames = By.cssSelector("#cart_info_table .cart_description h4 a");
    private final By checkoutButton = By.cssSelector("a.check_out");
    private final By emptyCartMsg = By.xpath("//span[contains(text(),'Cart is empty')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public List<String> getCartItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .toList();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void removeFirstItem() {
        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("a.cart_quantity_delete"));
        if (!deleteButtons.isEmpty()) {
            deleteButtons.get(0).click();
        }
    }

    public boolean isCartEmpty() {
        return driver.findElements(emptyCartMsg).size() > 0
                || driver.findElements(cartItems).isEmpty();
    }
}
