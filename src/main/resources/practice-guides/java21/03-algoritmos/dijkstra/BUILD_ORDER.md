# Dijkstra básico

La cola guarda costo y vértice; las entradas obsoletas se descartan. Valida todas las aristas. Integer.MAX_VALUE es el centinela, por lo que costos iguales o superiores no se representan.

## Bottom-up

1. `Dijkstra.java`

Define Arista, validación, distancias, cola y relajación; prepara tres vértices en main.

## Top-down

Bosqueja el contrato de `Dijkstra.java` y un ejemplo de entrada/salida; después implementa los pasos internos. No necesitas dividirlo en archivos artificiales.

## Híbrido

Define Arista, validación, distancias, cola y relajación; prepara tres vértices en main. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

0→1 cuesta 2, 0→2 cuesta 8, 1→2 cuesta 3. Distancias [0,2,5].

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
