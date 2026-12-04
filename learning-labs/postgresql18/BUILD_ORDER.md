# SQL autónomo — Mercado Delta reducido
La intención de negocio precede al SQL. Esboza qué quieres consultar antes de crear tablas, pero ejecuta en este orden: 01_schema.sql → 02_seed.sql → 03_queries.sql → 04_checks.sql. El primero establece identidades y restricciones, el segundo crea hechos ficticios, el tercero pregunta y el cuarto comprueba resultados e integridad. Primero intenta predecir cada tabla de salida; luego modifica el filtro o la agrupación. Ejecutar solo en una base desechable, mediante scripts/test-learning-labs.ps1. No Spring Boot.

## Relaciones y transacciones

![Modelo relacional](../diagramas/postgresql-relaciones.svg)

![Transferencia y rollback](../diagramas/postgresql-transaccion.svg)
