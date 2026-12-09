# Inyección de dependencias y Strategy — dominio

## Conceptos y flujo

Una política de precios determina cómo transformar un importe según una regla comercial. Una regla estándar puede conservar el total, mientras una política de fidelidad aplica un descuento. El cliente de una política no necesita conocer el algoritmo concreto.

PriceRule representa el contrato; StandardRule y LoyaltyRule implementan dos comportamientos intercambiables. PricingService valida el importe y utiliza una regla inyectada. PricingController ofrece la cotización HTTP. Spring selecciona loyalty mediante @Qualifier al crear el servicio; no es una selección por cliente o por petición.

Los importes son centavos enteros: 1000 produce 1000 con la regla estándar y 900 con fidelidad. El rango y redondeo del ejemplo son didácticos, no reglas tributarias. No hay clientes, ventas, impuestos ni persistencia.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
