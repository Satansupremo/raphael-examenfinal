package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.DasboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.WebDriverFacade;
import io.appium.java_client.android.AndroidDriver;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());

        try {
            AndroidDriver driver = (AndroidDriver) ((WebDriverFacade) Serenity.getDriver()).getProxiedDriver();
            driver.terminateApp("edu.pe.cibertec.ciberbank");

            driver.activateApp("edu.pe.cibertec.ciberbank");

        } catch (Exception e) {
            System.out.println("Aviso: Inicializando el ciclo de vida del dispositivo móvil.");
        }
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} está en la pantalla de login")
    public void que_esta_en_la_pantalla_de_login(String actor) {
        theActorCalled(actor).attemptsTo(
                //
                //
                EsperarLaPantallaDeLogin.queSeMuestre()
        );
    }

    @Cuando("ingresa el usuario {string} y la contraseña {string}")
    public void ingresa_el_usuario_y_la_contrasena(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Entonces("debería ver el saludo {string}")
    public void deberia_ver_el_saludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DasboardScreen.SALUDO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(DasboardScreen.SALUDO).text().isEqualTo(saludo)
        );
    }



    @Y("el saldo mostrado debería ser {string}")
    public void el_saldo_mostrado_deberia_ser(String saldo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DasboardScreen.SALDO_PRINCIPAL, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(DasboardScreen.SALDO_PRINCIPAL).text().isEqualTo(saldo)
        );
    }


    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensaje) {
        if (mensaje.contains("obligatorio")) {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginScreen.ERROR_USUARIO, isVisible()).forNoMoreThan(10).seconds(),
                    Ensure.that(LoginScreen.ERROR_USUARIO).text().isEqualTo(mensaje)
            );
        } else {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginScreen.ERROR_LOGIN, isVisible()).forNoMoreThan(10).seconds(),
                    Ensure.that(LoginScreen.ERROR_LOGIN).text().isEqualTo(mensaje)
            );
        }
    }
}
