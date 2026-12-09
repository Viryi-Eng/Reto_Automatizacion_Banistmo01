package pa.com.Banistmo01.screenplay.cert.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {"src\\test\\resources\\feature\\validar.feature"},
        glue = "pa.com.Banistmo01.screenplay.cert.stepsdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@UserHistory=mitest456"
)
public class ValidarIngresoRunners {
}
