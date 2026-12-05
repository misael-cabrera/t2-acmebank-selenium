package steps;

import io.cucumber.java.en.Given;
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
}
