# QA Automation - Selenium + Java

Suite E2E con Selenium WebDriver, TestNG y Maven sobre [AutomationExercise](https://www.automationexercise.com). Usa el patron Page Object Model.

## Que cubre

- Login: usuario valido, invalido y campos vacios
- Inventario: listar productos y agregar al carrito
- Compra: flujo completo de checkout con pago

## Estructura

```
src/
├── main/java/com/qaautomation/
│   ├── base/
│   │   └── BaseTest.java      # setup del WebDriver y hooks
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

Cada pagina tiene su clase con los localizadores y metodos; los tests solo llaman metodos y nunca tocan elementos directamente. Los localizadores apuntan a los atributos `data-qa` que la app expone:

```java
public class LoginPage {
    private final WebDriver driver;

    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) {
        driver.findElement(loginEmail).sendKeys(email);
        driver.findElement(loginPassword).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
```

## Correr los tests

```bash
mvn clean test                          # todas
mvn test -Dtest=LoginTest               # una clase
mvn test -Dtest=LoginTest#testSuccessfulLogin   # un metodo
```

## Requisitos

- Java 17+
- Maven 3.8+
- Chrome, Firefox o Edge

## Reportes

Los reportes HTML quedan en `target/surefire-reports/index.html`.
