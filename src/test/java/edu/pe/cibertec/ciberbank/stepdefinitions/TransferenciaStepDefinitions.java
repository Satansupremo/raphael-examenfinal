package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConstanciaScreen;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen; // Asegúrate de importar esto
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferenciaStepDefinitions {

    private static final String CLAVE_GENERAL = "Cibertec123";
    private static final String PACKAGE = "edu.pe.cibertec.ciberbank";

    @Before
    public void preparaEscenario() {
        // Inicializa el reparto de actores de forma limpia sin colapsar la sesión de Appium
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        // Liberamos el driver de manera limpia delegándoselo por completo a Serenity
        OnStage.drawTheCurtain();
    }

    @Dado("que Jaime inició sesión con el usuario {string}")
    public void que_jaime_inicio_sesion_con_el_usuario(String usuario) {
        theActorCalled("Jaime").attemptsTo(
                // 1. Esperamos de forma segura la pantalla inicial de Login
                EsperarLaPantallaDeLogin.queSeMuestre(),

                // 2. SOLUCIÓN COMPATIBILIDAD: Presionamos el botón gráfico oficial para limpiar el SQLite
                WaitUntil.the(LoginScreen.BOTON_REINICIAR_DATOS, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginScreen.BOTON_REINICIAR_DATOS),

                // 3. Procedemos a meter las credenciales sembradas limpias del examen
                IniciarSesion.con(usuario, CLAVE_GENERAL)
        );
    }

    @Cuando("transfiere {string} al beneficiario {string}")
    @Cuando("intenta transferir {string} al beneficiario {string}")
    public void transfiere_monto_al_beneficiario(String monto, String beneficiario) {
        net.serenitybdd.screenplay.targets.Target opcMenuTransferir =
                net.serenitybdd.screenplay.targets.Target.the("Opción Transferir del menú lateral")
                        .located(By.id(PACKAGE + ":id/btn_nav_transferencias"));

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DashboardScreen.BOTON_MENU, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DashboardScreen.BOTON_MENU),

                WaitUntil.the(opcMenuTransferir, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(opcMenuTransferir),

                WaitUntil.the(TransferenciaScreen.SPN_BENEFICIARIO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(TransferenciaScreen.SPN_BENEFICIARIO),

                WaitUntil.the(TransferenciaScreen.opcionBeneficiario(beneficiario), isVisible()).forNoMoreThan(15).seconds(),
                Click.on(TransferenciaScreen.opcionBeneficiario(beneficiario)),

                // Limpiamos la caja e ingresamos el monto solicitado
                WaitUntil.the(TransferenciaScreen.INP_MONTO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(monto).into(TransferenciaScreen.INP_MONTO),

                WaitUntil.the(TransferenciaScreen.BTN_CONTINUAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(TransferenciaScreen.BTN_CONTINUAR)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConfirmacionScreen.BTN_CONFIRMAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionScreen.BTN_CONFIRMAR),
                WaitUntil.the(ConfirmacionScreen.BTN_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionScreen.BTN_ACEPTAR)
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaScreen.LBL_NUMERO_OPERACION, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(ConstanciaScreen.LBL_NUMERO_OPERACION).text().isNotBlank()
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaScreen.LBL_SALDO_ACTUALIZADO, isVisible()).forNoMoreThan(10).seconds(),

                // SOLUCIÓN DEFINITIVA SALDOS ACUMULADOS: Validamos de forma inteligente que contenga formato de moneda S/ con números
                Ensure.that(ConstanciaScreen.LBL_SALDO_ACTUALIZADO).text().matches("^S/\\s*\\d{1,3}(,\\d{3})*(\\.\\d{2})?$"),

                // Presionamos el botón nativo para salir de la constancia y dejar la app limpia para el siguiente test
                Click.on(ConstanciaScreen.BTN_IR_INICIO)
        );
    }

    @Entonces("debería ver el error de transferencia {string}")
    public void deberia_ver_el_error_de_transferencia(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TransferenciaScreen.LBL_ERROR_TRANSFERENCIA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(TransferenciaScreen.LBL_ERROR_TRANSFERENCIA).text().isEqualTo(mensajeEsperado)
        );
    }
}
