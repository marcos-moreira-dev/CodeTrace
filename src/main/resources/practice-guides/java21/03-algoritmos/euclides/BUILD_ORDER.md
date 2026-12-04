# Máximo común divisor

mcd(a,b)=mcd(b,a%b) para b distinto de cero. La unidad no tiene main propio.

## Bottom-up

1. `Euclides.java`

Define el contrato de enteros no negativos, el bucle y el retorno; prueba desde un cliente temporal.

## Top-down

Bosqueja el contrato de `Euclides.java` y un ejemplo de entrada/salida; después implementa los pasos internos. No necesitas dividirlo en archivos artificiales.

## Híbrido

Define el contrato de enteros no negativos, el bucle y el retorno; prueba desde un cliente temporal. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Traza mcd(48,18)=6. Prueba mcd(0,7)=7.

Compila en una copia de las referencias con los comandos de las cabeceras. Esta fuente no declara main; usa un cliente temporal que invoque su método.
