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
| RN15 | Emisión y tarea persistente se confirman juntas | Futuro servicio |
| RN16 | Respuesta incierta exige consulta previa a retransmisión | DocumentosDemo y SimuladorSri (solo local) |

CHECK opera sobre una fila. No puede garantizar por sí solo que la suma de detalles coincida con el total de cabecera, ni que varios pagos no excedan el saldo. Esos casos requieren transacciones y pruebas. No simular cumplimiento con restricciones que no cubren concurrencia.
