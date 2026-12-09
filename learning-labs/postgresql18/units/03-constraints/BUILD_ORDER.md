# Restricciones e integridad

## Pregunta del dominio

¿Cómo impedir datos de catálogo inválidos o existencias de artículos inexistentes?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Abrir la transacción y preparar un bloque DO.
2. Provocar por separado conflictos de clave primaria y nombre único.
3. Probar una referencia inexistente, un nombre NULL y un precio negativo.
4. Comprobar que cada excepción es la esperada y permanecen los tres productos originales.
5. Ejecutar ROLLBACK.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Cinco rechazos comprobados y tres productos intactos.

## Reto

Distingue una clave primaria compuesta de una restricción UNIQUE de una columna.
