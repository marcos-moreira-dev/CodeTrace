# Ordenamiento por inserción

El prefijo anterior al índice i está ordenado. Guarda la clave antes de desplazar elementos mayores. No tiene main propio.

## Bottom-up

1. `Insercion.java`

Escribe el bucle exterior, conserva la clave, desplaza elementos y prueba desde un cliente temporal.

## Top-down

Bosqueja el contrato de `Insercion.java` y un ejemplo de entrada/salida; después implementa los pasos internos. No necesitas dividirlo en archivos artificiales.

## Híbrido

Escribe el bucle exterior, conserva la clave, desplaza elementos y prueba desde un cliente temporal. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

[3,1,2,1] termina [1,1,2,3]; no desplazar claves iguales permite estabilidad.

Compila en una copia de las referencias con los comandos de las cabeceras. Esta fuente no declara main; usa un cliente temporal que invoque su método.
