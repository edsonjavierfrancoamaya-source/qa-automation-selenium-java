package com.qaautomation.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.CartPage;
import com.qaautomation.pages.CheckoutPage;
import com.qaautomation.pages.InventoryPage;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.SignupPage;

public class PurchaseFlowTest extends BaseTest {

    private String uniqueEmail() {
        return "qatester_" + System.currentTimeMillis() + "@test.com";
    }

    private void signup() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.signup("QA Tester", uniqueEmail());

        SignupPage signupPage = new SignupPage(getDriver());
        signupPage.createAccount("Test@123");
    }

    @Test(description = "Flujo completo: registro, agregar producto, checkout, pago")
    public void testCompletePurchaseFlow() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addFirstItemToCart();
        inventoryPage.clickViewCartInModal();

        CartPage cartPage = new CartPage(getDriver());
        assertEquals(cartPage.getCartItemCount(), 1, "Deberia haber 1 producto en el carrito");
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.addComment("Test order");
        checkoutPage.clickPlaceOrder();

        checkoutPage.completePayment("QA Tester", "4111111111111111", "123", "12", "2028");
        assertTrue(checkoutPage.isOrderPlaced(), "La orden deberia confirmarse");
    }

    @Test(description = "Agregar multiples productos al carrito")
    public void testAddMultipleItemsToCart() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCart(0);
        inventoryPage.clickContinueShopping();

        inventoryPage.addItemToCart(1);
        inventoryPage.clickContinueShopping();

        inventoryPage.addItemToCart(2);
        inventoryPage.clickViewCartInModal();

        CartPage cartPage = new CartPage(getDriver());
        assertEquals(cartPage.getCartItemCount(), 3);
    }

    @Test(description = "Eliminar producto del carrito")
    public void testRemoveItemFromCart() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addFirstItemToCart();
        inventoryPage.clickViewCartInModal();

        CartPage cartPage = new CartPage(getDriver());
        assertEquals(cartPage.getCartItemCount(), 1);

        cartPage.removeFirstItem();
        assertTrue(cartPage.isCartEmpty(), "El carrito deberia estar vacio");
    }

    @Test(description = "Checkout sin informacion de envio")
    public void testCheckoutWithoutRequiredFields() {
        signup();

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addFirstItemToCart();
        inventoryPage.clickViewCartInModal();

        CartPage cartPage = new CartPage(getDriver());
        assertEquals(cartPage.getCartItemCount(), 1);
        cartPage.clickCheckout();
    }
}
