package pa.com.Banistmo01.screenplay.cert.Userinterfaces;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AprenderEsFacilPagina {
    public static final net.serenitybdd.screenplay.targets.Target SECCION_APRENDER =
            Target.the("Seccion Aprender es facil pagina")
                    .located(By.xpath("<span class=\"cbc-link__label cbc-inter-font-style-1-regular\">Aprender es fácil</span>"));

    public static final net.serenitybdd.screenplay.targets.Target SECCION_DESCUBRE_MAS =
            Target.the("Seccion Descubre mas en el menu legal")
                    .located(By.xpath("<span class=\"  cbc-inter-font-style-4-bold\">Descubre más</span>"));

    public static final net.serenitybdd.screenplay.targets.Target SECCION_FATCA_CRS =
            Target.the("Seccion FATCA_CRS en el menu legal")
                    .located(By.xpath("//*[@id=\"Personas > Legales > FATCA > Menú vertical > ¿Qué son FATCA y CRS?\"]"));

    public static final net.serenitybdd.screenplay.targets.Target FATCA_CRS_PDF =
            Target.the("Seccion FATCA_CRS_PDF")
                    .located(By.xpath("/html/body/div/main/div/div/section[2]/div/div/div/div/div[2]/div/a[3]/span"));


}
