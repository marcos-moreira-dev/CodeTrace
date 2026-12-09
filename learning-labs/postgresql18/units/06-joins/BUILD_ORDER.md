# JOIN y ausencia de relaciones

## Pregunta del dominio

¿Cómo diferenciar una existencia registrada de cantidad cero de un producto sin registros?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Relacionar stock con product y branch mediante JOIN y sus claves.
2. Construir LEFT JOIN desde product para conservar todos los productos.
3. Buscar productos sin stock mediante NOT EXISTS.
4. Comprobar con DO las cardinalidades de ambas consultas.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

INNER JOIN: 4 filas. LEFT JOIN: 5 filas, incluida Monitor con valores NULL de stock.

## Reto

Compara Mouse en South (cantidad 0) con Monitor (sin fila): no representan exactamente lo mismo.

## Diagrama explicativo

![JOIN y ausencia de relaciones](join.svg)
