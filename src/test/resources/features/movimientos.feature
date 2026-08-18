# language: es
@movimientos
Característica: Consulta de movimientos y cierre de sesión

  Escenario: La lista carga más movimientos al desplazarse
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre la pantalla de movimientos
    Entonces debería ver el contador "Mostrando 15 de 32 movimientos"
    Cuando desplaza la lista hasta el final
    Entonces debería ver el contador "Mostrando 30 de 32 movimientos"

    @Cierre
  Escenario: Validar cierre de sesión y seguridad del sistema
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre la pantalla de perfil
    Y cierra la sesión de usuario
    Entonces debería regresar a la pantalla de login
    Cuando presiona el botón atrás del sistema
    Entonces el sistema no debería volver a ingresar al dashboard
