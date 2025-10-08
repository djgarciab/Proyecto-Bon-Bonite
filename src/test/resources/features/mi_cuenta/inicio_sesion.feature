Feature: Inicio de Sesion de usuario

  Scenario: Inicio de Sesion de usuario en la pagina web
    Given Usuario abre la pagina web de Mi cuenta
    When Usuario ingresa datos para iniciar sesion
    Then Usuario debe ver que se inicia sesion