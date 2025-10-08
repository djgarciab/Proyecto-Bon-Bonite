package tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import org.jetbrains.annotations.NotNull;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.CategoriasProductos;
public class SeleccionBolsos  implements Task{
    @Override
    public <T extends Actor> void performAs(@NotNull T actor) {

        actor.attemptsTo(
                Click.on(CategoriasProductos.BOTON_ACEPTAR_COOKIES),
                Click.on(CategoriasProductos.CATEGORIA_BOLSOS),
                Click.on(CategoriasProductos.LINK_CARTERAS),
                Click.on(CategoriasProductos.SELECCION_PRODUCTO)
        );
    }
    public static Performable datosUsuario(){
        return Tasks.instrumented(SeleccionBolsos.class);
    }
}
