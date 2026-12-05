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

El cobro total puede pasar directamente de PENDIENTE a PAGADO. La rectificación local sin pagos se representa por separado en la aplicación. BORRADOR tiene resultado NO_ENVIADO; la transición a PENDIENTE ocurre con la emisión.

## Recuperación
![Consulta antes de retransmisión](recuperacion.svg)

No confundir este flujo local con el protocolo SOAP de las muestras estructurales. Los servicios no se comunican con el SRI.
