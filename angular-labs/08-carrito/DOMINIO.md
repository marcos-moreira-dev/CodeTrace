# Carrito de compra

## ¿Qué clase de producto es?

El carrito es una selección provisional antes de confirmar un pedido. Conserva artículos y cantidades mientras el comprador revisa el total. No representa todavía un pago ni necesariamente una reserva de inventario.

## Conceptos y flujo

Artículo, línea, cantidad, subtotal, pedido, confirmación. Añadir → ajustar → revisar → confirmar.

## Reglas del dominio

Cantidad positiva; evitar líneas duplicadas involuntarias; precio y disponibilidad deben volver a verificarse al confirmar en un sistema real.

## Qué representa este arquetipo

El ejercicio estudia estado compartido; no realiza cobros.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
