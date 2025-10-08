Feature: Modificacion datos de usuario

  Scenario: Inicio de Sesion y modificacion de datos de usuario en la pagina web
    Given Usuario abre la pagina web de Mi cuenta
    When Usuario ingresa datos para iniciar sesion
    And Usuario modifica el nombre y apellido
    Then Usuario debe ver que se modificaron los datos