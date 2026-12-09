# Reglas de negocio e implementación

| ID | Regla | Responsable en la versión didáctica |
|---|---|---|
| RN01 | Al menos una línea válida para emitir | Calculadora y EmisionService |
| RN02 | Cantidad positiva, precio no negativo, descuento no negativo | Java y CHECK |
| RN03 | Descuento no excede importe bruto redondeado | Java y CHECK |
| RN04 | Base = bruto - descuento; impuesto por línea según tarifa congelada | Java y CHECK |
| RN05 | Backend calcula totales, no acepta importes finales del navegador | Servicio Java |
| RN06 | Descripción, identidad, precio y tarifa históricos | Columnas de instantánea |
| RN07 | Documento emitido no se edita libremente | BorradorService y permisos |
| RN08 | Tipo, serie y secuencial únicos; numeración transaccional | UNIQUE y bloqueo de fila |
| RN09 | Solicitud de emisión repetida no duplica factura | Clave única y EmisionService |
| RN10 | Autorización y cobro separados | Tablas y estados |
| RN11 | Nota de crédito total referencia factura autorizada; no duplicar corrección | FK, UNIQUE y CorreccionService (solo sin pagos) |
| RN12 | Simulación nunca equivale a autorización real | Ambiente y marcas de práctica |
| RN13 | Tarifas no se superponen en una categoría/ambiente | Restricción de exclusión |
| RN14 | Pago positivo, no exceder saldo, serializar cobros concurrentes | CHECK y CobrosService |
| RN15 | Emisión y tarea persistente se confirman juntas | EmisionService (@Transactional), EmisionRepository y PostgreSQL |
| RN16 | Respuesta incierta exige consulta previa a retransmisión | DocumentosDemo y SimuladorSri (solo local) |

CHECK opera sobre una fila. No puede garantizar por sí solo que la suma de detalles coincida con el total de cabecera, ni que varios pagos no excedan el saldo. Esos casos requieren transacciones y pruebas. No simular cumplimiento con restricciones que no cubren concurrencia.

## Trazabilidad de los procesos centrales

| Caso | Reglas | Implementación de referencia | Comprobación de referencia |
|---|---|---|---|
| CU07 Emitir | RN01, RN06, RN08, RN09, RN15 | EmisionService y EmisionRepository: bloqueo, reserva, instantáneas, forma declarada, tarea y auditoría en la transacción | api-emision.py |
| CU09–CU11 Simular y recuperar | RN12, RN16 | DocumentosDemo y SimuladorSri: transacciones separadas, recepción persistente y consulta previa | api-simulador.py |
| CU14–CU15 Cobrar y consultar saldo | RN10, RN14 | CobrosService: bloqueo de factura, clave de solicitud, saldo derivado | api-cobros.py |
| CU16 Corregir | RN11, RN12 | CorreccionService: factura autorizada sin pagos, referencia histórica y bloqueo compartido con cobros | api-correcciones.py |

Las clases se encuentran en 02-spring-boot/src/main/java/com/mmdev/facturador; los scripts están en 06-pruebas. Esta tabla vincula las reglas con implementaciones y pruebas existentes; no certifica que se hayan ejecutado en una revisión documental concreta. Todas las operaciones son locales y simuladas.
