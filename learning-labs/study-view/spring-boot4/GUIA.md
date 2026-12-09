# Spring Boot 4 — proyectos backend

Seis proyectos independientes, cada uno con su propio POM y pruebas. No requieren PostgreSQL ni JavaFX. Los ejemplos usan dominios ficticios sencillos; las clases se agrupan en `src/`, las pruebas en `tests/` y las guías y diagramas en `docs/`. El POM queda en la raíz y se conservan los paquetes inventory y orders dentro de `src/` cuando aportan significado.

## Proyectos de aprendizaje

1. API de catálogo: [dominio](01-catalog/docs/DOMINIO.md) · [construcción](01-catalog/docs/BUILD_ORDER.md)
2. CRUD en memoria: [dominio](02-crud-memory/docs/DOMINIO.md) · [construcción](02-crud-memory/docs/BUILD_ORDER.md)
3. Inyección de dependencias y Strategy: [dominio](03-dependency-injection/docs/DOMINIO.md) · [construcción](03-dependency-injection/docs/BUILD_ORDER.md)
4. Validación y respuestas de error: [dominio](04-validation-errors/docs/DOMINIO.md) · [construcción](04-validation-errors/docs/BUILD_ORDER.md)
5. Cliente HTTP local: [dominio](05-http-client/docs/DOMINIO.md) · [construcción](05-http-client/docs/BUILD_ORDER.md)
6. Monolito modular mínimo: [dominio](06-modular-monolith/docs/DOMINIO.md) · [construcción](06-modular-monolith/docs/BUILD_ORDER.md)

## Cómo estudiar

1. Abre `docs/DOMINIO.md` en el árbol lateral del proyecto elegido.
2. Consulta `docs/BUILD_ORDER.md` y selecciona Bottom-up, Top-down o Híbrido.
3. Prepara una copia con la configuración necesaria y reconstruye los archivos.
4. Comprueba el resultado mediante las pruebas y los comandos indicados.

No necesitas copiar todos los proyectos a la vez. Las referencias de biblioteca son inmutables. Practica sobre una copia o en el espacio virtual de CodeTrace; las guías se consultan, no se mecanografían.
