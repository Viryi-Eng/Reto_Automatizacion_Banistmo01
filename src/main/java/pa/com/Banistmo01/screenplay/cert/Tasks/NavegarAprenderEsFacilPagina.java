package pa.com.Banistmo01.screenplay.cert.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;

import pa.com.Banistmo01.screenplay.cert.Userinterfaces.AprenderEsFacilPagina;

public class NavegarAprenderEsFacilPagina {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(AprenderEsFacilPagina.SECCION_APRENDER),
                Click.on(AprenderEsFacilPagina.SECCION_DESCUBRE_MAS),
                Click.on(AprenderEsFacilPagina.SECCION_FATCA_CRS)
                Click.on(AprenderEsFacilPagina.FATCA_CRS_PDF)
        );
    }

    public static AprenderEsFacilPagina pagina() {
        return new NavegarAprenderEsFacilPagina();
    }
}
