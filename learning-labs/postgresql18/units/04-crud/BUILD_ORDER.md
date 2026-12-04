# CRUD

Insertar, leer, actualizar y eliminar una fila de prueba sin cambiar los datos de referencia.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Cable: 4.50 al insertar y 5.00 al actualizar; luego desaparece.

## Reto

Cambia el precio de una fila de ejemplo. Antes de actualizar o borrar, prueba el mismo WHERE con SELECT.
