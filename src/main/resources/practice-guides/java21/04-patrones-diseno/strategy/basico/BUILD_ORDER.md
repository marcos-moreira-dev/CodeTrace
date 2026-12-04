# Strategy básico — guía de construcción

**Objetivo:** Elegir un descuento sin acoplar el cobro a una política.

Descuento define aplicar; Strategy valida y delega; MainStrategy elige las lambdas. No necesita una clase por lambda.

## Bottom-up — recomendado para una primera reconstrucción

1. `Descuento.java`
2. `Strategy.java`
3. `MainStrategy.java`

## Top-down — bosquejar antes de implementar

1. `MainStrategy.java`
2. `Strategy.java`
3. `Descuento.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Empieza con el cobro normal; extrae Descuento como contrato; agrega la política de fidelidad.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Predice el total de 100 con fidelidad del 10 %.
