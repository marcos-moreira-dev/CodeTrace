# SQL autónomo — Mercado Delta reducido
La intención de negocio precede al SQL. Esboza qué quieres consultar antes de crear tablas, pero ejecuta en este orden: 01_schema.sql → 02_seed.sql → 03_queries.sql → 04_checks.sql. El primero establece identidades y restricciones, el segundo crea hechos ficticios, el tercero pregunta y el cuarto comprueba resultados e integridad. Primero intenta predecir cada tabla de salida; luego modifica el filtro o la agrupación. Ejecutar solo en una base desechable. No Spring Boot.

## Preparación y ejecución independiente

CodeTrace permite estudiar y reconstruir SQL, pero no incluye un servidor PostgreSQL ni ejecuta automáticamente estas consultas. Para probarlas, instala o utiliza PostgreSQL 18 y su cliente psql. En una terminal de la carpeta que contiene 01_schema.sql, crea una base vacía de prueba con un nombre nuevo (por ejemplo, codetrace_practice), utilizando un usuario autorizado de tu instalación local:

```sh
createdb -U postgres codetrace_practice
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 01_schema.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 02_seed.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 03_queries.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 04_checks.sql
```

Adapta el usuario, host y puerto a tu servidor local. Si la creación de la base falla porque ya existe, elige otro nombre antes de ejecutar SQL. No reinicialices ni borres una base existente. Usa ese mismo nombre y usuario al ejecutar exercise.sql en las unidades siguientes (sustituye practice en los comandos de ejemplo). Las cuatro primeras consultas se cargan en orden una sola vez por base. Si estudias solo la sintaxis, no necesitas instalar PostgreSQL todavía.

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

Cada unidad utiliza la misma base ficticia. Las prácticas con escrituras revierten sus cambios; la prueba automatizada del repositorio ejecuta cada unidad después de inicializar una base nueva. No se necesita Spring Boot.
