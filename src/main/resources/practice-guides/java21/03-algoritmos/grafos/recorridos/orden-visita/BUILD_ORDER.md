# BFS y DFS: orden de visita

BFS emplea cola FIFO; DFS pila LIFO e inserción de vecinos en orden inverso para visitar primero el vecino original.

## Bottom-up

1. `Recorridos.java`
2. `MainRecorridos.java`

Implementa BFS; luego DFS conservando el conjunto de visitados; compara el cliente.

## Top-down

Bosqueja el uso en `MainRecorridos.java`. Después escribe `Recorridos.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Implementa BFS; luego DFS conservando el conjunto de visitados; compara el cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

El cliente visita BFS A,B,C,D,E; DFS A,B,D,C,E.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
