# Dijkstra sobre mapas — TypeScript 5.9

## Concepto

Grafo dirigido como Map de Map. Incorpora destinos aunque no sean claves; rechaza pesos no finitos y negativos. Selecciona el mínimo por barrido, no mediante heap. Devuelve distancias, no predecesores.

## Bottom-up

1. `cuadratico.ts` — Tipo Grafo; validar origen y reunir vértices; inicializar dist y visto; seleccionar mínimo; relajar; construir red y comprobar costo.
2. En el mismo archivo o una copia temporal, comprobar: Obtener distancia A→E=7 mediante la red de ejemplo.

## Top-down

1. `cuadratico.ts` — Partir del caso esperado: Obtener distancia A→E=7 mediante la red de ejemplo.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Tipo Grafo; validar origen y reunir vértices; inicializar dist y visto; seleccionar mínimo; relajar; construir red y comprobar costo.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist cuadratico.ts
node dist/cuadratico.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
A->E = 7
```

## Reto

Trazar A,C,B,D,E y verificar pesos 1+2+1+3.

Esta guía se consulta, no se mecanografía.
