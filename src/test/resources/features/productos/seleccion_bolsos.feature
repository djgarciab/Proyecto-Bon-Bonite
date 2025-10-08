Feature: Seleccion de Bolsos

  Scenario: Seleccionar Bolsos de cartera en la pagina web
    Given Usuario abre la pagina web de productos
    When Usuario selecciona bolsos de tipo carteras y elige uno
    Then Usuario debe ver que en el nombre del producto seleccionado dice cartera