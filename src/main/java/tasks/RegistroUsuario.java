package tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import org.jetbrains.annotations.NotNull;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.MiCuentaForm;

public class RegistroUsuario implements Task {
    @Override
    public <T extends Actor> void performAs(@NotNull T actor) {

        actor.attemptsTo(
                Click.on(MiCuentaForm.BOTON_ACEPTAR_COOKIES),
                Enter.theValue("76543210").into(MiCuentaForm.CAMPO_CEDULA),
                Enter.theValue("lourdes24_392@laupe.org").into(MiCuentaForm.CAMPO_CORREO),
                Enter.theValue("lourdes24_39").into(MiCuentaForm.CAMPO_CONTRASENA),
                Click.on(MiCuentaForm.OPCION_AUTORIZACION),
                Click.on(MiCuentaForm.BOTON_REGISTRARSE)
        );
    }
    public static Performable datosUsuario(){
        return Tasks.instrumented(RegistroUsuario.class);
    }
}
