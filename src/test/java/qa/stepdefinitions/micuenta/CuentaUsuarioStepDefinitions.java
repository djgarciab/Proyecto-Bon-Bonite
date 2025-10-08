package qa.stepdefinitions.micuenta;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import net.serenitybdd.screenplay.ensure.Ensure;
import tasks.InicioSesion;
import tasks.ModificacionDatos;
import tasks.RegistroUsuario;
import userinterfaces.MiCuentaForm;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
public class CuentaUsuarioStepDefinitions {
    @Before
    public void setStage(){
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("user");
        System.out.println("->>>>>> en ser Stage de step definitions");
    }

    @Given("Usuario abre la pagina web de Mi cuenta")
    public void usuarioAbreLaPaginaWebDeMiCuenta() {
        theActorInTheSpotlight().attemptsTo(Open.browserOn().thePageNamed("pages.MiCuenta"));
    }
    @When("Usuario ingresa datos para registrarse")
    public void usuarioIngresaDatosParaRegistrarse() {
        theActorInTheSpotlight().attemptsTo(RegistroUsuario.datosUsuario());
    }

    @When("Usuario ingresa datos para iniciar sesion")
    public void usuarioIngresaDatosParaIniciarSesion(){
        theActorInTheSpotlight().attemptsTo(InicioSesion.datosUsuario());
    }

    @Then("Usuario debe ver que se inicia sesion")
    public void usuarioDebeVerQueSeIniciaSesion() {
        Ensure.that(MiCuentaForm.PRESENTA_CEDULA).text().contains("76543210");
    }

    @And("Usuario modifica el nombre y apellido")
    public void usuarioModificaElNombreYApellido() {
        theActorInTheSpotlight().attemptsTo(ModificacionDatos.datosUsuario());
    }

    @Then("Usuario debe ver que se modificaron los datos")
    public void usuarioDebeVerQueSeModificaronLosDatos() {

    }
}
