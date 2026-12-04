# Strategy: tarifas — guía de construcción

**Objetivo:** Cambiar la fórmula de cobro sin cambiar al cliente.

EstrategiaTarifa representa una fórmula. Tarifas crea las implementaciones mediante lambdas; cobrar recibe la estrategia. Los doubles son didácticos, no contabilidad real.

## Bottom-up — recomendado para una primera reconstrucción

1. `EstrategiaTarifa.java`
2. `Tarifas.java`
3. `MainTarifas.java`

## Top-down — bosquejar antes de implementar

1. `MainTarifas.java`
2. `EstrategiaTarifa.java`
3. `Tarifas.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Implementa primero la tarifa normal; introduce el contrato; agrega el descuento.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Prueba un descuento de 0 y de 1; predice el total.
