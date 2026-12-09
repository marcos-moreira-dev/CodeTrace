# Índices y EXPLAIN

## Pregunta del dominio

¿Cómo estudiar si un filtro de catálogo puede beneficiarse de un índice?

Consulta el DOMINIO.md común en la raíz de la colección PostgreSQL de CodeTrace. Este ejercicio trabaja sobre una base ficticia; no es un proyecto independiente que deba reinicializar el esquema.

## Preparación

Usa la base desechable del laboratorio, con [esquema](../../01_schema.sql) y [datos](../../02_seed.sql) ya cargados. No ejecutes los ejercicios sobre una base real.

## Orden de construcción dentro de exercise.sql

Es una sola fuente SQL. Identifica primero el resultado buscado y después reconstruye los bloques en este orden, que respeta las dependencias de ejecución del ejemplo:

1. Abrir la transacción y crear catalog_demo temporal.
2. Generar 10.000 filas con generate_series y precios n módulo 1000.
3. Ejecutar ANALYZE y EXPLAIN (ANALYZE, BUFFERS) para price = 99.
4. Crear el índice por price, actualizar estadísticas y repetir EXPLAIN.
5. Comprobar que el filtro devuelve diez filas y ejecutar ROLLBACK.

## Comprobación

Desde esta carpeta, ejecuta `psql -X -v ON_ERROR_STOP=1 -d practice -f exercise.sql` en una copia, sustituyendo practice por el nombre de la base desechable y usando la conexión con la que inicializaste el esquema. Compara las salidas y las comprobaciones DO.

## Resultado esperado

Diez coincidencias. El plan y sus tiempos dependen del optimizador y el entorno; no se exige un tipo concreto de escaneo.

## Reto

Prueba un filtro poco selectivo. PostgreSQL puede preferir un escaneo secuencial; un índice no garantiza una mejora.
