# CRUD

## Pregunta del dominio

¿Cómo crear, consultar, modificar y retirar un producto de prueba?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Abrir la transacción.
2. Insertar Cable con id 4 y precio 4.50 mediante INSERT RETURNING.
3. Consultar el producto por id.
4. Actualizar su precio a 5.00; verificarlo en DO.
5. Eliminar id 4 con DELETE RETURNING y comprobar que ya no existe.
6. Ejecutar ROLLBACK.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Cable cuesta 4.50 al insertarse y 5.00 al actualizarse; luego desaparece.

## Reto

Cambia el precio de una fila de ejemplo. Antes de actualizar o borrar, prueba el mismo WHERE con SELECT.
