Feature: Seleccion de Zapatos

  Scenario: Seleccionar zapatos de tenis en la pagina web
    Given Usuario abre la pagina web de productos
    When Usuario selecciona zapatos de tenis y elige unos
    Then Usuario debe ver que en el nombre del producto seleccionado dice tenis