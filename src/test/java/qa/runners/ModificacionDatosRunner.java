package qa.runners;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/mi_cuenta/modificacion_datos.feature",
        glue = "qa.stepdefinitions.micuenta", // para screenplay
        snippets = CucumberOptions.SnippetType.CAMELCASE, //se crea con estructura ej: navegaPaginaWeb
        plugin = "pretty"
)
public class ModificacionDatosRunner {
}
