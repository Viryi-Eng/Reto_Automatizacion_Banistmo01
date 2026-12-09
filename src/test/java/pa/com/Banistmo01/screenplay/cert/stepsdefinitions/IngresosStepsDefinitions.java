package pa.com.Banistmo01.screenplay.cert.stepsdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import pa.com.Banistmo01.screenplay.cert.Tasks.AbrirPagina;
import pa.com.Banistmo01.screenplay.cert.Tasks.CerrarPopups;

public class IngresosStepsDefinitions {
    @Managed
    WebDriver driver;
    Actor tester = Actor.named("Usuario");

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActor("actor");
    }


    @Dado("que el usuario ingresa a banistmo")
    public void que_el_usuario_ingresa_a_banistmo() {
        tester.can(BrowseTheWeb.with(driver));
        tester.wasAbleTo(AbrirPagina.pagina());
        tester.wasAbleTo(CerrarPopups.ahora());

    }
    @Cuando("selecciona la opcion Aprender es facil")
    public void selecciona_la_opcion_aprender_es_facil() {

    }
    @Entonces("debe visualizar la seccion descubre mas y descargar archivo pdf")
    public void debe_visualizar_la_seccion_descubre_mas_y_descargar_archivo_pdf() {

    }
}
