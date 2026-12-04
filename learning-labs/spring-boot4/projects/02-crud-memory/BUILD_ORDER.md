# CRUD en memoria

## Objetivo

Comprender GET, POST, PUT y DELETE, cuerpos JSON, código 201 y Location, 204, 400 y 404. Los datos se pierden al cerrar el proceso; no hay persistencia.

## Bottom-up

1. Item.java y ItemInput.java: datos almacenados y datos recibidos.
2. ItemStore.java: crear, leer, reemplazar y borrar.
3. ItemController.java: contrato HTTP y validación.
4. CrudApp.java: arranque Spring.
5. CrudTest.java: recorrido HTTP completo.

## Top-down

Bosqueja las rutas del controlador y sus códigos de estado. Implementa los records y el almacén para cumplir el contrato.

## Híbrido

Empieza por GET y POST; agrega PUT y DELETE después de comprobar una creación. El almacén sincroniza sus operaciones; no pretende reemplazar una base real.

## Reto

Crea Cable con cantidad 3; actualízala a 7; elimina y verifica 404. Rechaza nombres vacíos y cantidades negativas.

## Ejecución

Desde esta carpeta, `mvn test` y después `mvn spring-boot:run`. Las pruebas HTTP usan puerto aleatorio; detén la ejecución manual con Ctrl+C. Ningún proyecto necesita PostgreSQL. Trabaja en una copia.

## Diagrama explicativo

![crud](crud.svg)
