Feature: Registro de Usuario

  Scenario: Registro de usuario en la pagina web
    Given Usuario abre la pagina web de Mi cuenta
    When Usuario ingresa datos para registrarse
    Then Usuario debe ver que se inicia sesion
