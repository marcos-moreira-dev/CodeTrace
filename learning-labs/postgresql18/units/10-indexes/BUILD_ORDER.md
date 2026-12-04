# Índices y EXPLAIN

Crear un índice en una tabla de demostración, observar un plan y verificar que los datos no cambian.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Diez coincidencias antes y después del índice. El plan y sus tiempos dependen del optimizador y del entorno.

## Reto

Prueba un filtro poco selectivo. PostgreSQL puede preferir un escaneo secuencial; un índice no garantiza una mejora.
