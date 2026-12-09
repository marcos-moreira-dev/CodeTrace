# Agenda y reservas

## ¿Qué clase de producto es?

Una agenda representa disponibilidad de un recurso durante intervalos. Reservar significa asignar un intervalo a una persona o servicio; dos citas pueden ser incompatibles si compiten por el mismo recurso.

## Conceptos y flujo

Una cita asigna un horario a una persona. En una agenda general, la duración y el recurso determinan si dos intervalos se solapan. La disponibilidad es la posibilidad de aceptar otra cita.

Buscar horario → verificar colisión → reservar.

## Reglas del dominio

El final de una cita puede coincidir con el inicio de otra; un solapamiento debe verificarse contra el recurso y fecha correctos. Cancelar libera disponibilidad según la política.

## Representación del concepto

Ejemplo conceptual de una agenda general: intervalos variables de un mismo recurso. No describe literalmente el algoritmo del ejercicio.

![Detección de colisiones entre intervalos de un mismo recurso.](concepto.svg)

## Qué representa este arquetipo

`Cita` contiene id, día, hora y nombre. `disponible()` comprueba que el día y la hora pertenezcan a las opciones predefinidas y que no exista otra cita con la misma pareja día/hora. Por ejemplo, el 7 de diciembre de 2026 a las 10:00 ya está ocupado.

Se modela una única agenda de turnos fijos, no intervalos de duración variable ni recursos identificados. No hay concurrencia entre usuarios reales.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
