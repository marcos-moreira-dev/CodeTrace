# Vistas

## Pregunta del dominio

¿Cómo reutilizar un resumen de existencias sin duplicar físicamente los resultados?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Abrir la transacción.
2. Crear la vista temporal stock_by_product con LEFT JOIN y GROUP BY.
3. Consultar el resumen inicial.
4. Incrementar dos unidades de Keyboard en North y comprobar que la vista refleja el cambio.
5. Consultar nuevamente y ejecutar ROLLBACK.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

La vista cambia Keyboard de 8 a 10 durante la transacción. ROLLBACK elimina la vista temporal y revierte el UPDATE.

## Reto

Explica por qué una vista ordinaria guarda una definición, no una copia materializada del resultado.
