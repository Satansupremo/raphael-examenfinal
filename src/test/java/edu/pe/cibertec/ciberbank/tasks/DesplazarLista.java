package edu.pe.cibertec.ciberbank.tasks;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.thucydides.core.webdriver.WebDriverFacade;

public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            AndroidDriver driver = (AndroidDriver) ((WebDriverFacade) Serenity.getDriver()).getProxiedDriver();
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().resourceId(\"edu.pe.cibertec.ciberbank:id/lst_movimientos\")).scrollForward()"
            ));
        } catch (Exception e) {
            System.out.println("Aviso al desplazar la lista de movimientos: " + e.getMessage());
        }
    }
}
