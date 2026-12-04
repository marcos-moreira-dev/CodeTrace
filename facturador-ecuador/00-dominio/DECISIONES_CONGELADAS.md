# Decisiones de diseño — línea base 2026-12-04

- Una empresa, establecimiento y punto de emisión por instalación. USD. Zona horaria America/Guayaquil.
- Productos y servicios, catálogo sin existencias, descuentos monetarios por línea.
- Cantidad hasta 6 decimales; precio unitario hasta 6 decimales; importes y descuento a dos decimales. Solo cantidades positivas y precios no negativos.
- Política monetaria local v1: redondear importe bruto de cada línea a centavos HALF_UP; restar descuento; redondear impuesto por línea; sumar las líneas por categoría. Esta política se someterá a contraste con XSD y ficha SRI antes de habilitar certificación.
- Tarifas versionadas por categoría, vigencia y ambiente; DEMO_10 y DEMO_0 NO son códigos oficiales.
- Emisión y cobro independientes. Una forma declarada no acredita un pago.
- Secuencial reservado en la misma transacción que la emisión; identidad histórica congelada. No llamar a SRI dentro de la transacción.
- Corrección total mediante nota de crédito solo cuando se demuestre su procedencia. Anulación y notas parciales fuera del alcance.
- Monolito Spring Boot 4, Java 21, JDBC, PostgreSQL 18, Angular 22. Sin microservicios.
- No permitir producción. Simulación primero. Certificación condicionada a verificación de normativa y credenciales adecuadas; no incluir secretos.
- Las 16 tablas de esta etapa son un esquema inicial, no una declaración de cumplimiento tributario. Invariantes entre filas se implementarán en servicios transaccionales y pruebas de concurrencia.
