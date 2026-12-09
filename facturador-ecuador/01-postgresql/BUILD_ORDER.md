# Reconstrucción PostgreSQL

## Preparación

Consulta el dominio y las reglas de negocio. Trabaja en una base nueva, desechable, con PostgreSQL 18 y psql. No requiere extensiones ajenas a PostgreSQL; btree_gist es una extensión incluida en la distribución. El backend aplica las reglas entre filas que las restricciones locales no garantizan.

## Bottom-up

1. `01_schema.sql` — Entidades independientes, claves foráneas, documentos y restricciones.
2. `02_seed.sql` — Emisor, catálogo y tarifas exclusivamente simuladas.
3. `03_consultas.sql` — Examinar joins, agregaciones y saldo calculado.
4. `04_pruebas.sql` — Comprobar restricciones en una transacción con ROLLBACK.
5. `05_version_borrador.sql` — Incorporar versión para detectar ediciones concurrentes.
6. `06_simulador.sql` — Incorporar la recepción demo, tabla 17 de infraestructura de simulación.
7. `07_nota_credito_local.sql` — Incorporar la UUID de corrección en una base de práctica sin notas anteriores.

## Top-down

1. `03_consultas.sql` — Bosquejar las preguntas sobre facturas, clientes, documentos y saldo.
2. `01_schema.sql` — Derivar tablas, claves, columnas y restricciones según las reglas de dominio.
3. `02_seed.sql` — Proporcionar datos ficticios para comprobar las preguntas.
4. `03_consultas.sql` — Completar las consultas.
5. `04_pruebas.sql` — Comprobar las invariantes.
6. `05_version_borrador.sql`, `06_simulador.sql` y `07_nota_credito_local.sql` — Completar las etapas posteriores del esquema.

No ejecutar consultas o migraciones antes de sus prerrequisitos. La última migración presupone que no hay notas anteriores; una migración comercial requeriría completar datos previos antes de NOT NULL.

## Ejecución y comprobación

Ejecutar con psql -v ON_ERROR_STOP=1 contra una base de práctica nueva; seguir los comandos de ../EJECUCION.md. Aplicar los siete archivos en orden numérico, independientemente del orden de escritura elegido. Las pruebas de servicio y concurrencia se encuentran en ../06-pruebas.
