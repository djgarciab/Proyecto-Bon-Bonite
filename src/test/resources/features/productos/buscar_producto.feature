Feature: Buscar Producto

  Scenario: Buscar Producto existente en la pagina web
    Given Usuario abre la pagina web de productos
    When Usuario busca un producto tenis de color oro
    Then Usuario debe ver que presenta productos de color oro
