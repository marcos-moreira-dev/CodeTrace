# PostgreSQL 18 — SQL autónomo

Una base ficticia de inventario y sucursales (Mercado Delta) sirve como hilo conductor. No depende de JavaFX ni de Spring Boot. Inicializa la base desechable con 01-modelo; después ejecuta las unidades 02 a 10. El proyecto inicial separa las fuentes SQL en `src/` y la documentación en `docs/`; las unidades de una sola fuente permanecen compactas. No uses una base real.

Consulta primero DOMINIO.md en el árbol de la colección: explica el modelo común y la diferencia entre una existencia cero y la ausencia de registros.

## Unidades de aprendizaje

1. [Modelo relacional](01-modelo/docs/BUILD_ORDER.md)
2. [Tablas y tipos](02-tables/BUILD_ORDER.md)
3. [Restricciones](03-constraints/BUILD_ORDER.md)
4. [CRUD](04-crud/BUILD_ORDER.md)
5. [Consultas](05-queries/BUILD_ORDER.md)
6. [JOIN](06-joins/BUILD_ORDER.md)
7. [Agregaciones](07-aggregates/BUILD_ORDER.md)
8. [Vistas](08-views/BUILD_ORDER.md)
9. [Transacciones](09-transactions/BUILD_ORDER.md)
10. [Índices](10-indexes/BUILD_ORDER.md)

En el árbol de la izquierda, abre DOMINIO.md y después BUILD_ORDER.md de la unidad elegida. Solo 01-modelo prepara la base desde cero; las demás unidades reconstruyen su ejercicio sobre esa base de prueba. Para ejecutar las consultas de las unidades 02 a 10, conserva la misma base de prueba inicializada con 01-modelo. Las instrucciones de instalación y conexión están en 01-modelo/docs/BUILD_ORDER.md. CodeTrace no incorpora un servidor PostgreSQL. Los archivos de la biblioteca son referencias inmutables; practica sobre una copia o en el espacio virtual de CodeTrace.
