# Agregados y GROUP BY

## Pregunta del dominio

¿Cuántas unidades tiene cada producto y qué sucursales alcanzan un umbral de existencias?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Agrupar por producto tras LEFT JOIN; usar SUM y COALESCE para presentar unidades.
2. Agrupar por sucursal y aplicar HAVING al total del grupo.
3. Comparar count(*) con sum(quantity) sobre stock.
4. Comprobar el total y el número de grupos elegibles en DO.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Keyboard=8, Mouse=8, Monitor=0; solo North tiene al menos 5 unidades. Cuatro filas de stock y 16 unidades.

## Reto

Distingue count(*) de sum(quantity). Prueba HAVING >= 3.
