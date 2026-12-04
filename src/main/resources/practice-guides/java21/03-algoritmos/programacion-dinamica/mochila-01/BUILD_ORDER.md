# Mochila 0/1

dp[c] contiene el mejor valor con los artículos procesados. Recorrer capacidad en orden descendente evita reutilizar el mismo artículo.

## Bottom-up

1. `Mochila01.java`

Valida entradas, crea dp, recorre artículos y capacidades descendentes, devuelve el resultado; main.

## Top-down

Bosqueja el contrato de `Mochila01.java` y un ejemplo de entrada/salida; después implementa los pasos internos. No necesitas dividirlo en archivos artificiales.

## Híbrido

Valida entradas, crea dp, recorre artículos y capacidades descendentes, devuelve el resultado; main. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Pesos [2,3,4,5], valores [3,4,5,8], capacidad 8: óptimo 12.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
