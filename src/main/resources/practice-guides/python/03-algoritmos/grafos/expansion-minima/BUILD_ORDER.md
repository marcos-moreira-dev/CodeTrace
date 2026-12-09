# Bosque de expansión mínima — Python

## Concepto

Prim y Kruskal minimizan la suma de aristas para conectar cada componente de un grafo no dirigido, no la distancia entre dos vértices. Los vértices aislados cuentan como componentes.

## Bottom-up

1. `mst.py` — Definir Arista, UnionFind y validar; implementar kruskal y prim.
2. `main.py` — Comparar costo 8, cuatro aristas y una componente en la red de cinco vértices; añadir un sexto aislado.

## Top-down

1. `main.py` — Bosquejar el cliente: Comparar costo 8, cuatro aristas y una componente en la red de cinco vértices; añadir un sexto aislado.
2. `mst.py` — Definir Arista, UnionFind y validar; implementar kruskal y prim.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Comparar costo 8, cuatro aristas y una componente en la red de cinco vértices; añadir un sexto aislado.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

Prim y Kruskal imprimen sus aristas y costo 8; ambos tienen una componente. Las aserciones verifican además dos componentes con el vértice aislado.

## Reto

Trazar las aristas elegidas y explicar por qué se omite una arista que crea ciclo.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
