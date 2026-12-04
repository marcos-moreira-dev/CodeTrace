# Reconstrucción PostgreSQL

1. 01_schema.sql: empieza por entidades independientes, luego claves foráneas y documentos.
2. 02_seed.sql: inserta emisor y catálogo ficticios, con tarifas exclusivamente simuladas.
3. 03_consultas.sql: examina joins, agrupación y saldo calculado.
4. 04_pruebas.sql: ejecuta restricciones en una transacción que termina con ROLLBACK.

Ejecutar con psql -v ON_ERROR_STOP=1 contra una base nueva. La sintaxis y las restricciones enseñan PostgreSQL; las reglas entre filas quedan documentadas para el servicio Java. No requiere extensiones ajenas a PostgreSQL; btree_gist es una extensión incluida en la distribución.
5. 05_version_borrador.sql: añade el control de versión para detectar ediciones concurrentes. Aplicar después de las cuatro primeras referencias.

6. 06_simulador.sql: tabla 17 para representar la recepción externa simulada. Es infraestructura de pruebas, no una tabla del núcleo original.

7. 07_nota_credito_local.sql: UUID de intención de corrección. Aplicar a base de práctica sin notas anteriores; una migración comercial requeriría rellenar datos previos antes de NOT NULL.
