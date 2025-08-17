package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertTrue;

public class StepsLogin {

    private WebDriverWait waitFor() {
        return new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
    }

    @Given("el usuario está en la página de login de OrangeHRM")
    public void usuarioEnLogin() {
        Hooks.driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // Esperar campo de usuario visible
        waitFor().until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
    }

    @When("ingresa {string} y {string}")
    public void ingresarCredenciales(String usuario, String pass) {
        WebElement user = waitFor().until(ExpectedConditions.elementToBeClickable(By.name("username")));
        WebElement password = Hooks.driver.findElement(By.name("password"));
        user.clear();
        user.sendKeys(usuario);
        password.clear();
        password.sendKeys(pass);
        // Botón de login (texto "Login")
        WebElement loginBtn = Hooks.driver.findElement(By.cssSelector("button[type='submit']"));
        loginBtn.click();
    }

    @Then("se muestra la pantalla principal del Dashboard")
    public void verificarPantallaPrincipal() {
        // Verifica el título Dashboard
        WebElement dashboardTitle = waitFor().until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']"))
        );
        assertTrue(dashboardTitle.isDisplayed());
    }

    @Then("se muestra un mensaje de error de credenciales inválidas")
    public void verificarMensajeError() {
        // Mensaje de error "Invalid credentials"
        WebElement error = waitFor().until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'oxd-alert-content') and contains(.,'Invalid credentials')]"))
        );
        assertTrue(error.isDisplayed());
    }
}