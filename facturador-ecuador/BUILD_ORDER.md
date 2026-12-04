# Cómo reconstruir el facturador

Esta guía indica un orden recomendado para escribir los archivos desde cero, no el orden de ejecución del sistema. Trabaja en una copia de la referencia.

## Híbrido (recomendado)
1. 00-dominio: identifica actores, reglas e invariantes.
2. 01-postgresql/01_schema.sql: construye primero emisor, cliente, tarifa y producto; luego factura, detalle, impuestos y formas de pago.
3. 02-spring-boot: implementa Linea, ResultadoLinea, Totales y CalculadoraFactura. Prueba cantidades, descuento y redondeo antes de conectar persistencia.
4. 01-postgresql/02_seed.sql: prepara el escenario ficticio.
5. 01-postgresql/03_consultas.sql y 04_pruebas.sql: compara importes y comprueba restricciones.
6. En próximas entregas: persistencia JDBC, API REST, Angular, emisión y adaptador SRI.

## Bottom-up
Dominio → esquema → cálculo puro Java → repositorios → servicio transaccional → API → interfaz → documentos electrónicos.

## Top-down
Empieza por casos de uso y pantalla de factura, define el contrato HTTP, después baja hacia las reglas, persistencia y cálculo. No implementes dos motores de cálculo definitivos.

## Ejecutar lo que existe
Java 21 y Maven: desde 02-spring-boot, mvn test. PostgreSQL 18: ejecutar los cuatro SQL en orden en una base desechable. Los scripts no deben ejecutarse en una base de producción. La primera preparación de herramientas requiere conexión; el estudio del código no.
