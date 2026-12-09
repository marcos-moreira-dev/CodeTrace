# Consultas, filtros y orden

## Pregunta del dominio

¿Qué artículos cumplen un rango de precios, una búsqueda textual o una posición en un listado?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Seleccionar id, name y price, aplicar BETWEEN y ordenar con desempate por id.
2. Buscar nombres con ILIKE y ordenar por id.
3. Ordenar por precio descendente y aplicar LIMIT 1 OFFSET 1.
4. Comprobar con DO los identificadores del filtro y la paginación.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Mouse y Keyboard en el rango; Keyboard, Mouse y Monitor contienen o; la segunda fila por precio descendente es Keyboard.

## Reto

Cambia ORDER BY y explica por qué LIMIT sin orden no garantiza una página estable.
