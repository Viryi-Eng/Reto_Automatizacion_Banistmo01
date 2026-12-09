package pa.com.Banistmo01.screenplay.cert.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/validar.feature",
        glue = "pa.com.banistmo01.screenplay.cert.stepsdefinitions"
)
public class DescargarPdf {
}
