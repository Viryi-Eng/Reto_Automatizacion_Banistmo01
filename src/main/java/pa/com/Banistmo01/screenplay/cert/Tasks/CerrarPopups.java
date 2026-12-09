package pa.com.Banistmo01.screenplay.cert.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static pa.com.Banistmo01.screenplay.cert.Userinterfaces.PopupsPagina.BTN_ENTENDIDO;

public class CerrarPopups implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        try {

            if(BTN_ENTENDIDO.resolveFor(actor).isVisible()) {

                actor.attemptsTo(
                        Click.on(BTN_ENTENDIDO)
                );
            }

        } catch (Exception e) {

            System.out.println("Popup no encontrado");
        }
    }

    public static CerrarPopups ahora() {
        return new CerrarPopups();
    }
}
