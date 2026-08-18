package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MovimientosStepDefinitions {

    private static final String PACKAGE = "edu.pe.cibertec.ciberbank";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
        try {
            AndroidDriver driver = (AndroidDriver) ((WebDriverFacade) Serenity.getDriver()).getProxiedDriver();
            driver.terminateApp(PACKAGE);
            driver.activateApp(PACKAGE);
        } catch (Exception e) {
            System.out.println("Aviso al iniciar movimientos: " + e.getMessage());
        }
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Cuando("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        // Selector universal estricto para la opción del menú lateral
        net.serenitybdd.screenplay.targets.Target opcMenuMovimientos =
                net.serenitybdd.screenplay.targets.Target.the("Opción Movimientos del menú lateral")
                        .located(By.xpath("//android.widget.TextView[@text='Movimientos']"));

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DashboardScreen.BOTON_MENU, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DashboardScreen.BOTON_MENU),

                WaitUntil.the(opcMenuMovimientos, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(opcMenuMovimientos)
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String textoContadorEsperado) {
        theActorInTheSpotlight().attemptsTo(
                // Validación real exigida usando Ensure apuntando a LBL_TOTAL_MOVIMIENTOS
                WaitUntil.the(MovimientosScreen.LBL_TOTAL_MOVIMIENTOS, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(MovimientosScreen.LBL_TOTAL_MOVIMIENTOS).text().isEqualTo(textoContadorEsperado)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplaza_la_lista_hasta_el_final() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaElFinal()
        );
    }
}
