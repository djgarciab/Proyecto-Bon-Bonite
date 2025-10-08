package qa.stepdefinitions.productos;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import net.serenitybdd.screenplay.ensure.Ensure;
import tasks.BonoRegalo;
import tasks.BuscarProducto;
import tasks.SeleccionBolsos;
import tasks.SeleccionZapatos;
import userinterfaces.CategoriasProductos;
import userinterfaces.MiCuentaForm;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
public class ProductosStepDefinitions {
    @Before
    public void setStage(){
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("user");
    }
    @Given("Usuario abre la pagina web de productos")
    public void usuarioAbreLaPaginaWebDeProductos() {
        theActorInTheSpotlight().attemptsTo(Open.browserOn().thePageNamed("pages.CategoriaProductos"));
    }
    @When("Usuario selecciona zapatos de tenis y elige unos")
    public void usuarioSeleccinaZapatosDeTenisYEligeUnos() {
        theActorInTheSpotlight().attemptsTo(SeleccionZapatos.datosUsuario());
    }
    @Then("Usuario debe ver que en el nombre del producto seleccionado dice tenis")
    public void usuarioDebeVerQueEnElNombreDelProductoSelecconadoDiceTenis() {
        Ensure.that(CategoriasProductos.NOMBRE_PRODUCTO).text().contains("Tenis");
    }

    @When("Usuario selecciona bolsos de tipo carteras y elige uno")
    public void usuarioSeleccionaCarterasYEligeUno() {
        theActorInTheSpotlight().attemptsTo(SeleccionBolsos.datosUsuario());
    }

    @Then("Usuario debe ver que en el nombre del producto seleccionado dice cartera")
    public void usuarioDebeVerQueEnElNombreDelProductoSeleccionadoDiceCartera() {
        Ensure.that(CategoriasProductos.NOMBRE_PRODUCTO).text().contains("Cartera");
    }

    @When("Usuario busca un producto tenis de color oro")
    public void usuarioBuscaUnProductoTenisDeColorOro() {
        theActorInTheSpotlight().attemptsTo(BuscarProducto.datosUsuario());
    }

    @Then("Usuario debe ver que presenta productos de color oro")
    public void usuarioDebeVerQuePresentaProductosDeColorOro() {
        Ensure.that(CategoriasProductos.RESULTADOS_BUSQUEDA).text().contains("Resultados");
    }

    @When("Usuario ingresa en el menu desplegable e ingresa a Bonos de regalo")
    public void usuarioIngresaEnElMenuDesplegableEIngresaABonosDeRegalo() {
        theActorInTheSpotlight().attemptsTo(BonoRegalo.datosUsuario());
    }

    @Then("Usuario debe ver que se presenta la pagina de bonos de regalo")
    public void usuarioDebeVerQueSePresentaLaPaginaDeBonosDeRegalo() {
        Ensure.that(CategoriasProductos.NOMBRE_PRODUCTO).text().contains("Bono de regalo");
    }
}
