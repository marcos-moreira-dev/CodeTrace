# Mapas de arquitectura y dominio

El contexto original describe el diseño objetivo. El SRI y la entrega al comprador son fronteras del producto comercial; no hay transmisión ni entrega externa en este ejercicio.

![Contexto objetivo](contexto.svg)

## Componentes actuales
![Arquitectura ejecutable](componentes.svg)

## Persistencia
![Mapa funcional de tablas](tablas.svg)

El mapa agrupa las 17 tablas por responsabilidad; no sustituye el DDL, ni pretende ser un ERD exhaustivo. Consulta 01-postgresql/01_schema.sql y las migraciones.

## Emisión
![Transacción de emisión](emision.svg)

## Estados
![Dimensiones de estado](estados.svg)

El diagrama separa estado documental (factura.estado), resultado simulado (factura.estado_sri), estado de tarea (documento_electronico.estado_tarea) y saldo derivado por CobrosService. No forman una sola máquina de estados. BORRADOR tiene resultado NO_ENVIADO; la emisión crea una tarea PENDIENTE. Una respuesta perdida deja el resultado INCIERTO mientras la tarea continúa PROCESANDO. La consulta del resultado existente recupera la autorización simulada. El cobro completo puede pasar directamente de PENDIENTE a PAGADO. RECTIFICADO es un resultado de cobro separado, no sinónimo de PAGADO.

## Recuperación
![Consulta antes de retransmisión](recuperacion.svg)

No confundir este flujo local con el protocolo SOAP de las muestras estructurales. Los servicios no se comunican con el SRI.
