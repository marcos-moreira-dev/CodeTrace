# Agregados y GROUP BY

Agrupar por producto, tratar NULL y utilizar HAVING después de agrupar.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Keyboard=8, Mouse=8, Monitor=0; North es la única sucursal con al menos 5 unidades. Cuatro filas, 16 unidades.

## Reto

Distingue count(*) de sum(quantity). Prueba HAVING >= 3.
