# API de catálogo — Spring Boot 4

## Objetivo

Un catálogo presenta los productos que una organización ofrece. Permite identificar una opción por su identificador, nombre y precio, y consultar la oferta sin modificarla. Se distingue de un inventario (existencias por ubicación) y de una venta (registro de una operación comercial). En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `Product.java` — Definir el modelo y sus restricciones.
2. `CatalogRepository.java` — Declarar findAll() y el contrato de consulta.
3. `MemoryCatalogRepository.java` — Proporcionar los dos productos de ejemplo.
4. `CatalogService.java` — Normalizar q y filtrar.
5. `CatalogController.java` — Exponer GET /products.
6. `CatalogApp.java` — Arrancar el contexto Spring.
7. `_pruebas/CatalogTest.java` — Verificar la búsqueda y la respuesta vacía.

## Top-down

1. `CatalogController.java` — Bosquejar la ruta y el resultado esperado.
2. `CatalogService.java` — Definir search(q).
3. `CatalogRepository.java` — Definir la consulta necesaria.
4. `Product.java` — Concretar el tipo devuelto.
5. `MemoryCatalogRepository.java` — Implementar el contrato.
6. `CatalogApp.java` — Preparar el arranque.
7. `CatalogController.java` — Completar el contrato con sus colaboradores.
8. `_pruebas/CatalogTest.java` — Comprobar el resultado.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Arrancar una aplicación mínima en una copia.
2. Construir el modelo, repositorio, servicio y controlador para listar productos.
3. Añadir normalización y filtro; comprobar Mouse y la consulta sin coincidencias.

## Resultado esperado

GET /products devuelve Keyboard y Mouse; GET /products?q=mouse devuelve Mouse. Una búsqueda sin coincidencias devuelve una lista vacía.

## Ejecución

Ejecuta `mvn test` desde la raíz del proyecto. Para explorar manualmente, ejecuta `mvn spring-boot:run`; detén con Ctrl+C. Las pruebas HTTP emplean puerto aleatorio.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![API de catálogo](../diagramas/spring-peticion.svg)

El manual Spring Boot 4 (primera API en memoria) inspira esta práctica, no se reproduce íntegro.
