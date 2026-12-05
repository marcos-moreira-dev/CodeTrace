# Portal de seguimiento de servicio

## ¿Qué clase de producto es?

Un portal de seguimiento permite a un cliente consultar el avance de una reparación o solicitud sin depender de una llamada. La interfaz distingue identificación de la solicitud, estado actual e historial.

## Conceptos y flujo

Cliente, referencia, solicitud, etapa, actualización, mensaje. Identificar → consultar → interpretar estado.

## Reglas del dominio

La referencia debe corresponder a la solicitud; un sistema real protege datos de otros clientes. Un error de red no significa que la solicitud no exista.

## Qué representa este arquetipo

El HTTP y las rutas del ejemplo son locales; no hay servicio comercial.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
