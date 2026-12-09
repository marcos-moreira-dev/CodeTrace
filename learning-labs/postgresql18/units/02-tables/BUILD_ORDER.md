# Tablas y tipos

## Pregunta del dominio

¿Cómo representar categorías de catálogo con un identificador y un valor predeterminado?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Abrir la transacción con BEGIN.
2. Crear category mediante CREATE TEMP TABLE: id, name y active con DEFAULT true.
3. Insertar Accessories y Displays omitiendo active.
4. Consultar las filas ordenadas por id.
5. Comprobar con DO que las dos filas están activas y ejecutar ROLLBACK.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Dos filas y active=true en ambas; la creación de category se revierte.

## Reto

Crea una tabla temporal con una fecha de creación; observa cómo funciona DEFAULT.
