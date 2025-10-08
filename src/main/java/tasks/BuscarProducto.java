package tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.jetbrains.annotations.NotNull;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.CategoriasProductos;
public class BuscarProducto  implements Task  {
    @Override
    public <T extends Actor> void performAs(@NotNull T actor) {

        actor.attemptsTo(
                Click.on(CategoriasProductos.BOTON_ACEPTAR_COOKIES),
                Click.on(CategoriasProductos.ICONO_BUSCAR),
                Enter.theValue("Tenis oro").into(CategoriasProductos.CAMPO_BUSCAR),
                Click.on(CategoriasProductos.BOTON_BUSCAR)
        );
    }
    public static Performable datosUsuario(){
        return Tasks.instrumented(BuscarProducto.class);
    }
}
