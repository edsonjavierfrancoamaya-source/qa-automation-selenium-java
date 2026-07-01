package com.qaautomation.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.SignupPage;

public class LoginTest extends BaseTest {

    private String uniqueEmail() {
        return "qatester_" + System.currentTimeMillis() + "@test.com";
    }

    @Test(description = "Login exitoso con credenciales validas")
    public void testSuccessfulLogin() {
        String email = uniqueEmail();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.signup("QA Tester", email);

        SignupPage signupPage = new SignupPage(getDriver());
        signupPage.createAccount("Test@123");

        assertTrue(loginPage.isLoggedIn(), "Deberia mostrar usuario logueado");
        assertTrue(loginPage.getLoggedInUser().contains("QA Tester"));
    }

    @Test(description = "Login falla con credenciales invalidas")
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("notfound@test.com", "wrongpass");

        assertTrue(loginPage.isErrorDisplayed(), "Deberia mostrar error de login");
    }

    @Test(description = "Login falla con campos vacios")
    public void testLoginWithEmptyFields() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigateToLogin();
        loginPage.clickLogin();

        assertFalse(loginPage.isLoggedIn(), "No deberia loguearse con campos vacios");
    }

    @Test(description = "Login falla solo con contrasena vacia")
    public void testLoginWithEmptyPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigateToLogin();
        loginPage.enterEmail("someuser@test.com");
        loginPage.clickLogin();

        assertFalse(loginPage.isLoggedIn(), "No deberia loguearse sin contrasena");
    }

    @Test(description = "Verificar multiples registros de usuario")
    public void testMultipleUserSignups() {
        for (int i = 0; i < 3; i++) {
            String email = uniqueEmail();
            LoginPage loginPage = new LoginPage(getDriver());
            loginPage.signup("User" + i, email);

            SignupPage signupPage = new SignupPage(getDriver());
            signupPage.createAccount("Test@123");

            assertTrue(loginPage.isLoggedIn(), "Registro fallo para usuario " + i);
        }
    }
}
