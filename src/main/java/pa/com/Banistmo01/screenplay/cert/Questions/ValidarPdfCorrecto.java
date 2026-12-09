package pa.com.Banistmo01.screenplay.cert.Questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.InputStream;
import java.net.URL;

public class ValidarPdfCorrecto implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        try {

            String pdfUrl = actor.recall("PDF_URL");

            InputStream stream =
                    new URL(pdfUrl).openStream();

            PDDocument document =
                    PDDocument.load(stream);

            String contenido =
                    new PDFTextStripper()
                            .getText(document);

            document.close();

            return contenido.contains(
                    "Instrucciones en pdf descargado correctamente"
            );

        } catch (Exception e) {
            return false;
        }
    }

    public static ValidarPdfCorrecto documento() {
        return new ValidarPdfCorrecto();
    }
}
