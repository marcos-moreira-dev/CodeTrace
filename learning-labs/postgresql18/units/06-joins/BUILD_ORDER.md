# JOIN y ausencia de relaciones

Comparar INNER JOIN y LEFT JOIN, y localizar filas sin correspondencia.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

INNER JOIN: 4 filas. LEFT JOIN: 5 filas, incluida Monitor con valores NULL de stock.

## Reto

Compara Mouse en South (cantidad 0) con Monitor (sin fila): no representan exactamente lo mismo.

## Diagrama explicativo

![join](join.svg)
