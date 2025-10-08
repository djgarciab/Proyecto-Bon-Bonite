package tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.jetbrains.annotations.NotNull;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.MiCuentaForm;
public class ModificacionDatos implements Task{
    @Override
    public <T extends Actor> void performAs(@NotNull T actor) {

        actor.attemptsTo(
                Click.on(MiCuentaForm.ENLACE_DETALLES_CUENTA),
                Enter.theValue("Test Nombre").into(MiCuentaForm.CAMPO_NOMBRE),
                Enter.theValue("Test Apellido").into(MiCuentaForm.CAMPO_APELLIDO),
                Click.on(MiCuentaForm.BOTON_GUARDAR)
        );
    }
    public static Performable datosUsuario(){
        return Tasks.instrumented(ModificacionDatos.class);
    }
}
