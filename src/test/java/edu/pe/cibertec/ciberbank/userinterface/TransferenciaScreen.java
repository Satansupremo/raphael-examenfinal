package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferenciaScreen {

    private static final String PAQUETE =
            "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPN_BENEFICIARIO =
            Target.the("selector de beneficiario")
                    .located(
                            By.id(
                                    PAQUETE + "spn_beneficiario"
                            )
                    );

    public static final Target INP_MONTO =
            Target.the("campo de texto monto")
                    .located(
                            By.id(
                                    PAQUETE + "inp_monto"
                            )
                    );

    public static final Target BTN_CONTINUAR =
            Target.the("botón Continuar")
                    .located(
                            By.id(
                                    PAQUETE + "btn_continuar"
                            )
                    );

    public static final Target LBL_ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia")
                    .located(
                            By.id(
                                    PAQUETE + "err_transferencia"
                            )
                    );

    public static final Target LBL_SALDO_ACTUALIZADO =
            Target.the("saldo actualizado")
                    .located(By.id(PAQUETE + "lbl_saldo_actualizado"));

    public static final Target LBL_NUMERO_OPERACION =
            Target.the("número de operación")
                    .located(By.id(PAQUETE + "lbl_numero_operacion"));

    public static Target opcionBeneficiario(
            String nombre) {

        return Target.the(
                        "opción beneficiario: " + nombre
                )
                .located(
                        By.xpath(
                                "//*[@text='" + nombre +
                                        "' or contains(@text,'" +
                                        nombre + "')]"
                        )
                );
    }
}