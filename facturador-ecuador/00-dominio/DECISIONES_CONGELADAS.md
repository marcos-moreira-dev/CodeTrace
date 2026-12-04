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

## Emisión local, revisión 1
- Total positivo para emitir (los borradores pueden sumar cero); una forma de pago ficticia, plazo 0 a 365 días.
- La versión guardada es la confirmada. Si el catálogo observado al emitir no coincide, devolver conflicto y exigir nueva revisión.
- Una UUID identifica la solicitud de emisión; repetirla sobre la misma factura recupera el resultado existente. Una clave usada por otra factura es un conflicto.
- Estado EMITIDO / PENDIENTE en simulación solo significa registro local con tarea pendiente. No equivale a recepción ni autorización.
- El formato de numeración visible se usa exclusivamente para demostrar series. No genera clave de acceso SRI.

## Cobros — política de estudio
Se registra dinero únicamente sobre facturas autorizadas en simulación, no rectificadas. Es una restricción pedagógica, no una afirmación de que la ley prohíba anticipos. No se admiten anticipos, reembolsos ni monedas distintas de USD. Importe positivo, máximo dos decimales, nunca mayor al saldo. Cada intención tiene UUID; si se reutiliza con contenido distinto se rechaza. Todos los cobros bloquean la cabecera antes de calcular saldo. El estado de cobro se deriva de pagos y correcciones, no se edita manualmente.

## Corrección local total
Solo administrador, factura autorizada en simulación sin pagos. Serie independiente, misma fecha del ejercicio por simplicidad, motivo obligatorio, detalles referenciados e importe completo. Se marca RECTIFICADO exclusivamente dentro del dominio de simulación, no se altera el XML original ni el estado de recepción. No hay nota de crédito electrónica ni trámite de anulación oficial. Para facturas cobradas se requiere ampliar el dominio a devoluciones; no se finge un saldo cero sobre dinero recibido.
