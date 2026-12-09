# Cuatro reinas — TypeScript 5.9

## Concepto

El backtracking elige una columna por fila; descarta columnas y diagonales amenazadas y deshace cada elección. Guarda una copia de cada solución. El ejercicio admite n entero entre 1 y 12.

## Bottom-up

1. `cuatro_reinas.ts` — Validar n; preparar parciales y soluciones; definir buscar con caso base, poda, push, recursión y pop; llamar buscar(0); mostrar resolver(4).
2. En el mismo archivo o una copia temporal, comprobar: Predecir las dos asignaciones de columnas válidas con índices desde cero.

## Top-down

1. `cuatro_reinas.ts` — Partir del caso esperado: Predecir las dos asignaciones de columnas válidas con índices desde cero.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Validar n; preparar parciales y soluciones; definir buscar con caso base, poda, push, recursión y pop; llamar buscar(0); mostrar resolver(4).

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist cuatro_reinas.ts
node dist/cuatro_reinas.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
[ [ 1, 3, 0, 2 ], [ 2, 0, 3, 1 ] ]
```

## Reto

Representar cada solución en una cuadrícula y verificar diagonales.

Esta guía se consulta, no se mecanografía.
