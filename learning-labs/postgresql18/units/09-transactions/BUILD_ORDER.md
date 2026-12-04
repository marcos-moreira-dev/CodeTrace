# Transacciones y SAVEPOINT

Proteger un conjunto de operaciones y deshacer una parte sin perder la primera modificación.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Antes del savepoint: North=4, South=3. Tras segundo UPDATE: 4,4. Tras ROLLBACK TO: 4,3. Tras ROLLBACK: 5,3.

## Reto

Explica por qué una transferencia real necesita completar las dos escrituras y COMMIT, o revertirlas juntas.

## Diagrama explicativo

![savepoint](savepoint.svg)
