# Búsqueda binaria — TypeScript 5.9

## Concepto

La búsqueda requiere números ordenados de forma ascendente. Devuelve un índice de coincidencia o -1. Con duplicados no garantiza la primera aparición.

## Bottom-up

1. `busqueda_binaria.ts` — Firma busquedaBinaria; extremos inclusivos; cálculo del medio; comparación y reducción; retorno -1.
2. En el mismo archivo o una copia temporal, comprobar: En una copia añade un cliente que busque 7 y 4 en [1,3,5,7,9].

## Top-down

1. `busqueda_binaria.ts` — Partir del caso esperado: En una copia añade un cliente que busque 7 y 4 en [1,3,5,7,9].
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Firma busquedaBinaria; extremos inclusivos; cálculo del medio; comparación y reducción; retorno -1.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --noEmit busqueda_binaria.ts
```

Este archivo exporta una función sin invocarla. Para ejecutarla, usa un cliente temporal en una copia.

Resultado esperado:

```text
Sin salida propia. El cliente temporal debería obtener 3 y -1.
```

## Reto

Comparar con lowerBound y upperBound.

Esta guía se consulta, no se mecanografía.
