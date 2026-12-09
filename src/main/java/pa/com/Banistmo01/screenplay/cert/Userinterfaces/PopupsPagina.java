package pa.com.Banistmo01.screenplay.cert.Userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PopupsPagina {

    public static final Target BTN_ENTENDIDO = Target.the("btn entendido")
            .located(By.cssSelector("//html/body/div[2]/dialog/div/div[2]/button/span"));

    public static final Target BTN_CERRAR_POPUP_2 =
            Target.the("Cerrar popup 2")
                    .located(By.xpath("/html/body/div[2]/aside[2]/div/dialog/button/div/svg"));
}
