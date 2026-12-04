# Límites de un rango ordenado

lowerBound encuentra el primer valor mayor o igual; upperBound el primero estrictamente mayor. El intervalo de búsqueda es semiabierto [lo,hi).

## Bottom-up

1. `LimitesOrdenados.java`
2. `MainLimitesOrdenados.java`

Implementa lowerBound; adapta una comparación para upperBound; compara ambos en el cliente.

## Top-down

Bosqueja el uso en `MainLimitesOrdenados.java`. Después escribe `LimitesOrdenados.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Implementa lowerBound; adapta una comparación para upperBound; compara ambos en el cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

En [1,3,3,3,5,9], el rango de 3 es [1,4).

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
