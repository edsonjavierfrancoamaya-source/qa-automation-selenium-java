package com.qaautomation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {

    private final WebDriver driver;

    private final By productsGrid = By.cssSelector(".features_items");
    private final By productItems = By.cssSelector(".features_items .product-image-wrapper");
    private final By productNames = By.cssSelector(".features_items .productinfo p");
    private final By productPrices = By.cssSelector(".features_items .productinfo h2");
    private final By addToCartBtn = By.cssSelector(".add-to-cart");
    private final By cartModal = By.cssSelector("#cartModal");
    private final By continueShopping = By.cssSelector("button[data-dismiss='modal']");
    private final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");
    private final By cartLink = By.cssSelector("li a[href='/view_cart']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getItemCount() {
        return driver.findElements(productItems).size();
    }

    public String getFirstItemName() {
        List<WebElement> names = driver.findElements(productNames);
        return names.isEmpty() ? "" : names.get(0).getText();
    }

    public void addItemToCart(int index) {
        List<WebElement> products = driver.findElements(productItems);
        if (index < products.size()) {
            products.get(index).findElement(addToCartBtn).click();
        }
    }

    public void addFirstItemToCart() {
        addItemToCart(0);
    }

    public void clickContinueShopping() {
        driver.findElement(continueShopping).click();
    }

    public void clickViewCartInModal() {
        driver.findElement(viewCartLink).click();
    }

    public void clickCart() {
        driver.findElement(cartLink).click();
    }

    public List<String> getAllItemNames() {
        return driver.findElements(productNames).stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<Double> getAllItemPrices() {
        return driver.findElements(productPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("Rs. ", "").trim()))
                .toList();
    }
}
