# Kruskal — TypeScript 5.9

## Concepto

Un bosque de expansión mínima minimiza peso total para conectar cada componente de un grafo no dirigido. Union-Find evita ciclos. No es un problema de caminos mínimos.

## Bottom-up

1. `kruskal.ts` — Tipo Arista; UnionFind con compresión y unión por tamaño; ordenar copia de aristas y validar; elegir aristas que unen componentes; retornar resultado; probar red.
2. En el mismo archivo o una copia temporal, comprobar: Comprobar cuatro aristas, costo total 8 y una componente.

## Top-down

1. `kruskal.ts` — Partir del caso esperado: Comprobar cuatro aristas, costo total 8 y una componente.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Tipo Arista; UnionFind con compresión y unión por tamaño; ordenar copia de aristas y validar; elegir aristas que unen componentes; retornar resultado; probar red.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist kruskal.ts
node dist/kruskal.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
El objeto resultado contiene total: 8, componentes: 1 y cuatro aristas elegidas.
```

## Reto

Añadir un sexto vértice aislado y comprobar dos componentes.

Esta guía se consulta, no se mecanografía.
