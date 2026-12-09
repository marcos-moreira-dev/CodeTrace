# BFS y DFS — TypeScript 5.9

## Concepto

BFS visita por distancia en número de aristas y marca al encolar. DFS usa una pila y marca al extraer; puede almacenar entradas repetidas antes de visitar. Ambos recorren las listas de adyacencia; el orden depende de los vecinos.

## Bottom-up

1. `bfs_dfs.ts` — Tipo Grafo; bfs con cola y vistos; dfs con pila y orden inverso de vecinos; grafo de ejemplo y llamada.
2. En el mismo archivo o una copia temporal, comprobar: Desde A, BFS A,B,C,D,E; DFS A,B,D,C,E.

## Top-down

1. `bfs_dfs.ts` — Partir del caso esperado: Desde A, BFS A,B,C,D,E; DFS A,B,D,C,E.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Tipo Grafo; bfs con cola y vistos; dfs con pila y orden inverso de vecinos; grafo de ejemplo y llamada.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist bfs_dfs.ts
node dist/bfs_dfs.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
BFS: [ 'A', 'B', 'C', 'D', 'E' ] DFS: [ 'A', 'B', 'D', 'C', 'E' ]
```

## Reto

Añadir un ciclo y comprobar que vistos evita repetir vértices. La pila de esta variante DFS puede crecer hasta O(E).

Esta guía se consulta, no se mecanografía.
