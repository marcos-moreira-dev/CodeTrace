# Consultas, filtros y orden

Proyectar columnas, filtrar por rango, combinar condiciones y paginar con orden determinista.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Mouse y Keyboard en el filtro de precios; Keyboard, Mouse y Monitor contienen o; la segunda fila por precio descendente es Keyboard.

## Reto

Cambia ORDER BY y explica por qué LIMIT sin orden no garantiza una página estable.
