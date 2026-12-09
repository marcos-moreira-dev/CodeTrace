# Dijkstra sobre índices — TypeScript 5.9

## Concepto

Representa aristas dirigidas mediante arreglos y costos finitos no negativos. Valida todos los destinos y pesos, incluso componentes inaccesibles. Selecciona el vértice pendiente con menor distancia mediante barrido O(V²+E); no reconstruye rutas.

## Bottom-up

1. `dijkstra.ts` — Declarar Arista; validar origen y toda arista; inicializar distancia y visitado; seleccionar mínimo; relajar; completar cliente y prueba de peso negativo.
2. En el mismo archivo o una copia temporal, comprobar: Comprobar distancia de 0 a 1 con costo 2 y rechazo del peso negativo en un componente aislado.

## Top-down

1. `dijkstra.ts` — Partir del caso esperado: Comprobar distancia de 0 a 1 con costo 2 y rechazo del peso negativo en un componente aislado.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Declarar Arista; validar origen y toda arista; inicializar distancia y visitado; seleccionar mínimo; relajar; completar cliente y prueba de peso negativo.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist dijkstra.ts
node dist/dijkstra.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
[ 0, 2 ]
```

## Reto

Añadir un vértice inaccesible y comprobar Infinity. No confundir con grafos/dijkstra/cuadratico.ts.

Esta guía se consulta, no se mecanografía.
