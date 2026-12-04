# Restricciones e integridad

Comprobar PRIMARY KEY, FOREIGN KEY, UNIQUE, NOT NULL y CHECK sobre las tablas iniciales.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción

1. Predice el resultado de las consultas o los cambios de estado.
2. Escribe [exercise.sql](exercise.sql) por bloques, en el orden indicado.
3. Ejecuta con `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` desde esta carpeta y con tu conexión de prueba configurada.
4. Compara los resultados y las comprobaciones DO. Los bloques de modificación revierten los cambios de demostración.

## Resultado esperado

Cinco rechazos comprobados y tres productos intactos.

## Reto

Distingue una clave primaria compuesta de una restricción UNIQUE de una columna.
