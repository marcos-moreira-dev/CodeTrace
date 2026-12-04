# Casos de uso

| Caso | Precondición y resultado |
|---|---|
| CU01 Acceso | Operador válido; sesión y permisos |
| CU02 Configuración | Administrador; emisor y serie |
| CU03 Clientes | Identificación ficticia única |
| CU04 Catálogo | Precio y categoría fiscal con vigencia |
| CU05 Borrador | Cliente y detalles editables |
| CU06 Calcular | Validar líneas y presentar importes |
| CU07 Emitir | Borrador válido; reservar número, congelar datos y persistir tarea |
| CU08 XML y firma | Datos congelados; validar y firmar |
| CU09 Transmitir | Documento firmado; registrar recepción |
| CU10 Autorización | Consultar y conservar respuesta |
| CU11 Recuperación | Ante incertidumbre consultar antes de retransmitir |
| CU12 Descargar | XML/RIDE según estado y ambiente |
| CU13 Entregar | Buzón de prueba, sin envío externo por defecto |
| CU14 Cobrar | Registrar importe sin superar saldo |
| CU15 Saldos | Consultar pagos y correcciones |
| CU16 Nota de crédito | Comprobante elegible; corrección total |
| CU17 Historial | Buscar documentos y estados |
| CU18 Auditoría | Consultar eventos de emisión y errores |

Esta entrega implementa la base de CU06 y el esquema para las demás. No declara completados los casos de uso que aún no tienen servicios.
