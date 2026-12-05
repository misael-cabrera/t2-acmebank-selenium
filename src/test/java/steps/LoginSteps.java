package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

public class LoginSteps {

    private final WebDriver driver;

    public LoginSteps(GlobalSteps globalSteps) {
        this.driver = globalSteps.driver;
    }

    @Given("Se navega a la pagina {string}")
    public void navegarPagina(String rutaHtml) {
        String url = Path.of("src/test/resources", rutaHtml).toUri().toString();
        driver.get(url);
    }

    @When("Se ingresa el usuario {string} y la contrasena {string}")
    public void ingresarCredenciales(String usuario, String contrasena) {
        driver.findElement(By.id("username")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(contrasena);
    }

    @When("Se hace clic en el boton de login")
    public void hacerClicLogin() {
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se debe mostrar el mensaje {string}")
    public void validarMensaje(String mensajeEsperado) {
        String mensajeActual = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }
}
