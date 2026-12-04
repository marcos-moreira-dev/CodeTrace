# BFS: camino mínimo en saltos

BFS registra distancia y predecesor al descubrir cada nodo. Resultado.ruta reconstruye desde destino y revierte. componentes presupone grafo no dirigido.

## Bottom-up

1. `CaminosSinPeso.java`
2. `MainCaminosSinPeso.java`

Cola y distancias → predecesores → reconstrucción → componentes → cliente.

## Top-down

Bosqueja el uso en `MainCaminosSinPeso.java`. Después escribe `CaminosSinPeso.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Cola y distancias → predecesores → reconstrucción → componentes → cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

A→C→E usa dos saltos, frente a A→B→D→E con tres.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.
