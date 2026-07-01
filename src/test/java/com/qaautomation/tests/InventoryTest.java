package com.qaautomation.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.InventoryPage;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.SignupPage;

public class InventoryTest extends BaseTest {

    private String uniqueEmail() {
        return "qatester_" + System.currentTimeMillis() + "@test.com";
    }

    private void signup() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.signup("QA Tester", uniqueEmail());

        SignupPage signupPage = new SignupPage(getDriver());
        signupPage.createAccount("Test@123");
    }

    @Test(description = "Verificar que se muestran productos en la pagina principal")
    public void testProductsAreDisplayed() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        assertTrue(inventoryPage.getItemCount() > 0, "Deberian mostrarse productos");
    }

    @Test(description = "Agregar producto al carrito desde la pagina principal")
    public void testAddItemToCart() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        int initialCount = inventoryPage.getItemCount();
        assertTrue(initialCount > 0, "Debe haber productos");

        inventoryPage.addFirstItemToCart();
        inventoryPage.clickViewCartInModal();

        assertEquals(getDriver().getCurrentUrl(), "https://www.automationexercise.com/view_cart");
    }

    @Test(description = "Verificar nombres y precios de productos visibles")
    public void testProductNamesAndPrices() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        assertTrue(inventoryPage.getItemCount() > 0);

        var names = inventoryPage.getAllItemNames();
        var prices = inventoryPage.getAllItemPrices();

        assertEquals(names.size(), prices.size(), "Cada producto debe tener nombre y precio");
        assertTrue(names.stream().allMatch(n -> n.length() > 0), "Todos los nombres deben ser validos");
        assertTrue(prices.stream().allMatch(p -> p > 0), "Todos los precios deben ser mayores a cero");
    }
}
