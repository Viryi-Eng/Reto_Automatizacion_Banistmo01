package pa.com.Banistmo01.screenplay.cert.stepsdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pa.com.Banistmo01.screenplay.cert.Questions.ValidarPdfCorrecto;

import static org.junit.Assert.assertTrue;

public class DescargarPdf {

    @When("consulta el pdf de instrucciones")
    public void consultarPdf() {

        usuario.attemptsTo(
                ObtenerPdf.obtener()
        );
    }

    @Then("debe visualizar el pdf correcto")
    public void DescargarPdf() {

        assertTrue(
                ValidarPdfCorrecto
                        .documento()
                        .answeredBy(usuario)
        );
    }
}
