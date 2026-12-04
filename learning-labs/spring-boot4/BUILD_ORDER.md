# API de catálogo — Spring Boot 4
Sin JavaFX ni PostgreSQL. Contrato: GET /products devuelve lista; GET /products?q=mouse devuelve Mouse. No hay escrituras ni autenticación. Top-down: bosquejar CatalogController → CatalogService → CatalogRepository → Product → MemoryCatalogRepository → CatalogApp y pruebas. Bottom-up: Product → CatalogRepository → MemoryCatalogRepository → CatalogService → CatalogController → CatalogApp. Híbrido: crear aplicación mínima y probar arranque → listar productos → implementar búsqueda → probar contrato HTTP. Preparar pom.xml primero y ejecutar mvn test. Para explorar manualmente mvn spring-boot:run; Ctrl+C para cerrar. El manual Spring Boot 4 (primera API en memoria) inspira esta práctica, no se reproduce íntegro.

## Recorrido de una petición

![Flujo HTTP](../diagramas/spring-peticion.svg)
