package tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.jetbrains.annotations.NotNull;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.MiCuentaForm;
public class InicioSesion  implements Task {
    @Override
    public <T extends Actor> void performAs(@NotNull T actor) {

        actor.attemptsTo(
                Click.on(MiCuentaForm.BOTON_ACEPTAR_COOKIES),
                Enter.theValue("76543210").into(MiCuentaForm.CAMPO_CEDULA_INICIO_SESION),
                Enter.theValue("lourdes24_39").into(MiCuentaForm.CAMPO_CONTRASENA_INICIO_SESION),
                Click.on(MiCuentaForm.BOTON_ACCESO)
        );
    }
    public static Performable datosUsuario(){
        return Tasks.instrumented(InicioSesion.class);
    }
}
