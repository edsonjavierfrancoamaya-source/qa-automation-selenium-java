# Automation Testing with Selenium + Java

Proyecto de automatización de pruebas para [AutomationExercise](https://www.automationexercise.com) usando Selenium WebDriver, Java y TestNG.

## Que incluye?

- Pruebas de Login (válido, inválido, campos vacíos)
- Pruebas de inventario (ver productos, agregar al carrito)
- Pruebas de compra (checkout completo con pago)

## Estructura del proyecto

```
src/
├── main/java/com/qaautomation/
│   ├── base/
│   │   └── BaseTest.java      # Setup del WebDriver y hooks
│   └── pages/
│       ├── LoginPage.java
│       ├── InventoryPage.java
│       ├── CartPage.java
│       ├── CheckoutPage.java
│       └── SignupPage.java
└── test/java/com/qaautomation/tests/
    ├── LoginTest.java
    ├── InventoryTest.java
    └── PurchaseFlowTest.java
pom.xml
testng.xml
```

## Page Object Model

Cada página tiene su propia clase con los localizadores y los métodos.
Los tests solo llaman a esos métodos, no trabajan con los elementos directamente.

```java
// Ejemplo de Page Object
public class LoginPage {
    WebDriver driver;
    By username = By.id("user");
    By password = By.id("pass");
    By loginBtn = By.id("login");

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}
```

## Como ejecutar las pruebas

```bash
# Todas las pruebas
mvn clean test

# Una clase especifica
mvn test -Dtest=LoginTest

# Un metodo especifico
mvn test -Dtest=LoginTest#testSuccessfulLogin
```

## Requisitos

- Java 17 o superior
- Maven 3.8+
- Navegador Chrome, Firefox o Edge

## Reportes

Los reportes HTML se generan en `target/surefire-reports/index.html`
