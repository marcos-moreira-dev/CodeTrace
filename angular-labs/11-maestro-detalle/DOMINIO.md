# Orden de trabajo y detalle

## ¿Qué clase de producto es?

Un registro maestro representa una operación, como una orden de laboratorio óptico. El detalle conserva información específica de esa orden. Elegir un maestro cambia el contexto del detalle, sin mezclar datos de otras órdenes.

## Conceptos y flujo

Orden, cliente, estado, especificaciones, detalle, selección. Buscar orden → seleccionar → inspeccionar.

## Reglas del dominio

Identidad estable y asociación correcta entre detalle y maestro; una modificación de estado requiere reglas del negocio. No interpretar los datos de muestra como prescripción clínica.

## Qué representa este arquetipo

Observa coordinación entre componentes y el detalle de la orden.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
