# Transacciones y SAVEPOINT

## Pregunta del dominio

¿Cómo recuperar un estado intermedio de una transferencia sin confirmar una escritura incompleta?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Iniciar BEGIN; Keyboard empieza con North=5 y South=3.
2. Restar una unidad en North: 4/3.
3. Crear SAVEPOINT before_second_change sin modificar cantidades.
4. Sumar una unidad en South: 4/4.
5. Consultar las cantidades y ejecutar ROLLBACK TO SAVEPOINT: 4/3.
6. Comprobar ambas cantidades y ejecutar ROLLBACK completo: 5/3.
7. Verificar que el total de stock sigue siendo 16.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Antes del savepoint: North=4, South=3. Tras segundo UPDATE: 4,4. Tras ROLLBACK TO: 4,3. Tras ROLLBACK: 5,3.

## Reto

Explica por qué una transferencia real necesita completar las dos escrituras y COMMIT, o revertirlas juntas.

## Diagrama explicativo

![Transacciones y SAVEPOINT](savepoint.svg)
