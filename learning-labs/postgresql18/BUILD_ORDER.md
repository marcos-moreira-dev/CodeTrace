# SQL autónomo — Mercado Delta reducido

## Objetivo

Relacionar productos y sucursales mediante existencias, y comprobar consultas e integridad. Consulta DOMINIO.md en la raíz de la colección PostgreSQL de CodeTrace. El esquema y los datos son comunes a las diez unidades.

## Bottom-up

1. `01_schema.sql` — Definir product y branch, y después stock con sus claves y restricciones.
2. `02_seed.sql` — Insertar productos y sucursales antes de las filas de stock.
3. `03_queries.sql` — Formular las consultas y predecir sus resultados.
4. `04_checks.sql` — Comprobar totales, restricciones y rollback.

## Top-down

1. `03_queries.sql` — Bosquejar qué preguntas de catálogo e inventario necesitas responder.
2. `01_schema.sql` — Deducir tablas, columnas, relaciones y restricciones.
3. `02_seed.sql` — Preparar hechos ficticios que permitan comprobar las preguntas.
4. `03_queries.sql` — Completar las consultas según el esquema real.
5. `04_checks.sql` — Verificar resultados e integridad.

El bosquejo de consultas no se ejecuta hasta que existan las tablas y datos. El orden de ejecución siempre es esquema, datos, consultas y comprobaciones.

## Híbrido

1. Crear el esquema y cargar datos en una base desechable.
2. Comprobar el catálogo y las existencias por sucursal.
3. Incorporar agregaciones y comprobaciones de integridad.
4. Estudiar la transferencia y su reversión.

## Resultado esperado

Consulta EXPECTED.md en esta carpeta. El total inicial es 16 unidades; Keyboard suma 8, Mouse 8 y Monitor no tiene filas de stock. El rollback conserva los datos iniciales.

## Preparación y ejecución independiente

CodeTrace permite estudiar y reconstruir SQL, pero no incluye un servidor PostgreSQL ni ejecuta automáticamente estas consultas. Para probarlas, instala o utiliza PostgreSQL 18 y su cliente psql. En una terminal de la carpeta que contiene 01_schema.sql, crea una base vacía de prueba con un nombre nuevo (por ejemplo, codetrace_practice), utilizando un usuario autorizado de tu instalación local:

```sh
createdb -U postgres codetrace_practice
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 01_schema.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 02_seed.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 03_queries.sql
psql -X -v ON_ERROR_STOP=1 -U postgres -d codetrace_practice -f 04_checks.sql
```

Adapta el usuario, host y puerto a tu servidor local. Si la creación de la base falla porque ya existe, elige otro nombre antes de ejecutar SQL. No reinicialices ni borres una base existente. Usa ese mismo nombre y usuario al ejecutar exercise.sql en las unidades siguientes (sustituye practice en los comandos de ejemplo). El esquema y los datos iniciales se cargan una sola vez por base; las consultas y comprobaciones pueden repetirse. Si estudias solo la sintaxis, no necesitas instalar PostgreSQL todavía.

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
