# API de catálogo — Spring Boot 4
Sin JavaFX ni PostgreSQL. Contrato: GET /products devuelve lista; GET /products?q=mouse devuelve Mouse. No hay escrituras ni autenticación. Top-down: bosquejar CatalogController → CatalogService → CatalogRepository → Product → MemoryCatalogRepository → CatalogApp y pruebas. Bottom-up: Product → CatalogRepository → MemoryCatalogRepository → CatalogService → CatalogController → CatalogApp. Híbrido: crear aplicación mínima y probar arranque → listar productos → implementar búsqueda → probar contrato HTTP. Preparar pom.xml primero y ejecutar mvn test. Para explorar manualmente mvn spring-boot:run; Ctrl+C para cerrar. El manual Spring Boot 4 (primera API en memoria) inspira esta práctica, no se reproduce íntegro.

## Recorrido de una petición

![Flujo HTTP](../diagramas/spring-peticion.svg)

## Seis proyectos independientes

1. Este proyecto: API de catálogo (búsqueda HTTP de productos en memoria).
2. [CRUD en memoria](projects/02-crud-memory/BUILD_ORDER.md)
3. [Inyección de dependencias](projects/03-dependency-injection/BUILD_ORDER.md)
4. [Validación y errores](projects/04-validation-errors/BUILD_ORDER.md)
5. [Cliente HTTP local](projects/05-http-client/BUILD_ORDER.md)
6. [Monolito modular mínimo](projects/06-modular-monolith/BUILD_ORDER.md)

Cada proyecto tiene su propio pom.xml y pruebas. Se ejecutan por separado y no comparten persistencia. Ninguno utiliza PostgreSQL ni requiere Internet para realizar llamadas HTTP; Maven necesita resolver dependencias la primera vez.
