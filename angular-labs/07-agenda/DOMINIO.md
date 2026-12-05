# Agenda y reservas

## ¿Qué clase de producto es?

Una agenda representa disponibilidad de un recurso durante intervalos. Reservar significa asignar un intervalo a una persona o servicio; dos citas pueden ser incompatibles si compiten por el mismo recurso.

## Conceptos y flujo

Recurso, cita, duración, fecha, intervalo, disponibilidad. Buscar horario → verificar colisión → reservar.

## Reglas del dominio

El final de una cita puede coincidir con el inicio de otra; un solapamiento debe verificarse contra el recurso y fecha correctos. Cancelar libera disponibilidad según la política.

## Representación del concepto

Detección de colisiones entre intervalos de un mismo recurso.

![Detección de colisiones entre intervalos de un mismo recurso.](concepto.svg)

## Qué representa este arquetipo

Los horarios son simulados; no hay concurrencia entre usuarios reales.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
