# SQL autónomo — Mercado Delta reducido
La intención de negocio precede al SQL. Esboza qué quieres consultar antes de crear tablas, pero ejecuta en este orden: 01_schema.sql → 02_seed.sql → 03_queries.sql → 04_checks.sql. El primero establece identidades y restricciones, el segundo crea hechos ficticios, el tercero pregunta y el cuarto comprueba resultados e integridad. Primero intenta predecir cada tabla de salida; luego modifica el filtro o la agrupación. Ejecutar solo en una base desechable, mediante scripts/test-learning-labs.ps1. No Spring Boot.

## Relaciones y transacciones

![Modelo relacional](../diagramas/postgresql-relaciones.svg)

![Transferencia y rollback](../diagramas/postgresql-transaccion.svg)

## Itinerario de diez unidades

1. [Modelo relacional y datos iniciales](01_schema.sql): esquema, claves y [datos](02_seed.sql); las [consultas](03_queries.sql) y [comprobaciones](04_checks.sql) constituyen la primera práctica integrada.
2. [Tablas y tipos](units/02-tables/BUILD_ORDER.md)
3. [Restricciones e integridad](units/03-constraints/BUILD_ORDER.md)
4. [CRUD](units/04-crud/BUILD_ORDER.md)
5. [Consultas, filtros y orden](units/05-queries/BUILD_ORDER.md)
6. [JOIN y ausencia de relaciones](units/06-joins/BUILD_ORDER.md)
7. [Agregados y GROUP BY](units/07-aggregates/BUILD_ORDER.md)
8. [Vistas](units/08-views/BUILD_ORDER.md)
9. [Transacciones y SAVEPOINT](units/09-transactions/BUILD_ORDER.md)
10. [Índices y EXPLAIN](units/10-indexes/BUILD_ORDER.md)

Cada unidad utiliza la misma base ficticia. Las prácticas con escrituras revierten sus cambios; el script de pruebas ejecuta cada unidad después de inicializar una base nueva. No se necesita Spring Boot.
