# API de catálogo — dominio

## Conceptos y flujo

Un catálogo presenta los productos que una organización ofrece. Permite identificar una opción por su identificador, nombre y precio, y consultar la oferta sin modificarla. Se distingue de un inventario (existencias por ubicación) y de una venta (registro de una operación comercial).

En este ejercicio, Product representa un producto; CatalogRepository define cómo consultar la colección; MemoryCatalogRepository contiene Keyboard (25.00) y Mouse (10.00). CatalogService normaliza la consulta y filtra por nombre; CatalogController expone el resultado mediante HTTP.

La búsqueda ignora mayúsculas y espacios exteriores. Una consulta vacía devuelve todos los productos; una consulta sin coincidencias devuelve una lista vacía. Los precios se representan con BigDecimal. El catálogo no contiene stock, categorías, clientes, ventas, persistencia ni autenticación.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
