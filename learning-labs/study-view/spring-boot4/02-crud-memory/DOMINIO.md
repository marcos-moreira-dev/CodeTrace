# CRUD en memoria — dominio

## Conceptos y flujo

Un gestor de registros administra entidades durante su ciclo de vida: crear, consultar, actualizar y eliminar (CRUD). En una API REST estas operaciones se expresan mediante recursos identificados y peticiones HTTP, no mediante una interfaz gráfica.

Item representa el registro almacenado e ItemInput los datos recibidos. ItemStore conserva los registros durante la vida del proceso; ItemController traduce las operaciones y sus resultados a HTTP. El identificador permite consultar y modificar el mismo registro.

El ejercicio rechaza nombres vacíos y cantidades negativas. La creación devuelve 201 y Location, la eliminación satisfactoria 204, las entradas inválidas 400 y los registros inexistentes 404. La cantidad es un atributo de ejemplo, no un sistema completo de inventario. No hay base de datos ni autenticación; los datos se pierden al cerrar el proceso.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
