# Ordenamiento por mezcla — TypeScript 5.9

## Concepto

Divide recursivamente y mezcla mitades ordenadas. Elige izquierda en empate, preservando estabilidad. Devuelve nuevo arreglo; usa copias y memoria auxiliar.

## Bottom-up

1. `merge_sort.ts` — Definir ordenar y caso base; dividir con slice; ordenar mitades; mezclar con dos índices; añadir sobrantes; llamada de ejemplo.
2. En el mismo archivo o una copia temporal, comprobar: Ordenar [9,5,2,8,1,3].

## Top-down

1. `merge_sort.ts` — Partir del caso esperado: Ordenar [9,5,2,8,1,3].
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Definir ordenar y caso base; dividir con slice; ordenar mitades; mezclar con dos índices; añadir sobrantes; llamada de ejemplo.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist merge_sort.ts
node dist/merge_sort.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
[ 1, 2, 3, 5, 8, 9 ]
```

## Reto

Comprobar que el arreglo original no cambia; contrastar con Ordenadores.mezcla.

Esta guía se consulta, no se mecanografía.
