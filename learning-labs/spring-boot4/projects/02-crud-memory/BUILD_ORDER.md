# CRUD en memoria — Spring Boot 4

## Objetivo

Un gestor de registros administra entidades durante su ciclo de vida: crear, consultar, actualizar y eliminar (CRUD). En una API REST estas operaciones se expresan mediante recursos identificados y peticiones HTTP, no mediante una interfaz gráfica. En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `Item.java` — Definir el registro.
2. `ItemInput.java` — Definir la entrada.
3. `ItemStore.java` — Implementar las operaciones en memoria.
4. `ItemController.java` — Traducir operaciones a HTTP y validar.
5. `CrudApp.java` — Configurar el arranque.
6. `_pruebas/CrudTest.java` — Comprobar el ciclo HTTP.

## Top-down

1. `ItemController.java` — Bosquejar GET, POST, PUT y DELETE.
2. `ItemInput.java` — Definir el cuerpo recibido.
3. `Item.java` — Definir el resultado almacenado.
4. `ItemStore.java` — Implementar la persistencia temporal.
5. `CrudApp.java` — Preparar el arranque.
6. `ItemController.java` — Completar estados y validación.
7. `_pruebas/CrudTest.java` — Verificar el contrato.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Implementar creación y consulta con los records, almacén y controlador.
2. Comprobar POST y GET; agregar reemplazo y eliminación.
3. Verificar entradas inválidas y consulta posterior a DELETE.

## Resultado esperado

Crear Cable con cantidad 3; actualizar a 7; eliminar y verificar 404. Rechazar nombres vacíos y cantidades negativas.

## Ejecución

Ejecuta `mvn test` desde la raíz del proyecto. Para explorar manualmente, ejecuta `mvn spring-boot:run`; detén con Ctrl+C. Las pruebas HTTP emplean puerto aleatorio.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![CRUD en memoria](crud.svg)
