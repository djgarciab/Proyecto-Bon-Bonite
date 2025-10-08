package userinterfaces;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class MiCuentaForm extends PageObject {
    public static final Target BOTON_ACEPTAR_COOKIES = Target.the("BOTON_ACEPTAR_COOKIES").located(By.id("cookiescript_accept"));
    public static final Target CAMPO_CEDULA = Target.the("CAMPO_CEDULA").located(By.id("reg_username"));
    public static final Target CAMPO_CORREO = Target.the("CAMPO_CORREO").located(By.id("reg_email"));
    public static final Target CAMPO_CONTRASENA = Target.the("CAMPO_CONTRASENA").located(By.id("reg_password"));
    public static final Target OPCION_AUTORIZACION = Target.the("OPCION_AUTORIZACION").located(By.id("privacy_policy_reg"));
    public static final Target BOTON_REGISTRARSE = Target.the("BOTON_REGISTRARSE").located(By.name("register"));
    public static final Target PRESENTA_CEDULA = Target.the("PRESENTA_CEDULA").located(By.xpath("//strong[text()='76543210']"));
    public static final Target CAMPO_CEDULA_INICIO_SESION = Target.the("CAMPO_CEDULA_INICIO_SESION").located(By.id("username"));
    public static final Target CAMPO_CONTRASENA_INICIO_SESION = Target.the("CAMPO_CONTRASENA_INICIO_SESION").located(By.id("password"));
    public static final Target BOTON_ACCESO = Target.the("BOTON_ACCESO").located(By.name("login"));
    public static final Target ENLACE_DETALLES_CUENTA = Target.the("ENLACE_DETALLES_CUENTA").located(By.xpath("(//a[@class=' font-medium text-lg '])[3]"));
    public static final Target CAMPO_NOMBRE = Target.the("CAMPO_NOMBRE").located(By.id("account_first_name"));
    public static final Target CAMPO_APELLIDO = Target.the("CAMPO_APELLIDO").located(By.id("account_last_name"));
    public static final Target BOTON_GUARDAR = Target.the("BOTON_GUARDAR").located(By.name("save_account_details"));

}
