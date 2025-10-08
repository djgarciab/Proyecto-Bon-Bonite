package userinterfaces;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class CategoriasProductos extends PageObject{
    public static final Target BOTON_ACEPTAR_COOKIES = Target.the("BOTON_ACEPTAR_COOKIES").located(By.id("cookiescript_accept"));
    public static final Target CATEGORIA_ZAPATOS = Target.the("CATEGORIA_ZAPATOS").located(By.xpath("//li[@id='menu-item-10']//a[1]"));
    public static final Target LINK_TENIS = Target.the("LINK_TENIS").located(By.linkText("Tenis"));
    public static final Target SELECCION_PRODUCTO = Target.the("SELECCION_PRODUCTO").located(By.xpath("(//img[@class='aspect-square w-full '])[2]"));

    public static final Target NOMBRE_PRODUCTO = Target.the("NOMBRE_PRODUCTO").located(By.tagName("h1"));
    public static final Target CATEGORIA_BOLSOS = Target.the("CATEGORIA_BOLSOS").located(By.xpath("//li[@id='menu-item-8']//a[1]"));
    public static final Target LINK_CARTERAS = Target.the("LINK_CARTERAS").located(By.linkText("Carteras"));

    public static final Target ICONO_BUSCAR = Target.the("ICONO_BUSCAR").located(By.id("search-btn"));
    public static final Target CAMPO_BUSCAR = Target.the("CAMPO_BUSCAR").located(By.id("s"));
    public static final Target BOTON_BUSCAR = Target.the("BOTON_BUSCAR").located(By.id("searchsubmit"));

    public static final Target RESULTADOS_BUSQUEDA = Target.the("BOTON_BUSCAR").located(By.className("woocommerce-result-count"));

    public static final Target ICONO_MENU = Target.the("ICONO_MENU").located(By.id("toggle-desktop-menu"));
    public static final Target SELECCION_BONO_REGALO = Target.the("SELECCION_BONO_REGALO").located(By.xpath("(//li[contains(@class,'menu-item menu-item-type-post_type')]//a)[1]"));




}
