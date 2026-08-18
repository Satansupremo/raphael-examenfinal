package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConstanciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConstanciaScreen() {
    }

    public static final Target LBL_NUMERO_OPERACION = Target.the("número de operación").located(By.id(PAQUETE + "lbl_numero_operacion"));

    public static final Target LBL_SALDO_ACTUALIZADO = Target.the("saldo actualizado").located(By.id(PAQUETE + "lbl_saldo_actualizado"));

    public static final Target BTN_IR_INICIO = Target.the("botón ir al inicio").located(By.id(PAQUETE + "btn_ir_inicio"));
}